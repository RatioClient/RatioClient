import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.io.IOException;
import java.io.FileOutputStream;

public class ExtractClass {
    public static void main(String[] args) throws IOException {
        String zipPath = args[0];
        String className = args[1];
        
        ZipFile zf = new ZipFile(zipPath);
        ZipEntry entry = null;
        Enumeration entries = zf.entries();
        while (entries.hasMoreElements()) {
            ZipEntry e = (ZipEntry) entries.nextElement();
            if (e.getName().equals(className)) {
                entry = e;
                break;
            }
        }
        
        if (entry == null) {
            System.out.println("Class not found: " + className);
            zf.close();
            return;
        }
        
        long size = entry.getSize();
        int sz = (int) (size >= 0 ? size : 0);
        byte[] bytes = new byte[sz];
        zf.getInputStream(entry).read(bytes);
        
        // Write to file
        String outputPath = className.replace('/', '\\').replace('.', '_') + ".class";
        FileOutputStream fos = new FileOutputStream(outputPath);
        fos.write(bytes);
        fos.close();
        
        System.out.println("Extracted to: " + outputPath);
        System.out.println("Size: " + bytes.length + " bytes");
        
        // Try to decompile with javap
        try {
            Process p = Runtime.getRuntime().exec("javap -c -p " + outputPath);
            java.io.BufferedReader br = new java.io.BufferedReader(new java.io.InputStreamReader(p.getInputStream()));
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            p.waitFor();
        } catch (Exception e) {
            System.out.println("javap decompile error: " + e.getMessage());
        }
        
        zf.close();
    }
}