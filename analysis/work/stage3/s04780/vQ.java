package net.badlion.a;
import mc.*;

import java.io.File;
import java.io.FileFilter;

final class vQ implements FileFilter {
   @Override
   public boolean accept(File var1) {
      return var1.isDirectory();
   }
}
