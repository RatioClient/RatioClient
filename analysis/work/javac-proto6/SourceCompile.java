import java.io.*;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.zip.*;
import javax.tools.*;

/**
 * Compiles staged Java sources one at a time against a fixed classpath and
 * emits the resulting class files in memory.  Per-source compilation avoids
 * cascading errors from unrelated decompiler artifacts and avoids writing
 * case-colliding class names to a Windows filesystem.
 */
public class SourceCompile {
    static class OutFile extends SimpleJavaFileObject {
        final String name;
        final ByteArrayOutputStream bytes = new ByteArrayOutputStream(4096);
        OutFile(String name) {
            super(URI.create("mem:///" + name.replace('.', '/') + Kind.CLASS.extension), Kind.CLASS);
            this.name = name;
        }
        public OutputStream openOutputStream() { return bytes; }
    }
    static class FM extends ForwardingJavaFileManager<StandardJavaFileManager> {
        final Map<String, OutFile> out;
        FM(StandardJavaFileManager fm, Map<String, OutFile> out) { super(fm); this.out = out; }
        public JavaFileObject getJavaFileForOutput(Location location, String className,
                                                   JavaFileObject.Kind kind, FileObject sibling) {
            OutFile f = new OutFile(className);
            out.put(className, f);
            return f;
        }
    }

    public static void main(String[] args) throws Exception {
        // args: sources.txt outDir classpath [limit]
        String listFile = args[0];
        String outDir = args[1];
        String cp = args[2];
        int limit = args.length > 3 ? Integer.parseInt(args[3]) : Integer.MAX_VALUE;
        new File(outDir).mkdirs();
        List<File> files = new ArrayList<File>();
        BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(listFile), StandardCharsets.UTF_8));
        String line;
        while ((line = br.readLine()) != null) {
            line = line.trim();
            if (line.length() > 0) files.add(new File(line));
        }
        br.close();
        if (files.size() > limit) files = files.subList(0, limit);
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        if (compiler == null) throw new IllegalStateException("no system javac");
        StandardJavaFileManager std = compiler.getStandardFileManager(null, Locale.ROOT, StandardCharsets.UTF_8);
        List<String> options = Arrays.asList("-encoding", "UTF-8", "-source", "8", "-target", "8",
                "-nowarn", "-proc:none", "-implicit:none", "-Xlint:none", "-Xmaxerrs", "200",
                "-cp", cp);
        long t0 = System.currentTimeMillis();
        ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(new File(outDir, "classes.zip")));
        PrintWriter report = new PrintWriter(new OutputStreamWriter(new FileOutputStream(new File(outDir, "report.tsv")), StandardCharsets.UTF_8));
        report.println("source\tstatus\tclass_count\tclasses\terrors");
        int ok = 0, fail = 0, n = 0;
        for (File f : files) {
            n++;
            Map<String, OutFile> out = new TreeMap<String, OutFile>();
            DiagnosticCollector<JavaFileObject> diags = new DiagnosticCollector<JavaFileObject>();
            FM fm = new FM(std, out);
            Iterable<? extends JavaFileObject> units = std.getJavaFileObjects(f);
            JavaCompiler.CompilationTask task = compiler.getTask(null, fm, diags, options, null, units);
            boolean success = false;
            try {
                success = Boolean.TRUE.equals(task.call());
            } catch (Throwable t) {
                success = false;
                diags.getDiagnostics();
            }
            fm.close();
            StringBuilder errs = new StringBuilder();
            int ec = 0;
            for (Diagnostic<? extends JavaFileObject> d : diags.getDiagnostics()) {
                if (d.getKind() == Diagnostic.Kind.ERROR) {
                    if (ec++ > 0) errs.append(" || ");
                    errs.append("L").append(d.getLineNumber()).append(": ").append(d.getMessage(Locale.ROOT).replace('\n', ' '));
                }
            }
            if (success && ec == 0) {
                ok++;
                List<String> names = new ArrayList<String>(out.keySet());
                for (String name : names) {
                    byte[] b = out.get(name).bytes.toByteArray();
                    zos.putNextEntry(new ZipEntry(name.replace('.', '/') + ".class"));
                    zos.write(b);
                    zos.closeEntry();
                }
                report.println(f.getPath() + "\tsource\t" + names.size() + "\t" + join(names, ",") + "\t");
            } else {
                fail++;
                if (out.size() > 0) {
                    // javac can emit partial classes; do not package them
                }
                report.println(f.getPath() + "\tfallback\t0\t\t" + errs.toString().replace('\t', ' '));
            }
            report.flush();
            if (n % 100 == 0) {
                System.out.println("progress " + n + "/" + files.size() + " ok=" + ok + " fail=" + fail
                        + " elapsed=" + ((System.currentTimeMillis() - t0) / 1000) + "s");
                System.out.flush();
            }
        }
        report.close();
        zos.close();
        System.out.println("DONE n=" + n + " source=" + ok + " fallback=" + fail
                + " elapsed=" + ((System.currentTimeMillis() - t0) / 1000) + "s");
    }
    static String join(List<String> xs, String sep) {
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < xs.size(); i++) { if (i > 0) b.append(sep); b.append(xs.get(i)); }
        return b.toString();
    }
}
