package net.badlion.a;
import mc.*;

class tj implements net.badlion.clientcommon.util.cx<String> {
   tj(sZ var1) {
      this.NY = var1;
   }

   public void av(String var1) {
      try {
         Integer var2 = Integer.valueOf(var1);
         sZ.a(this.NY).azC().setValue(var2);
      } catch (NumberFormatException var3) {
      }
   }
}
