package net.badlion.a;
import mc.*;

class Lc implements Runnable {
   Lc(KV var1, String var2) {
      this.aqT = var1;
      this.arb = var2;
   }

   @Override
   public void run() {
      try {
         aGs var1 = new aGs(aGh.ADD, this.arb);
         KV.a(this.aqT, new aJd("CHANGE_STATE", db.iR.toJsonTree(var1).getAsJsonObject()));
      } catch (Exception var2) {
         KV.LC().catching(var2);
      }
   }
}
