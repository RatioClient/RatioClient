package net.badlion.a;
import mc.*;

import java.util.Comparator;

final class aMK implements Comparator<aMQ> {
   public int a(aMQ var1, aMQ var2) {
      if ("OFF".equals(var1.cRw) && "(internal)".equals(var2.cRw)) {
         return -1;
      } else if ("(internal)".equals(var1.cRw) && "OFF".equals(var2.cRw)) {
         return 1;
      } else if ("OFF".equals(var1.cRw) || "(internal)".equals(var1.cRw)) {
         return -1;
      } else {
         return !"OFF".equals(var2.cRw) && !"(internal)".equals(var2.cRw) ? String.CASE_INSENSITIVE_ORDER.compare(var1.cRw, var2.cRw) : 1;
      }
   }
}
