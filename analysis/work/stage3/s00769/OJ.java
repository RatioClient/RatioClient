package net.badlion.a;
import mc.*;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class OJ {
   private final File file;
   private final List<OJ> ajs = new ArrayList<>();
   private final List<WK> aDY = new ArrayList<>();

   public OJ(File var1) {
      this.file = var1;
   }

   public synchronized OJ i(File var1) {
      OJ var2 = new OJ(var1);
      this.ajs.add(var2);
      return var2;
   }

   public synchronized void b(WK var1) {
      this.aDY.add(var1);
   }

   public File getFile() {
      return this.file;
   }

   public OJ j(File var1) {
      if (this.file.getName().equals(var1.getName())) {
         return this;
      } else {
         for (OJ var3 : this.ajs) {
            OJ var4 = var3.j(var1);
            if (var4 != null) {
               return var4;
            }
         }

         return null;
      }
   }

   public List<OJ> FP() {
      return this.ajs;
   }

   public List<WK> RA() {
      return this.aDY;
   }
}
