package net.badlion.a;
import mc.*;

class mD implements At.a {
   mD(mx var1, String var2) {
      this.FK = var1;
      this.FN = var2;
   }

   @Override
   public void onClick() {
      Yq var1 = this.FK.GA;
      boolean var2 = var1 != null;
      if (var2) {
         Ys var3 = (Ys)var1;
         if (var3.isShouldUseSettingsCategorySquares()) {
            var3.setCurrentCategoryShown(this.FN);
            this.FK.d(var1);
            return;
         }
      }

      this.FK.aT(this.FN);
   }
}
