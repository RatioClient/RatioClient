package net.badlion.a;

import mc.adm;
import mc.bfr;
import mc.cj;
import mc.*;
import mc.adf;
import mc.avd;


public class bT extends bS {
   private final int gF = avd.a(1);

   public bT(adm var1, bfr var2, cj var3, int var4) {
      super(var1, var2, var3, var4);
   }

   public int a(adf var1, bhq var2) {
      return !var2.b(var1) ? this.gF : -1;
   }

   @Override
   public void a() {
      super.a();
      avd.b(this.gF);
   }
}
