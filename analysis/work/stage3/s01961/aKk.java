package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.imageio.ImageIO;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;

public class aKk {
   private static final Logger LOGGER = LogManager.getLogger(aKk.class);
   private static final DateFormat Hf = new SimpleDateFormat("yyyy-MM-dd_HH.mm.ss");

   public static void bDQ() {
      LOGGER.info("Taking async screenshot");
      g(var0 -> u(var0).f(var0x -> db.minecraft.q(() -> {
         LOGGER.info("Sending chat message for screenshot");
         db.minecraft.UT().aft().j(A(var0x));
      })));
   }

   private static File z(File var0) {
      String var1 = Hf.format(new Date());
      int var2 = 1;

      while (true) {
         File var3 = new File(var0, var1 + (var2 == 1 ? "" : "_" + var2) + ".png");
         if (!var3.exists()) {
            return var3;
         }

         var2++;
      }
   }

   private static net.badlion.clientcommon.util.ag<File> u(BufferedImage var0) {
      return db.jp.b(() -> {
         try {
            LOGGER.info("Writing screenshot to file.");
            File var1 = new File(db.minecraft.UE(), "screenshots");
            var1.mkdir();
            File var2 = z(var1);
            ByteArrayOutputStream var3 = new ByteArrayOutputStream();
            ImageIO.write(var0, "png", var3);
            MessageDigest var4 = MessageDigest.getInstance("MD5");
            byte[] var5 = var3.toByteArray();
            var4.update(var5);
            byte[] var6 = var4.digest();

            try {
               db.getInstance().getWrapper().submitHash(var2.toString(), getHexString(var6));
            } catch (UnsatisfiedLinkError var20) {
               LOGGER.error("Failed to submit hash", var20);
            }

            try (FileOutputStream var7 = new FileOutputStream(var2)) {
               var7.write(var5);
            }

            return var2;
         } catch (Throwable var22) {
            LOGGER.warn("Couldn't save screenshot", var22);
            db.minecraft.q(() -> db.minecraft.UT().aft().j(db.jd.e("screenshot.failure", var22.getMessage())));
            return null;
         }
      });
   }

   private static Xl A(File var0) {
      Xl var1 = db.jd.dU(LC.b("[OPEN]"));
      var1.b(UV.a.OPEN_FILE, var0.getAbsolutePath());
      var1.b(UW.a.SHOW_TEXT, db.jd.dU(WY.YELLOW + LC.b("Open your screenshot.")));
      var1.c(var1.ajw().dK(WY.YELLOW.getColor()).et(true));
      Xl var2 = db.jd.dU(LC.b("[DELETE]"));
      var2.b(UV.a.RUN_COMMAND, "/deletescreenshot " + var0.getName());
      var2.b(UW.a.SHOW_TEXT, db.jd.dU(WY.RED + LC.b("Delete your image, permanently.")));
      var2.c(var2.ajw().dK(WY.RED.getColor()).et(true));
      Xl var3 = db.jd.dU(LC.b("[UPLOAD]"));
      var3.b(UV.a.RUN_COMMAND, "/uploadscreenshot " + var0.getName());
      var3.b(UW.a.SHOW_TEXT, db.jd.dU(WY.GREEN + LC.b("Upload your screenshot online.")));
      var3.c(var3.ajw().dK(WY.GREEN.getColor()).et(true));
      Xl var4 = db.jd.dU(LC.b("[TWEET]"));
      var4.b(UV.a.RUN_COMMAND, "/tweetscreenshot " + var0.getName());
      var4.b(UW.a.SHOW_TEXT, db.jd.dU(WY.AQUA + LC.b("Tweet your screenshot via Twitter.")));
      var4.c(var4.ajw().dK(WY.AQUA.getColor()).et(true));
      Xl var5 = db.jd.dU(LC.b("[COPY]"));
      var5.b(UV.a.RUN_COMMAND, "/copyscreenshot " + var0.getName());
      var5.b(UW.a.SHOW_TEXT, db.jd.dU(WY.GOLD + LC.b("Copy to your screenshot to your clipboard.")));
      var5.c(var5.ajw().dK(WY.GOLD.getColor()).et(true));
      return db.jd.dU(LC.b("BLC Screenshot")).eG(" ").s(var1).eG(" ").s(var5).eG(" ").s(var3).eG(" ").s(var4).eG(" ").s(var2);
   }

   private static String getHexString(byte[] var0) {
      StringBuilder var1 = new StringBuilder();

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1.append(Integer.toString((var0[var2] & 255) + 256, 16).substring(1));
      }

      return var1.toString();
   }

   private static void g(net.badlion.clientcommon.util.ac<BufferedImage> var0) {
      int var1 = db.minecraft.UH();
      int var2 = db.minecraft.UI();
      long var3 = var1 * var2 * 4L;
      int var5 = GL15.glGenBuffers();
      GL15.glBindBuffer(35051, var5);
      GL15.glBufferData(35051, var3, 35041);
      VV var6 = db.minecraft.Vv();
      if (var6.getId() != -1 && var6.getId() != 0) {
         int var7 = var6.adO();
         db.iW.cw(var7);
         GL11.glGetTexImage(3553, 0, 32993, 33639, 0L);
      } else {
         GL11.glReadPixels(0, 0, var1, var2, 32993, 33639, 0L);
      }

      GL15.glBindBuffer(35051, 0);
      int var9 = net.badlion.clientcommon.hooks.f.Se;
      aKk.a var8 = new aKk.a(var9, var5, var0, var1, var2);
      db.jp.b(a(var8), 0L);
   }

   private static Runnable a(aKk.a var0) {
      return () -> {
         if (net.badlion.clientcommon.hooks.f.Se - var0.cKr < 3) {
            db.jp.b(a(var0), 0L);
         } else {
            long var1 = var0.width * var0.height * 4L;
            GL15.glBindBuffer(35051, var0.awp);
            ByteBuffer var3 = GL15.glMapBuffer(35051, 35000, var1, null);
            GL15.glBindBuffer(35051, 0);
            db.jp.l(() -> {
               int[] var2 = new int[var3.capacity() / 4];
               var3.asIntBuffer().get(var2);
               int[] var3x = new int[var2.length];
               int var4 = var0.height;
               int var5 = var0.width;

               for (int var6 = 0; var6 < var4; var6++) {
                  int var7 = var4 - var6 - 1;
                  System.arraycopy(var2, var7 * var5, var3x, var6 * var5, var5);
               }

               db.minecraft.q(() -> {
                  GL15.glBindBuffer(35051, var0.awp);
                  GL15.glUnmapBuffer(35051);
                  GL15.glBindBuffer(35051, 0);
                  GL15.glDeleteBuffers(var0.awp);
               });
               BufferedImage var8 = new BufferedImage(var0.width, var0.height, 1);
               var8.setRGB(0, 0, var0.width, var0.height, var3x, 0, var0.width);
               var0.cKs.accept(var8);
            });
         }
      };
   }

   private static class a {
      int cKr;
      int awp;
      net.badlion.clientcommon.util.ac<BufferedImage> cKs;
      int width;
      int height;

      public a(int var1, int var2, net.badlion.clientcommon.util.ac<BufferedImage> var3, int var4, int var5) {
         this.cKr = var1;
         this.awp = var2;
         this.cKs = var3;
         this.width = var4;
         this.height = var5;
      }
   }
}
