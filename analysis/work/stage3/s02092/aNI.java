package net.badlion.a;
import mc.*;

import java.util.Comparator;

final class aNI implements Comparator<aNH> {
   public int a(aNH var1, aNH var2) {
      return Integer.compare(var2.name().length(), var1.name().length());
   }
}
