package net.badlion.a;
import mc.*;

class ate implements net.badlion.clientcommon.util.cx<String> {
   ate(atd var1) {
      this.bYw = var1;
   }

   public void av(String var1) {
      if (!var1.isEmpty()) {
         try {
            int var2 = Integer.parseInt(var1);
            if (var2 <= 0) {
               return;
            }

            this.bYw.bYs.gP(var2);
         } catch (NumberFormatException var3) {
         }
      }
   }
}
