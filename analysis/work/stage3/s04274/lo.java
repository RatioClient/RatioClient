package net.badlion.a;
import mc.*;

class lo implements At.a {
   lo(lm var1, kW var2) {
      this.DD = var1;
      this.DC = var2;
   }

   @Override
   public void onClick() {
      if (this.DC.qJ() == null) {
         db.getInstance().fI().zV();
      } else {
         this.DD.close();
      }
   }
}
