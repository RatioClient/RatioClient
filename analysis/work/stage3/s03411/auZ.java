package net.badlion.a;
import mc.*;

import java.util.Comparator;

final class auZ implements Comparator<auW> {
   public int a(auW var1, auW var2) {
      return Long.compare(var2.getTimestamp(), var1.getTimestamp());
   }
}
