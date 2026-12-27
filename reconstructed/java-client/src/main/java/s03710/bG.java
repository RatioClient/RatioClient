package net.badlion.a;

import mc.adm;
import mc.bfr;
import mc.cj;
import mc.*;
class bG implements bR {
   private final bF gs;
   bG(bF var1) {
      this.gs = var1;
   }

   public bht a(adm var1, bfr var2, cj var3, int var4) {
      return new bV(var1, var2, var3, var4);
   }

   @Override
   public bS b(adm var1, bfr var2, cj var3, int var4) {
      return new bS(var1, var2, var3, var4);
   }
}
