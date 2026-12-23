package net.badlion.a;
import mc.*;

import java.util.ArrayList;

class Hw implements At.a {
   Hw(Hv var1) {
      this.ajp = var1;
   }

   @Override
   public void onClick() {
      ArrayList var1 = new ArrayList();

      for (aIM.a var3 : Hv.a(this.ajp).screenshots) {
         db.jL.cBz.add(var3);
         var1.add(var3.screenshotKey);
      }

      db.getInstance().fI().a(new uK(var1), true);
   }
}
