package net.badlion.a;
import mc.*;

class Gt implements At.a {
   Gt(Gs var1) {
      this.aid = var1;
   }

   @Override
   public void onClick() {
      if (this.aid.Fe().size() != 0) {
         float var1 = this.aid.Fd() - 1.0F;
         if (var1 < 0.0F) {
            var1 = this.aid.Fe().size() - 1;
         }

         this.aid.aI(var1);
         if (Gs.a(this.aid) != null) {
            Gs.a(this.aid).update(var1);
         }
      }
   }
}
