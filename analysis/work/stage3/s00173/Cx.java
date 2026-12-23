package net.badlion.a;
import mc.*;

public class Cx extends zt {
   public Cx(
      float var1,
      net.badlion.clientcommon.mods.render.crosshair.a var2,
      net.badlion.clientcommon.util.cx<net.badlion.clientcommon.mods.render.crosshair.a> var3
   ) {
      this.bT("mod-options-render-mode").h(var1 - 40.0F, 1.0F, var1 - 40.0F, Float.MAX_VALUE);
      net.badlion.clientcommon.mods.render.crosshair.a[] var4 = net.badlion.clientcommon.mods.render.crosshair.a.values();

      for (int var5 = 0; var5 < var4.length; var5++) {
         net.badlion.clientcommon.mods.render.crosshair.a var6 = var4[var5];
         IH var7 = (IH)new IH(var6.toString()).bT("mod-options-render-mode-btn");
         var7.s(new net.badlion.clientcommon.util.cg<>(var2 == var6));
         if (var5 == 0) {
            var7.bT("mod-options-render-mode-first");
         } else if (var5 == var4.length - 1) {
            var7.bT("mod-options-render-mode-last");
         }

         var7.f(new Cy(this, var6, var2, var3));
         this.y(var7);
      }
   }
}
