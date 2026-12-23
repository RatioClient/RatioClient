package net.badlion.a;
import mc.*;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class Hz {
   private final List<Hz> ajs = new ArrayList<>();
   private final List<WK> ajt = new ArrayList<>();
   private final File file;
   private boolean sz;

   public Hz(File var1) {
      this.file = var1;
   }

   public boolean isOpen() {
      return this.sz;
   }

   public void bX(boolean var1) {
      this.sz = var1;
   }

   public File getFile() {
      return this.file;
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof Hz && ((Hz)var1).getFile().equals(this.getFile());
   }

   @Override
   public int hashCode() {
      return this.getFile().hashCode();
   }

   public List<Hz> FP() {
      return this.ajs;
   }

   public List<WK> FQ() {
      return this.ajt;
   }
}
