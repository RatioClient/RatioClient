package net.badlion.a;

import mc.XH;
import mc.afi;
import mc.alz;
import mc.awE;
import mc.awP;
import mc.cj;
import mc.*;
import mc.adm;
import mc.afh;
import mc.ave;
public class bI extends bff {
   private final ave minecraft = ave.A();

   public bI(adm var1, cj var2, cj var3, int var4) {
      super(var1, var2, var3, var4);
   }

   public alz p(cj var1) {
      awP var2 = awE.ckW;
      if (var2 == null) {
         return afi.a.Q();
      } else {
         XH var3 = var2.em();
         cj var4 = var1.a(var3.getX(), var3.getY(), var3.getZ());
         bdb var5 = this.minecraft.f;
         return !var5.d(var4) ? afi.a.Q() : super.p(var1);
      }
   }
}
