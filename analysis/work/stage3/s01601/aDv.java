package net.badlion.a;
import mc.*;

import java.io.File;
import java.io.FilenameFilter;
import java.util.Locale;

class aDv implements FilenameFilter {
   aDv(aDu var1) {
      this.cva = var1;
   }

   @Override
   public boolean accept(File var1, String var2) {
      return var2.toLowerCase(Locale.US).endsWith(".json");
   }
}
