package net.badlion.a;
import mc.*;

import java.io.File;
import java.io.FilenameFilter;
import java.util.Locale;

class KT implements FilenameFilter {
   KT(KN var1) {
      this.aqz = var1;
   }

   @Override
   public boolean accept(File var1, String var2) {
      return var2.toLowerCase(Locale.ROOT).endsWith(".ttf");
   }
}
