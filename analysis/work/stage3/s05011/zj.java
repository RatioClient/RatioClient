package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

public class zj {
   private final List<zi> VF = new ArrayList<>();
   private final List<zi> VG = new ArrayList<>();
   private boolean VH = false;

   public void a(zi var1, boolean var2) {
      if (var2) {
         this.VF.add(var1);
      } else {
         this.VG.add(var1);
      }
   }

   public List<zi> AH() {
      return this.VF;
   }

   public List<zi> AI() {
      return this.VG;
   }

   public void reset() {
      this.VF.clear();
      this.VG.clear();
   }

   public void bi(boolean var1) {
      this.VH = var1;
   }

   public boolean AJ() {
      return this.VH;
   }
}
