package net.badlion.a;
import mc.*;

import java.util.HashSet;

class BD implements At.a {
   BD(Bz var1) {
      this.ZY = var1;
   }

   @Override
   public void onClick() {
      String var1 = this.ZY.Cf.brJ();
      HashSet var2 = db.getInstance().fu().hi();
      HashSet var3 = db.getInstance().fu().hj();
      if (var3.contains(var1)) {
         var3.remove(var1);
         var2.remove(this.ZY.Cf.getName());
      } else {
         var3.add(var1);
         var2.add(this.ZY.Cf.getName());
      }

      this.ZY.ZH = !this.ZY.ZH;
      this.ZY.ZF.pS();
      db.getInstance().fB();
   }
}
