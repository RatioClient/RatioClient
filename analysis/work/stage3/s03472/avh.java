package net.badlion.a;
import mc.*;

class avh implements At.a {
   avh(net.badlion.a.ava var1) {
      this.civ = var1;
   }

   @Override
   public void onClick() {
      if (this.civ.isEnabled()) {
         if (!net.badlion.a.ava.b(this.civ) && net.badlion.a.ava.c(this.civ).size() < 20) {
            this.civ.gH(true);
         }

         this.civ.refreshSettingsPage();
      }
   }
}
