package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

class auK implements adL<aHf, Float, List<zu<?>>> {
   auK(auG var1) {
      this.cie = var1;
   }

   public List<zu<?>> a(aHf var1, Float var2) {
      if (!(var1 instanceof auV)) {
         return new ArrayList<>();
      } else {
         auV var3 = (auV)var1;
         ArrayList var4 = new ArrayList();
         var4.add(
            new zt()
               .bT("mod-list-options-option-sub-option-anchor")
               .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
               .d(
                  new zu[]{
                     new Ah(LC.b("Item")).bT("mod-list-options-option-sub-option-label"),
                     ((EI)new EI().bT("mod-list-options-option-sub-option-input-container"))
                        .f("mod-list-options-option-sub-option-input-container-text")
                        .z(new auL(this, var3))
                        .ck(var3.aaF())
                  }
               )
         );
         EI var5 = ((EI)new EI().bT("mod-list-options-option-sub-option-input-container"))
            .f("mod-list-options-option-sub-option-input-container-text")
            .z(new auM(this, var3))
            .ck(String.valueOf(var3.biK()));
         if (!db.getInstance().fr().is1_12AndUp()) {
            var4.add(
               new zt()
                  .bT("mod-list-options-option-sub-option-anchor")
                  .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
                  .d(new zu[]{new Ah(LC.b("Meta Value")).bT("mod-list-options-option-sub-option-label"), var5})
            );
         }

         var4.add(new AO("mod-list-options-option-sub-option-button", LC.b("Use held item")).f(new auN(this, var3, var5)));
         var4.add(
            new zt()
               .bT("mod-list-options-option-sub-option-anchor")
               .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
               .d(
                  new zu[]{
                     new Aw(var3.biM()).bT("mod-list-options-option-sub-option-toggle-switch"),
                     new Ah(LC.b("Hide When No Items")).bT("mod-list-options-option-sub-option-label")
                  }
               )
         );
         var4.add(
            new zt()
               .bT("mod-list-options-option-sub-option-anchor")
               .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
               .d(
                  new zu[]{
                     new Aw(var3.biL(), var1x -> this.cie.refreshSettingsPage()).bT("mod-list-options-option-sub-option-toggle-switch"),
                     new Ah(LC.b("Override Graphics Settings")).bT("mod-list-options-option-sub-option-label")
                  }
               )
         );
         if (var3.biL().getValue()) {
            var4.add(
               new zt()
                  .bT("mod-list-options-option-sub-option-anchor")
                  .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
                  .d(
                     new zu[]{
                        new Ah(LC.b("Background Color")).bT("mod-list-options-option-sub-option-label"),
                        new Ar(new auO(this, var3), var3.getGraphicModeSettings().jg().isEnabled()).bT("mod-list-options-option-sub-option-color-checkbox"),
                        new AY(var3.getGraphicModeSettings().jg(), true, true, true).bT("mod-list-options-option-sub-option-color-picker")
                     }
                  )
            );
            var4.add(
               new zt()
                  .bT("mod-list-options-option-sub-option-anchor")
                  .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
                  .d(
                     new zu[]{
                        new Ah(LC.b("Text Color")).bT("mod-list-options-option-sub-option-label"),
                        new AY(var3.getGraphicModeSettings().ji(), true, true, false).bT("mod-list-options-option-sub-option-color-picker").ob()
                     }
                  )
            );
            var4.add(
               new zt()
                  .bT("mod-list-options-option-sub-option-anchor")
                  .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
                  .d(
                     new zu[]{
                        new Ah(LC.b("Text Shadow")).bT("mod-list-options-option-sub-option-label"),
                        new Aw(var3.getGraphicModeSettings().jp(), new auP(this)).bT("mod-list-options-option-sub-option-toggle")
                     }
                  )
            );
            var4.add(
               new zt()
                  .bT("mod-list-options-option-sub-option-anchor")
                  .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
                  .d(
                     new zu[]{
                        new Ah(LC.b("Rounded Corners")).bT("mod-list-options-option-sub-option-label"),
                        new Aw(var3.getGraphicModeSettings().jo()).bT("mod-list-options-option-sub-option-toggle")
                     }
                  )
            );
            var4.add(
               new zt()
                  .bT("mod-list-options-option-sub-option-anchor")
                  .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
                  .d(
                     new zu[]{
                        new Ah(LC.b("Badlion Font")).bT("mod-list-options-option-sub-option-label"),
                        new Aw(var3.getGraphicModeSettings().iG()).bT("mod-list-options-option-sub-option-toggle")
                     }
                  )
            );
            var4.add(
               new zt()
                  .bT("mod-list-options-option-sub-option-anchor")
                  .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
                  .d(
                     new zu[]{
                        new Ah(LC.b("Vanilla Font")).bT("mod-list-options-option-sub-option-label"),
                        new Aw(var3.getGraphicModeSettings().jn(), new auQ(this)).bT("mod-list-options-option-sub-option-toggle")
                     }
                  )
            );
         }

         return var4;
      }
   }
}
