package net.badlion.a;
import mc.*;

class kg implements At.a {
   kg(kb var1, aNH var2) {
      this.Cr = var1;
      this.Cs = var2;
   }

   @Override
   public void onClick() {
      kb.c(this.Cr).addProperty("location", kb.a(this.Cr).getValue());
      db.getInstance().eY().a(this.Cs, kb.c(this.Cr));
      this.Cr.close();
   }
}
