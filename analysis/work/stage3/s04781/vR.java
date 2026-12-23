package net.badlion.a;
import mc.*;

import java.io.File;
import java.io.FileFilter;
import java.util.Locale;
import org.apache.commons.io.FilenameUtils;

final class vR implements FileFilter {
   @Override
   public boolean accept(File var1) {
      String var2 = "." + FilenameUtils.getExtension(var1.getName().toLowerCase(Locale.ROOT));

      for (awW var4 : awW.clq.values()) {
         if (var4.getExtension().equals(var2)) {
            return true;
         }
      }

      return false;
   }
}
