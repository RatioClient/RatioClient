package net.badlion.a;
import mc.*;

import java.util.Comparator;

class Ym implements Comparator<Yq> {
   Ym(Yl var1) {
      this.aRd = var1;
   }

   public int a(Yq var1, Yq var2) {
      if (var1.isFavorite() && var2.isFavorite()) {
         return var1.getDisplayName().compareTo(var2.getDisplayName());
      } else if (var1.isFavorite()) {
         return -1;
      } else if (var2.isFavorite()) {
         return 1;
      } else {
         return var1.getDisplayName() != null && var2.getDisplayName() != null ? var1.getDisplayName().compareTo(var2.getDisplayName()) : 0;
      }
   }
}
