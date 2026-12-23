package net.badlion.a;
import mc.*;

import java.util.Comparator;

final class CS implements Comparator<UD> {
   public int a(UD var1, UD var2) {
      if (var1.Wp() == UD.a.DIRECTORY && var2.Wp() != UD.a.DIRECTORY) {
         return -1;
      } else {
         return var1.Wp() != UD.a.DIRECTORY && var2.Wp() == UD.a.DIRECTORY ? 1 : var1.getName().compareTo(var2.getName());
      }
   }
}
