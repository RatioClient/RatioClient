package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.util.Locale;
import org.apache.commons.lang3.mutable.MutableDouble;

public class jZ extends qH {
   private final aCU Cf;
   private final JsonObject globalData;
   private boolean Cj = false;
   private Ah<?> Ck;
   private final MutableDouble Cl;
   private final MutableDouble Cg;
   private Ah<?> Ch;
   private boolean Ci = false;

   public jZ(JsonObject var1, String var2, String var3, aCU var4) {
      this.globalData = var1;
      this.Cf = var4;
      String var5 = "";
      if (db.eX()) {
         var5 = "lite";
      }

      if (this.globalData.has("shield_height")) {
         this.Cl = new MutableDouble(this.globalData.get("shield_height").getAsDouble());
      } else {
         this.Cl = new MutableDouble(0.0);
      }

      this.Cg = new MutableDouble(var4.Cv() * 100.0);
      zu var6 = ((Ab)((Ab)new Ab().bT("popup-menu")).bT(var5 + "-popup-menu"))
         .d(
            new zu[]{
               ((Ab)((Ab)new Ab().bT("popup-menu-header")).bT(var5 + "-popup-menu-header"))
                  .d(
                     new zu[]{
                        ((Ah)new Ah(var2).bT("popup-menu-header-title")).bT(var5 + "-popup-menu-header-title"), new AB("popup-menu").f(() -> this.close(true))
                     }
                  ),
               new zt()
                  .bT("popup-menu-anchor-spaced-start")
                  .d(
                     new zu[]{
                        ((Ah)new Ah(var3).bT("popup-menu-label")).bT(var5 + "-popup-menu-label"),
                        new Dz<>(aDg.fromGlobalData(this.globalData), aDg.values(), var1x -> {
                           this.globalData.addProperty("location", var1x.name());
                           this.Cj = true;
                        }).bT("popup-menu-dropdown")
                     }
                  ),
               !var4.brr()
                  ? null
                  : new zt()
                     .bT("popup-menu-anchor-spaced-start")
                     .d(
                        new zu[]{
                           ((Ah)new Ah(LC.b("Saturation")).bT("popup-menu-label")).bT("lite-popup-menu-label"),
                           this.Ch = new Ah<Ah<?>>(String.format(Locale.ROOT, "%d", this.Cg.intValue()) + "%").bT("popup-menu-right-text")
                        }
                     ),
               !var4.brr() ? null : new zt().bT("popup-menu-anchor-spaced-start").d(new zu[]{new Ir((Iq.a)((var1x, var2x) -> {
                  this.Cg.setValue(var2x);
                  this.Ch.ca(String.format(Locale.ROOT, "%d", this.Cg.intValue()) + "%");
                  this.Ci = true;
               })).D(0.0F, 120.0F).aR(1.0F).aQ(this.Cg.getValue().floatValue()).bT("lite-popup-menu-slider")})
            }
         );
      if (this.Cf.brv() == aNH.SHIELD) {
         var6.d(
            new zt()
               .bT("popup-menu-anchor-spaced-start")
               .d(
                  new zu[]{
                     ((Ah)new Ah(LC.b("Height")).bT("popup-menu-label")).bT(var5 + "-popup-menu-label"),
                     this.Ck = new Ah<Ah<Ah<?>>>(String.format(Locale.ROOT, "%.2f", this.Cl.getValue()))
                        .bT("popup-menu-right-text")
                        .bT(var5 + "-lite-popup-menu-right-text")
                  }
               ),
            new zt().bT("popup-menu-anchor-spaced-start").d(new zu[]{new Ir((Iq.a)((var1x, var2x) -> {
               this.Cl.setValue(var2x);
               this.Ck.ca(String.format(Locale.ROOT, "%.2f", this.Cl.getValue()));
               this.Cj = true;
            })).D(-0.5F, 1.5F).aR(0.01F).aQ(this.Cl.getValue().floatValue()).bT("lite-popup-menu-slider")})
         );
      }

      this.p(var6);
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
      if (this.Cj) {
         if (this.Cf.brv() == aNH.SHIELD) {
            this.globalData.addProperty("shield_height", this.Cl.getValue());
         }

         db.getInstance().eY().a(this.Cf.brv(), this.globalData);
      }

      if (this.Ci) {
         this.Cf.av(this.Cg.floatValue() / 100.0F);
         db.getInstance().eY().P(this.Cf);
      }
   }
}
