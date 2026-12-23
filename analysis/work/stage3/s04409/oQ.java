package net.badlion.a;
import mc.*;

class oQ implements At.a {
   oQ(oL var1) {
      this.Jq = var1;
   }

   @Override
   public void onClick() {
      this.Jq.close();
      String var1 = "/echest ";
      db.minecraft.UP().dP(var1);
   }
}
