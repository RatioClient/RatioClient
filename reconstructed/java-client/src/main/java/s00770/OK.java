package net.badlion.a;
import mc.*;


import com.google.common.collect.Lists;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Phaser;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Collectors;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class OK {
   static java.util.concurrent.locks.ReentrantLock RC() {
      return aDZ;
   }

   static void b(Vy var0, OJ var1, int var2, int var3, java.util.List var4, java.util.Set var5, java.util.concurrent.Phaser var6) {
      a(var0, var1, var2, var3, var4, var5, var6);
   }

   static org.apache.logging.log4j.Logger eR() {
      return LOGGER;
   }


   private static final Logger LOGGER = LogManager.getLogger(OK.class);
   private static final ReentrantLock aDZ = new ReentrantLock(true);
   private static OJ aEa;

   public static void a(OJ var0) {
      aEa = var0;
   }

   public static void p(Runnable var0) {
      db.jp.l(new OL(var0));
   }

   public static OJ RB() {
      return aEa;
   }

   public static OJ j(File var0) {
      return aEa == null ? null : aEa.j(var0);
   }

   public static List<WK> a(Vy var0) {
      File var1 = var0.acF();
      if (var1.isDirectory()) {
         ArrayList var2 = Lists.newArrayList();
         OJ var3 = new OJ(var1);
         Phaser var4 = new Phaser(1);
         a(var0, var3, 6, 0, var2, Collections.newSetFromMap(new ConcurrentHashMap<>()), var4);
         var4.arriveAndAwaitAdvance();
         a(var3);
         return var2;
      } else {
         return Collections.emptyList();
      }
   }

   private static void a(Vy var0, OJ var1, int var2, int var3, List<WK> var4, Set<String> var5, Phaser var6) {
      if (var3 <= var2) {
         File[] var7 = var1.getFile().listFiles();
         if (var7 != null) {
            for (File var11 : var7) {
               if (var11.isFile() && var11.getName().endsWith(".zip") || var11.isDirectory() && new File(var11, "pack.mcmeta").isFile()) {
                  if (!var5.add(var11.getName())) {
                     LOGGER.info("Found duplicate resource pack: " + var11.getName());
                  } else {
                     var6.register();
                     db.jp.l(new OM(var0, var11, var4, var5, var1, var6));
                  }
               } else if (var11.isDirectory()) {
                  var6.register();
                  OJ var12 = var1.i(var11);
                  db.jp.l(new ON(var0, var12, var2, var3, var4, var5, var6));
               }
            }
         }
      }
   }

   public static List<String> B(List<String> var0) {
      dE var1 = db.getInstance().fu();
      String var2 = var1.hh();
      List<String> var3 = var1.hg().get(var2);
      if (var3 != null && var3.size() != 0) {
         if (!db.getInstance().fr().is1_14AndUp()) {
            var3 = (List)(var3.stream().map(var0x -> var0x.replaceFirst("file/", "")).collect(Collectors.toList()));
         }

         return Lists.reverse(var3);
      } else {
         return var0;
      }
   }
}
