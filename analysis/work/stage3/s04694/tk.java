package net.badlion.a;
import mc.*;

class tk implements net.badlion.clientcommon.util.cx<String> {
   tk(sZ var1) {
      this.NY = var1;
   }

   public void av(String var1) {
      try {
         Integer var2 = Integer.valueOf(var1);
         sZ.a(this.NY).azE().setValue(var2);
      } catch (NumberFormatException var3) {
      }
   }
}
