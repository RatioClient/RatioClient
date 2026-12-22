import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.zip.ZipFile;

import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

/**
 * Rewrites Wrapper.load() so its native Unlock call goes through
 * WingOfflineRuntime.unlock(Wrapper, String). The helper delegates to the
 * original native method unless -Dwing.offline=true is set.
 */
public final class WingOfflinePatcher {
    public static void main(String[] args) throws Exception {
        if (args.length != 3) {
            System.err.println("usage: WingOfflinePatcher <input-jar> <class-entry> <output-class>");
            System.exit(2);
        }
        String entry = args[1];
        byte[] original;
        try (ZipFile zip = new ZipFile(new File(args[0]))) {
            try (InputStream in = zip.getInputStream(zip.getEntry(entry))) {
                ByteArrayOutputStream buffer = new ByteArrayOutputStream();
                byte[] chunk = new byte[8192];
                int read;
                while ((read = in.read(chunk)) != -1) {
                    buffer.write(chunk, 0, read);
                }
                original = buffer.toByteArray();
            }
        }

        ClassNode node = new ClassNode();
        new ClassReader(original).accept(node, 0);

        int patched = 0;
        for (Object methodObject : node.methods) {
            MethodNode method = (MethodNode) methodObject;
            if (!"load".equals(method.name) || !"()Z".equals(method.desc)) {
                continue;
            }
            for (AbstractInsnNode insn = method.instructions.getFirst(); insn != null; insn = insn.getNext()) {
                if (insn instanceof MethodInsnNode) {
                    MethodInsnNode call = (MethodInsnNode) insn;
                    if ("net/badlion/client/Wrapper".equals(call.owner)
                            && "Unlock".equals(call.name)
                            && "(Ljava/lang/String;)Z".equals(call.desc)) {
                        call.setOpcode(org.objectweb.asm.Opcodes.INVOKESTATIC);
                        call.owner = "net/badlion/client/WingOfflineRuntime";
                        call.name = "unlock";
                        call.desc = "(Lnet/badlion/client/Wrapper;Ljava/lang/String;)Z";
                        call.itf = false;
                        patched++;
                    }
                }
            }
        }
        if (patched != 1) {
            throw new IllegalStateException("expected exactly one Wrapper.Unlock call in load(), found " + patched);
        }

        ClassWriter writer = new ClassWriter(ClassWriter.COMPUTE_MAXS);
        node.accept(writer);
        File out = new File(args[2]);
        File parent = out.getParentFile();
        if (parent != null) {
            parent.mkdirs();
        }
        try (FileOutputStream stream = new FileOutputStream(out)) {
            stream.write(writer.toByteArray());
        }
        System.out.println("patched " + entry + " -> " + out);
    }
}
