package net.badlion.a;
import mc.*;

import java.util.Locale;
import org.apache.commons.lang3.mutable.MutableDouble;

public class ki extends qH {
   private final aCU Cf;
   private final MutableDouble Cl;
   private final Ah<?> Ck;
   private boolean Cj = false;

   public ki(aCU var1) {
      this.Cf = var1;
      this.Cl = new MutableDouble(var1.Cv() * 100.0);
      zu var2 = ((Ab)((Ab)new Ab().bT("popup-menu")).bT("lite-popup-menu"))
         .d(
            new zu[]{
               ((Ab)((Ab)new Ab().bT("popup-menu-header")).bT("lite-popup-menu-header"))
                  .d(
                     new zu[]{
                        ((Ah)new Ah(LC.b("Saturation Settings")).bT("popup-menu-header-title")).bT("lite-popup-menu-header-title"),
                        new AB("popup-menu").f(() -> this.close(true))
                     }
                  ),
               new zt()
                  .bT("popup-menu-anchor-spaced-start")
                  .d(
                     new zu[]{
                        ((Ah)new Ah(LC.b("Saturation")).bT("popup-menu-label")).bT("lite-popup-menu-label"),
                        this.Ck = new Ah<Ah<?>>(String.format(Locale.ROOT, "%d", this.Cl.intValue()) + "%").bT("popup-menu-right-text")
                     }
                  ),
               new zt().bT("popup-menu-anchor-spaced-start").d(new zu[]{new Ir((Iq.a)((var1x, var2x) -> {
                  this.Cl.setValue(var2x);
                  this.Ck.ca(String.format(Locale.ROOT, "%d", this.Cl.intValue()) + "%");
                  this.Cj = true;
               })).D(0.0F, 120.0F).aR(1.0F).aQ(this.Cl.getValue().floatValue()).bT("lite-popup-menu-slider")})
            }
         );
      this.p(var2);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   @Override
   public void tick() {
      super.tick();
      this.Cf.av(this.Cl.floatValue() / 100.0F);
   }

   @Override
   public void close(boolean var1) {
      super.close(var1);
      if (this.Cj) {
         this.Cf.av(this.Cl.floatValue() / 100.0F);
         db.getInstance().eY().P(this.Cf);
      }
   }
}
