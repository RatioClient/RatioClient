package net.badlion.a;
import mc.*;

import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

public class aMM implements Closeable, AutoCloseable {
   private static final Logger LOGGER = LogManager.getLogger(aMM.class);
   private final aMQ cRt;
   private ZipFile beM;
   private boolean closed = false;

   public aMM(aMQ var1) {
      this.cRt = var1;
      if (var1.file != null && var1.file.exists()) {
         if (var1.cRx) {
            this.beM = new ZipFile(var1.file);
         }
      } else {
         throw new IOException("Shaderpack file doesn't exist '" + var1.cRw + "'");
      }
   }

   @Nullable
   public InputStream nd(String var1) {
      this.ensureOpen();
      if (this.cRt.cRx) {
         try {
            return this.beM.getInputStream(this.beM.getEntry(var1));
         } catch (IOException var3) {
            LOGGER.error(var1, var3);
            return null;
         }
      } else {
         try {
            return new FileInputStream(new File(this.cRt.file, var1));
         } catch (FileNotFoundException var4) {
            LOGGER.error(var1, var4);
            return null;
         }
      }
   }

   public boolean ne(String var1) {
      this.ensureOpen();
      return this.cRt.cRx ? this.beM.getEntry(var1) != null : new File(this.cRt.file, var1).exists();
   }

   public List<String> bGC() {
      this.ensureOpen();
      ArrayList var1 = new ArrayList();
      if (this.cRt.cRx) {
         Enumeration var2 = this.beM.entries();

         while (var2.hasMoreElements()) {
            ZipEntry var3 = (ZipEntry)var2.nextElement();
            if (!var3.isDirectory()) {
               var1.add(var3.getName());
            }
         }
      } else {
         File[] var8 = this.cRt.file.listFiles();
         if (var8 != null) {
            for (File var6 : var8) {
               String var7 = this.cRt.file.toPath().relativize(var6.toPath()).toString().replace(File.separator, "/").toLowerCase(Locale.ROOT);
               if (var6.isDirectory()) {
                  var7 = var7 + "/";
               }

               var1.add(var7);
            }
         }
      }

      return var1;
   }

   @Nullable
   public List<String> nf(String var1) {
      InputStream var2 = this.nd(var1);
      if (var2 == null) {
         return null;
      } else {
         ArrayList var3 = new ArrayList();

         String var6;
         try (BufferedReader var4 = new BufferedReader(new InputStreamReader(var2))) {
            while ((var6 = var4.readLine()) != null) {
               var3.add(var6);
            }
         }

         return var3;
      }
   }

   @Override
   public void close() {
      if (!this.closed) {
         this.closed = true;
         if (this.beM != null) {
            this.beM.close();
            this.beM = null;
         }
      }
   }

   private void ensureOpen() {
      if (this.closed) {
         throw new RuntimeException("Tried to read shaderpack via closed reader " + this.cRt.cRw);
      }
   }

   public boolean isClosed() {
      return this.closed;
   }
}
