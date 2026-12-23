package net.badlion.a;
import mc.*;

class auN implements At.a {
   auN(auK var1, auV var2, EI var3) {
      this.cig = var1;
      this.cif = var2;
      this.cih = var3;
   }

   @Override
   public void onClick() {
      Vg var1 = db.minecraft.UP().YD();
      if (!var1.isEmpty()) {
         String var2 = var1.aaF().replace("minecraft:", "");
         this.cif.x(var1);
         this.cif.kS("ShowItem-" + var2 + "-" + this.cif.getID());
         this.cif.setName(var1.getDisplayName());
         this.cif.gG(net.badlion.clientcommon.util.aW.mv(var1.aaF()));
         if (!db.getInstance().fr().is1_12AndUp()) {
            this.cif.hl(var1.aaI());
            this.cih.ck("" + var1.aaI());
         }
      }
   }
}
