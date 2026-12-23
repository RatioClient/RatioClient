package net.badlion.a;
import mc.*;

class Hb implements net.badlion.clientcommon.util.cx<Boolean> {
   Hb(GU var1) {
      this.aiJ = var1;
   }

   public void f(Boolean var1) {
      if (var1) {
         db.getInstance().fJ().a(new aHI().lM(LC.b("Mod Profile Delete")).lN(LC.b("Deleting mod profile...")).a(aHH.a.INFO).byS());
         db.getInstance().fU().L(GU.e(this.aiJ).anH());
      }
   }
}
