package net.badlion.a;
import mc.*;

class aut implements net.badlion.clientcommon.util.cx<String> {
   aut(auq var1, auv var2, String var3, String[] var4, Enum[] var5) {
      this.chL = var1;
      this.chM = var2;
      this.chN = var3;
      this.chO = var4;
      this.chP = var5;
   }

   public void av(String var1) {
      this.chM.gE(var1.equals(this.chN));
      if (!this.chM.biF()) {
         int var2 = 0;

         for (String var6 : this.chO) {
            if (var1.equals(var6)) {
               this.chM.b(this.chP[var2]);
               break;
            }

            var2++;
         }
      }
   }
}
