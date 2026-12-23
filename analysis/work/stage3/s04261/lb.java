package net.badlion.a;
import mc.*;

class lb implements net.badlion.clientcommon.util.cx<String> {
   lb(kW var1, UD var2) {
      this.Dx = var1;
      this.Dz = var2;
   }

   public void av(String var1) {
      boolean var2 = this.Dz.Ws() || db.minecraft.VM().a(kW.qP(), this.Dz, var1);
      if (var2) {
         this.Dz.setName(var1);
         kW.b(this.Dx).a(kW.qP(), kW.qQ());
         this.Dx.qK();
      } else {
         db.getInstance().fJ().a(new aHI().a(aHH.a.ERROR).lM(LC.b("Data Packs")).lN(LC.b("Failed to rename the file")).byS());
      }
   }
}
