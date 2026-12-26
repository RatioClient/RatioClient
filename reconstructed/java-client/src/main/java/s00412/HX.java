package net.badlion.a;
import mc.*;


class HX implements net.badlion.clientcommon.util.cx<net.badlion.clientcommon.type.cosmetics.response.f> {







    final HW aka;
   private final aCX ajZ;
   HX(HW var1, aCX var2) {
      this.aka = var1;
      this.ajZ = var2;
   }

   public void update(net.badlion.clientcommon.type.cosmetics.response.f var1) {
      if (!var1.isSuccess()) {
         db.getInstance()
            .fJ()
            .a(new aHI().lM(LC.b("HD Skins")).lN(LC.b("An error occurred when attempting to delete this HD skin.")).a(aHH.a.ERROR).aC(5000L).byS());
      } else {
         this.ajZ.R(new HY(this));
      }
   }
}
