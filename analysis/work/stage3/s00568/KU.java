package net.badlion.a;
import mc.*;

import java.util.Comparator;

class KU implements Comparator<String> {
   KU(KN var1) {
      this.aqz = var1;
   }

   public int compare(String var1, String var2) {
      return "Default".equals(var1) ? -1 : ("Default".equals(var2) ? 1 : var1.compareTo(var2));
   }
}
