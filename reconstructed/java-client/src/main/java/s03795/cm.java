package net.badlion.a;
import mc.*;


import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.concurrent.TimeUnit;

public class cm {
   private static final Object gZ = new Object();
   private final Cache<Object, Object> ha = en();
   private final Cache<Object, Object> hc = en();
   private final Cache<Object, Object> hd = en();
   private final Cache<String, Object> he = en();
   private final cn hf;

   public cm(cn var1) {
      this.hf = var1;
   }

   public Object b(Object var1) throws IOException {
      Cache var2 = this.ha;
      Object var3 = var2.getIfPresent(var1);
      if (var3 == gZ) {
         return null;
      } else {
         if (var3 == null) {
            InputStream var4 = this.hf.e(var1);
            if (var4 == null) {
               var2.put(var1, gZ);
               return null;
            }

            try (BufferedReader var5 = b(var4)) {
               var3 = this.hf.b(var5);
            }

            var2.put(var1, var3);
         }

         return var3;
      }
   }

   public Object c(Object var1) throws IOException {
      Cache var2 = this.hc;
      Object var3 = var2.getIfPresent(var1);
      if (var3 == gZ) {
         return null;
      } else {
         if (var3 == null) {
            InputStream var4 = this.hf.e(var1);
            if (var4 == null) {
               var2.put(var1, gZ);
               return null;
            }

            try (BufferedReader var5 = b(var4)) {
               var3 = this.hf.c(var5);
            }

            var2.put(var1, var3);
         }

         return var3;
      }
   }

   public net.badlion.clientcommon.util.aT d(Object var1) throws FileNotFoundException {
      Cache var2 = this.hd;
      Object var3 = var2.getIfPresent(var1);
      if (var3 == gZ) {
         return null;
      } else {
         if (var3 == null) {
            InputStream var4 = this.hf.e(var1);
            if (var4 == null) {
               var2.put(var1, gZ);
               return null;
            }

            BufferedImage var5 = net.badlion.clientcommon.hooks.o.readBufferedImage(var4);
            if (var5 == null) {
               var2.put(var1, gZ);
               return null;
            }

            var3 = new net.badlion.clientcommon.util.aT(var5);
            var2.put(var1, var3);
         }

         return (net.badlion.clientcommon.util.aT)var3;
      }
   }

   public InputStream getResourceAsStream(String var1) {
      Cache var2 = this.he;
      Object var3 = var2.getIfPresent(var1);
      if (var3 == gZ) {
         return null;
      } else if (var3 != null) {
         return net.badlion.clientcommon.util.x.a((URL)var3);
      } else {
         URL var4 = net.badlion.clientcommon.util.x.getResource(var1);
         if (var4 == null) {
            var2.put(var1, gZ);
            return null;
         } else {
            var2.put(var1, var4);
            return net.badlion.clientcommon.util.x.a(var4);
         }
      }
   }

   private static <K, V> Cache<K, V> en() {
      return Caffeine.newBuilder().expireAfterAccess(10L, TimeUnit.MINUTES).softValues().build();
   }

   private static BufferedReader b(InputStream var0) {
      return net.badlion.clientcommon.util.x.j(var0);
   }
}
