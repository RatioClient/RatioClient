package net.badlion.a;
import mc.*;


class HW implements net.badlion.clientcommon.util.cx<Boolean> {





    final HV ajY;
   HW(HV var1) {
      this.ajY = var1;
   }

   public void update(Boolean var1) {
      if (var1) {
         aCX var2 = db.getInstance().eY();
         aAi var3 = HT.c(this.ajY.ajX);
         aCU var4 = new aCU(var3.getId(), aNH.HD_SKIN, null);
         var2.a(var4, new HX(this, var2), true);
      }
   }
}
