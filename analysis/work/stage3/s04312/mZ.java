package net.badlion.a;
import mc.*;

class mZ implements At.a {
   mZ(mW var1, Ys var2) {
      this.Gj = var1;
      this.FL = var2;
   }

   @Override
   public void onClick() {
      if (this.FL.isShouldUseSettingsCategorySquares() && !this.FL.getCurrentCategoryShown().isEmpty()) {
         this.FL.setCurrentCategoryShown("");
         this.Gj.d(this.FL);
      } else {
         ayS var1 = this.FL.getSection();
         if (this.FL.getSection() != null) {
            this.Gj.a(var1);
         } else {
            this.Gj.ah(true);
         }
      }
   }
}
