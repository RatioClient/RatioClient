package net.badlion.a;
import mc.*;

class ti implements net.badlion.clientcommon.util.cx<String> {
   ti(sZ var1) {
      this.NY = var1;
   }

   public void av(String var1) {
      try {
         Integer var2 = Integer.valueOf(var1);
         sZ.a(this.NY).azD().setValue(var2);
      } catch (NumberFormatException var3) {
      }
   }
}
