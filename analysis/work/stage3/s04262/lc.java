package net.badlion.a;
import mc.*;

class lc implements net.badlion.clientcommon.util.cx<Boolean> {
   lc(kW var1, UD var2) {
      this.Dx = var1;
      this.Dz = var2;
   }

   public void f(Boolean var1) {
      if (var1) {
         boolean var2 = this.Dz.Ws() || db.minecraft.VM().b(kW.qP(), this.Dz);
         if (var2) {
            UD var3 = this.Dz.Wo();
            if (var3 == null) {
               kW.qQ().remove(this.Dz);
            } else {
               var3.getChildren().remove(this.Dz);
            }

            kW.b(this.Dx).a(kW.qP(), kW.qQ());
            this.Dx.qK();
         }
      }
   }
}
