package net.badlion.a;
import mc.*;

class nD implements net.badlion.clientcommon.util.cx<String> {
   nD(nB var1) {
      this.Hi = var1;
   }

   public void av(String var1) {
      if (!var1.isEmpty() && (nB.a(this.Hi) == null || !nB.a(this.Hi).equalsIgnoreCase(var1))) {
         nB.a(this.Hi, var1);
      }
   }
}
