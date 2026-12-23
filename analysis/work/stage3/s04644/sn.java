package net.badlion.a;
import mc.*;

import java.io.File;
import java.io.FileFilter;

class sn implements FileFilter {
   sn(sm var1) {
      this.MU = var1;
   }

   @Override
   public boolean accept(File var1) {
      return (var1.getName().endsWith(".mcpr") || var1.getName().endsWith(".zip")) && var1.isFile();
   }
}
