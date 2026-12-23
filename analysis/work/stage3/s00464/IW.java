package net.badlion.a;
import mc.*;

import java.io.File;
import java.io.FilenameFilter;
import java.util.Locale;

class IW implements FilenameFilter {
   IW(IS var1) {
      this.ame = var1;
   }

   @Override
   public boolean accept(File var1, String var2) {
      return var2.toLowerCase(Locale.US).endsWith(".json");
   }
}
