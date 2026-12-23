package net.badlion.a;
import mc.*;

import java.util.UUID;

class aBz implements Runnable {
   aBz(aBy var1, aBy.b var2, UUID var3, String var4) {
      this.crL = var1;
      this.crI = var2;
      this.crJ = var3;
      this.crK = var4;
   }

   @Override
   public void run() {
      aKv.a var1 = db.iS.bEd();
      if (var1 == null) {
         db.iS.a(var1 = new aKv.a());
      }

      var1.cKS.clear();

      for (UUID var3 : this.crI.data.guildMembers) {
         aKv.a.aR var4 = new aKv.a.aR(var3);
         var1.cKS.add(var4);
         if (this.crJ.equals(var3)) {
            var4.setUsername(this.crK);
         } else {
            db.getInstance().fH().LU().a(var3, (var1x, var2) -> db.jp.m(() -> var4.setUsername(var2)));
         }
      }
   }
}
