package net.badlion.a;
import mc.*;

import java.util.HashSet;

class Cc implements At.a {
   Cc(BY var1) {
      this.aal = var1;
   }

   @Override
   public void onClick() {
      String var1 = BY.a(this.aal).brJ();
      HashSet var2 = db.getInstance().fu().hi();
      HashSet var3 = db.getInstance().fu().hj();
      if (var3.contains(var1)) {
         var3.remove(var1);
         var2.remove(BY.a(this.aal).getName());
      } else {
         var3.add(var1);
         var2.add(BY.a(this.aal).getName());
      }

      this.aal.ZH = !this.aal.ZH;
      this.aal.ZF.pS();
      db.getInstance().fB();
   }
}
