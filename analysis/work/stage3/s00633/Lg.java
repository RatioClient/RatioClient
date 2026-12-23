package net.badlion.a;
import mc.*;

class Lg implements Runnable {
   Lg(KV var1, aGa var2) {
      this.aqT = var1;
      this.adm = var2;
   }

   @Override
   public void run() {
      try {
         aGp var1 = new aGp(this.adm.getUuid(), !this.adm.isFavorite());
         KV.a(this.aqT, new aJd("FAVORITE", db.iR.toJsonTree(var1).getAsJsonObject()));
      } catch (Exception var2) {
         KV.LC().catching(var2);
      }
   }
}
