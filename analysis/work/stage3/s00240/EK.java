package net.badlion.a;
import mc.*;

class EK implements net.badlion.clientcommon.util.cx<String> {
   EK(EJ var1, net.badlion.clientcommon.util.cx var2) {
      this.afb = var1;
      this.aeU = var2;
   }

   public void av(String var1) {
      if (var1.length() > 0) {
         try {
            int var2 = Integer.parseInt(var1);
            if (EJ.a(this.afb) != null && var2 < EJ.a(this.afb)) {
               return;
            }

            if (EJ.b(this.afb) != null && var2 > EJ.b(this.afb)) {
               return;
            }

            if (this.aeU != null) {
               this.aeU.update(var2);
            }
         } catch (NumberFormatException var3) {
         }
      }
   }
}
