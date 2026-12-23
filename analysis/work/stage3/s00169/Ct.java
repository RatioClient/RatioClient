package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.Buffer;
import java.nio.IntBuffer;
import java.nio.file.FileSystems;
import java.nio.file.StandardWatchEventKinds;
import java.nio.file.WatchKey;
import java.nio.file.WatchService;
import java.util.HashMap;
import java.util.Map;
import javax.imageio.ImageIO;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class Ct {
   private static final Logger LOGGER = LogManager.getLogger(Ct.class);
   private final File aaP = this.CW();
   private final Map<String, Ct.a> aaQ = new HashMap<>();
   public static WatchKey aaR;
   private final net.badlion.clientcommon.mods.render.aq crosshair;

   public Ct(net.badlion.clientcommon.mods.render.aq var1) {
      this.crosshair = var1;
   }

   public void CV() {
      if (this.aaP != null) {
         try {
            if (aaR == null) {
               WatchService var1 = FileSystems.getDefault().newWatchService();
               aaR = this.aaP
                  .toPath()
                  .register(
                     var1,
                     StandardWatchEventKinds.ENTRY_CREATE,
                     StandardWatchEventKinds.ENTRY_DELETE,
                     StandardWatchEventKinds.ENTRY_MODIFY,
                     StandardWatchEventKinds.OVERFLOW
                  );
            }
         } catch (Throwable var2) {
            LOGGER.error("Failed to setup crosshair folder watch", var2);
         }

         File[] var3 = this.aaP.listFiles();
         if (var3 != null) {
            this.a(var3);
         }
      }
   }

   public void a(File[] var1) {
      IntBuffer var2 = BufferUtils.createIntBuffer((int)Math.pow(64.0, 2.0));

      for (File var6 : var1) {
         if (!var6.isDirectory() && var6.getName().endsWith(".png")) {
            try {
               BufferedImage var7 = ImageIO.read(var6);
               int var8 = var7.getWidth() * var7.getHeight();
               int var9 = (int)Math.pow(16.0, 2.0);
               int var10 = (int)Math.pow(64.0, 2.0);
               if (var7.getWidth() == var7.getHeight() && var8 >= var9 && var8 <= var10 && XG.isPowerOfTwo(var7.getWidth())) {
                  int[] var11 = new int[var8];
                  var7.getRGB(0, 0, var7.getWidth(), var7.getHeight(), var11, 0, var7.getWidth());
                  var11 = this.d(var11);
                  ((Buffer)var2).clear();
                  var2.put(var11, 0, var8);
                  ((Buffer)var2).position(0);
                  ((Buffer)var2).limit(var8);
                  GL11.glPixelStorei(3317, 4);
                  GL11.glPixelStorei(3316, 0);
                  GL11.glPixelStorei(3315, 0);
                  GL11.glPixelStorei(3314, 0);
                  int var12 = GL11.glGenTextures();
                  db.iW.cw(var12);
                  GL11.glTexParameteri(3553, 10241, 9728);
                  GL11.glTexParameteri(3553, 10240, 9728);
                  GL11.glTexImage2D(3553, 0, 32856, var7.getWidth(), var7.getHeight(), 0, 6408, 33639, var2);
                  db.iW.cw(0);
                  Ct.a var13 = new Ct.a(var12, var7.getWidth(), var7.getHeight(), "crosshair-canvas-" + var6.getName(), var11, var6);
                  this.aaQ.put("crosshair-canvas-" + var6.getName(), var13);
                  db.jl.a(var13.key, var13.aaT);
               }
            } catch (Throwable var14) {
               LOGGER.error("Failed to read file to bufferedimage", var14);
            }
         }
      }

      LOGGER.info("Loaded {} crosshairs", this.aaQ.size());
   }

   public void a(int[] var1, int var2, int var3, Ct.a var4) {
      IntBuffer var5 = BufferUtils.createIntBuffer(var2 * var3);
      var5.put(var1);
      ((Buffer)var5).position(0);
      db.iW.cw(var4.Da());
      GL11.glPixelStorei(3317, 4);
      GL11.glPixelStorei(3316, 0);
      GL11.glPixelStorei(3315, 0);
      GL11.glPixelStorei(3314, 0);
      if (var4.getWidth() == var2 && var4.getHeight() == var3) {
         GL11.glTexSubImage2D(3553, 0, 0, 0, var2, var3, 6408, 5121, var5);
      } else {
         GL11.glTexImage2D(3553, 0, 32856, var2, var3, 0, 6408, 5121, var5);
      }

      db.iW.cw(0);
      BufferedImage var6 = new BufferedImage(var2, var3, 2);
      var6.setRGB(0, 0, var2, var3, this.c(var1), 0, var2);

      try (FileOutputStream var7 = new FileOutputStream(var4.getFile())) {
         ImageIO.write(var6, "png", var7);
      } catch (Throwable var20) {
         LOGGER.error("Failed to update crosshair.", var20);
      }

      this.aaQ.remove(var4.getKey());
      this.aaQ.put(var4.getKey(), new Ct.a(var4.Da(), var2, var3, var4.getKey(), var1, var4.getFile()));
   }

   public Ct.a c(int[] var1, int var2, int var3) {
      if (this.aaP == null) {
         throw new Throwable(LC.b("Cross hair folder not available."));
      } else {
         File[] var4 = this.aaP.listFiles();
         int var5 = 5 + (var4 == null ? 0 : var4.length);
         int var6 = 0;

         File var7;
         for (var7 = null; var6 < var5; var6++) {
            var7 = new File(this.aaP, "crosshair" + var6 + ".png");
            if (!var7.exists()) {
               break;
            }
         }

         if (var7 == null) {
            throw new Throwable(LC.b("Could not find a file for saving."));
         } else {
            BufferedImage var8 = new BufferedImage(var2, var3, 2);
            var8.setRGB(0, 0, var2, var3, this.c(var1), 0, var2);

            try (FileOutputStream var9 = new FileOutputStream(var7)) {
               ImageIO.write(var8, "png", var9);
            } catch (Throwable var22) {
               LOGGER.error("Failed to save crosshair.", var22);
               throw new Throwable(LC.b("Failed to save crosshair."));
            }

            IntBuffer var23 = BufferUtils.createIntBuffer(var2 * var3);
            var23.put(var1, 0, var1.length);
            ((Buffer)var23).position(0);
            GL11.glPixelStorei(3317, 4);
            GL11.glPixelStorei(3316, 0);
            GL11.glPixelStorei(3315, 0);
            GL11.glPixelStorei(3314, 0);
            int var24 = GL11.glGenTextures();
            db.iW.cw(var24);
            GL11.glTexParameteri(3553, 10241, 9728);
            GL11.glTexParameteri(3553, 10240, 9728);
            GL11.glTexImage2D(3553, 0, 32856, var2, var3, 0, 6408, 5121, var23);
            db.iW.cw(0);
            Ct.a var11 = new Ct.a(var24, var8.getWidth(), var8.getHeight(), "crosshair-canvas-" + var7.getName(), var1, var7);
            this.aaQ.put("crosshair-canvas-" + var7.getName(), var11);
            db.jl.a(var11.key, var11.aaT);
            return var11;
         }
      }
   }

   private File CW() {
      File var1 = db.getInstance().getModProfileManager().aoo();
      if (!var1.exists()) {
         LOGGER.info("Mod profile folder doesn't exist");
         return null;
      } else {
         File var2 = new File(var1, "crosshairs");
         if (!var2.exists() && !var2.mkdirs()) {
            LOGGER.error("Failed to make crosshair directory");
            return null;
         } else {
            return var2;
         }
      }
   }

   public boolean CX() {
      if (aaR == null) {
         return false;
      } else if (aaR.pollEvents().isEmpty()) {
         return false;
      } else {
         LOGGER.info("Crosshairs folder has changed");
         String var1 = this.crosshair.bek();
         this.crosshair.bec();

         for (Ct.a var3 : this.aaQ.values()) {
            db.jl.mg(var3.getKey());
         }

         this.aaQ.clear();
         this.CV();
         Ct.a var4 = this.aaQ.get(var1);
         if (var4 != null) {
            LOGGER.info("Old crosshair still exists");
            this.crosshair.d(var4);
         }

         return true;
      }
   }

   public void a(@Nullable Ct.a var1) {
      if (var1 == null) {
         LOGGER.error("Crosshair Context is null!");
      } else {
         if (!var1.getFile().delete()) {
            LOGGER.info("Failed to delete crosshair.");
         }

         db.jl.mg(var1.getKey());
         this.aaQ.remove(var1.getKey());
      }
   }

   private int[] c(int[] var1) {
      int[] var2 = new int[var1.length];
      int var3 = 0;

      for (int var4 = var1.length; var3 < var4; var3++) {
         var2[var3] = net.badlion.clientcommon.util.W.il(var1[var3]);
      }

      return var2;
   }

   private int[] d(int[] var1) {
      int[] var2 = new int[var1.length];
      int var3 = 0;

      for (int var4 = var1.length; var3 < var4; var3++) {
         var2[var3] = net.badlion.clientcommon.util.W.ik(var1[var3]);
      }

      return var2;
   }

   public File CY() {
      return this.aaP;
   }

   public Map<String, Ct.a> CZ() {
      return this.aaQ;
   }

   public static class a {
      private final int aaS;
      private final net.badlion.clientcommon.util.j.d aaT;
      private final String key;
      private final int[] aaU;
      private final int width;
      private final int height;
      private final File file;

      public a(int var1, int var2, int var3, String var4, int[] var5, File var6) {
         this.aaS = var1;
         this.aaT = new net.badlion.clientcommon.util.j.d(var1, new net.badlion.clientcommon.util.j.a(var2, var3));
         this.key = var4;
         this.aaU = var5;
         this.width = var2;
         this.height = var3;
         this.file = var6;
      }

      public int Da() {
         return this.aaS;
      }

      public String getKey() {
         return this.key;
      }

      public int[] Db() {
         return this.aaU;
      }

      public int getWidth() {
         return this.width;
      }

      public int getHeight() {
         return this.height;
      }

      public File getFile() {
         return this.file;
      }
   }
}
