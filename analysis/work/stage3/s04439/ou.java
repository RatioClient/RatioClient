package net.badlion.a;
import mc.*;

class ou implements At.a {
   ou(os var1, afK var2) {
      this.HT = var1;
      this.HU = var2;
   }

   @Override
   public void onClick() {
      this.HT.close();
      db.getInstance().fI().f(new on(this.HU));
   }
}
