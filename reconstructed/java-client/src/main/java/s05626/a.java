package net.badlion.clientcommon.util;
import mc.*;


import java.io.File;
import javax.swing.filechooser.FileFilter;

final class a extends FileFilter {
   private final String[] cCc;
   private final String[] baP;
   a(String[] var1, String[] var2) {
      this.cCc = var1;
      this.baP = var2;
   }

   @Override
   public boolean accept(File var1) {
      if (var1.isDirectory()) {
         return true;
      } else {
         for (String var5 : this.cCc) {
            if (var1.getName().endsWith(var5)) {
               return true;
            }
         }

         return false;
      }
   }

   @Override
   public String getDescription() {
      return this.baP[2];
   }
}
