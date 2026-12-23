package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

class aav implements adL<aHf, Float, List<zu<?>>> {
   aav(aas var1) {
      this.aTf = var1;
   }

   public List<zu<?>> a(aHf var1, Float var2) {
      if (!(var1 instanceof aas.a)) {
         return new ArrayList<>();
      } else {
         aas.a var3 = (aas.a)var1;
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
                        .z(new aaw(this, var3))
                        .ck(aas.a.a(var3))
                  }
               )
         );
         return var4;
      }
   }
}
