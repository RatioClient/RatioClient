package net.badlion.clientcommon.util;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.badlion.a.Wf;
import net.badlion.a.Xg;
import net.badlion.a.Xl;
import net.badlion.a.aCN;
import net.badlion.a.db;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class bV {
   private static final Xg<bV> aBx = QH();
   private static final Xg<bV> aBy = QI();
   static final Random aBD = new Random();
   public Xl cIN = ab.bBa();
   public float azy;
   public float azz;
   private float[] azF;
   private float[] cIO;
   private float[] cIP;
   private float azG;
   private float azH;
   private float azI;
   private float azJ;
   private float azK;
   public boolean azN;
   private int azL = 0;
   public aCN defaultColor;
   public List<bV.b> aBq;
   public List<bV.a> aBr;
   public boolean shadow;
   public boolean cIQ;
   public int cIR;
   private final Matrix4f cIS = new Matrix4f();
   boolean cHa;
   aCN caB;
   boolean aBQ;
   float aBR;
   boolean aBS;
   float aBT;
   float aBU;
   float aBV;
   float aBW;
   float cIT;
   int cIU;

   bV(Xl var1, int var2, int var3, aCN var4, boolean var5, boolean var6) {
      this.aBr = new ArrayList<>();
      this.a(var1, var2, var3, var4, true, var5, var6);
   }

   private boolean PD() {
      aF.a var1 = aF.cFW.bzy();
      if (var1 == null) {
         return false;
      } else {
         boolean var2 = false;
         Matrix4f var3 = var1.bBy();
         if (!this.cHa) {
            float var4 = var3.m00();
            float var5 = var3.m11();
            float var6 = var3.m30();
            float var7 = var3.m31();
            float var8 = var3.m32();
            var8 += db.minecraft.Va().adN();
            if (this.azG != var4) {
               this.azG = var4;
               var2 = true;
            }

            if (this.azH != var5) {
               this.azH = var5;
               var2 = true;
            }

            if (this.azI != var6) {
               this.azI = var6;
               var2 = true;
            }

            if (this.azJ != var7) {
               this.azJ = var7;
               var2 = true;
            }

            if (this.azK != var8) {
               this.azK = var8;
               var2 = true;
            }
         } else if (!var3.equals(this.cIS)) {
            this.cIS.set(var3);
            var2 = true;
         }

         return var2;
      }
   }

   public int PE() {
      return this.azL;
   }

   public boolean a(Xl var1, int var2, int var3, aCN var4, boolean var5, boolean var6, boolean var7) {
      boolean var8 = this.PD();
      if (var1 == null) {
         return false;
      } else {
         boolean var9 = false;
         if (var4 == null && this.defaultColor != null) {
            var9 = true;
         } else if (var4 != null && this.defaultColor == null) {
            var9 = true;
         } else if (this.defaultColor != null && !this.defaultColor.equals(var4)) {
            var9 = true;
         } else if (var4 != null && (var4.bqU() == aCN.a.RAINBOW || var4.bqV())) {
            var9 = true;
         }

         boolean var10 = this.cIN.equals(var1);
         if (var10 && this.azy == var2 && this.azz == var3 && !var8 && !var5 && !var9 && this.shadow == var6 && this.cIQ == var7) {
            return false;
         } else {
            this.cIR = var1.ajp().length();
            this.defaultColor = var4 == null ? null : var4.brk();
            this.cIQ = var7;
            this.shadow = var6;
            if (this.defaultColor == null) {
               this.defaultColor = new aCN(-1);
            }

            if (this.aBq != null) {
               this.aBq.clear();
            }

            if (!this.aBr.isEmpty()) {
               this.aBr.clear();
            }

            this.cIN = var1;
            this.azL = 0;
            boolean var11 = db.minecraft.UO().ace();

            try {
               db.minecraft.UO().dF(this.cIQ);
               var1.a(aBx, this);
               this.azF = new float[12 * this.azL];
               this.cIO = new float[8 * this.azL];
               this.cIP = new float[16 * this.azL];
               this.azy = var2;
               this.azz = var3;
               var1.a(aBy, this);
            } finally {
               db.minecraft.UO().dF(var11);
            }

            return true;
         }
      }
   }

   private void a(double var1, double var3, int var5, boolean var6, aCN var7) {
      if (var1 != var3) {
         this.aBr.add(new bV.a(bd.UNDERLINE, var1, var3, var5, W.c(var7.Ay()), var6));
      }
   }

   private void b(double var1, double var3, int var5, boolean var6, aCN var7) {
      if (var1 != var3) {
         this.aBr.add(new bV.a(bd.STRIKE_THROUGH, var1, var3, var5, W.c(var7.Ay()), var6));
      }
   }

   private float a(String var1, int var2, float var3, float var4, int var5) {
      byte var6;
      if (db.getInstance().fr().is1_16AndUp()) {
         var6 = (byte)db.minecraft.UO().h((char)var2);
      } else {
         var6 = db.minecraft.UO().abX()[(char)var2];
      }

      if (var6 == 0) {
         return 0.0F;
      } else {
         int var7 = var6 & 255;
         int var8 = var7 >>> 4;
         int var9 = var7 & 15;
         if (this.aBq == null) {
            this.aBq = new ArrayList<>();
         }

         bV.b var10 = new bV.b(var1, var3, var4, var5, this.azG, this.azH, this.azI, this.azJ, this.azK, this.cHa, this.cIS);
         this.aBq.add(var10);
         var9++;
         return db.getInstance().fr().is1_14AndUp() ? var6 : Math.round((var9 - var8) / 2.0F + 1.0F);
      }
   }

   private float a(int var1, int var2, boolean var3, float var4, int var5, aCN var6, float var7) {
      return this.a(var1, var2, var3, var4, var5, var6, var7, false);
   }

   private float a(int var1, int var2, boolean var3, float var4, int var5, aCN var6, float var7, boolean var8) {
      if (!db.getInstance().fr().is1_12AndUp()) {
         var1 = var2;
      }

      float var9 = var2 % 16 * 8;
      float var10 = var2 / 16 * 8;
      float var11 = var3 ? 1.0F : 0.0F;
      float var12 = db.badlionFontRenderer.x(var1);
      float var13;
      if (db.getInstance().ft()) {
         var13 = 7.99F;
      } else {
         var13 = var12 - 0.01F;
      }

      float var14 = this.azI;
      float var15 = this.azJ;
      float var16 = this.azK;
      float[] var17 = this.azF;
      if (!this.cHa) {
         var17[var5 * 12] = var14 + (var4 + this.azy + var11) * this.azG;
         var17[1 + var5 * 12] = var15 + this.azz * this.azH;
         var17[2 + var5 * 12] = var16 + 0.0F;
         var17[3 + var5 * 12] = var14 + (var4 + this.azy - var11) * this.azG;
         var17[4 + var5 * 12] = var15 + (this.azz + 7.99F) * this.azH;
         var17[5 + var5 * 12] = var16 + 0.0F;
         var17[6 + var5 * 12] = var14 + (var4 + this.azy + var13 - 1.0F - var11) * this.azG;
         var17[7 + var5 * 12] = var15 + (this.azz + 7.99F) * this.azH;
         var17[8 + var5 * 12] = var16 + 0.0F;
         var17[9 + var5 * 12] = var14 + (var4 + this.azy + var13 - 1.0F + var11) * this.azG;
         var17[10 + var5 * 12] = var15 + this.azz * this.azH;
         var17[11 + var5 * 12] = var16 + 0.0F;
      } else {
         Vector4f var18 = bi.bBT();
         this.cIS.transform(var4 + this.azy + var11, this.azz, 0.0F, 1.0F, var18);
         var17[var5 * 12] = var18.x;
         var17[1 + var5 * 12] = var18.y;
         var17[2 + var5 * 12] = var18.z;
         this.cIS.transform(var4 + this.azy - var11, this.azz + 7.99F, 0.0F, 1.0F, var18);
         var17[3 + var5 * 12] = var18.x;
         var17[4 + var5 * 12] = var18.y;
         var17[5 + var5 * 12] = var18.z;
         this.cIS.transform(var4 + this.azy + var13 - 1.0F - var11, this.azz + 7.99F, 0.0F, 1.0F, var18);
         var17[6 + var5 * 12] = var18.x;
         var17[7 + var5 * 12] = var18.y;
         var17[8 + var5 * 12] = var18.z;
         this.cIS.transform(var4 + this.azy + var13 - 1.0F + var11, this.azz, 0.0F, 1.0F, var18);
         var17[9 + var5 * 12] = var18.x;
         var17[10 + var5 * 12] = var18.y;
         var17[11 + var5 * 12] = var18.z;
      }

      float[] var22 = this.cIO;
      var22[var5 * 8] = var9 / 128.0F;
      var22[1 + var5 * 8] = var10 / 128.0F;
      var22[2 + var5 * 8] = var9 / 128.0F;
      var22[3 + var5 * 8] = (var10 + 7.99F) / 128.0F;
      var22[4 + var5 * 8] = (var9 + var13 - 1.0F) / 128.0F;
      var22[5 + var5 * 8] = (var10 + 7.99F) / 128.0F;
      var22[6 + var5 * 8] = (var9 + var13 - 1.0F) / 128.0F;
      var22[7 + var5 * 8] = var10 / 128.0F;
      int var19 = W.c(var6.Ay());
      if (var6.bqU() == aCN.a.CHROMA) {
         int var20 = (int)(var4 + this.azy);
         int var21 = (int)this.azz;
         var19 = W.getChromaColor(var6.brd(), var20, var21);
         if (var8) {
            var19 = (var19 & 16579836) >> 2 | var19 & 0xFF000000;
         }
      } else if (var6.bqU() == aCN.a.GRADIENT) {
         var19 = var6.Y(this.cIU, this.cIR - 1);
         if (var8) {
            var19 = (var19 & 16579836) >> 2 | var19 & 0xFF000000;
         }
      }

      float[] var23 = this.cIP;
      var23[0 + var5 * 16] = (var19 >> 16 & 0xFF) / 255.0F;
      var23[1 + var5 * 16] = (var19 >> 8 & 0xFF) / 255.0F;
      var23[2 + var5 * 16] = (var19 & 0xFF) / 255.0F;
      var23[3 + var5 * 16] = var7;
      var23[4 + var5 * 16] = (var19 >> 16 & 0xFF) / 255.0F;
      var23[5 + var5 * 16] = (var19 >> 8 & 0xFF) / 255.0F;
      var23[6 + var5 * 16] = (var19 & 0xFF) / 255.0F;
      var23[7 + var5 * 16] = var7;
      var23[8 + var5 * 16] = (var19 >> 16 & 0xFF) / 255.0F;
      var23[9 + var5 * 16] = (var19 >> 8 & 0xFF) / 255.0F;
      var23[10 + var5 * 16] = (var19 & 0xFF) / 255.0F;
      var23[11 + var5 * 16] = var7;
      var23[12 + var5 * 16] = (var19 >> 16 & 0xFF) / 255.0F;
      var23[13 + var5 * 16] = (var19 >> 8 & 0xFF) / 255.0F;
      var23[14 + var5 * 16] = (var19 & 0xFF) / 255.0F;
      var23[15 + var5 * 16] = var7;
      return var12;
   }

   public float[] PF() {
      return this.azF;
   }

   public float[] bCM() {
      return this.cIO;
   }

   public float[] bCN() {
      return this.cIP;
   }

   public String getString() {
      return this.cIN == null ? "" : this.cIN.ajo();
   }

   private static Xg<bV> QH() {
      return ab.b(new bW());
   }

   private static Xg<bV> QI() {
      return ab.b(new bX());
   }

   public class a {
      private final bd cIW;
      private final double aCe;
      private final double aCf;
      private final double y;
      private final int color;
      private final boolean shadow;

      a(bd var2, double var3, double var5, double var7, int var9, boolean var10) {
         this.cIW = var2;
         this.aCe = var3;
         this.aCf = var5;
         this.y = var7;
         this.color = var9;
         this.shadow = var10;
      }

      public void render() {
         int var1 = db.minecraft.UO().abU();
         db.iW.aeq();
         Wf var2 = db.ja;
         db.iW.aen();
         float var3 = (this.color >> 16 & 0xFF) / 255.0F;
         float var4 = (this.color >> 8 & 0xFF) / 255.0F;
         float var5 = (this.color & 0xFF) / 255.0F;
         float var6 = (this.color >> 24 & 0xFF) / 255.0F;
         switch (this.cIW) {
            case STRIKE_THROUGH:
               var1 /= 2;
               double var29 = bV.this.azI + (this.aCe + bV.this.azy) * bV.this.azG;
               double var30 = bV.this.azJ + (this.y + var1 - 1.0) * bV.this.azH;
               double var31 = bV.this.azI + (this.aCf + bV.this.azy) * bV.this.azG;
               double var32 = bV.this.azJ + (this.y + var1) * bV.this.azH;
               var2.a(7, Wf.a.POSITION_COLOR);
               var2.A(var29, var32, bV.this.azK).B(var3, var4, var5, var6).endVertex();
               var2.A(var31, var32, bV.this.azK).B(var3, var4, var5, var6).endVertex();
               var2.A(var31, var30, bV.this.azK).B(var3, var4, var5, var6).endVertex();
               var2.A(var29, var30, bV.this.azK).B(var3, var4, var5, var6).endVertex();
               var2.RH();
               break;
            case UNDERLINE:
               double var7 = bV.this.azI + (this.aCe + bV.this.azy - 1.0) * bV.this.azG;
               double var9 = bV.this.azJ + (this.y + var1 - 1.0) * bV.this.azH;
               double var11 = bV.this.azI + (this.aCf + bV.this.azy - 1.0) * bV.this.azG;
               double var13 = bV.this.azJ + (this.y + var1) * bV.this.azH;
               if (this.shadow) {
                  double var15 = bV.this.azI + (this.aCe + bV.this.azy) * bV.this.azG;
                  double var17 = bV.this.azJ + (this.y + var1) * bV.this.azH;
                  double var19 = bV.this.azI + (this.aCf + bV.this.azy) * bV.this.azG;
                  double var21 = bV.this.azJ + (this.y + var1 + 1.0) * bV.this.azH;
                  int var23 = (this.color & 16579836) >> 2 | this.color & 0xFF000000;
                  float var24 = (var23 >> 16 & 0xFF) / 255.0F;
                  float var25 = (var23 >> 8 & 0xFF) / 255.0F;
                  float var26 = (var23 & 0xFF) / 255.0F;
                  float var27 = (var23 >> 24 & 0xFF) / 255.0F;
                  var2.a(7, Wf.a.POSITION_COLOR);
                  var2.A(var15, var21, bV.this.azK).B(var24, var25, var26, var27).endVertex();
                  var2.A(var19, var21, bV.this.azK).B(var24, var25, var26, var27).endVertex();
                  var2.A(var19, var17, bV.this.azK).B(var24, var25, var26, var27).endVertex();
                  var2.A(var15, var17, bV.this.azK).B(var24, var25, var26, var27).endVertex();
                  var2.RH();
               }

               var2.a(7, Wf.a.POSITION_COLOR);
               var2.A(var7, var13, bV.this.azK).B(var3, var4, var5, var6).endVertex();
               var2.A(var11, var13, bV.this.azK).B(var3, var4, var5, var6).endVertex();
               var2.A(var11, var9, bV.this.azK).B(var3, var4, var5, var6).endVertex();
               var2.A(var7, var9, bV.this.azK).B(var3, var4, var5, var6).endVertex();
               var2.RH();
         }

         db.iW.aem();
      }
   }

   public static class b {
      private final String string;
      private final float aBW;
      private final float y;
      private final int color;
      private final float dK;
      private final float dL;
      private final float cIY;
      private final float cIZ;
      private final float cJa;
      private final boolean cHa;
      private final Matrix4f cIS;

      b(String var1, float var2, float var3, int var4, float var5, float var6, float var7, float var8, float var9, boolean var10, Matrix4f var11) {
         this.string = var1;
         this.aBW = var2;
         this.y = var3;
         this.color = var4;
         this.dK = var5;
         this.dL = var6;
         this.cIY = var7;
         this.cIZ = var8;
         this.cJa = var9;
         this.cHa = var10;
         this.cIS = var11;
      }

      public void render() {
         aF.glPushMatrix();
         if (!this.cHa) {
            aF.glTranslatef(this.cIY, this.cIZ, this.cJa);
            aF.glScalef(this.dK, this.dL, 1.0F);
         } else {
            if (db.getInstance().fr().is1_15AndUp() && !db.getInstance().fr().is1_20_6AndUp()) {
               aF.identity();
            }

            aF.multMatrix(this.cIS);
         }

         db.minecraft.UO().c(this.string, this.aBW, this.y, this.color, false);
         aF.glPopMatrix();
      }
   }
}
