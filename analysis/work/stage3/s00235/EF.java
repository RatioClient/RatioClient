package net.badlion.a;
import mc.*;

class EF implements net.badlion.clientcommon.util.cx<String> {
   EF(EE var1, net.badlion.clientcommon.util.cx var2) {
      this.aeV = var1;
      this.aeU = var2;
   }

   public void av(String var1) {
      if (var1.length() > 0) {
         try {
            float var2 = Float.parseFloat(var1);
            if (var2 < EE.a(this.aeV)) {
               var2 = EE.a(this.aeV);
               EE.b(this.aeV).cf(String.valueOf(var2));
            }

            if (var2 > EE.c(this.aeV)) {
               var2 = EE.c(this.aeV);
               EE.b(this.aeV).cf(String.valueOf(var2));
            }

            this.aeU.update(String.valueOf(var2));
         } catch (NumberFormatException var3) {
         }
      }
   }
}
