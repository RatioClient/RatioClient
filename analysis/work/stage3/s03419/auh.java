package net.badlion.a;
import mc.*;

import java.util.List;

public class auh {
   public static final int cgW = 1;
   public static final int cgX = 2;
   public static final int cgY = 4;
   public static final int cgZ = 8;
   public static final int cha = 15;
   public static final int chb = 16;
   private final float[] azF;
   private final net.badlion.clientcommon.mods.render.bF FQ;
   private float x;
   private float y;
   private float width;
   private float height;
   private int color;
   private int chc;
   private int chd;
   private aCN backgroundColor;
   private int che = 15;
   private boolean chf = false;

   public auh(net.badlion.clientcommon.mods.render.bF var1) {
      this.FQ = var1;
      this.azF = new float[78];
   }

   public boolean b(float var1, float var2, float var3, float var4, aCN var5) {
      return this.a(var1, var2, var3, var4, var5, 16);
   }

   public boolean a(float var1, float var2, float var3, float var4, aCN var5, int var6) {
      this.che = var6 & 15;
      this.chf = var6 == 16;
      this.backgroundColor = var5;
      int var7 = var5.brc();
      aCN var8 = this.FQ.bfA();
      int var9 = var8.brc();
      boolean var10 = false;
      float var11 = this.bil();
      float var12 = this.bim();
      float var13 = this.FQ.du(var3 * var11) + var11 * var1;
      float var14 = this.FQ.dv(var4 * var12) + var12 * var2;
      float var15 = var11 * var3;
      float var16 = var12 * var4;
      int var17 = this.jt();
      if (this.bik()) {
         var13 -= var17;
         var14 -= var17;
         var15 += var17 * 2;
         var16 += var17 * 2;
      }

      if (var13 != this.x
         || var14 != this.y
         || var15 != this.width
         || var16 != this.height
         || var5.bqV()
         || var7 != this.color
         || var8.bqV()
         || var9 != this.chc
         || var17 != this.chd) {
         var10 = true;
         this.x = var13;
         this.y = var14;
         this.width = var15;
         this.height = var16;
         this.color = var7;
         this.chc = var9;
         this.chd = var17;
      }

      if (var10) {
         short var19 = -2000;
         if (db.getInstance().fr().is1_20AndUp()) {
            var19 = -11000;
         }

         float var18 = var19 + net.badlion.clientcommon.util.aF.cFW.bzy().bBy().m32();
         if (db.getInstance().fr().is1_17AndUp()) {
            var18 -= 410.0F;
         }

         int var20 = 0;
         this.azF[var20++] = this.x;
         this.azF[var20++] = this.y;
         this.azF[var20++] = var18;
         this.azF[var20++] = 0.0F;
         this.azF[var20++] = 0.0F;
         this.a(var5, var7, this.azF, (int)this.x, (int)this.y, var20, aCN.b.TOP_LEFT);
         var20 += 4;
         this.a(var8, var9, this.azF, (int)this.x, (int)this.y, var20, aCN.b.TOP_LEFT);
         var20 += 4;
         this.azF[var20++] = this.x;
         this.azF[var20++] = this.y + this.height;
         this.azF[var20++] = var18;
         this.azF[var20++] = 0.0F;
         this.azF[var20++] = 1.0F;
         this.a(var5, var7, this.azF, (int)this.x, (int)this.y + (int)this.height, var20, aCN.b.BOTTOM_LEFT);
         var20 += 4;
         this.a(var8, var9, this.azF, (int)this.x, (int)this.y + (int)this.height, var20, aCN.b.BOTTOM_LEFT);
         var20 += 4;
         this.azF[var20++] = this.x + this.width;
         this.azF[var20++] = this.y + this.height;
         this.azF[var20++] = var18;
         this.azF[var20++] = 1.0F;
         this.azF[var20++] = 1.0F;
         this.a(var5, var7, this.azF, (int)this.x + (int)this.width, (int)this.y + (int)this.height, var20, aCN.b.BOTTOM_RIGHT);
         var20 += 4;
         this.a(var8, var9, this.azF, (int)this.x + (int)this.width, (int)this.y + (int)this.height, var20, aCN.b.BOTTOM_RIGHT);
         var20 += 4;
         this.azF[var20++] = this.x + this.width;
         this.azF[var20++] = this.y + this.height;
         this.azF[var20++] = var18;
         this.azF[var20++] = 1.0F;
         this.azF[var20++] = 1.0F;
         this.a(var5, var7, this.azF, (int)this.x + (int)this.width, (int)this.y + (int)this.height, var20, aCN.b.BOTTOM_RIGHT);
         var20 += 4;
         this.a(var8, var9, this.azF, (int)this.x + (int)this.width, (int)this.y + (int)this.height, var20, aCN.b.BOTTOM_RIGHT);
         var20 += 4;
         this.azF[var20++] = this.x + this.width;
         this.azF[var20++] = this.y;
         this.azF[var20++] = var18;
         this.azF[var20++] = 1.0F;
         this.azF[var20++] = 0.0F;
         this.a(var5, var7, this.azF, (int)this.x + (int)this.width, (int)this.y, var20, aCN.b.TOP_RIGHT);
         var20 += 4;
         this.a(var8, var9, this.azF, (int)this.x + (int)this.width, (int)this.y, var20, aCN.b.TOP_RIGHT);
         var20 += 4;
         this.azF[var20++] = this.x;
         this.azF[var20++] = this.y;
         this.azF[var20++] = var18;
         this.azF[var20++] = 0.0F;
         this.azF[var20++] = 0.0F;
         this.a(var5, var7, this.azF, (int)this.x, (int)this.y, var20, aCN.b.TOP_LEFT);
         var20 += 4;
         this.a(var8, var9, this.azF, (int)this.x, (int)this.y, var20, aCN.b.TOP_LEFT);
      }

      return var10;
   }

   public void aF(List<auh> var1) {
      if (this.bin()) {
         if (this.chf) {
            int var2 = 15;
            int var3 = (int)this.x;
            int var4 = (int)this.width;
            int var5 = (int)this.y;
            int var6 = (int)(this.y + this.height);
            int var7 = (int)this.height;
            int var8 = var3 + var4;

            for (auh var10 : var1) {
               if (var10 != this) {
                  int var11 = (int)var10.getX();
                  int var12 = (int)var10.getY();
                  int var13 = (int)var10.getWidth();
                  int var14 = (int)(var10.getY() + var10.getHeight());
                  int var15 = (int)var10.getHeight();
                  int var16 = var11 + var13;
                  if (var11 == var3 && var4 == var13) {
                     if (var14 == var5) {
                        var2 &= -2;
                        var2 &= -3;
                     } else if (var6 == var12) {
                        var2 &= -9;
                        var2 &= -5;
                     }
                  }

                  if (var12 == var5 && var7 == var15) {
                     if (var11 == var8) {
                        var2 &= -3;
                        var2 &= -5;
                     } else if (var16 == var3) {
                        var2 &= -2;
                        var2 &= -9;
                     }
                  }
               }
            }

            this.che = var2;
         }
      }
   }

   private void a(aCN var1, int var2, float[] var3, int var4, int var5, int var6, aCN.b var7) {
      if (!var1.isEnabled()) {
         var2 = 0;
      } else if (var1.bqU() == aCN.a.CHROMA) {
         var2 = var1.Z(var4 - this.x, var5 - this.y);
      } else if (var1.bqU() == aCN.a.GRADIENT) {
         var2 = var1.a(var7, 0.0F, 0.0F, 150.0F, 150.0F);
      }

      var3[var6] = (var2 >> 16 & 0xFF) / 255.0F;
      var3[var6 + 1] = (var2 >> 8 & 0xFF) / 255.0F;
      var3[var6 + 2] = (var2 & 0xFF) / 255.0F;
      var3[var6 + 3] = (var2 >> 24 & 0xFF) / 255.0F;
   }

   public boolean bij() {
      return this.backgroundColor.isEnabled();
   }

   public boolean bik() {
      return this.FQ.bfA().isEnabled();
   }

   private int jt() {
      return this.FQ.jt();
   }

   public float[] PF() {
      return this.azF;
   }

   public void c(float var1, float var2, float var3, float var4, aCN var5) {
      db.iY.afs().a(this, var1, var2, var3, var4, var5);
   }

   private float bil() {
      return (float)this.FQ.getScaleX();
   }

   private float bim() {
      return (float)this.FQ.getScaleY();
   }

   public float getX() {
      return this.x;
   }

   public float getY() {
      return this.y;
   }

   public float getWidth() {
      return this.width;
   }

   public float getHeight() {
      return this.height;
   }

   public boolean bin() {
      return this.FQ.getGraphicModeSettings().jo().booleanValue();
   }

   public int bio() {
      return this.che;
   }

   public float bip() {
      return this.chd;
   }
}
