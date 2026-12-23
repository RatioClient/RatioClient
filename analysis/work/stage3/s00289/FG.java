package net.badlion.a;
import mc.*;

class FG implements At.a {
   FG(FF var1, gb var2, gb var3, net.badlion.clientcommon.util.cx var4) {
      this.agt = var1;
      this.agr = var2;
      this.ags = var3;
      this.Cd = var4;
   }

   @Override
   public void onClick() {
      if (this.agr != this.ags && this.Cd != null) {
         this.Cd.update(this.agr);
      }
   }
}
