package net.badlion.clientcommon.util;
import mc.*;

class d implements Runnable {
   d(net.badlion.clientcommon.util.b var1, String var2, String var3, cx var4) {
      this.cCk = var1;
      this.RU = var2;
      this.cCl = var3;
      this.Cd = var4;
   }

   @Override
   public void run() {
      this.cCk.a(this.RU, this.cCl, this.Cd);
   }
}
