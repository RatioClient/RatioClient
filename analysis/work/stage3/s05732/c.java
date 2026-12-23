package net.badlion.clientcommon.util;
import mc.*;

import java.util.Comparator;

class c implements Comparator<String> {
   c(net.badlion.clientcommon.util.b var1) {
      this.cCk = var1;
   }

   public int compare(String var1, String var2) {
      return var1.compareToIgnoreCase(var2);
   }
}
