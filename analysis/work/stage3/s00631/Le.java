package net.badlion.a;
import mc.*;

class Le implements Runnable {
   Le(KV var1, aGf var2) {
      this.aqT = var1;
      this.ado = var2;
   }

   @Override
   public void run() {
      try {
         aGs var1 = new aGs(this.ado.bxv() ? aGh.DENY_REQUEST : aGh.REMOVE, this.ado.getUuid());
         KV.a(this.aqT, new aJd("CHANGE_STATE", db.iR.toJsonTree(var1).getAsJsonObject()));
      } catch (Exception var2) {
         KV.LC().catching(var2);
      }
   }
}
