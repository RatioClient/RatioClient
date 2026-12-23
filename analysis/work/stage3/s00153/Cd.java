package net.badlion.a;
import mc.*;

import java.util.List;

class Cd implements At.a {
   Cd(BY var1, List var2) {
      this.aal = var1;
      this.aam = var2;
   }

   @Override
   public void onClick() {
      BY.b(this.aal);
      if (BY.c(this.aal) < 0) {
         BY.a(this.aal, BY.d(this.aal).size() - 1);
      }

      aCU var1 = (aCU)BY.d(this.aal).get(BY.c(this.aal));
      BY.a(this.aal, var1);
      zt var2 = BY.e(this.aal);
      zu var3 = (zu)this.aam.get(this.aam.size() - 1);
      var3.rE();
      this.aal.x(var3);
      this.aal.y(var2);
      var2.k(this.aal.ZF);
      this.aal.bm(true);
   }
}
