package net.badlion.a;
import mc.*;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;
import java.io.File;
import java.io.FileInputStream;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aAj {
   private static final Logger LOGGER = LogManager.getLogger(aAj.class);
   private final Cache<Integer, WJ> cpZ = Caffeine.newBuilder().expireAfterAccess(3L, TimeUnit.MINUTES).build();
   private final Set<Integer> cqa = new ConcurrentSkipListSet<>();
   private final BlockingQueue<aAj.a> cqb = new LinkedBlockingQueue<>();
   private final AtomicBoolean cqc = new AtomicBoolean(false);
   private final Executor cqd = aBu.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Skin Upload Thread").build());

   public aAj() {
      Thread var1 = new Thread(new aAk(this), "High-Def-Skin-Thread");
      var1.setDaemon(true);
      var1.start();
   }

   public void c(String var1, File var2) {
      try {
         String var3 = var2.getName();
         int var4 = var3.lastIndexOf(46);
         String var5 = var4 == -1 ? "" : var3.substring(var4 + 1);
         if (!var5.equalsIgnoreCase("png")) {
            LOGGER.warn("Invalid file detected for skin!");
            db.getInstance()
               .fJ()
               .a(
                  new aHI()
                     .lM(LC.b("Invalid File"))
                     .lN(LC.b("Only PNG files with a maximum resolution of 1024x1024 are allowed."))
                     .a(aHH.a.ERROR)
                     .aC(3000L)
                     .byS()
               );
            return;
         }

         if (!this.cqc.compareAndSet(false, true)) {
            LOGGER.warn("You are already uploading a skin!");
            return;
         }

         byte[] var6;
         try (FileInputStream var7 = new FileInputStream(var2)) {
            var6 = DigestUtils.md5(var7);
         }

         db.getInstance().getWrapper().submitHash(var2.toString(), getHexString(var6));
         this.cqd.execute(new aAm(this, var1, var2));
      } catch (Exception var20) {
         LOGGER.error("Something went wrong while trying to upload a skin! " + var20.getMessage(), var20);
         db.getInstance().fJ().a(new aHI().lM(LC.b("Error")).lN(LC.b("Something went wrong trying to upload a skin!")).a(aHH.a.ERROR).aC(3000L).byS());
         this.cqc.set(false);
      }
   }

   public BufferedImage l(BufferedImage var1) {
      if (db.getInstance().fr().ordinal() >= aBS.v1_8.ordinal()) {
         var1 = this.m(var1);
      } else {
         var1 = this.n(var1);
      }

      return var1;
   }

   private BufferedImage m(BufferedImage var1) {
      if (var1 == null) {
         return null;
      } else {
         int var2 = var1.getWidth();
         int var3 = var1.getHeight();
         BufferedImage var4 = new BufferedImage(var2, var2, 2);
         Graphics var5 = var4.getGraphics();
         var5.drawImage(var1, 0, 0, null);
         int var6 = var2 / 64;
         if (var2 / var3 == 2) {
            this.a(var5, var4, var6, 24, 48, 20, 52, 4, 16, 8, 20);
            this.a(var5, var4, var6, 28, 48, 24, 52, 8, 16, 12, 20);
            this.a(var5, var4, var6, 20, 52, 16, 64, 8, 20, 12, 32);
            this.a(var5, var4, var6, 24, 52, 20, 64, 4, 20, 8, 32);
            this.a(var5, var4, var6, 28, 52, 24, 64, 0, 20, 4, 32);
            this.a(var5, var4, var6, 32, 52, 28, 64, 12, 20, 16, 32);
            this.a(var5, var4, var6, 40, 48, 36, 52, 44, 16, 48, 20);
            this.a(var5, var4, var6, 44, 48, 40, 52, 48, 16, 52, 20);
            this.a(var5, var4, var6, 36, 52, 32, 64, 48, 20, 52, 32);
            this.a(var5, var4, var6, 40, 52, 36, 64, 44, 20, 48, 32);
            this.a(var5, var4, var6, 44, 52, 40, 64, 40, 20, 44, 32);
            this.a(var5, var4, var6, 48, 52, 44, 64, 52, 20, 56, 32);
         }

         var5.dispose();
         int[] var7 = ((DataBufferInt)var4.getRaster().getDataBuffer()).getData();
         this.b(var7, var2, var6, 0, 0, 32, 16);
         this.a(var7, var2, var6, 32, 0, 64, 32);
         this.b(var7, var2, var6, 0, 16, 64, 32);
         this.a(var7, var2, var6, 0, 32, 16, 48);
         this.a(var7, var2, var6, 16, 32, 40, 48);
         this.a(var7, var2, var6, 40, 32, 56, 48);
         this.a(var7, var2, var6, 0, 48, 16, 64);
         this.b(var7, var2, var6, 16, 48, 48, 64);
         this.a(var7, var2, var6, 48, 48, 64, 64);
         return var4;
      }
   }

   private BufferedImage n(BufferedImage var1) {
      if (var1 == null) {
         return null;
      } else {
         int var2 = var1.getWidth();
         int var3 = var1.getWidth() / 2;
         BufferedImage var4 = new BufferedImage(var2, var3, 2);
         Graphics var5 = var4.getGraphics();
         var5.drawImage(var1, 0, 0, null);
         var5.dispose();
         int[] var6 = ((DataBufferInt)var4.getRaster().getDataBuffer()).getData();
         this.b(var6, var2, var1.getWidth() / 64, 0, 0, 32, 16);
         this.a(var6, var2, var1.getWidth() / 64, 32, 0, 64, 32);
         this.b(var6, var2, var1.getWidth() / 64, 0, 16, 64, 32);
         return var4;
      }
   }

   private void a(Graphics var1, BufferedImage var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10, int var11) {
      var1.drawImage(var2, var4 * var3, var5 * var3, var6 * var3, var7 * var3, var8 * var3, var9 * var3, var10 * var3, var11 * var3, null);
   }

   private void a(int[] var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      var4 *= var3;
      var5 *= var3;
      var6 *= var3;
      var7 *= var3;
      if (!this.a(var1, var2, var4, var5, var6, var7)) {
         for (int var8 = var4; var8 < var6; var8++) {
            for (int var9 = var5; var9 < var7; var9++) {
               var1[var8 + var9 * var2] = var1[var8 + var9 * var2] & 16777215;
            }
         }
      }
   }

   private void b(int[] var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      var4 *= var3;
      var5 *= var3;
      var6 *= var3;
      var7 *= var3;

      for (int var8 = var4; var8 < var6; var8++) {
         for (int var9 = var5; var9 < var7; var9++) {
            var1[var8 + var9 * var2] = var1[var8 + var9 * var2] | 0xFF000000;
         }
      }
   }

   private boolean a(int[] var1, int var2, int var3, int var4, int var5, int var6) {
      for (int var7 = var3; var7 < var5; var7++) {
         for (int var8 = var4; var8 < var6; var8++) {
            int var9 = var1[var7 + var8 * var2];
            if ((var9 >> 24 & 0xFF) < 128) {
               return true;
            }
         }
      }

      return false;
   }

   public WJ hz(int var1) {
      return (WJ)this.cpZ.getIfPresent(var1);
   }

   public WJ G(UUID var1) {
      List var2 = db.minecraft.lT().getPlayerUUID().equals(var1) ? db.getInstance().eY().bsd() : db.getInstance().eY().H(var1);
      if (var2 != null) {
         for (aCU var4 : var2) {
            if (var4.brv() == aNH.HD_SKIN) {
               WJ var5 = (WJ)this.cpZ.getIfPresent(var4.bru());
               if (var5 == null && !this.cqa.contains(var4.bru())) {
                  String var6 = var4.brw().get("skinUrl").getAsJsonPrimitive().getAsString();
                  this.i(var4.bru(), var6);
               }

               return var5;
            }
         }
      }

      return null;
   }

   public void boY() {
      this.cpZ.invalidateAll();
      this.cqb.clear();
      this.cqa.clear();
   }

   public void i(int var1, String var2) {
      if (this.cpZ.getIfPresent(var1) == null && !this.cqa.contains(var1)) {
         this.cqa.add(var1);
         this.cqb.add(new aAj.a(var1, var2));
      }
   }

   public AtomicBoolean boZ() {
      return this.cqc;
   }

   private static String getHexString(byte[] var0) {
      StringBuilder var1 = new StringBuilder(var0.length * 2);

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1.append(Integer.toString((var0[var2] & 255) + 256, 16).substring(1));
      }

      return var1.toString();
   }

   private static class a {
      private final int id;
      private final String url;

      public a(int var1, String var2) {
         this.id = var1;
         this.url = var2;
      }

      public String getUrl() {
         return this.url;
      }

      public int getId() {
         return this.id;
      }
   }
}
