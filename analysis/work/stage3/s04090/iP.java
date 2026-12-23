package net.badlion.a;
import mc.*;

class iP implements At.a {
   iP(iE var1, aCl var2) {
      this.Bx = var1;
      this.BA = var2;
   }

   @Override
   public void onClick() {
      db.minecraft.dI("https://www.badlion.net/profile/minecraft/" + this.BA.getUsername());
   }
}
