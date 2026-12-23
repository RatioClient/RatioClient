package net.badlion.a;
import mc.*;

import java.util.List;

public class FF extends zt {
   public FF(float var1, List<gb> var2, gb var3, net.badlion.clientcommon.util.cx<gb> var4) {
      this.bT("mod-options-render-mode").h(var1 - 40.0F, 1.0F, var1 - 40.0F, Float.MAX_VALUE);
      int var5 = 0;

      for (gb var7 : var2) {
         AO var8 = new AO("mod-options-render-mode", var7.getNiceName());
         if (var3 == var7) {
            var8.bT("mod-options-render-mode-active");
         }

         if (var5 == 0) {
            var8.bT("mod-options-render-mode-first");
         } else if (var5 == var2.size() - 1) {
            var8.bT("mod-options-render-mode-last");
         }

         var8.f(new FG(this, var7, var3, var4));
         this.y(var8);
         var5++;
      }
   }
}
