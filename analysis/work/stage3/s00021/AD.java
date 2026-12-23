package net.badlion.a;
import mc.*;

class AD implements net.badlion.clientcommon.util.co<aCN> {
   AD(AC var1) {
      this.YC = var1;
   }

   public aCN rH() {
      gM var1 = this.YC.CF.nv();
      aCN var2 = var1.getColor();
      if (var2 == null || Ae.DEFAULT_COLOR.equals(var2)) {
         var2 = new aCN();
      }

      aCN var3 = var1.oh();
      return var3 != null ? new aCN().K(var2).c(var3, this.YC.Yv.bHo()) : var2;
   }
}
