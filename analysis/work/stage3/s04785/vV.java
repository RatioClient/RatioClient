package net.badlion.a;
import mc.*;

import java.io.File;
import java.util.Comparator;

class vV implements Comparator<File> {
   vV(vP var1) {
      this.QB = var1;
   }

   public int compare(File var1, File var2) {
      return var1.getName().compareToIgnoreCase(var2.getName());
   }
}
