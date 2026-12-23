package net.badlion.clientcommon.util;
import mc.*;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.nio.channels.Channels;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import javax.imageio.ImageIO;
import net.badlion.a.Ly;
import net.badlion.a.WJ;
import net.badlion.a.XG;
import net.badlion.a.db;
import net.badlion.a.dh;
import net.badlion.a.gN;
import net.badlion.a.jI;
import net.badlion.a.jJ;
import net.badlion.a.jX;
import net.badlion.clientcommon.type.cosmetics.load.AVIFInfo;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.lang3.SystemUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

public abstract class j {
   private static final j.d cCD = new j.d(-1, null);
   private static final ExecutorService cCE = Executors.newFixedThreadPool(
      XG.O(Runtime.getRuntime().availableProcessors() / 3, 2, 4), new ThreadFactoryBuilder().setNameFormat("Badlion Texture Thread %d").build()
   );
   protected static final Logger LOGGER = LogManager.getLogger(j.class);
   private static final File cCF = new File(db.minecraft.UE(), "assets/images");
   private static final IntBuffer cCG = BufferUtils.createIntBuffer(250);
   private final AtomicInteger cCH = new AtomicInteger(0);
   protected final Map<String, j.d> cCI = new ConcurrentHashMap<>(200, 0.75F, Ly.arN);
   protected final Map<String, net.badlion.a.dx> cCJ = new ConcurrentHashMap<>(200, 0.75F, Ly.arN);
   protected boolean lF = false;
   protected boolean cCK = true;
   private final Map<String, j.b> cCL = new ConcurrentHashMap<>();
   private final Queue<j.c> cCM = new ConcurrentLinkedDeque<>();
   private final Queue<Runnable> cCN = new ConcurrentLinkedDeque<>();
   private int cCO = 4;

   public void init() {
      GL11.glGenTextures(cCG);
   }

   public void bAa() {
      int var1 = 0;
      byte var2 = 1;
      if (db.getInstance().fI().p(jX.class) || db.getInstance().fI().p(jJ.class) || db.getInstance().fI().p(jI.class)) {
         var2 *= 4;
      }

      while (var1 < var2 * this.cCO && !this.cCM.isEmpty()) {
         j.c var3 = this.cCM.poll();
         var1++;
         if (var3.cCP) {
            this.a(var3);
         } else {
            cCE.execute(() -> {
               if (this.me(var3.key)) {
                  this.a(var3);
               }
            });
         }
      }

      for (int var4 = 0; var4 < var2 && !this.cCN.isEmpty(); var4++) {
         Runnable var5 = this.cCN.poll();
         if (var5 != null) {
            var5.run();
         }
      }
   }

   public void id(int var1) {
      this.cCO = var1;
   }

   public boolean lZ(String var1) {
      return this.mb(var1) != -1;
   }

   public final boolean c(gN var1) {
      return this.lZ(var1.nz());
   }

   public final net.badlion.a.dx ma(String var1) {
      return this.cCJ.get(var1);
   }

   protected final int mb(String var1) {
      int var2 = this.mc(var1);
      if (var2 != -1) {
         db.iW.aem();
         db.iW.cw(var2);
         return var2;
      } else {
         return -1;
      }
   }

   public int mc(String var1) {
      j.d var2 = this.cCI.get(var1);
      if (var2 != null && var2 != cCD) {
         return var2.Da();
      } else {
         net.badlion.a.dx var3 = this.cCJ.get(var1);
         return var3 != null ? var3.P(0) : -1;
      }
   }

   public boolean md(String var1) {
      j.d var2 = this.cCI.get(var1);
      return var2 != null && var2 != cCD ? true : this.cCJ.containsKey(var1);
   }

   public boolean isRegistered(String var1) {
      return this.cCI.containsKey(var1);
   }

   public void e(String var1, BufferedImage var2) {
      j.b var3 = this.cCL.get(var1);
      if (var3 != null) {
         var3.deleted = false;
      } else {
         this.cCL.put(var1, new j.b(null));
      }

      db.jp.l(() -> this.a(var1, var2, var2.getWidth(), var2.getHeight(), true, true, true));
   }

   public long s(BufferedImage var1) {
      return 0L;
   }

   public void aD(long var1) {
   }

   private boolean me(String var1) {
      j.b var2 = this.cCL.get(var1);
      if (var2 != null && var2.deleted) {
         this.cCL.remove(var1);
         return false;
      } else {
         return true;
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void a(String var1, ByteBuffer[] var2, AVIFInfo var3, boolean var4, boolean var5, boolean var6) {
      boolean var19 = false /* VF: Semaphore variable */;

      label144: {
         try {
            var19 = true;
            if (!this.me(var1)) {
               var19 = false;
               break label144;
            }

            int[] var7 = new int[var2.length];
            int var8 = var3.getWidth();
            int var9 = var3.getHeight();
            bAc();

            for (int var10 = 0; var10 < var2.length; var10++) {
               int var11 = GL11.glGenTextures();
               GL11.glBindTexture(3553, var11);
               GL11.glTexImage2D(3553, 0, 32856, var8, var9, 0, 6408, 5121, var2[var10]);
               if (var6 && (db.iW.aeA() || SystemUtils.IS_OS_MAC_OSX)) {
                  GL30.glGenerateMipmap(3553);
                  GL11.glTexParameteri(3553, 10241, var4 ? 9987 : 9984);
               } else {
                  GL11.glTexParameteri(3553, 10241, var4 ? 9729 : 9728);
               }

               GL11.glTexParameteri(3553, 33085, 6);
               GL11.glTexParameteri(3553, 10240, var5 ? 9729 : 9728);
               GL11.glTexParameteri(3553, 10242, 33071);
               GL11.glTexParameteri(3553, 10243, 33071);
               var7[var10] = var11;
            }

            db.getInstance().fp().gj().b("image-allocation-avif", 4L * var8 * var9 * var2.length);
            db.iW.cw(0);
            this.cCJ.put(var1, new net.badlion.a.dx(var7, new j.a(var8, var9)));
            this.cCL.remove(var1);
            var19 = false;
         } finally {
            if (var19) {
               dh var13 = db.getInstance().getWrapper();

               for (ByteBuffer var17 : var2) {
                  var13.deleteResource(var17);
               }
            }
         }

         dh var21 = db.getInstance().getWrapper();

         for (ByteBuffer var29 : var2) {
            var21.deleteResource(var29);
         }

         return;
      }

      dh var22 = db.getInstance().getWrapper();

      for (ByteBuffer var30 : var2) {
         var22.deleteResource(var30);
      }
   }

   private void a(String var1, BufferedImage var2, int var3, int var4, boolean var5, boolean var6, boolean var7) {
      if (this.me(var1)) {
         long var8;
         ByteBuffer var10;
         if (db.getInstance().fr().is1_14AndUp()) {
            var8 = this.s(var2);
            var10 = null;
         } else {
            var8 = 0L;
            var10 = ByteBuffer.allocateDirect(var2.getWidth() * var2.getHeight() * 4);
            a(var10, var2);
         }

         this.cCN.add(() -> {
            if (!this.me(var1)) {
               this.aD(var8);
            } else {
               this.a(var1, var10, var3, var4, var5, var6, var7, var8);
            }
         });
      }
   }

   private void a(String var1, ByteBuffer var2, int var3, int var4, boolean var5, boolean var6, boolean var7, long var8) {
      bAc();
      int var10;
      if (cCG.hasRemaining()) {
         var10 = cCG.get();
      } else {
         var10 = GL11.glGenTextures();
      }

      db.iW.cw(var10);
      if (var8 != 0L) {
         GL11.glTexImage2D(3553, 0, 32856, var3, var4, 0, 6408, 5121, var8);
         this.aD(var8);
      } else {
         GL11.glTexImage2D(3553, 0, 32856, var3, var4, 0, 6408, 5121, var2);
      }

      if (var7 && (db.iW.aeA() || SystemUtils.IS_OS_MAC_OSX)) {
         GL30.glGenerateMipmap(3553);
         GL11.glTexParameteri(3553, 10241, var5 ? 9987 : 9984);
      } else {
         GL11.glTexParameteri(3553, 10241, var5 ? 9729 : 9728);
      }

      GL11.glTexParameteri(3553, 10242, 33071);
      GL11.glTexParameteri(3553, 10243, 33071);
      GL11.glTexParameteri(3553, 10240, var6 ? 9729 : 9728);
      GL11.glTexParameteri(3553, 33085, 6);
      db.iW.cw(0);
      j.a var11 = new j.a(var3, var4);
      this.cCI.put(var1, new j.d(var10, var11));
      this.cCL.remove(var1);
      db.getInstance().fp().gj().b("image-allocation", 4L * var3 * var4);
   }

   public String bAb() {
      return "badlion_resource_" + this.cCH.getAndIncrement();
   }

   public String mf(String var1) {
      return this.s(var1, false);
   }

   public String s(String var1, boolean var2) {
      String var3 = this.bAb();
      return this.d(var3, var1, var2);
   }

   public String ad(String var1, String var2) {
      return this.d(var1, var2, false);
   }

   public String d(String var1, String var2, boolean var3) {
      return this.a(var1, var2, true, true, true, var3);
   }

   public String a(String var1, String var2, boolean var3, boolean var4) {
      return this.a(var1, var2, var3, var4, true);
   }

   public String a(String var1, String var2, boolean var3, boolean var4, boolean var5) {
      return this.a(var1, var2, var3, var4, var5, false);
   }

   public String a(String var1, String var2, boolean var3, boolean var4, boolean var5, boolean var6) {
      return this.a(var1, "minecraft", var2, var3, var4, var5, var6);
   }

   public String a(String var1, String var2, String var3, boolean var4, boolean var5, boolean var6, boolean var7) {
      return this.a(var1, var2, var3, var4, var5, var6, var7, false);
   }

   public String a(String var1, String var2, String var3, boolean var4, boolean var5, boolean var6, boolean var7, boolean var8) {
      if (!this.cCI.containsKey(var1)) {
         this.cCI.put(var1, cCD);
         j.c var9 = new j.c(var1, var2, var3, var7, var4, var5, var6);
         if (var8) {
            var9.hy(true);
         }

         j.b var10 = this.cCL.get(var9.key);
         if (var10 != null) {
            var10.deleted = false;
         } else {
            this.cCL.put(var9.key, new j.b(null));
            this.cCM.add(var9);
         }
      }

      return var1;
   }

   public void mg(String var1) {
      j.d var2 = this.cCI.remove(var1);
      if (var2 != null && var2 != cCD) {
         db.iW.df(var2.aaS);
         db.getInstance().fp().gj().c("image-allocation", 4L * var2.hL.height * var2.hL.width);
      } else {
         net.badlion.a.dx var3 = this.cCJ.remove(var1);
         long var4 = 0L;
         if (var3 != null) {
            for (int var9 : var3.gx()) {
               db.iW.df(var9);
               var4 += 4L * var3.eK().width * var3.eK().height;
            }
         }

         db.getInstance().fp().gj().c("image-allocation-avif", var4);
         j.b var10 = this.cCL.get(var1);
         if (var10 != null) {
            var10.deleted = true;
         }
      }
   }

   private void a(j.c var1) {
      String var2 = var1.tg;

      try {
         BufferedImage var3 = null;
         if (var2.endsWith(".avif")) {
            if (var1.tk) {
               throw new IllegalStateException("Cannot load avif from remote (or can we?)");
            }

            AVIFInfo var4 = new AVIFInfo();
            InputStream var5 = x.ae(var1.domain, var2);
            if (var5 != null) {
               ByteBuffer var6;
               try {
                  var6 = i(var5);
               } finally {
                  x.M(var5);
               }

               dh var7 = db.getInstance().getWrapper();
               ByteBuffer[] var8 = var7.loadResource(var6, var4);
               db.jp.m(() -> this.a(var1.key, var8, var4, var1.th, var1.ti, var1.tj));
               return;
            }
         } else if (var1.tk) {
            var3 = kK(var2);
         } else {
            InputStream var13 = x.ae(var1.domain, var2);
            if (var13 != null) {
               var3 = net.badlion.clientcommon.hooks.o.readBufferedImage(var13);
            }
         }

         if (var3 == null) {
            LOGGER.info("Failed to Load Resource: {} /assets/{}/{}", var1.key, var1.domain, var2);
            this.cCI.remove(var1.key);
            this.cCL.remove(var1.key);
            return;
         }

         this.a(var1.key, var3, var3.getWidth(), var3.getHeight(), var1.th, var1.ti, var1.tj);
      } catch (Exception var12) {
         if (var1.cCP && var1.bAf() < 3) {
            LOGGER.warn("Something went wrong loading Badlion resource: {}  but retrying! {}", var2, var12);
            db.jp.b(() -> this.a(var1), 100L);
         } else {
            this.cCI.remove(var1.key);
            this.cCL.remove(var1.key);
            LOGGER.warn("Something went wrong loading Badlion resource: {}", var2, var12);
         }
      }
   }

   public void a(String var1, j.d var2) {
      this.cCI.put(var1, var2);
   }

   public static int a(int var0, ByteBuffer var1, int var2, int var3, boolean var4, boolean var5) {
      a(var0, 0, var2, var3, 1.0F);
      return a(var0, var1, var2, var3, 0, 0, var4, var5);
   }

   public static int b(int var0, BufferedImage var1, boolean var2, boolean var3) {
      a(var0, 0, var1.getWidth(), var1.getHeight(), 1.0F);
      return b(var0, var1, 0, 0, var2, var3);
   }

   private static void a(int var0, int var1, int var2, int var3, float var4) {
      db.iW.df(var0);
      db.iW.cw(var0);
      GL11.glTexImage2D(3553, 0, 32856, var2, var3, 0, 32993, 33639, (IntBuffer)null);
   }

   private static int b(int var0, BufferedImage var1, int var2, int var3, boolean var4, boolean var5) {
      db.iW.cw(var0);
      b(var1, var2, var3, var4, var5);
      if (!db.iW.aeA() && !SystemUtils.IS_OS_MAC_OSX) {
         GL11.glTexParameteri(3553, 10241, 9729);
         GL11.glTexParameteri(3553, 10240, 9729);
      } else {
         GL30.glGenerateMipmap(3553);
      }

      return var0;
   }

   private static int a(int var0, ByteBuffer var1, int var2, int var3, int var4, int var5, boolean var6, boolean var7) {
      db.iW.cw(var0);
      a(var1, var2, var3, var4, var5, var6, var7);
      if (!db.iW.aeA() && !SystemUtils.IS_OS_MAC_OSX) {
         GL11.glTexParameteri(3553, 10241, 9729);
         GL11.glTexParameteri(3553, 10240, 9729);
      } else {
         GL30.glGenerateMipmap(3553);
      }

      return var0;
   }

   private static void b(BufferedImage var0, int var1, int var2, boolean var3, boolean var4) {
      int var5 = var0.getWidth();
      int var6 = var0.getHeight();
      int var7 = 4194304 / var5;
      int[] var8 = new int[var7 * var5];
      GL11.glTexParameteri(3553, 10241, 9987);
      setTextureClamped(var4);

      for (int var9 = 0; var9 < var5 * var6; var9 += var5 * var7) {
         int var10 = var9 / var5;
         int var11 = Math.min(var7, var6 - var10);
         int var12 = var5 * var11;
         var0.getRGB(0, var10, var5, var11, var8, 0, var5);
         b(var8, var12);
         GL11.glTexSubImage2D(3553, 0, var1, var2 + var10, var5, var11, 32993, 33639, net.badlion.clientcommon.hooks.o.ape);
      }
   }

   private static void a(ByteBuffer var0, int var1, int var2, int var3, int var4, boolean var5, boolean var6) {
      int var7 = 4194304 / var1;
      GL11.glTexParameteri(3553, 10241, 9987);
      setTextureClamped(var6);

      for (int var8 = 0; var8 < var1 * var2; var8 += var1 * var7) {
         int var9 = var8 / var1;
         int var10 = Math.min(var7, var2 - var9);
         GL11.glTexSubImage2D(3553, 0, var3, var4 + var9, var1, var10, 32993, 33639, var0);
      }
   }

   private static void hx(boolean var0) {
      short var1;
      short var2;
      if (var0) {
         var1 = 9987;
         var2 = 9729;
      } else {
         var1 = 9986;
         var2 = 9728;
      }

      GL11.glTexParameteri(3553, 10241, var1);
      GL11.glTexParameteri(3553, 10240, var2);
   }

   private static void setTextureClamped(boolean var0) {
      if (var0) {
         GL11.glTexParameteri(3553, 10242, 10496);
         GL11.glTexParameteri(3553, 10243, 10496);
      } else {
         GL11.glTexParameteri(3553, 10242, 10497);
         GL11.glTexParameteri(3553, 10243, 10497);
      }
   }

   private static void b(int[] var0, int var1) {
      f(var0, 0, var1);
   }

   private static void f(int[] var0, int var1, int var2) {
      int[] var3 = var0;
      if (db.minecraft.getGameSettings().ags()) {
         var3 = r(var0);
      }

      ((Buffer)net.badlion.clientcommon.hooks.o.ape).clear();
      net.badlion.clientcommon.hooks.o.ape.put(var3, var1, var2);
      ((Buffer)net.badlion.clientcommon.hooks.o.ape).position(0).limit(var2);
   }

   private static int[] r(int[] var0) {
      int[] var1 = new int[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         int var3 = var0[var2] >> 24 & 0xFF;
         int var4 = var0[var2] >> 16 & 0xFF;
         int var5 = var0[var2] >> 8 & 0xFF;
         int var6 = var0[var2] & 0xFF;
         int var7 = (var4 * 30 + var5 * 59 + var6 * 11) / 100;
         int var8 = (var4 * 30 + var5 * 70) / 100;
         int var9 = (var4 * 30 + var6 * 70) / 100;
         var1[var2] = var3 << 24 | var7 << 16 | var8 << 8 | var9;
      }

      return var1;
   }

   public static BufferedImage kK(String var0) {
      BufferedImage var1 = null;
      if (!cCF.exists() && !cCF.mkdirs()) {
         LOGGER.warn("Unable to create './assets/images/' directories");
      }

      File var2 = new File(cCF, DigestUtils.shaHex(var0));

      try {
         if (var2.exists()) {
            return ImageIO.read(var2);
         }
      } catch (IOException var5) {
         LOGGER.warn("Unable to load image from cache, but file exists", var5);
      }

      try {
         URL var3 = new URL(var0);
         var1 = x.b(var3);
         ImageIO.write(var1, "png", var2);
      } catch (IOException var4) {
         LOGGER.warn("Unable to load image from URL", var4);
      }

      return var1;
   }

   public abstract WJ eN();

   public abstract boolean a(WJ var1);

   public abstract boolean a(WJ var1, boolean var2);

   public abstract boolean b(WJ var1);

   public abstract void d(WJ var1);

   public abstract j.a c(WJ var1);

   public j.a mh(String var1) {
      j.d var2 = this.cCI.get(var1);
      if (var2 != null && var2 != cCD) {
         return var2.hL;
      } else {
         net.badlion.a.dx var3 = this.cCJ.get(var1);
         return var3 != null ? var3.eK() : null;
      }
   }

   private static void bAc() {
      GL11.glPixelStorei(3314, 0);
      GL11.glPixelStorei(3316, 0);
      GL11.glPixelStorei(3315, 0);
      GL11.glPixelStorei(3317, 4);
   }

   public static void a(ByteBuffer var0, BufferedImage var1) {
      ((Buffer)var0).clear();
      int var2 = var1.getWidth();
      int var3 = var1.getHeight();
      int[] var4 = net.badlion.clientcommon.hooks.o.getPixelData(var1);

      for (int var5 = 0; var5 < var3; var5++) {
         for (int var6 = 0; var6 < var2; var6++) {
            int var7 = var4[var5 * var2 + var6];
            var0.put((byte)(var7 >> 16 & 0xFF));
            var0.put((byte)(var7 >> 8 & 0xFF));
            var0.put((byte)(var7 & 0xFF));
            var0.put((byte)(var7 >> 24 & 0xFF));
         }
      }

      ((Buffer)var0).flip();
   }

   public static ByteBuffer i(InputStream var0) {
      ByteBuffer var1 = ByteBuffer.allocateDirect(var0.available());
      Channels.newChannel(var0).read(var1);
      return var1;
   }

   public WJ bAd() {
      return net.badlion.clientcommon.util.b.cCf;
   }

   public boolean bAe() {
      return !this.cCM.isEmpty() || !this.cCN.isEmpty() || !this.cCL.isEmpty();
   }

   public static class a {
      private final int width;
      private final int height;

      public a(int var1, int var2) {
         this.width = var1;
         this.height = var2;
      }

      public int getWidth() {
         return this.width;
      }

      public int getHeight() {
         return this.height;
      }
   }

   private static final class b {
      private volatile boolean deleted;

      private b() {
      }
   }

   private static class c {
      private final String key;
      private final String domain;
      private final String tg;
      private final boolean tk;
      private final boolean th;
      private final boolean ti;
      private final boolean tj;
      private boolean cCP = false;
      private int cCQ = 0;

      public c(String var1, String var2, String var3, boolean var4, boolean var5, boolean var6, boolean var7) {
         this.key = var1;
         this.domain = var2;
         this.tg = var3;
         this.tk = var4;
         this.th = var5;
         this.ti = var6;
         this.tj = var7;
      }

      public void hy(boolean var1) {
         this.cCP = var1;
      }

      public int bAf() {
         return this.cCQ++;
      }
   }

   public static final class d {
      private final int aaS;
      private final j.a hL;

      public d(int var1, j.a var2) {
         this.aaS = var1;
         this.hL = var2;
      }

      public int Da() {
         return this.aaS;
      }
   }
}
