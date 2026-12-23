package net.badlion.a;
import mc.*;

class pB implements At.a {
   pB(py var1) {
      this.Kq = var1;
   }

   @Override
   public void onClick() {
      String var1 = py.a(this.Kq).Eg().DU();
      if (!var1.isEmpty()) {
         if (db.minecraft.kA() != null) {
            db.minecraft.VB();
         }

         db.minecraft.getGameSettings().eu(py.a(this.Kq).Eg().DU());
         db.minecraft.getGameSettings().ago();
         this.Kq.close();
         db.jf.o(var1, var1).connect();
      }
   }
}
