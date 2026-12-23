package net.badlion.a;
import mc.*;

class oN implements At.a {
   oN(oL var1) {
      this.Jq = var1;
   }

   @Override
   public void onClick() {
      this.Jq.close();
      db.minecraft.UP().dP("/storage");
   }
}
