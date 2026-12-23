package net.badlion.a;
import mc.*;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.net.URI;
import java.net.URL;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.zip.InflaterInputStream;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class akM {
   public static boolean bty = false;
   public static Lock btz = new ReentrantLock();
   private static final Logger LOGGER = LogManager.getLogger(akM.class);
   private static final Cache<alK, Map<String, long[]>> btA = Caffeine.newBuilder().expireAfterWrite(12L, TimeUnit.MINUTES).build();
   private static final String btB = "blc/skyblock/catacombs/";
   private final akQ btC = new akQ();
   private final akO btD = new akO();

   public static Map<alK, Map<String, long[]>> aKe() {
      return btA.asMap();
   }

   public void a(boolean var1, alH var2, alB var3) {
      if (bty || this.b(var2)) {
         if (var1) {
            bty = false;
            this.btC.a(var3, var2, var1);
         } else if (ais.bhD.aJA().isPresent()) {
            this.btD.a(ais.bhD.aJA().get(), alL.NORMAL);
         }
      }
   }

   public void a(alH var1) {
      if (var1.aLA() == alL.PUZZLE) {
         this.btC.a(var1);
      }
   }

   private boolean b(alH var1) {
      return var1 != null && !var1.aLS() && this.btC.btJ < System.currentTimeMillis();
   }

   public Map<alK, Map<String, long[]>> aKf() {
      long var1 = System.currentTimeMillis();
      List var3 = this.aKg();

      for (alK var7 : alK.values()) {
         btA.put(var7, this.c(var7.name, var3));
      }

      LOGGER.info("Loading dungeon room detection data took " + (System.currentTimeMillis() - var1) + " ms");
      return btA.asMap();
   }

   private List<Path> aKg() {
      ArrayList var1 = new ArrayList();
      btz.lock();

      try {
         Enumeration var2 = this.getClass().getClassLoader().getResources("blc/skyblock/catacombs/");

         while (var2.hasMoreElements()) {
            URL var3 = (URL)var2.nextElement();
            if (var3 == null) {
               return var1;
            }

            FileSystem var4 = null;

            try {
               URI var5 = var3.toURI();
               Path var6;
               if (var5.getScheme().equals("jar")) {
                  var4 = FileSystems.newFileSystem(var5, Collections.emptyMap());
                  var6 = var4.getPath("blc/skyblock/catacombs/");
               } else {
                  var6 = Paths.get(var5);
               }

               Files.walkFileTree(var6, new akN(this, var1));
            } catch (Throwable var17) {
               LOGGER.throwing(var17);
            } finally {
               IOUtils.closeQuietly(var4);
            }
         }

         return var1;
      } catch (IOException var19) {
         LOGGER.throwing(var19);
         return var1;
      } finally {
         btz.unlock();
      }
   }

   private HashMap<String, long[]> c(String var1, List<Path> var2) {
      HashMap var3 = new HashMap();

      try {
         for (Path var5 : var2) {
            if (var5.getParent().getFileName().toString().equals(var1)) {
               String var7 = var5.getFileName().toString();

               long[] var6;
               try (InputStream var8 = net.badlion.clientcommon.util.x.getResourceAsStream("blc/skyblock/catacombs/" + var1 + "/" + var5.getFileName())) {
                  ObjectInputStream var10 = new ObjectInputStream(new InflaterInputStream(var8));
                  var6 = (long[])var10.readObject();
               }

               var3.put(var7.substring(0, var7.length() - 5), var6);
            }
         }
      } catch (Exception var21) {
         LOGGER.error("Failed to load dungeon rooms data: " + var21.getMessage(), var21);
      }

      return var3;
   }

   public akQ aKh() {
      return this.btC;
   }

   public akO aKi() {
      return this.btD;
   }
}
