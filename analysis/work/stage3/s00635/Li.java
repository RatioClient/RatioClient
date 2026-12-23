package net.badlion.a;
import mc.*;

class Li implements Runnable {
   Li(KV var1, String var2) {
      this.aqT = var1;
      this.arc = var2;
   }

   @Override
   public void run() {
      try {
         aGt var1 = new aGt(this.arc);
         KV.a(this.aqT, new aJd("CHANGE_SERVER", db.iR.toJsonTree(var1).getAsJsonObject()));
      } catch (Exception var2) {
         KV.LC().catching(var2);
      }
   }
}
