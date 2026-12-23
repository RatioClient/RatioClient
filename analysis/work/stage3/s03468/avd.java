package net.badlion.a;
import mc.*;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.lang3.mutable.MutableBoolean;

class avd implements adL<aHf, Float, List<zu<?>>> {
   avd(net.badlion.a.ava var1) {
      this.civ = var1;
   }

   public List<zu<?>> a(aHf var1, Float var2) {
      if (!(var1 instanceof net.badlion.a.avo)) {
         return new ArrayList<>();
      } else {
         net.badlion.a.avo var3 = (net.badlion.a.avo)var1;
         ArrayList var4 = new ArrayList();
         DecimalFormat var5 = new DecimalFormat("0.0");
         Ah var6 = (Ah)new Ah(var5.format(var3.localKeyGraphicModeSettings.js().getValue())).bT("mod-option-slider-value");
         var4.add(
            new zt()
               .bT("mod-list-options-option-sub-option-anchor")
               .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
               .d(
                  new zu[]{
                     new Ah(LC.b("Display Character")).bT("mod-list-options-option-sub-option-label"),
                     ((EI)new EI().bT("mod-list-options-option-sub-option-input-container"))
                        .f("mod-list-options-option-sub-option-input-container-text")
                        .c(EO.aff)
                        .z(new net.badlion.a.ave(this, var3))
                  }
               )
         );
         if (var3.bjm() != net.badlion.a.avo.a.SPACEBAR) {
            var4.add(
               new zt()
                  .bT("mod-list-options-option-sub-option-anchor")
                  .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
                  .d(
                     new zu[]{
                        new Aw(var3.bjo()).bT("mod-list-options-option-sub-option-toggle-switch"),
                        new Ah(LC.b("Override Text Size")).bT("mod-list-options-option-sub-option-label")
                     }
                  )
            );
            var4.add(
               new zt()
                  .bT("mod-list-options-option-sub-option-anchor")
                  .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
                  .d(
                     new zu[]{
                        new Ah(LC.b("Text Size")).bT("mod-list-options-option-sub-option-label"),
                        var6,
                        new Iw(new net.badlion.a.avf(this, var3, var6, var5))
                           .bT("mod-option-slider")
                           .D(0.2F, 1.3F)
                           .aM(0.1F)
                           .aN(var3.localKeyGraphicModeSettings.js().getValue())
                     }
                  )
            );
         }

         if (var3.bjm() != net.badlion.a.avo.a.SPACEBAR) {
            var4.add(
               new zt()
                  .bT("mod-list-options-option-sub-option-anchor")
                  .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
                  .d(
                     new zu[]{
                        new Aw(
                              new MutableBoolean(var3.localKeyGraphicModeSettings.jj().isEnabled()),
                              var1x -> var3.localKeyGraphicModeSettings.jj().setEnabled(var1x.booleanValue())
                           )
                           .bT("mod-list-options-option-sub-option-toggle-switch"),
                        new Ah(LC.b("Show Brackets")).bT("mod-list-options-option-sub-option-label")
                     }
                  )
            );
         }

         if (var3.bjm() == net.badlion.a.avo.a.MOUSE) {
            var4.add(
               new zt()
                  .bT("mod-list-options-option-sub-option-anchor")
                  .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
                  .d(
                     new zu[]{
                        new Ah(LC.b("CPS Mode")).bT("mod-list-options-option-sub-option-label"),
                        new Dz<>(var3.bjn(), net.badlion.a.ava.a.values(), new avg(this, var3)).bT("mod-list-options-option-sub-option-dropdown")
                     }
                  )
            );
            var4.add(
               new zt()
                  .bT("mod-list-options-option-sub-option-anchor")
                  .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
                  .d(
                     new zu[]{
                        new Aw(var3.bgb()).bT("mod-list-options-option-sub-option-toggle-switch"),
                        new Ah(LC.b("Show Decimal")).bT("mod-list-options-option-sub-option-label")
                     }
                  )
            );
            var4.add(
               new zt()
                  .bT("mod-list-options-option-sub-option-anchor")
                  .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
                  .d(
                     new zu[]{
                        new Aw(var3.bjp()).bT("mod-list-options-option-sub-option-toggle-switch"),
                        new Ah(LC.b("Ignore Cancelled Clicks")).bT("mod-list-options-option-sub-option-label")
                     }
                  )
            );
         }

         return var4;
      }
   }
}
