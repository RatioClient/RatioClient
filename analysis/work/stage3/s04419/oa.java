package net.badlion.a;
import mc.*;

import java.util.Comparator;

final class oa implements Comparator<aoH> {
   public int a(aoH var1, aoH var2) {
      return Integer.compare(var2.getItemRarity().ordinal(), var1.getItemRarity().ordinal());
   }
}
