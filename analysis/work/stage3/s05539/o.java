package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.Ah;
import net.badlion.a.Aw;
import net.badlion.a.Dz;
import net.badlion.a.EI;
import net.badlion.a.LC;
import net.badlion.a.aHf;
import net.badlion.a.adL;
import net.badlion.a.zt;
import net.badlion.a.zu;
import org.apache.commons.lang3.mutable.MutableBoolean;

class o implements adL<aHf, Float, List<zu<?>>> {
   o(g var1) {
      this.bZw = var1;
   }

   public List<zu<?>> a(aHf var1, Float var2) {
      if (!(var1 instanceof g.b)) {
         return new ArrayList<>();
      } else {
         g.b var3 = (g.b)var1;
         ArrayList var4 = new ArrayList();
         var4.add(
            new zt()
               .bT("mod-list-options-option-sub-option-anchor")
               .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
               .d(
                  new zu[]{
                     new Ah(LC.b("Matching Key")).bT("mod-list-options-option-sub-option-label"),
                     ((EI)new EI().bT("mod-list-options-option-sub-option-input-container"))
                        .f("mod-list-options-option-sub-option-input-container-text")
                        .z(new q(this, var3))
                        .A(new p(this, var3))
                        .ck(g.b.a(var3))
                  }
               )
         );
         if (g.b.b(var3).isFalse()) {
            var4.add(
               new zt()
                  .bT("mod-list-options-option-sub-option-anchor")
                  .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
                  .d(
                     new zu[]{
                        new Aw(new MutableBoolean(!g.b.c(var3).booleanValue()), var2x -> {
                           g.b.c(var3).setValue(!var2x.booleanValue());
                           this.bZw.refreshSettingsPage();
                        }).bT("mod-list-options-option-sub-option-toggle-switch"),
                        new Ah(LC.b("Literal Matching (whole message)")).bT("mod-list-options-option-sub-option-label")
                     }
                  )
            );
            var4.add(
               new zt()
                  .bT("mod-list-options-option-sub-option-anchor")
                  .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
                  .d(
                     new zu[]{
                        new Aw(g.b.d(var3), var1x -> this.bZw.refreshSettingsPage()).bT("mod-list-options-option-sub-option-toggle-switch"),
                        new Ah(LC.b("Case Sensitive")).bT("mod-list-options-option-sub-option-label")
                     }
                  )
            );
         }

         var4.add(
            new zt()
               .bT("mod-list-options-option-sub-option-anchor")
               .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
               .d(
                  new zu[]{
                     new Aw(g.b.b(var3), var1x -> this.bZw.refreshSettingsPage()).bT("mod-list-options-option-sub-option-toggle-switch"),
                     new Ah(LC.b("Use Regular Expression")).bT("mod-list-options-option-sub-option-label")
                  }
               )
         );
         var4.add(
            new zt()
               .bT("mod-list-options-option-sub-option-anchor")
               .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
               .d(
                  new zu[]{
                     new Ah(LC.b("Action")).bT("mod-list-options-option-sub-option-label"),
                     new Dz<>(g.b.e(var3), g.a.values(), new r(this, var3), new s(this)).bT("mod-list-options-option-sub-option-dropdown")
                  }
               )
         );
         if (g.b.e(var3) == g.a.SHOW_TITLE || g.b.e(var3) == g.a.HIDE_AND_SHOW_TITLE) {
            var4.add(
               new zt()
                  .bT("mod-list-options-option-sub-option-anchor")
                  .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
                  .d(
                     new zu[]{
                        new Ah(LC.b("Text to show (supports color codes)")).bT("mod-list-options-option-sub-option-label"),
                        ((EI)new EI().bT("mod-list-options-option-sub-option-input-container"))
                           .f("mod-list-options-option-sub-option-input-container-text")
                           .z(new t(this, var3))
                           .ck(g.b.f(var3))
                     }
                  )
            );
         }

         return var4;
      }
   }
}
