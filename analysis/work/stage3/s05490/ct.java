package net.badlion.clientcommon.mods.render;
import mc.*;

class ct extends net.badlion.a.aug {
   ct(cr var1) {
      this.cdT = var1;
   }

   @Override
   public String getText() {
      String var1;
      if (!this.cdT.graphicModeSettings.iG().isTrue()) {
         var1 = " ❘ ";
      } else {
         var1 = " I ";
      }

      return var1;
   }
}
