package net.badlion.a;
import mc.*;

class ud implements At.a {
   ud(uc var1) {
      this.OJ = var1;
   }

   @Override
   public void onClick() {
      db.getInstance().fC().ayj().azk().remove(this.OJ.value);
      this.OJ.close();
   }
}
