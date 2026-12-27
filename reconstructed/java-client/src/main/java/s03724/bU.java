package net.badlion.a;

import mc.adm;
import mc.bfr;
import mc.cj;
import mc.*;
public class bU extends bhs {
   public bU(adm var1, bfr var2, cj var3, int var4) {
      super(var1, var2, var3, var4);
   }

   public void b(float var1, float var2, float var3, bhn var4) {
      var4.f().lock();

      try {
         if (var4.a() == bhn.a.b) {
            cj var5 = this.j();
            ce var6 = (ce)((bht)this).d;
            if (var5.n() < 0 || var5.p() < 0 || var5.n() >= var6.eh().getWidth() || var5.p() >= var6.eh().getLength()) {
               bhx var7 = new bhx();
               var7.a(true);
               bhq var8 = new bhq();
               var8.a(var7);
               var4.a(var8);
               return;
            }
         }
      } finally {
         var4.f().unlock();
      }

      super.b(var1, var2, var3, var4);
   }

   protected bff createRegionRenderCache(adm var1, cj var2, cj var3, int var4) {
      return new bI(var1, var2, var3, var4);
   }
}
