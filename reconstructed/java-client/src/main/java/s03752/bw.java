package net.badlion.a;
import mc.*;
import mc.adm;
import mc.als;
import mc.pr;
import mc.alz;
import mc.cj;
import mc.cq;
import mc.wn;


class bw implements bi {
   private final bk fI;
   bw(bk var1) {
      this.fI = var1;
   }

   @Override
   public boolean a(alz var1, wn var2, cj var3, adm var4) {
      cq var5 = bY.b(var1, "facing");
      return var5 == als.a(var4, var3, (pr)var2);
   }
}
