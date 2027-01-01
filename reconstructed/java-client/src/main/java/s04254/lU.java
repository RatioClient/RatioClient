package net.badlion.a;
import mc.*;


import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

final class lU implements Runnable {
   private final List Ee;
   private final List Ef;
   private final List Eg;
   private final IR Eh;
   lU(List var1, List var2, List var3, IR var4) {
      this.Ee = var1;
      this.Ef = var2;
      this.Eg = var3;
      this.Eh = var4;
   }

   @Override
   public void run() {
      for (lQ.c var2 : (Iterable<lQ.c>) this.Ee) {
         this.Ef.add(var2.qV());
      }

      for (Yq var14 : (Iterable<Yq>) this.Eg) {
         Map var3 = var14.getSettings(this.Eh, 900.0F);
         this.Ef.add(new El(var14.getDisplayName(), null, var14, false));
         this.Ef.add(new El(var14.getDescription(), null, var14, false));

         for (Map var5 : (Iterable<Map>) var3.values()) {
            for (Entry var7 : (Iterable<Entry>) var5.entrySet()) {
               if (var7.getKey() instanceof zV.b) {
                  String[] var15 = ((zV.b)var7.getKey()).BS().split(zV.Xn);

                  for (String var12 : var15) {
                     this.Ef.add(new El(var12, null, var14, true));
                  }
               } else {
                  String[] var8 = ((String)var7.getValue()).split(zV.Xn);
                  this.Ef.add(new El(var8[0], var8.length > 1 ? var8[1] : null, var14, true));
               }
            }
         }
      }
   }
}
