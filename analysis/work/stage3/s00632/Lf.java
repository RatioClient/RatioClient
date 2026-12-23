package net.badlion.a;
import mc.*;

class Lf implements Runnable {
   Lf(KV var1, aGa var2) {
      this.aqT = var1;
      this.adm = var2;
   }

   @Override
   public void run() {
      try {
         aGs var1 = new aGs(aGh.REMOVE, this.adm.getUuid());
         KV.a(this.aqT, new aJd("CHANGE_STATE", db.iR.toJsonTree(var1).getAsJsonObject()));
      } catch (Exception var2) {
         KV.LC().catching(var2);
      }
   }
}
