package net.badlion.a;
import mc.*;

public class amY {
   private final UI bzA;
   private double sc = 0.0;
   private double bzB = 0.0;
   private int brJ = 0;

   public amY(UI var1) {
      this.bzA = var1;
   }

   public boolean F(UI var1) {
      if (Math.abs(var1.lO() - this.bzA.lO()) + Math.abs(var1.lQ() - this.bzA.lQ()) > 4.0) {
         return false;
      } else {
         this.sc = this.sc + (var1.lO() - this.bzA.lO());
         this.bzB = this.bzB + (var1.lQ() - this.bzA.lQ());
         this.brJ++;
         return true;
      }
   }

   public void cM(float var1) {
      if (!db.getInstance().getActiveModProfile().getSkyblockAddons().showKuudraSupplyWaypoints.isFalse()) {
         double var2 = this.brJ > 0 ? this.brJ : 1.0;
         double var4 = this.bzA.bV(var1) + this.sc / var2;
         double var6 = this.bzA.bX(var1) + this.bzB / var2;
         net.badlion.clientcommon.util.ci.a(var4, 0.0, var6, new aCN(0.0F, 1.0F, 0.0F, 1.0F), true, var1);
      }
   }
}
