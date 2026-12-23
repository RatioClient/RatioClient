package net.badlion.a;
import mc.*;

class uG implements At.a {
   uG(uB var1) {
      this.Pq = var1;
   }

   @Override
   public void onClick() {
      if (db.minecraft.kA() != null) {
         boolean var1 = db.getInstance().fu().hD();
         db.getInstance().fu().y(!var1);
         this.Pq.aN(var1);
         this.Pq.zJ();
      }
   }
}
