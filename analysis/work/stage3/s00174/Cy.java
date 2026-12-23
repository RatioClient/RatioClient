package net.badlion.a;
import mc.*;

class Cy implements At.a {
   Cy(
      Cx var1,
      net.badlion.clientcommon.mods.render.crosshair.a var2,
      net.badlion.clientcommon.mods.render.crosshair.a var3,
      net.badlion.clientcommon.util.cx var4
   ) {
      this.abd = var1;
      this.abb = var2;
      this.abc = var3;
      this.Cd = var4;
   }

   @Override
   public void onClick() {
      if (this.abb != this.abc && this.Cd != null) {
         this.Cd.update(this.abb);
      }
   }
}
