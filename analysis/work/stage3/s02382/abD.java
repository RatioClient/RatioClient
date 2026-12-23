package net.badlion.a;
import mc.*;

class abD implements At.a {
   abD(abB var1, abq.a var2) {
      this.aUV = var1;
      this.aUU = var2;
   }

   @Override
   public void onClick() {
      Vg var1 = db.minecraft.UP().YD();
      if (!var1.isEmpty()) {
         Ve var2 = var1.kC();
         if (var2 != null && var2.aap() != 0) {
            this.aUU.fp(abq.a(this.aUV.aUT, var1));
            this.aUV.aUT.refreshSettingsPage();
         }
      }
   }
}
