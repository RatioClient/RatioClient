package net.badlion.java.loader;

import java.io.*;
import java.util.zip.*;

public class DebugDh2 {
    public static void main(String[] args) throws Exception {
        ZipFile z = new ZipFile("analysis/out/client/BLClient-1.8.9.decrypted.zip");
        ZipEntry e = z.getEntry("net/badlion/a/dh.class");
        byte[] data = readAll(z.getInputStream(e));
        System.out.println("File size: " + data.length);
        
        // Write full class file
        writeFile("dh_full.class", data);
        
        // Write stripped class file (first 4395 bytes)
        byte[] trimmed = new byte[4395];
        System.arraycopy(data, 0, trimmed, 0, 4395);
        writeFile("dh_trimmed.class", trimmed);
        
        System.out.println("Full: " + data.length + " bytes");
        System.out.println("Trimmed: " + trimmed.length + " bytes");
    }
    
    static byte[] readAll(InputStream is) throws IOException {
        ByteArrayOutputStream buf = new ByteArrayOutputStream();
        byte[] data = new byte[8192];
        int n;
        while ((n = is.read(data)) != -1) {
            buf.write(data, 0, n);
        }
        return buf.toByteArray();
    }
    
    static void writeFile(String path, byte[] data) throws IOException {
        FileOutputStream fos = new FileOutputStream(path);
        fos.write(data);
        fos.close();
    }
}
