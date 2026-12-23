package net.badlion.a;
import mc.*;

import java.util.Comparator;

class rA implements Comparator<YB> {
   rA(ry var1) {
      this.Ms = var1;
   }

   public int a(YB var1, YB var2) {
      return var1.getName().compareTo(var2.getName());
   }
}
