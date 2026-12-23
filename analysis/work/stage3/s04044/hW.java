package net.badlion.a;
import mc.*;

class hW implements At.a {
   hW(hS var1) {
      this.Av = var1;
   }

   @Override
   public void onClick() {
      this.Av.close();
      db.getInstance().fC().ayp();
   }
}
