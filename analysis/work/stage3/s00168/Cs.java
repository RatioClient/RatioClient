package net.badlion.a;
import mc.*;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.nio.Buffer;
import java.nio.IntBuffer;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class Cs<T extends Cs<?>> extends zu<T> {
   private IntBuffer aaH;
   private int aaI;
   private int aaJ;
   private int aaK;
   private aCN pencilColor;
   private int sv = -1;
   private int sw = -1;
   private int aaL;
   boolean eP;
   boolean aaM;
   private final Ct aaN;
   private final net.badlion.clientcommon.util.co<Cs.a> aaO;
   private final net.badlion.clientcommon.mods.render.aq crosshair;

   public Cs(int var1, int var2, int[] var3, aCN var4, Ct var5, net.badlion.clientcommon.util.co<Cs.a> var6, net.badlion.clientcommon.mods.render.aq var7) {
      this.c(Kc.RENDER);
      this.c(Kc.TICK);
      this.c(Kc.MOUSE_ACTION);
      this.c(Kc.MOUSE_CLICK);
      this.c(Kc.MOUSE_MOVE);
      this.c(Kc.KEY_PRESS);
      this.c(Kc.KEY_PRESS);
      this.a(new Kp(256.0F));
      this.b(new Kp(256.0F));
      this.aaI = var1;
      this.aaJ = var2;
      this.aaH = BufferUtils.createIntBuffer(this.aaI * this.aaJ);
      this.pencilColor = var4;
      if (var3 != null) {
         this.aaH.put(var3, 0, var1 * var2);
         ((Buffer)this.aaH).position(0);
      }

      GL11.glPixelStorei(3317, 4);
      GL11.glPixelStorei(3316, 0);
      GL11.glPixelStorei(3315, 0);
      GL11.glPixelStorei(3314, 0);
      this.aaK = GL11.glGenTextures();
      db.iW.cw(this.aaK);
      GL11.glTexParameteri(3553, 10241, 9728);
      GL11.glTexParameteri(3553, 10240, 9728);
      GL11.glTexParameteri(3553, 10242, 33069);
      GL11.glTexParameteri(3553, 10243, 33069);
      GL11.glTexImage2D(3553, 0, 32856, var1, var2, 0, 6408, 5121, this.aaH);
      db.iW.cw(0);
      this.aaN = var5;
      this.aaO = var6;
      this.crosshair = var7;
   }

   @Override
   public boolean a(int var1, int var2, int var3, Kd.a var4) {
      if (var4 == Kd.a.PRESS) {
         this.sv = this.aS(var1);
         this.sw = this.aT(var2);
         this.aaL = var3;
         this.aaM = db.minecraft.isKeyDown(db.jG.j(Xv.a.KEY_LSHIFT));
      } else if (var4 == Kd.a.DRAG) {
         this.eP = true;
         if (!this.aaM && this.sv != -1 && this.sw != -1) {
            this.d(this.aaL == 0 ? net.badlion.clientcommon.util.W.ik(this.pencilColor.brc()) : 0, this.sv, this.sw, 1, 1);
         }
      } else if (var4 == Kd.a.RELEASE) {
         if (!this.eP) {
            return false;
         }

         this.eP = false;
         if (!this.aaM) {
            return false;
         }

         int var5 = this.aS(var1);
         int var6 = this.aT(var2);
         if (this.sv == -1 || this.sw == -1 || var5 == -1 || var6 == -1) {
            return false;
         }

         int var7 = Math.min(this.sv, var5);
         int var8 = Math.min(this.sw, var6);
         int var9 = Math.max(this.sv, var5) - var7 + 1;
         int var10 = Math.max(this.sw, var6) - var8 + 1;
         this.d(this.aaL == 0 ? net.badlion.clientcommon.util.W.ik(this.pencilColor.brc()) : 0, var7, var8, var9, var10);
      }

      return super.a(var1, var2, var3, var4);
   }

   @Override
   public void G(int var1, int var2) {
      if (!this.aaM) {
         if (this.eP) {
            int var3 = this.aS(var1);
            int var4 = this.aT(var2);
            if (var3 == -1 || var4 == -1) {
               return;
            }

            this.d(this.aaL == 0 ? net.badlion.clientcommon.util.W.ik(this.pencilColor.brc()) : 0, var3, var4, 1, 1);
         }

         super.G(var1, var2);
      }
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      int var4 = this.aS(var1);
      int var5 = this.aT(var2);
      if (var4 != -1 && var5 != -1) {
         this.d(var3 == 0 ? net.badlion.clientcommon.util.W.ik(this.pencilColor.brc()) : 0, var4, var5, 1, 1);
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void tick() {
      super.tick();
      if (this.aaN.CX()) {
         this.crosshair.cbk = true;
         db.getInstance().fI().e(this.Hv);
      }
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      Wf var2 = db.ja;
      db.iW.aen();
      db.iW.adZ();
      db.iW.aW(770, 771);
      var2.a(7, Wf.a.POSITION_COLOR);
      var2.A(this.x, this.y, 0.0).B(1.0F, 1.0F, 1.0F, 0.25F).endVertex();
      var2.A(this.x, this.y + this.height, 0.0).B(1.0F, 1.0F, 1.0F, 0.25F).endVertex();
      var2.A(this.x + this.width, this.y + this.height, 0.0).B(1.0F, 1.0F, 1.0F, 0.25F).endVertex();
      var2.A(this.x + this.width, this.y, 0.0).B(1.0F, 1.0F, 1.0F, 0.25F).endVertex();
      var2.A(this.x + this.width / 2.0F - 4.0F, this.y + this.height / 2.0F - 4.0F, 0.0).B(0.0F, 0.0F, 0.0F, 0.5F).endVertex();
      var2.A(this.x + this.width / 2.0F - 4.0F, this.y + this.height / 2.0F + 4.0F, 0.0).B(0.0F, 0.0F, 0.0F, 0.5F).endVertex();
      var2.A(this.x + this.width / 2.0F + 4.0F, this.y + this.height / 2.0F + 4.0F, 0.0).B(0.0F, 0.0F, 0.0F, 0.5F).endVertex();
      var2.A(this.x + this.width / 2.0F + 4.0F, this.y + this.height / 2.0F - 4.0F, 0.0).B(0.0F, 0.0F, 0.0F, 0.5F).endVertex();
      var2.RH();
      db.iW.aem();
      db.iW.cw(this.aaK);
      var2.a(7, Wf.a.POSITION_TEX_COLOR);
      var2.A(this.x, this.y, 0.0).b(0.0, 0.0).B(1.0F, 1.0F, 1.0F, 1.0F).endVertex();
      var2.A(this.x, this.y + this.height, 0.0).b(0.0, 1.0).B(1.0F, 1.0F, 1.0F, 1.0F).endVertex();
      var2.A(this.x + this.width, this.y + this.height, 0.0).b(1.0, 1.0).B(1.0F, 1.0F, 1.0F, 1.0F).endVertex();
      var2.A(this.x + this.width, this.y, 0.0).b(1.0, 0.0).B(1.0F, 1.0F, 1.0F, 1.0F).endVertex();
      var2.RH();
      db.iW.cw(0);
      var2.a(1, Wf.a.POSITION_COLOR);
      float var3 = this.width / this.aaI;

      for (int var4 = 1; var4 < this.aaI; var4++) {
         var2.A(this.x + var4 * var3, this.y, 0.0).B(0.0F, 0.0F, 0.0F, 0.6F).endVertex();
         var2.A(this.x + var4 * var3, this.y + this.height, 0.0).B(0.0F, 0.0F, 0.0F, 0.6F).endVertex();
      }

      float var20 = this.height / this.aaJ;

      for (int var5 = 1; var5 < this.aaJ; var5++) {
         var2.A(this.x, this.y + var5 * var20, 0.0).B(0.0F, 0.0F, 0.0F, 0.6F).endVertex();
         var2.A(this.x + this.width, this.y + var5 * var20, 0.0).B(0.0F, 0.0F, 0.0F, 0.6F).endVertex();
      }

      var2.RH();
      int var21 = this.aS(this.Bm());
      int var6 = this.aT(this.Bn());
      boolean var7 = var21 != -1 && var6 != -1;
      boolean var8 = this.eP && this.aaM && this.sv != -1 && this.sw != -1 && var7;
      boolean var9 = var8 || var7;
      int var10 = 0;
      int var11 = 0;
      if (var8) {
         var10 = this.sv;
         var11 = this.sw;
      } else if (var7) {
         var10 = var21;
         var11 = var6;
      }

      if (var9) {
         float var12 = this.height / this.aaJ;
         float var13 = this.width / this.aaI;
         var2.a(7, Wf.a.POSITION_COLOR);
         int var14 = Math.min(var10, var21);
         int var15 = Math.min(var11, var6);
         int var16 = Math.max(var10, var21) - var14 + 1;
         int var17 = Math.max(var11, var6) - var15 + 1;
         float var18 = this.x + var14 * var13;
         float var19 = this.y + this.height - (var15 + var17) * var12;
         var16 = (int)(var16 * var13);
         var17 = (int)(var17 * var12);
         var2.A(var18, var19, 0.0).B(1.0F, 1.0F, 1.0F, 0.4F).endVertex();
         var2.A(var18, var19 + var17, 0.0).B(1.0F, 1.0F, 1.0F, 0.4F).endVertex();
         var2.A(var18 + var16, var19 + var17, 0.0).B(1.0F, 1.0F, 1.0F, 0.4F).endVertex();
         var2.A(var18 + var16, var19, 0.0).B(1.0F, 1.0F, 1.0F, 0.4F).endVertex();
         var2.RH();
      }
   }

   public void d(int var1, int var2, int var3, int var4, int var5) {
      for (int var6 = 0; var6 < var4; var6++) {
         for (int var7 = 0; var7 < var5; var7++) {
            int var8 = (this.aaJ - 1 - (var3 + var7)) * this.aaI + var2 + var6;
            this.aaH.put(var8, var1);
         }
      }

      if (this.aaO != null) {
         Cs.a var10 = this.aaO.get();
         if (var10 == Cs.a.HORIZONTAL || var10 == Cs.a.QUADRANT) {
            for (int var11 = 0; var11 < var4; var11++) {
               for (int var14 = 0; var14 < var5; var14++) {
                  int var9 = (this.aaJ - 1 - (var3 + var14)) * this.aaI + this.aaI - 1 - (var2 + var11);
                  this.aaH.put(var9, var1);
               }
            }
         }

         if (var10 == Cs.a.VERTICAL || var10 == Cs.a.QUADRANT) {
            for (int var12 = 0; var12 < var4; var12++) {
               for (int var15 = 0; var15 < var5; var15++) {
                  int var17 = (var3 + var15) * this.aaI + var2 + var12;
                  this.aaH.put(var17, var1);
               }
            }
         }

         if (var10 == Cs.a.QUADRANT) {
            for (int var13 = 0; var13 < var4; var13++) {
               for (int var16 = 0; var16 < var5; var16++) {
                  int var18 = (var3 + var16) * this.aaI + this.aaI - 1 - (var2 + var13);
                  this.aaH.put(var18, var1);
               }
            }
         }
      }

      GL11.glPixelStorei(3317, 4);
      GL11.glPixelStorei(3316, 0);
      GL11.glPixelStorei(3315, 0);
      GL11.glPixelStorei(3314, 0);
      db.iW.cw(this.aaK);
      GL11.glTexImage2D(3553, 0, 32856, this.aaI, this.aaJ, 0, 6408, 5121, this.aaH);
      db.iW.cw(0);
   }

   public int aS(int var1) {
      float var2 = var1 - this.x;
      if (!(var2 < 0.0F) && !(var2 >= this.width)) {
         float var3 = this.width / this.aaI;
         return (int)(var2 / var3);
      } else {
         return -1;
      }
   }

   public int aT(int var1) {
      float var2 = -(var1 - (this.y + this.height));
      if (!(var2 < 0.0F) && !(var2 >= this.width)) {
         float var3 = this.width / this.aaJ;
         return (int)(var2 / var3);
      } else {
         return -1;
      }
   }

   public void V(int var1, int var2) {
      if (this.aaI != var1 || this.aaJ != var2) {
         BufferedImage var3 = new BufferedImage(this.aaI, this.aaJ, 2);
         var3.setRGB(0, 0, this.aaI, this.aaJ, this.CR(), 0, this.aaI);
         this.aaI = var1;
         this.aaJ = var2;
         BufferedImage var4 = new BufferedImage(this.aaI, this.aaJ, 2);
         Graphics2D var5 = var4.createGraphics();
         var5.drawImage(var3, 0, 0, this.aaI, this.aaJ, null);
         var5.dispose();
         int var6 = this.aaI * this.aaJ;
         this.aaH = BufferUtils.createIntBuffer(var6);
         int[] var7 = var4.getRGB(0, 0, this.aaI, this.aaJ, new int[var6], 0, this.aaI);
         this.aaH.put(var7, 0, var6);
         ((Buffer)this.aaH).position(0);
         GL11.glPixelStorei(3317, 4);
         GL11.glPixelStorei(3316, 0);
         GL11.glPixelStorei(3315, 0);
         GL11.glPixelStorei(3314, 0);
         db.iW.cw(this.aaK);
         GL11.glTexImage2D(3553, 0, 32856, var1, var2, 0, 6408, 5121, this.aaH);
         db.iW.cw(0);
      }
   }

   public int[] CR() {
      int[] var1 = new int[this.aaI * this.aaJ];
      this.aaH.get(var1);
      ((Buffer)this.aaH).position(0);
      return var1;
   }

   public int CS() {
      return this.aaI;
   }

   public int CT() {
      return this.aaJ;
   }

   @Override
   public void nQ() {
      super.nQ();
      GL11.glDeleteTextures(this.aaK);
   }

   public yM CU() {
      return this.Hv;
   }

   public static enum a {
      NONE(LC.cW("None")),
      HORIZONTAL(LC.cW("Horizontal")),
      VERTICAL(LC.cW("Vertical")),
      QUADRANT(LC.cW("Quadrant"));

      public static final Cs.a[] VALUES = values();
      private final String niceName;

      private a(String var3) {
         this.niceName = var3;
      }

      public String getNameName() {
         return LC.translate(this.niceName);
      }
   }
}
