package net.badlion.java.loader;

import java.io.*;
import java.util.*;
import java.util.zip.*;

public class DebugDh {
    public static void main(String[] args) throws Exception {
        ZipFile z = new ZipFile("analysis/out/client/BLClient-1.8.9.decrypted.zip");
        ZipEntry e = z.getEntry("net/badlion/a/dh.class");
        if (e == null) {
            System.out.println("dh.class not found in dat archive");
            // Try case-insensitive
            Enumeration<? extends ZipEntry> entries = z.entries();
            while (entries.hasMoreElements()) {
                ZipEntry e2 = entries.nextElement();
                if (e2.getName().equalsIgnoreCase("net/badlion/a/dh.class")) {
                    System.out.println("Found case-insensitive match: " + e2.getName());
                    e = e2;
                    break;
                }
            }
        }
        if (e == null) {
            System.out.println("dh.class not found at all");
            return;
        }
        System.out.println("Found: " + e.getName() + ", size: " + e.getSize());
        
        byte[] data = readAll(z.getInputStream(e));
        System.out.println("File size: " + data.length);
        
        // Parse class file
        int offset = parseClassFile(data, 0);
        System.out.println("Parsed end offset: " + offset);
        System.out.println("Trailing bytes: " + (data.length - offset));
        if (data.length - offset > 0) {
            System.out.print("Trailing bytes hex: ");
            for (int i = offset; i < data.length; i++) {
                System.out.printf("%02x ", data[i]);
            }
            System.out.println();
        }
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
    
    static int parseClassFile(byte[] data, int offset) {
        // Magic + version (8 bytes)
        offset += 8;
        
        // Constant pool
        int cpCount = ((data[offset] & 0xFF) << 8) | (data[offset + 1] & 0xFF);
        offset += 2;
        int i = 1;
        while (i < cpCount) {
            int tag = data[offset] & 0xFF;
            offset++;
            switch (tag) {
                case 1: // Utf8
                    int utfLen = ((data[offset] & 0xFF) << 8) | (data[offset + 1] & 0xFF);
                    offset += 2 + utfLen;
                    break;
                case 7: case 8: case 16:
                    offset += 2;
                    break;
                case 15:
                    offset += 3;
                    break;
                case 3: case 4: case 9: case 10: case 11: case 12: case 17: case 18:
                    offset += 4;
                    break;
                case 5: case 6:
                    offset += 8;
                    i++;
                    break;
                default:
                    System.out.println("Unknown cp tag: " + tag + " at offset " + (offset-1));
                    return offset;
            }
            i++;
        }
        
        // access_flags, this_class, super_class
        offset += 6;
        
        // interfaces
        int ifaceCount = ((data[offset] & 0xFF) << 8) | (data[offset + 1] & 0xFF);
        offset += 2 + ifaceCount * 2;
        
        // fields
        int fcount = ((data[offset] & 0xFF) << 8) | (data[offset + 1] & 0xFF);
        offset += 2;
        for (int f = 0; f < fcount; f++) {
            offset += 6;
            int acount = ((data[offset] & 0xFF) << 8) | (data[offset + 1] & 0xFF);
            offset += 2;
            for (int a = 0; a < acount; a++) {
                offset += 2;
                int attrLen = ((data[offset] & 0xFF) << 24) | ((data[offset + 1] & 0xFF) << 16)
                        | ((data[offset + 2] & 0xFF) << 8) | (data[offset + 3] & 0xFF);
                offset += 4 + attrLen;
            }
        }
        
        // methods
        int mcount = ((data[offset] & 0xFF) << 8) | (data[offset + 1] & 0xFF);
        offset += 2;
        for (int m = 0; m < mcount; m++) {
            offset += 6;
            int acount = ((data[offset] & 0xFF) << 8) | (data[offset + 1] & 0xFF);
            offset += 2;
            for (int a = 0; a < acount; a++) {
                offset += 2;
                int attrLen = ((data[offset] & 0xFF) << 24) | ((data[offset + 1] & 0xFF) << 16)
                        | ((data[offset + 2] & 0xFF) << 8) | (data[offset + 3] & 0xFF);
                offset += 4 + attrLen;
            }
        }
        
        // class attributes
        int acount = ((data[offset] & 0xFF) << 8) | (data[offset + 1] & 0xFF);
        offset += 2;
        for (int a = 0; a < acount; a++) {
            offset += 2;
            int attrLen = ((data[offset] & 0xFF) << 24) | ((data[offset + 1] & 0xFF) << 16)
                    | ((data[offset + 2] & 0xFF) << 8) | (data[offset + 3] & 0xFF);
            offset += 4 + attrLen;
        }
        
        return offset;
    }
}
