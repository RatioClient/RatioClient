package net.badlion.a;
import mc.*;

import java.util.Locale;
import org.apache.commons.lang3.mutable.MutableDouble;

public class jY extends qH {
   private final aCU Cf;
   private final MutableDouble Cg;
   private Ah<?> Ch;
   private boolean Ci = false;

   public jY(aCU var1) {
      this.Cf = var1;
      this.Cg = new MutableDouble(var1.Cv() * 100.0);
      zu var2 = ((Ab)((Ab)new Ab().bT("popup-menu")).bT("lite-popup-menu"))
         .d(
            new zu[]{
               ((Ab)((Ab)new Ab().bT("popup-menu-header")).bT("lite-popup-menu-header"))
                  .d(
                     new zu[]{
                        ((Ah)new Ah("Arm Band Settings").bT("popup-menu-header-title")).bT("lite-popup-menu-header-title"),
                        new AB("popup-menu").f(() -> this.close(true))
                     }
                  ),
               new zt()
                  .bT("popup-menu-anchor-spaced-start")
                  .d(
                     new zu[]{
                        ((Ah)new Ah("Arm Band Position").bT("popup-menu-label")).bT("lite-popup-menu-label"),
                        new Dz<>(var1.brH().bua(), aDh.a.values(), var1x -> {
                           aDh var2x = var1.brH();
                           var2x.a(var1x);
                           var1.a(var2x);
                           db.getInstance().eY().P(var1);
                        }, aDh.a::getName).bT("popup-menu-dropdown")
                     }
                  ),
               !var1.brr()
                  ? null
                  : new zt()
                     .bT("popup-menu-anchor-spaced-start")
                     .d(
                        new zu[]{
                           ((Ah)new Ah(LC.b("Saturation")).bT("popup-menu-label")).bT("lite-popup-menu-label"),
                           this.Ch = new Ah<Ah<?>>(String.format(Locale.ROOT, "%d", this.Cg.intValue()) + "%").bT("popup-menu-right-text")
                        }
                     ),
               !var1.brr() ? null : new zt().bT("popup-menu-anchor-spaced-start").d(new zu[]{new Ir((Iq.a)((var1x, var2x) -> {
                  this.Cg.setValue(var2x);
                  this.Ch.ca(String.format(Locale.ROOT, "%d", this.Cg.intValue()) + "%");
                  this.Ci = true;
               })).D(0.0F, 120.0F).aR(1.0F).aQ(this.Cg.getValue().floatValue()).bT("lite-popup-menu-slider")})
            }
         );
      this.p(var2);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   @Override
   public void tick() {
      super.tick();
      if (this.Cf.brr()) {
         this.Cf.av(this.Cg.floatValue() / 100.0F);
      }
   }

   @Override
   public void close(boolean var1) {
      super.close(var1);
      if (this.Ci) {
         this.Cf.av(this.Cg.floatValue() / 100.0F);
         db.getInstance().eY().P(this.Cf);
      }
   }
}
