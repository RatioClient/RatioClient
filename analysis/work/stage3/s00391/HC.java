package net.badlion.a;
import mc.*;

import java.util.HashSet;

class HC implements At.a {
   HC(HB var1, uT var2) {
      this.ajx = var1;
      this.ajw = var2;
   }

   @Override
   public void onClick() {
      String var1 = HB.a(this.ajx).aix();
      HashSet var2 = db.getInstance().fu().hf();
      if (!var2.remove(var1)) {
         var2.add(var1);
      }

      db.getInstance().fB();
      this.ajw.xf();
   }
}
