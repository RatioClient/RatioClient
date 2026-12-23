package net.badlion.a;
import mc.*;

class Cn implements net.badlion.clientcommon.util.cx<Integer> {
   Cn(Ck var1) {
      this.aax = var1;
   }

   public void b(Integer var1) {
      int var2 = 0;

      for (Ci var4 : Ck.c(this.aax)) {
         var4.bv(var2 == var1);
         var2++;
      }
   }
}
