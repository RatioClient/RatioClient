package net.badlion.a;
import mc.*;


import java.util.ArrayList;
import java.util.List;

class aax implements At.a {
   private final aas aTf;
   aax(aas var1) {
      this.aTf = var1;
   }

   @Override
   public void onClick() {
      aas.eC(!aas.apr());
      List var1 = aas.aps();
      if (var1.isEmpty()) {
         for (String var3 : (Iterable<String>) aas.apt()) {
            aas.aps().add(new aas.b(var3, null));
         }
      } else {
         aas.eD(true);

         for (aas.b var6 : (Iterable<aas.b>)(new ArrayList(var1))) {
            aas.aps().remove(var6);
         }

         aas.eD(false);
      }

      yM var5 = db.getInstance().fI().r(nc.rb());
      if (var5 != null) {
         ((nc)var5).d(this.aTf);
      }
   }
}
