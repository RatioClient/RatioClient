package net.badlion.a;
import mc.*;

import java.util.ArrayList;

class ot implements CY.a {
   ot(os var1) {
      this.HT = var1;
   }

   @Override
   public boolean onMove(Da var1, Da var2, CY var3) {
      afH var4 = db.getInstance().getActiveModProfile().getQuickPlay();
      ArrayList var5 = (ArrayList)var4.axM();
      int var6 = os.a(this.HT).c(var1);
      or var7 = (or)var1.BP();
      if (var7.tq() == null) {
         return false;
      } else {
         int var8 = var5.indexOf(var7.tq());
         afK var9 = (afK)var5.get(var6);
         var5.set(var6, var7.tq());
         var5.set(var8, var9);
         var4.a(var5);
         db.getInstance().getModProfileManager().aoe();
         return true;
      }
   }
}
