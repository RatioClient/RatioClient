package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;
import java.nio.Buffer;
import java.nio.IntBuffer;
import java.util.Properties;
import org.joml.AxisAngle4f;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;

public class Pi {
   private static final int aFo = 86400;
   private static final int aFp = 24000;
   private static final double aFq = -0.25;
   private String source;
   private boolean fade;
   private double aFr;
   private double aFs;
   private double aFt;
   private String aFu;
   private boolean aFv;
   private float pv;
   private Vector3f aFw;
   private int aaS = -1;

   public Pi(String var1, String var2, Properties var3) {
      this.source = var3.getProperty("source", "./" + var2 + ".png").replace("./", var1 + "/");
      this.fade = Boolean.parseBoolean(var3.getProperty("fade", "true"));
      int var4 = this.a(var3, "startFadeIn");
      int var5 = this.a(var3, "endFadeIn");
      int var6 = this.a(var3, "endFadeOut");

      while (var5 <= var4) {
         var5 += 86400;
      }

      while (var6 <= var5) {
         var6 += 86400;
      }

      if (var6 - var4 >= 86400) {
         throw new IllegalStateException("Fade times must fall within a 24 hour period");
      } else {
         this.aFu = var3.getProperty("blend", "add");
         this.aFv = Boolean.parseBoolean(var3.getProperty("rotate", "true"));
         this.pv = Float.parseFloat(var3.getProperty("speed", "1.0"));
         this.aFw = this.ds(var3.getProperty("axis", "0.0 0.0 1.0"));
         double var7 = this.a(var4, 86400, -0.25);
         double var9 = this.a(var5, 86400, -0.25);
         double var11 = this.a(var6, 86400, -0.25);
         double var13 = Math.cos(var7) * Math.sin(var9)
            + Math.cos(var11) * Math.sin(var7)
            + Math.cos(var9) * Math.sin(var11)
            - Math.cos(var7) * Math.sin(var11)
            - Math.cos(var9) * Math.sin(var7)
            - Math.cos(var11) * Math.sin(var9);
         if (var13 == 0.0) {
            throw new IllegalStateException("Determinant of 0 between fade phases!");
         } else {
            this.aFr = (Math.sin(var11) - Math.sin(var7)) / var13;
            this.aFs = (Math.cos(var7) - Math.cos(var11)) / var13;
            this.aFt = (Math.cos(var11) * Math.sin(var7) - Math.cos(var7) * Math.sin(var11)) / var13;
         }
      }
   }

   private int a(Properties var1, String var2) {
      String var3 = var1.getProperty(var2, "").trim();
      if ("".equals(var3)) {
         throw new IllegalArgumentException(String.format("Missing value for %s", var2));
      } else {
         String[] var4 = var3.split(":");
         if (var4.length >= 2) {
            try {
               int var5 = Integer.parseInt(var4[0].trim());
               int var6 = Integer.parseInt(var4[1].trim());
               int var7;
               if (var4.length >= 3) {
                  var7 = Integer.parseInt(var4[2].trim());
               } else {
                  var7 = 0;
               }

               return (3600 * var5 + 60 * var6 + var7) % 86400;
            } catch (NumberFormatException var8) {
            }
         }

         throw new IllegalArgumentException(String.format("Invalid %s time %s", var2, var3));
      }
   }

   private Vector3f ds(String var1) {
      float[] var2 = new float[3];
      int var3 = 0;

      for (String var7 : var1.split(" ")) {
         var2[var3++] = Float.parseFloat(var7);
      }

      return new Vector3f(var2[0], var2[1], var2[2]);
   }

   private double a(double var1, int var3, double var4) {
      return (Math.PI * 2) * (var1 / var3 + var4);
   }

   private double n(double var1) {
      return this.aFr * Math.cos(var1) + this.aFs * Math.sin(var1) + this.aFt;
   }

   private float b(double var1, float var3) {
      float var4 = var3;
      if (this.fade) {
         double var5 = this.a(var1, 24000, 0.0);
         var4 = var3 * (float)this.n(var5);
      }

      return XG.v(var4, 0.0F, 1.0F);
   }

   private void SF() {
      String var1 = this.aFu;
      switch (var1) {
         case "add":
            db.iW.adS();
            db.iW.adZ();
            db.iW.aW(770, 1);
            break;
         case "subtract":
            db.iW.adS();
            db.iW.adZ();
            db.iW.aW(775, 0);
            break;
         case "multiply":
            db.iW.adS();
            db.iW.adZ();
            db.iW.aW(774, 771);
            break;
         case "dodge":
            db.iW.adS();
            db.iW.adZ();
            db.iW.aW(1, 1);
            break;
         case "burn":
            db.iW.adS();
            db.iW.adZ();
            db.iW.aW(0, 769);
            break;
         case "screen":
            db.iW.adS();
            db.iW.adZ();
            db.iW.aW(1, 769);
            break;
         case "replace":
            db.iW.adT();
            db.iW.aea();
      }
   }

   public void h(BufferedImage var1) {
      if (this.aaS != -1) {
         GL11.glDeleteTextures(this.aaS);
         this.aaS = -1;
      }

      this.aaS = GL11.glGenTextures();
      GL13.glActiveTexture(33984);
      GL11.glBindTexture(34067, this.aaS);
      int[] var2 = net.badlion.clientcommon.hooks.o.getPixelData(var1);
      byte var3 = 3;
      byte var4 = 2;
      int var5 = var1.getWidth() / var3;
      int var6 = var1.getHeight() / var4;
      int var7 = Math.min(var5, var6);
      var5 = var7;
      var6 = var7;
      IntBuffer var8 = BufferUtils.createIntBuffer(var7 * var7 * 4);
      int[] var9 = new int[]{34072, 34071, 34074, 34069, 34073, 34070};
      GL11.glPixelStorei(3316, 0);
      GL11.glPixelStorei(3315, 0);
      GL11.glPixelStorei(3317, 1);
      GL11.glPixelStorei(3314, 0);
      int var10 = 0;

      for (int var11 = 0; var11 < var4; var11++) {
         for (int var12 = 0; var12 < var3; var12++) {
            int var13 = var12 * var5;
            int var14 = var11 * var6;
            ((Buffer)var8).clear();

            for (int var15 = var14; var15 < var14 + var6; var15++) {
               for (int var16 = var13 + var5 - 1; var16 >= var13; var16--) {
                  int var17 = var2[var15 * var1.getWidth() + var16];
                  var8.put(var17);
               }
            }

            ((Buffer)var8).flip();
            GL11.glTexImage2D(var9[var10], 0, 32856, var5, var6, 0, 32993, 33639, var8);
            var10++;
         }
      }

      GL11.glTexParameteri(34067, 10240, 9728);
      GL11.glTexParameteri(34067, 10241, 9728);
      GL11.glTexParameteri(34067, 10242, 10496);
      GL11.glTexParameteri(34067, 10243, 10496);
      GL11.glBindTexture(34067, 0);
   }

   public Vector4f c(double var1, float var3) {
      float var4 = this.b(var1, var3);
      Vector4f var5;
      if (this.aFu.equals("add") || this.aFu.equals("replace")) {
         var5 = new Vector4f(1.0F, 1.0F, 1.0F, var4);
      } else if (this.aFu.equals("multiply")) {
         var5 = new Vector4f(var4, var4, var4, var4);
      } else {
         var5 = new Vector4f(var4, var4, var4, 1.0F);
      }

      return var5;
   }

   public void a(Matrix4f var1, float var2) {
      if (this.aFv) {
         Vector3f var3 = this.aFw.normalize(new Vector3f());
         var1.rotate(new AxisAngle4f(var2 * this.pv, var3));
      }

      this.SF();
      if (this.aaS != -1) {
         GL11.glBindTexture(34067, this.aaS);
      }
   }

   public void finish() {
      if (this.aaS != -1) {
         GL11.glBindTexture(34067, 0);
      }
   }

   public int Da() {
      return this.aaS;
   }

   public String getSource() {
      return this.source;
   }
}
