package net.badlion.a;
import mc.*;


import java.util.ArrayList;
import java.util.List;

class aaH implements adL<aHf, Float, List<zu<?>>> {
   public List<zu<?>> apply(aHf var1, Float var2) {
      return this.a(var1, var2);
   }
   
    final aaz aTn;
   aaH(aaz var1) {
      this.aTn = var1;
   }

   public List<zu<?>> a(aHf var1, Float var2) {
      if (!(var1 instanceof aaz.a)) {
         return new ArrayList<>();
      } else {
         aaz.a var3 = (aaz.a)var1;
         ArrayList var4 = new ArrayList();
         var4.add(
            new zt()
               .bT("mod-list-options-option-sub-option-anchor")
               .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
               .d(
                  new zu[]{
                     new Ah(LC.b("Message")).bT("mod-list-options-option-sub-option-label"),
                     ((EI)new EI().bT("mod-list-options-option-sub-option-input-container"))
                        .f("mod-list-options-option-sub-option-input-container-text")
                        .z(new aaJ(this, var3))
                        .A(new aaI(this))
                        .ck(var3.getMessage())
                        .bk(32)
                  }
               )
         );
         return var4;
      }
   }
}
