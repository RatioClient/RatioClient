package net.badlion.clientcommon.mods.render;
import mc.*;

import net.badlion.a.ET;

class by implements ET {
   by(bw var1) {
      this.ccB = var1;
   }

   @Override
   public boolean a(CharSequence var1) {
      for (int var2 = 0; var2 < var1.length(); var2++) {
         char var3 = var1.charAt(var2);
         if (!this.g(var3)) {
            return false;
         }
      }

      return true;
   }

   @Override
   public boolean g(char var1) {
      return Character.isDigit(var1);
   }
}
