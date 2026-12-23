package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.Ah;
import net.badlion.a.EI;
import net.badlion.a.EO;
import net.badlion.a.Fe;
import net.badlion.a.LC;
import net.badlion.a.aHf;
import net.badlion.a.adL;
import net.badlion.a.zt;
import net.badlion.a.zu;

class j implements adL<aHf, Float, List<zu<?>>> {
   j(g var1) {
      this.bZw = var1;
   }

   public List<zu<?>> a(aHf var1, Float var2) {
      if (!(var1 instanceof g.c)) {
         return new ArrayList<>();
      } else {
         g.c var3 = (g.c)var1;
         ArrayList var4 = new ArrayList();
         var4.add(
            new zt()
               .bT("mod-list-options-option-sub-option-anchor")
               .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
               .d(
                  new zu[]{
                     new Ah(LC.b("Name")).bT("mod-list-options-option-sub-option-label"),
                     ((EI)new EI().bT("mod-list-options-option-sub-option-input-container"))
                        .f("mod-list-options-option-sub-option-input-container-text")
                        .z(new k(this, var3))
                        .ck(g.c.d(var3))
                  }
               )
         );
         var4.add(
            new zt()
               .bT("mod-list-options-option-sub-option-anchor")
               .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
               .d(
                  new zu[]{
                     new Ah(LC.b("Command")).bT("mod-list-options-option-sub-option-label"),
                     ((EI)new EI().bT("mod-list-options-option-sub-option-input-container"))
                        .f("mod-list-options-option-sub-option-input-container-text")
                        .c(EO.aff)
                        .z(new l(this, var3))
                        .ck(g.c.e(var3))
                  }
               )
         );
         var4.add(
            new zt()
               .bT("mod-list-options-option-sub-option-anchor")
               .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
               .d(
                  new zu[]{
                     new Ah(LC.b("Keybind")).bT("mod-list-options-option-sub-option-label"),
                     new Fe(var3.aoU(), LC.b("AutoText")).bT("mod-list-options-option-sub-option-keybind")
                  }
               )
         );
         return var4;
      }
   }
}
