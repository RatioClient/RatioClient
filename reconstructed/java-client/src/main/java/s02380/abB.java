package net.badlion.a;
import mc.*;


import java.util.ArrayList;
import java.util.List;

class abB implements adL<aHf, Float, List<zu<?>>> {
   public List<zu<?>> apply(aHf var1, Float var2) {
      return this.a(var1, var2);
   }
   
    final abq aUT;
   abB(abq var1) {
      this.aUT = var1;
   }

   public List<zu<?>> a(aHf var1, Float var2) {
      if (!(var1 instanceof abq.a)) {
         return new ArrayList<>();
      } else {
         abq.a var3 = (abq.a)var1;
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
                        .z(new abC(this, var3))
                        .ck(var3.apv())
                  }
               )
         );
         var4.add(new AO("mod-list-options-option-sub-option-button", LC.b("Use held item")).f(new abD(this, var3)));
         var4.add(
            new zt()
               .bT("mod-list-options-option-sub-option-anchor")
               .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
               .d(
                  new zu[]{
                     new Ah(LC.b("Scale")).bT("mod-list-options-option-sub-option-label"),
                     new Iw(new abE(this, var3)).bT("mod-option-slider").D(1.0F, 5.0F).aM(0.1F).aN(var3.getScale() * 2.0F)
                  }
               )
         );
         return var4;
      }
   }
}
