package net.badlion.a;
import mc.*;

class YU implements net.badlion.clientcommon.util.cx<Boolean> {
   YU(YS var1, Zl var2) {
      this.aSi = var1;
      this.aSh = var2;
   }

   public void f(Boolean var1) {
      YS.aoz().update(var1);
      net.badlion.clientcommon.util.cx var2 = this.aSh.aoO();
      if (var2 != null) {
         var2.update(var1);
      }
   }
}
