package net.badlion.a;
import mc.*;

class Ff implements net.badlion.clientcommon.util.cu<String> {
   Ff(Fe var1, float var2) {
      this.afJ = var1;
      this.afI = var2;
   }

   public float cc(String var1) {
      return db.customFontManager.a(MT.OPEN_SANS_BOLD, this.afI, var1);
   }
}
