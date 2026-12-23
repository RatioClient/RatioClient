package net.badlion.a;
import mc.*;

class mX implements At.a {
   mX(mW var1, String var2) {
      this.Gj = var1;
      this.FN = var2;
   }

   @Override
   public void onClick() {
      Yq var1 = this.Gj.GA;
      boolean var2 = var1 != null;
      if (var2) {
         Ys var3 = (Ys)var1;
         if (var3.isShouldUseSettingsCategorySquares()) {
            var3.setCurrentCategoryShown(this.FN);
            this.Gj.d(var1);
            return;
         }
      }

      this.Gj.aT(this.FN);
   }
}
