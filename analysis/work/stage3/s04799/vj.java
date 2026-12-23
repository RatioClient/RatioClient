package net.badlion.a;
import mc.*;

class vj implements At.a {
   vj(uT var1) {
      this.PZ = var1;
   }

   @Override
   public void onClick() {
      if (db.minecraft.kA() != null) {
         boolean var1 = db.getInstance().fu().hD();
         db.getInstance().fu().y(!var1);
         this.PZ.aN(var1);
         this.PZ.zJ();
      }
   }
}
