package net.badlion.a;
import mc.*;

class xL implements At.a {
   xL(xG var1, aCN var2, aCN var3, IS var4, IR var5) {
      this.Sj = var1;
      this.Sm = var2;
      this.Sk = var3;
      this.Sg = var4;
      this.Si = var5;
   }

   @Override
   public void onClick() {
      if (this.Sm != null) {
         this.Sk.K(this.Sm);
      } else {
         this.Sk.setEnabled(false);
      }

      this.Sg.l(this.Si);
      this.Sj.yl();
   }
}
