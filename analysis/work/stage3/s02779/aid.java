package net.badlion.a;
import mc.*;

import java.io.File;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.WritableByteChannel;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.SystemUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

public class aid {
   private static final Logger LOGGER = LogManager.getLogger(net.badlion.a.aid.class);
   public static final String bgw = "C:\\ffmpeg\\bin\\ffmpeg.exe";
   private String bgx;
   private Process bgy;
   private WritableByteChannel bgz;
   private ByteBuffer buffer;
   private boolean bgA;
   private int width;
   private int height;
   private int alz;
   private int alA;
   private Nd lC;
   private int bgB = -1;
   private boolean bgC;
   private aKr bgD;
   private boolean bgE;
   private boolean bgF = true;

   public boolean isRecording() {
      return this.bgA;
   }

   public int aBW() {
      return this.alz;
   }

   public int aBX() {
      return this.alA;
   }

   public int getWidth() {
      return this.width;
   }

   public int getHeight() {
      return this.height;
   }

   public String aBY() {
      return this.bgx != null ? this.bgx : (this.bgx = this.aBZ());
   }

   public String aBZ() {
      String var1 = db.getInstance().getWrapper().getBadlionPath();
      String var2 = SystemUtils.IS_OS_WINDOWS ? "ffmpeg.exe" : "ffmpeg";
      if (var1 != null) {
         File var3 = new File(var1, var2);
         if (var3.exists()) {
            LOGGER.info("Found ffmpeg in --badlionPath!");
            return var3.getAbsolutePath();
         }
      }

      String var10 = System.getProperty("java.library.path");
      String[] var4 = var10.split(";");

      for (String var8 : var4) {
         File var9 = new File(var8).getParentFile();
         if (var9 != null) {
            var9 = new File(var9, var2);
            if (var9.exists()) {
               LOGGER.info("Found ffmpeg in one of the library path directories!");
               return var9.getAbsolutePath();
            }
         }
      }

      LOGGER.info("ffmpeg was not found!");
      return null;
   }

   public File aCa() {
      return new File(db.getInstance().getWrapper().getActiveModProfile().getReplay().azG());
   }

   public String gm(String var1) {
      Files.createDirectories(this.aCa().toPath());
      Collection var2 = FileUtils.listFiles(this.aCa(), new String[]{"mp4", "mkv", "mov"}, false);
      int var3 = 0;
      boolean var4 = false;

      for (File var6 : var2) {
         String[] var7 = var6.getName().split("\\.");
         String var8 = var7[var7.length - 1];
         String var9 = var1 + "." + var8;
         if (var6.getName().equals(var9)) {
            var4 = true;

            while (var6.exists()) {
               var6 = new File(this.aCa(), var1 + "_" + ++var3 + "." + var8);
            }
            break;
         }
      }

      return !var4 ? var1 : var1 + "_" + var3;
   }

   public void b(aic var1) {
      if (!this.bgA) {
         this.bgE = WF.aic();
         if (this.bgE && db.iV.isPresent()) {
            db.iV.get().VZ();
         }

         this.bgC = !db.minecraft.Vv().isEnabled() || WF.aie();
         this.bgD = new aKr();

         try {
            this.width = var1.width;
            this.height = var1.height;
            this.alz = db.minecraft.UH();
            this.alA = db.minecraft.UI();
            db.getInstance().fC().ayn();
            LOGGER.info("Started recording " + var1.bgv + "!");
            ArrayList var2 = new ArrayList();
            String[] var3 = var1.getArgs();
            var2.add(this.aBY());
            if (var1.customCommand.length() == 0) {
               var2.addAll(Arrays.asList(var3));
            } else {
               var2.addAll(Arrays.asList(var1.customCommand.split(" ")));
            }

            ProcessBuilder var4 = new ProcessBuilder(var2);
            File var5 = this.aCa();
            var5.mkdirs();
            var4.directory(var5);
            var4.redirectErrorStream(true);
            var4.redirectOutput(new File(var5, var1.bgv + ".log"));
            StringBuilder var6 = new StringBuilder();

            for (String var8 : var2) {
               var6.append(var8).append(" ");
            }

            LOGGER.info("Video recording command line: " + var6);
            this.bgy = var4.start();
            this.bgz = Channels.newChannel(this.bgy.getOutputStream());
            this.buffer = BufferUtils.createByteBuffer(this.width * this.height * 3);
            this.bgA = true;
            if (this.width != this.alz || this.height != this.alA) {
               db.minecraft.frameResize(this.width, this.height);
            }
         } catch (Exception var9) {
            LOGGER.catching(var9);
         }
      }
   }

   public void stopRecording() {
      if (this.bgA) {
         try {
            if (this.bgz.isOpen()) {
               this.bgz.close();
            }
         } catch (Exception var3) {
            LOGGER.catching(var3);
         }

         try {
            this.bgy.waitFor();
            this.bgy.destroy();
            this.bgy = null;
         } catch (Exception var2) {
            LOGGER.catching(var2);
         }

         this.bgD = null;
         this.buffer = null;
         this.bgA = false;
         db.jm.c(this.lC);
         if (this.bgB != -1) {
            db.iW.df(this.bgB);
         }

         this.lC = null;
         this.bgB = -1;
         db.minecraft.frameReset();
         if (this.bgE && db.iV.isPresent()) {
            db.iV.get().VZ();
         }
      }
   }

   public boolean aCb() {
      if (!this.bgA) {
         return false;
      } else {
         this.bgD.X(0, 0, 0, 1);
         this.bgD.iN(1);
         if (this.bgC) {
            return this.aCc();
         } else {
            db.iW.cw(db.minecraft.Vv().adO());
            GL11.glGetTexImage(3553, 0, 32992, 5121, this.buffer);
            ((Buffer)this.buffer).rewind();
            db.iW.cw(0);
            if (this.bgF) {
               if (this.lC == null) {
                  this.lC = db.jm.aw(this.width, this.height);
               }

               if (this.lC == null) {
                  return false;
               }

               GL30.glBindFramebuffer(36008, db.minecraft.Vv().getId());
               GL30.glBindFramebuffer(36009, this.lC.getId());
               GL30.glBlitFramebuffer(0, 0, this.width, this.height, 0, 0, this.width, this.height, 16384, 9728);
               GL30.glBindFramebuffer(36160, db.minecraft.VY());
               this.bgB = this.lC.cd(0).getId();
            }

            this.bgD.bDV();
            this.bgD.bDW();

            try {
               this.bgz.write(this.buffer);
               ((Buffer)this.buffer).clear();
            } catch (Exception var2) {
               LOGGER.catching(var2);
            }

            return true;
         }
      }
   }

   private boolean aCc() {
      GL11.glReadPixels(0, 0, this.width, this.height, 32992, 5121, this.buffer);
      if (this.bgF) {
         this.bgB = GL11.glGenTextures();
         db.iW.cw(this.bgB);
         GL11.glTexParameteri(3553, 10241, 9728);
         GL11.glTexParameteri(3553, 10240, 9728);
         GL11.glTexParameteri(3553, 10242, 10496);
         GL11.glTexParameteri(3553, 10243, 10496);
         GL11.glTexImage2D(3553, 0, 32849, this.width, this.height, 0, 32992, 5121, this.buffer);
         db.iW.cw(0);
      }

      this.bgD.bDV();
      this.bgD.bDW();

      try {
         this.bgz.write(this.buffer);
         ((Buffer)this.buffer).clear();
      } catch (Exception var2) {
         LOGGER.catching(var2);
      }

      return true;
   }

   public int aCd() {
      return this.bgB;
   }

   public void clean() {
      if (this.bgC && this.bgB != -1) {
         GL11.glDeleteTextures(this.bgB);
         this.bgB = -1;
      }
   }

   public void fb(boolean var1) {
      this.bgF = var1;
   }
}
