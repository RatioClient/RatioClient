package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.Comparator;

class u implements Comparator<g.c> {
   u(g var1) {
      this.bZw = var1;
   }

   public int a(g.c var1, g.c var2) {
      return g.c.d(var1).compareTo(g.c.d(var2));
   }
}
