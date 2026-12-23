package net.badlion.a;
import mc.*;

import java.util.Comparator;

final class vw implements Comparator<WK> {
   public int a(WK var1, WK var2) {
      return -var1.aix().compareToIgnoreCase(var2.aix());
   }
}
