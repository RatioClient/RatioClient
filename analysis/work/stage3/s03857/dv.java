package net.badlion.a;
import mc.*;

import java.util.Comparator;

class dv implements Comparator<dt.b> {
   dv(dt.b var1) {
      this.mN = var1;
   }

   public int a(dt.b var1, dt.b var2) {
      return Long.compare(dt.b.g(var2).getAverage(), dt.b.g(var1).getAverage());
   }
}
