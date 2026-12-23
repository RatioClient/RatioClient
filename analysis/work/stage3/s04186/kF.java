package net.badlion.a;
import mc.*;

class kF implements At.a {
   kF(kB var1, aFT var2) {
      this.Dc = var1;
      this.Dd = var2;
   }

   @Override
   public void onClick() {
      if (!kB.a(this.Dc).remove(this.Dd.name())) {
         kB.a(this.Dc).add(this.Dd.name());
      }

      kB.a(this.Dc, 20L);
   }
}
