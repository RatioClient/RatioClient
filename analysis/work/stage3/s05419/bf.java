package net.badlion.clientcommon.mods.render;
import mc.*;

class bf extends net.badlion.a.aug {
   bf(be var1) {
      this.cbZ = var1;
   }

   @Override
   public String getText() {
      return String.valueOf(this.cbZ.gn(true));
   }
}
