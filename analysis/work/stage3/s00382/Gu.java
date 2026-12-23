package net.badlion.a;
import mc.*;

class Gu implements At.a {
   Gu(Gs var1) {
      this.aid = var1;
   }

   @Override
   public void onClick() {
      float var1 = this.aid.Fd() + 1.0F;
      if (var1 > this.aid.Fe().size() - 1) {
         var1 = 0.0F;
      }

      this.aid.aI(var1);
      if (Gs.a(this.aid) != null) {
         Gs.a(this.aid).update(var1);
      }
   }
}
