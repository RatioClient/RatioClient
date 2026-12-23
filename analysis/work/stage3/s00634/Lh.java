package net.badlion.a;
import mc.*;

class Lh implements Runnable {
   Lh(KV var1) {
      this.aqT = var1;
   }

   @Override
   public void run() {
      try {
         dM var1 = db.getInstance().getWrapper().getActiveModProfile().getFriendSettings();
         aGr var2 = new aGr(KV.b(this.aqT).bxo(), KV.c(this.aqT), var1.jc().booleanValue(), var1.jf().booleanValue());
         KV.a(this.aqT, new aJd("UPDATE_SETTINGS", db.iR.toJsonTree(var2).getAsJsonObject()));
      } catch (Exception var3) {
         KV.LC().catching(var3);
      }
   }
}
