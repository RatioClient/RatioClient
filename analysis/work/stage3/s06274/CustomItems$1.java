package net.optifine;
import mc.*;

import java.util.Comparator;

final class CustomItems$1 implements Comparator {
   @Override
   public int compare(Object var1, Object var2) {
      CustomItemProperties var3 = (CustomItemProperties)var1;
      CustomItemProperties var4 = (CustomItemProperties)var2;
      if (var3.layer != var4.layer) {
         return var3.layer - var4.layer;
      } else if (var3.weight != var4.weight) {
         return var4.weight - var3.weight;
      } else {
         return !var3.basePath.equals(var4.basePath) ? var3.basePath.compareTo(var4.basePath) : var3.name.compareTo(var4.name);
      }
   }
}
