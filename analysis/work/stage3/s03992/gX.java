package net.badlion.a;
import mc.*;

class gX implements Iq.a {
   gX(gQ var1) {
      this.Af = var1;
   }

   @Override
   public void slide(Iq<?> var1, float var2) {
      db.minecraft.getGameSettings().ct(var2);
      if (gQ.a(this.Af) != null) {
         gQ.a(this.Af).ca(LC.b("Sensitivity: {0}", gQ.a(this.Af, db.minecraft.getGameSettings().ahx())));
      }
   }
}
