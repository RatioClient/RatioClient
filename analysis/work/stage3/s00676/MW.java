package net.badlion.a;
import mc.*;

public class MW {
   public static MW azS = new MW(0.0F, 0.0F, 0.0F, 0.0F);
   private final float azT;
   private final float azU;
   private final float azV;
   private float azW;
   private int azX;
   private int red;
   private int green;
   private int blue;

   public MW(float var1, float var2, float var3, float var4) {
      this.azT = var1;
      this.azU = var2;
      this.azV = var3;
      this.azW = var4;
   }

   public MW u(float var1, float var2, float var3, float var4) {
      if (this != azS && this.azV <= var3 && this.azW + 1.0F >= var3 && this.azT == var1 && this.azU == var2) {
         this.azW = Math.max(this.azW, var4);
         return this;
      } else {
         return new MW(var1, var2, var3, var4);
      }
   }

   public void bK(float var1) {
      if (this != azS) {
         this.azW += var1;
      }
   }

   public void render(int var1, int var2) {
      if (this != azS) {
         db.iW.aen();
         if (var2 == -1) {
            db.ja.a(7, Wf.a.POSITION);
            db.ja.A(this.azV, this.azU, 0.0).endVertex();
            db.ja.A(this.azW, this.azU, 0.0).endVertex();
            db.ja.A(this.azW, this.azT, 0.0).endVertex();
            db.ja.A(this.azV, this.azT, 0.0).endVertex();
            db.ja.RH();
         } else {
            db.ja.a(7, Wf.a.POSITION_COLOR_LIGHTMAP);
            int var3 = var1 >> 24 & 0xFF;
            int var4 = var1 >> 16 & 0xFF;
            int var5 = var1 >> 8 & 0xFF;
            int var6 = var1 & 0xFF;
            db.ja.A(this.azV, this.azU, 0.0).p(var4, var5, var6, var3).dk(var2).endVertex();
            db.ja.A(this.azW, this.azU, 0.0).p(var4, var5, var6, var3).dk(var2).endVertex();
            db.ja.A(this.azW, this.azT, 0.0).p(var4, var5, var6, var3).dk(var2).endVertex();
            db.ja.A(this.azV, this.azT, 0.0).p(var4, var5, var6, var3).dk(var2).endVertex();
            db.ja.RH();
         }

         db.iW.aem();
      }
   }

   public void setColor(int var1) {
      this.azX = 255;
      this.red = var1 >> 16 & 0xFF;
      this.green = var1 >> 8 & 0xFF;
      this.blue = var1 & 0xFF;
   }

   public void m(int var1, int var2, int var3, int var4) {
      this.azX = var1;
      this.red = var2;
      this.green = var3;
      this.blue = var4;
   }

   public boolean a(
      KN var1, ML var2, net.badlion.clientcommon.util.cc.a var3, float[] var4, int var5, float var6, float var7, float var8, float var9, float var10, int var11
   ) {
      if (this == azS) {
         return false;
      } else {
         float var12 = var6 + this.azV * var9;
         float var13 = var6 + this.azW * var9;
         float var14 = var7 + this.azT * var10;
         float var15 = var7 + this.azU * var10;
         int var16 = XG.cx(var12);
         int var17 = XG.cy(var13);
         int var18 = XG.cx(var14);
         int var19 = XG.cy(var15);
         net.badlion.clientcommon.util.cc.a var20 = var3 == null ? null : var3.W(var16, var18, var17 - var16, var19 - var18);
         if (var20 == net.badlion.clientcommon.util.cc.cJe) {
            return false;
         } else {
            if (var20 != null) {
               boolean var21 = var20.getX() != var16;
               boolean var22 = var20.getWidth() != var17 - var16;
               boolean var23 = var20.getY() != var18;
               boolean var24 = var20.getHeight() != var19 - var18;
               if (var21 || var23 || var22 || var24) {
                  var12 = var20.getX();
                  var14 = var20.getY();
                  var13 = var12 + var20.getWidth();
                  var15 = var14 + var20.getHeight();
               }
            }

            var5 *= var1.Lx() ? 54 : 36;
            float var82 = this.azX / 255.0F;
            float var83 = this.red / 255.0F;
            float var84 = this.green / 255.0F;
            float var85 = this.blue / 255.0F;
            float var25 = var2.Pt() + 0.5F;
            float var26 = var2.Pt() + var2.Ps().PU() - 0.5F;
            float var27 = var2.Pu() + 0.5F;
            float var28 = var2.Pu() + var2.Ps().PV() - 0.5F;
            var25 /= var11;
            var26 /= var11;
            var27 /= var11;
            var28 /= var11;
            var4[var5++] = var12;
            var4[var5++] = var15;
            var4[var5++] = var8;
            var4[var5++] = var25;
            var4[var5++] = var27;
            var4[var5++] = var83;
            var4[var5++] = var84;
            var4[var5++] = var85;
            var4[var5++] = var82;
            var4[var5++] = var13;
            var4[var5++] = var15;
            var4[var5++] = var8;
            var4[var5++] = var26;
            var4[var5++] = var27;
            var4[var5++] = var83;
            var4[var5++] = var84;
            var4[var5++] = var85;
            var4[var5++] = var82;
            var4[var5++] = var13;
            var4[var5++] = var14;
            var4[var5++] = var8;
            var4[var5++] = var26;
            var4[var5++] = var28;
            var4[var5++] = var83;
            var4[var5++] = var84;
            var4[var5++] = var85;
            var4[var5++] = var82;
            if (var1.Lx()) {
               var4[var5++] = var13;
               var4[var5++] = var14;
               var4[var5++] = var8;
               var4[var5++] = var26;
               var4[var5++] = var28;
               var4[var5++] = var83;
               var4[var5++] = var84;
               var4[var5++] = var85;
               var4[var5++] = var82;
            }

            var4[var5++] = var12;
            var4[var5++] = var14;
            var4[var5++] = var8;
            var4[var5++] = var25;
            var4[var5++] = var28;
            var4[var5++] = var83;
            var4[var5++] = var84;
            var4[var5++] = var85;
            var4[var5++] = var82;
            if (var1.Lx()) {
               var4[var5++] = var12;
               var4[var5++] = var15;
               var4[var5++] = var8;
               var4[var5++] = var25;
               var4[var5++] = var27;
               var4[var5++] = var83;
               var4[var5++] = var84;
               var4[var5++] = var85;
               var4[var5] = var82;
            }

            return true;
         }
      }
   }
}
