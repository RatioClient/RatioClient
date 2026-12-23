package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import net.badlion.clientcommon.mods.render.crosshair.Preset;

public class CF extends zt {
   public CF(net.badlion.clientcommon.mods.render.aq var1, float var2, Set<Preset> var3, List<Preset> var4, net.badlion.clientcommon.util.cx<Preset> var5) {
      this.bT("preset-container-element").h(var2 - 20.0F, 1.0F, var2, Float.MAX_VALUE);
      ArrayList var6 = new ArrayList(var4);
      Collections.sort(var6, new CG(this, var1, var3));

      for (Preset var8 : var6) {
         CA var9 = new CA(var8, var1, var5);
         var9.p(new CH(this, var3));
         if (var1.bed().equals(var8)) {
            var9.bT("preset-active");
         } else if (var3.contains(var8)) {
            var9.bT("preset-favourite");
         }

         this.y(var9);
      }
   }
}
