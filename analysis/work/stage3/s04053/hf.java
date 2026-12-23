package net.badlion.a;
import mc.*;

class hf implements At.a {
   hf(gQ var1, WD var2) {
      this.Af = var1;
      this.Ag = var2;
   }

   @Override
   public void onClick() {
      db.minecraft.getGameSettings().b(this.Ag);
   }
}
