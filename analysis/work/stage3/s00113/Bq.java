package net.badlion.a;
import mc.*;

import java.util.HashSet;

class Bq implements At.a {
   Bq(Bk var1) {
      this.ZI = var1;
   }

   @Override
   public void onClick() {
      String var1 = this.ZI.Cf.brJ();
      HashSet var2 = db.getInstance().fu().hi();
      HashSet var3 = db.getInstance().fu().hj();
      if (var3.contains(var1)) {
         var3.remove(var1);
         var2.remove(this.ZI.Cf.getName());
      } else {
         var3.add(var1);
         var2.add(this.ZI.Cf.getName());
      }

      this.ZI.ZH = !this.ZI.ZH;
      this.ZI.ZF.pS();
      db.getInstance().fB();
   }
}
