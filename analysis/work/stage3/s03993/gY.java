package net.badlion.a;
import mc.*;

class gY implements Iq.a {
   gY(gQ var1) {
      this.Af = var1;
   }

   @Override
   public void slide(Iq<?> var1, float var2) {
      db.minecraft.getGameSettings().q(var2);
      if (gQ.b(this.Af) != null) {
         gQ.b(this.Af).ca(LC.b("Scroll Sensitivity: {0}", gQ.a(this.Af, db.minecraft.getGameSettings().ahA())));
      }
   }
}
