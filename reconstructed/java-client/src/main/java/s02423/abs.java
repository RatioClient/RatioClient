package net.badlion.a;
import mc.*;


class abs implements At.a {
   private final abq aUT;
   abs(abq var1) {
      this.aUT = var1;
   }

   @Override
   public void onClick() {
      abq.d(this.aUT).add(new abq.a());
      this.aUT.refreshSettingsPage();
   }
}
