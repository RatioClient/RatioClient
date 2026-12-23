package net.badlion.java.loader;

import java.io.*;
import java.util.*;
import java.util.zip.*;

public class DebugAwx {
    public static void main(String[] args) throws Exception {
        ZipFile z = new ZipFile("analysis/out/client/BLClient-1.8.9.decrypted.zip");
        Enumeration<? extends ZipEntry> entries = z.entries();
        int count = 0;
        while (entries.hasMoreElements()) {
            ZipEntry e = entries.nextElement();
            String name = e.getName();
            if (name.contains("awx") || name.contains("AWX")) {
                System.out.println("FOUND: " + e.getName());
                count++;
            }
        }
        System.out.println("Total awx entries: " + count);
        
        // Also test exact lookup
        ZipEntry exact = z.getEntry("net/badlion/a/awx.class");
        System.out.println("Exact 'awx.class': " + (exact != null ? exact.getName() : "null"));
        
        ZipEntry e2 = z.getEntry("net/badlion/a/awX.class");
        System.out.println("Exact 'awX.class': " + (e2 != null ? e2.getName() : "null"));
        
        // Case-insensitive search
        String target = "net/badlion/a/awx.class";
        String targetLower = target.toLowerCase();
        System.out.println("Looking for (lowercase): " + targetLower);
        boolean found = false;
        Enumeration<? extends ZipEntry> entries2 = z.entries();
        while (entries2.hasMoreElements()) {
            ZipEntry e = entries2.nextElement();
            if (e.getName().toLowerCase().equals(targetLower)) {
                System.out.println("CASE-INSENSITIVE MATCH: " + e.getName());
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("CASE-INSENSITIVE: NOT FOUND");
        }
    }
}
