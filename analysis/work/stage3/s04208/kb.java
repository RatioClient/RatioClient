package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.util.Locale;
import org.apache.commons.lang3.mutable.MutableDouble;

public class kb extends qH {
   private final aCU Cf;
   private final JsonObject globalData;
   private final Ah<?> Ck;
   private final MutableDouble Cl;
   private final MutableDouble Cg;
   private Ah<?> Ch;
   private boolean Ci = false;

   public kb(JsonObject var1, String var2, String var3, aCU var4) {
      this.globalData = var1;
      if (this.globalData.has("location")) {
         this.Cl = new MutableDouble(this.globalData.get("location").getAsDouble());
      } else {
         this.Cl = new MutableDouble(0.0);
      }

      String var5 = "";
      if (db.eX()) {
         var5 = "lite";
      }

      this.Cf = var4;
      this.Cg = new MutableDouble(var4.Cv() * 100.0);
      aNH var6 = var4.brv();
      zu var7 = ((Ab)((Ab)new Ab().bT("popup-menu")).bT(var5 + "-popup-menu"))
         .d(
            new zu[]{
               ((Ab)((Ab)new Ab().bT("popup-menu-header")).bT(var5 + "-popup-menu-header"))
                  .d(new zu[]{((Ah)new Ah(var2).bT("popup-menu-header-title")).bT(var5 + "-popup-menu-header-title"), new AB("popup-menu").f(new kc(this))}),
               new zt()
                  .bT("popup-menu-anchor-spaced-start")
                  .d(
                     new zu[]{
                        ((Ah)new Ah(var3).bT("popup-menu-label")).bT(var5 + "-lite-popup-menu"),
                        this.Ck = new Ah<Ah<Ah<?>>>(String.format(Locale.ROOT, "%.2f", this.Cl.getValue()))
                           .bT("popup-menu-right-text")
                           .bT(var5 + "-lite-popup-menu-right-text")
                     }
                  ),
               new zt()
                  .bT("popup-menu-anchor-spaced-start")
                  .d(
                     new zu[]{
                        (zu)(db.eX()
                           ? new Ir(new kd(this)).D(-1.0F, 1.0F).aR(0.01F).aQ(this.Cl.getValue().floatValue()).bT("lite-popup-menu-slider")
                           : new Iw(new ke(this)).D(-2.1F, 1.0F).aM(0.01F).aN(this.Cl.getValue().floatValue()).bT("popup-menu-slider"))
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
               })).D(0.0F, 120.0F).aR(1.0F).aQ(this.Cg.getValue().floatValue()).bT("lite-popup-menu-slider")}),
               ((Ab)((Ab)new Ab().bT("popup-menu-footer")).bT(var5 + "-popup-menu-footer"))
                  .d(
                     new zu[]{
                        ((AO)new AO(LC.b("Cancel")).bT("popup-menu-btn")).f(new kf(this)),
                        ((AO)((AO)new AO(LC.b("Save")).f(new kg(this, var6))).bT("popup-confirm")).bT("popup-menu-btn")
                     }
                  )
            }
         );
      this.p(var7);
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
