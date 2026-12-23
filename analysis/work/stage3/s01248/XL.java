package net.badlion.a;
import mc.*;

class XL implements Runnable {
   XL(XK var1, String var2, String var3) {
      this.aPL = var1;
      this.Lf = var2;
      this.Bk = var3;
   }

   @Override
   public void run() {
      Xl var1 = WU.eC(this.Lf).a(UV.a.OPEN_URL, this.Bk).a(UW.a.SHOW_TEXT, net.badlion.clientcommon.util.ab.mp(this.Bk)).aiV();
      db.minecraft.UP().f(var1);
   }
}
