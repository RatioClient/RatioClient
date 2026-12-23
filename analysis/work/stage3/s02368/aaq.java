package net.badlion.a;
import mc.*;

class aaq implements At.a {
   aaq(aak var1) {
      this.aSX = var1;
   }

   @Override
   public void onClick() {
      Vg var1 = db.minecraft.UW().b(Vl.ENCHANTED_BOOK);
      Vg var2 = db.minecraft.UP().YD();
      if (!var2.isEmpty() && !this.aSX.stackHasEnabledCustomSetting(var2.kC().getItem())) {
         var1 = var2;
      }

      aeK var3 = new aeK(var1);
      aak.access$100(this.aSX).add(var3);
      yM var4 = db.getInstance().fI().r(nc.rb());
      if (var4 != null) {
         ((nc)var4).d(this.aSX);
      }
   }
}
