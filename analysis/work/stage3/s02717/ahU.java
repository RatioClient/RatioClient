package net.badlion.a;
import mc.*;

public abstract class ahU {
   private static float bfV = 0.0F;
   private static float bfW = 70.0F;
   protected ahX bfX;
   protected long tL;
   private boolean bfY = false;
   private boolean bfZ = false;

   protected abstract void aBB();

   protected abstract void endUpdate();

   protected abstract void P(float var1, float var2);

   protected abstract void Q(float var1, float var2);

   protected abstract void R(float var1, float var2);

   protected abstract void S(float var1, float var2);

   protected abstract void T(float var1, float var2);

   protected abstract void U(float var1, float var2);

   public static float aBC() {
      return bfV;
   }

   public static void cS(float var0) {
      bfV = var0;
   }

   public static void aBD() {
      bfV = 0.0F;
   }

   public static float aBE() {
      return bfW;
   }

   public static void cT(float var0) {
      bfW = var0;
   }

   public static void aBF() {
      bfW = 0.0F;
   }

   public ahU(ahX var1) {
      this.bfX = var1;
   }

   public void aBG() {
      WC var1 = db.minecraft.getGameSettings();
      boolean var2 = var1.agG().ahW();
      boolean var3 = var1.agH().ahW();
      boolean var4 = var1.agI().ahW();
      boolean var5 = var1.agJ().ahW();
      boolean var6 = var1.agK().ahW();
      boolean var7 = var1.agL().ahW();
      yQ var8 = db.getInstance().fI();
      if (var8.Ab() != null) {
         if (var2) {
            var1.agG().setPressed(false);
         } else if (var3) {
            var1.agH().setPressed(false);
         } else if (var4) {
            var1.agI().setPressed(false);
         } else if (var5) {
            var1.agJ().setPressed(false);
         } else if (var6) {
            var1.agK().setPressed(false);
         } else if (var7) {
            var1.agL().setPressed(false);
         }
      } else {
         UI var9 = db.minecraft.Vj();
         if (var7 && !var9.lb()) {
            UP var10 = db.minecraft.UP();
            var10.x(var9.lO(), var9.lP(), var9.lQ());
            db.minecraft.d(var10);
         }

         this.aBB();
         float var12 = db.minecraft.UP().WH();
         float var11 = db.minecraft.UP().WG();
         if (var2 != var4) {
            if (var2) {
               this.P(var12, var11);
            } else {
               this.Q(var12, var11);
            }
         }

         if (var3 != var5) {
            if (var5) {
               this.R(var12, var11);
            } else {
               this.S(var12, var11);
            }
         }

         if (var6 != var7) {
            if (var6) {
               this.T(var12, var11);
            } else {
               this.U(var12, var11);
            }
         }

         this.endUpdate();
         this.aBI();
         this.tL = System.currentTimeMillis();
      }
   }

   public ahX aBH() {
      return this.bfX;
   }

   public void eY(boolean var1) {
      this.bfY = var1;
   }

   public void eZ(boolean var1) {
      this.bfZ = var1;
   }

   private void aBI() {
      if (this.bfY != this.bfZ) {
         long var1 = System.currentTimeMillis() - this.tL;
         double var3 = Math.min(1.0, var1 / 1000.0);
         if (this.bfY) {
            if (net.badlion.clientcommon.util.aP.bBE()) {
               bfV = (float)(bfV + 80.0 * var3);
            } else {
               bfV = (float)(bfV + 16.0 * var3);
            }
         }

         if (this.bfZ) {
            if (net.badlion.clientcommon.util.aP.bBE()) {
               bfV = (float)(bfV - 80.0 * var3);
            } else {
               bfV = (float)(bfV - 16.0 * var3);
            }
         }
      }
   }

   public void tick() {
      boolean var1 = db.minecraft.getGameSettings().agR().ahW();
      if (var1) {
         this.bfX.dO();
      }
   }

   public void disable() {
   }

   public static void aBJ() {
      if (aBK()) {
         db.iW.A(bfV, 0.0F, 0.0F, 1.0F);
         net.badlion.clientcommon.util.aF.glRotatef(bfV, 0.0F, 0.0F, 1.0F, false);
      }
   }

   public static boolean aBK() {
      if (!db.getInstance().fC().ayv()) {
         return false;
      } else {
         if (bfV != 0.0F) {
            ahX var0 = db.getInstance().fC().wr().aBL();
            if (var0 != null && !var0.dK()) {
               return true;
            }
         }

         return false;
      }
   }

   public static void cU(float var0) {
      afR var1 = db.getInstance().fC();
      ahU var2 = var1.wr().aBO();
      if (var2 instanceof ahZ) {
         ((ahZ)var2).cV(var0);
      }
   }

   public static float lY() {
      afR var0 = db.getInstance().fC();
      agB var1 = db.getInstance().getWrapper().getActiveModProfile().getReplay().azn();
      if (var0.ayt().ayU() && !var1.bdQ) {
         var1.bdQ = true;
      }

      return var1.lY();
   }

   public static int aAi() {
      agB var0 = db.getInstance().getWrapper().getActiveModProfile().getReplay().azn();
      return var0.aAi();
   }
}
