package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.UUID;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LH {
   private static final Logger LOGGER = LogManager.getLogger(LH.class);
   private static final boolean asy = db.getInstance().fr().is1_17AndUp();
   private static float[] asz;
   private static int asA;
   private static UUID asB;
   private static float asC;
   private static boolean asD;

   public static void bC(float var0) {
      asC = var0;
      asD = true;
   }

   public static void Mo() {
      asC = 1.0F;
      asD = false;
   }

   public static int a(float[] var0, int var1, float var2, float var3, float var4, float var5, float var6, aCL var7) {
      asz = var0;
      asA = var1;
      a(var2, var3, var4, var5, var6, var7);
      asz = null;
      return asA;
   }

   public static void a(UUID var0, int var1, int var2, int var3, int var4) {
      if (db.getInstance().getWrapper().getActiveModProfile().getNameTags().awP()) {
         if (var0 == null) {
            var0 = asB;
         }

         List var5 = db.getInstance().eY().a(var0, aNH.INSIDER_NAMETAG_BORDER);
         if (var5 != null && var5.size() != 0) {
            aCU var6 = (aCU)var5.get(0);
            if (var6 != null && var6.isActive()) {
               db.iW.dg(7425);
               a(var1, var2, var3, var4, ((aCU)var5.get(0)).brz());
               db.iW.dg(7424);
            }
         }
      }
   }

   public static void a(int var0, int var1, int var2, int var3, aCL var4) {
      if (var4 != null) {
         var4.hK((var1 + var3 - var0 - var2) * 2);
         db.iW.aen();
         if (var4.bqO() == aCL.a.GRADIENT) {
            db.iW.dg(7425);
         }

         Wf var5 = db.ja;
         var5.a(7, asy ? Wf.a.POSITION_COLOR_FOG : Wf.a.POSITION_COLOR);
         a(var0, var1, var2, var3, 1.0F, var4);
         var5.RH();
         if (var4.bqO() == aCL.a.GRADIENT) {
            db.iW.dg(7424);
         }
      }
   }

   private static void a(float var0, float var1, float var2, float var3, float var4, aCL var5) {
      if (db.getInstance().getWrapper().getActiveModProfile().getNameTags().awP()) {
         LH.b var6 = new LH.b(var5);
         if (var5.bqO() != aCL.a.MOD_COLOR) {
            int var7 = var5.bqJ();
            float var8 = var5.bqK();
            if (var5.bqR() == aCL.b.DIAGONAL) {
               var6.bC(var7);
               var6.asH = var8;
               a(var0 - 1.0F, var2 - 1.0F, var1 - var0 + 1.0F, var4, LH.a.RIGHT, var6);
               a(var1 + 0.0F, var2 - 1.0F, var3 - var2 + 1.0F, var4, LH.a.DOWN, var6);
               var6.bC(var7);
               var6.asH = var8;
               a(var0 - 1.0F, var2 + 0.0F, var3 - var2 + 1.0F, var4, LH.a.DOWN, var6);
               a(var0 + 0.0F, var3 + 0.0F, var1 - var0 + 1.0F, var4, LH.a.RIGHT, var6);
            } else {
               var6.bC(var7);
               var6.asH = var8;
               a(var0 - 1.0F, var2 - 1.0F, var1 - var0 + 1.0F, var4, LH.a.RIGHT, var6);
               a(var1 + 0.0F, var2 - 1.0F, var3 - var2 + 1.0F, var4, LH.a.DOWN, var6);
               a(var1 + 1.0F, var3 + 0.0F, var1 - var0 + 1.0F, var4, LH.a.LEFT, var6);
               a(var0 - 1.0F, var3 + 1.0F, var3 - var2 + 1.0F, var4, LH.a.UP, var6);
            }
         } else {
            aCN var9 = var6.getColor();
            a(var0 - 1.0F, var2 - 1.0F, var1 + 0.0F, var2 - 1.0F, var4, LH.a.UP, var9, var9);
            a(var0 + 0.0F, var3 + 0.0F, var1 + 1.0F, var3 + 0.0F, var4, LH.a.UP, var9, var9);
            a(var0 - 1.0F, var2 + 0.0F, var0 - 1.0F, var3 + 1.0F, var4, LH.a.UP, var9, var9);
            a(var1 + 0.0F, var2 - 1.0F, var1 + 0.0F, var3 + 0.0F, var4, LH.a.UP, var9, var9);
         }
      }
   }

   private static void a(float var0, float var1, float var2, float var3, LH.a var4, LH.b var5) {
      float var6 = var0;
      float var7 = var1;
      float var8 = var5.asF.bqP();
      boolean var9 = true;

      while (var9) {
         if (var5.asH <= 0.0F) {
            var5.asH = var8;
            var5.Mr();
         }

         float var10 = var6 + var4.dx * var5.asH;
         float var11 = var7 + var4.dy * var5.asH;
         var2 -= var5.asH;
         var5.asH = var8;
         if (var2 < 0.0F) {
            var5.asH = -var2;
            var10 += var4.dx * var2;
            var11 += var4.dy * var2;
            var9 = false;
         }

         aCN var12 = var5.asF.bqO() == aCL.a.GRADIENT ? var5.Mq() : var5.getColor();
         a(var6, var7, var10, var11, var3, var4, var5.getColor(), var12);
         if (var9) {
            var5.Mr();
         }

         var6 = var10;
         var7 = var11;
      }

      if (var5.asF.bqO() == aCL.a.GRADIENT) {
         var5.Mr();
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void a(float var0, float var1, float var2, float var3, float var4, LH.a var5, aCN var6, aCN var7) {
      if (var2 < var0) {
         float var8 = var0;
         var0 = var2;
         var2 = var8;
      }

      if (var3 < var1) {
         float var17 = var1;
         var1 = var3;
         var3 = var17;
      }

      if (var0 == var2) {
         var2++;
      } else {
         var3++;
      }

      float var18 = var0 * var4;
      float var9 = var1 * var4;
      float var10 = var2 * var4;
      float var11 = var3 * var4;
      aCN var12;
      aCN var13;
      aCN var14;
      aCN var15;
      switch (var5) {
         case RIGHT:
            var14 = var7;
            var12 = var7;
            var15 = var6;
            var13 = var6;
            break;
         case DOWN:
            var13 = var7;
            var12 = var7;
            var15 = var6;
            var14 = var6;
            break;
         case LEFT:
            var15 = var7;
            var13 = var7;
            var14 = var6;
            var12 = var6;
            break;
         default:
            var15 = var7;
            var14 = var7;
            var13 = var6;
            var12 = var6;
      }

      int var16 = 0;
      var16 = a(var16, var18, var9, var12.Z(var0, var1));
      var16 = a(var16, var18, var11, var14.Z(var0, var3));
      var16 = a(var16, var10, var11, var15.Z(var2, var3));
      var16 = a(var16, var10, var9, var13.Z(var2, var1));
      asA++;
   }

   private static int a(int var0, float var1, float var2, int var3) {
      float var4 = net.badlion.clientcommon.util.W.getRed(var3) / 255.0F;
      float var5 = net.badlion.clientcommon.util.W.getGreen(var3) / 255.0F;
      float var6 = net.badlion.clientcommon.util.W.getBlue(var3) / 255.0F;
      float var7 = net.badlion.clientcommon.util.W.getAlpha(var3) / 255.0F;
      if (asD) {
         var7 = asC;
      }

      return a(var0, var1, var2, var4, var5, var6, var7);
   }

   private static int a(int var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      if (asz != null) {
         try {
            asz[var0++ + asA * 28] = var1;
            asz[var0++ + asA * 28] = var2;
            asz[var0++ + asA * 28] = 0.0F;
            asz[var0++ + asA * 28] = 0.0F;
            asz[var0++ + asA * 28] = -0.5F;
            asz[var0++ + asA * 28] = -0.5F;
            int var7 = (int)(var3 * 255.0F);
            int var8 = (int)(var4 * 255.0F);
            int var9 = (int)(var5 * 255.0F);
            int var10 = (int)(var6 * 255.0F);
            int var11 = var10 << 24 | var9 << 16 | var8 << 8 | var7;
            asz[var0++ + asA * 28] = Float.intBitsToFloat(var11);
         } catch (Exception var12) {
            LOGGER.error("Nametag border index out of bounds: " + (var0++ + asA * 40) + "/" + asz.length);
         }
      } else {
         db.ja.A(var1, var2, 0.0).B(var3, var4, var5, var6).endVertex();
      }

      return var0;
   }

   public static void f(UUID var0) {
      asB = var0;
   }

   public static boolean g(UUID var0) {
      if (var0 == null) {
         return false;
      } else {
         List var1 = db.getInstance().eY().a(var0, aNH.INSIDER_NAMETAG_BORDER);
         return var1 != null && !var1.isEmpty();
      }
   }

   public static UUID Mp() {
      return asB;
   }

   private static enum a {
      UP(0, -1),
      DOWN(0, 1),
      LEFT(-1, 0),
      RIGHT(1, 0);

      public final int dx;
      public final int dy;

      private a(int var3, int var4) {
         this.dx = var3;
         this.dy = var4;
      }
   }

   private static class b {
      public final aCL asF;
      private int currentIndex;
      private int asG;
      public float asH;

      public b(aCL var1) {
         this.asF = var1;
      }

      public aCN getColor() {
         return this.asF.bqQ().get(this.currentIndex);
      }

      public aCN Mq() {
         return this.asF.bqQ().get(this.asG);
      }

      public void bC(int var1) {
         int var2 = this.asF.bqQ().size();
         this.currentIndex = var1;
         this.asG = (var2 + var1 - 1) % var2;
      }

      public void Mr() {
         this.asG = this.currentIndex;
         this.currentIndex = (this.currentIndex + 1) % this.asF.bqQ().size();
      }
   }
}
