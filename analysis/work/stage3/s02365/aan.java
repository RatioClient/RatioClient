package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import org.apache.commons.lang3.mutable.MutableBoolean;

class aan implements adL<aHf, Float, List<zu<?>>> {
   aan(aak var1) {
      this.aSX = var1;
   }

   public List<zu<?>> a(aHf var1, Float var2) {
      if (!(var1 instanceof aeK)) {
         return new ArrayList<>();
      } else {
         aeK var3 = (aeK)var1;
         ArrayList var4 = new ArrayList();
         EI var5;
         var4.add(
            new zt()
               .bT("mod-list-options-option-sub-option-anchor")
               .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
               .d(
                  new zu[]{
                     new Ah(LC.b("Item")).bT("mod-list-options-option-sub-option-label"),
                     var5 = ((EI)new EI().bT("mod-list-options-option-sub-option-input-container"))
                        .f("mod-list-options-option-sub-option-input-container-text")
                        .z(new aao(this, var3))
                        .ck(var3.apv())
                  }
               )
         );
         var4.add(
            new zt()
               .bT("mod-list-options-option-sub-option-anchor")
               .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
               .d(
                  new zu[]{
                     new Ah(LC.b("Item Glint Color")).bT("mod-list-options-option-sub-option-label"),
                     new Aw(new MutableBoolean(var3.avS().isEnabled()), var1x -> var3.avS().setEnabled(var1x.booleanValue()))
                        .bT("mod-list-options-option-sub-option-color-toggle-switch"),
                     new AY(var3.avS(), false, false, false).bT("mod-list-options-option-sub-option-color-picker")
                  }
               )
         );
         var4.add(new AO("mod-list-options-option-sub-option-button", LC.b("Use held item")).f(new aap(this, var3, var5)));
         return var4;
      }
   }
}
