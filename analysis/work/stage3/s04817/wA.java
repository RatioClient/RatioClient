package net.badlion.a;
import mc.*;

class wA implements net.badlion.clientcommon.util.cx<String> {
   wA(wz var1) {
      this.Rp = var1;
   }

   public void av(String var1) {
      if (var1.isEmpty()) {
         if (this.Rp.Rm) {
            this.Rp.xv();
         }
      } else {
         this.Rp.bw(var1);
      }
   }
}
