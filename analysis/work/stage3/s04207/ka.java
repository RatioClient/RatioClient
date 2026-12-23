package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.util.Locale;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ka extends qH {
   private static final Logger LOGGER = LogManager.getLogger(ka.class);
   private final aDi Cm;
   private final aCU oK;
   private AY Cn;
   private aCN Co;
   private boolean Cp = false;
   private boolean Cq = false;
   private final MutableDouble Cg;
   private Ah<?> Ch;
   private boolean Ci = false;

   public ka(aDi var1, aCU var2, aNM var3) {
      this.Cm = var1;
      this.Co = var2.getGlintColor().brk();
      this.oK = var2;
      String var4 = "";
      if (db.eX()) {
         var4 = "lite";
      }

      this.Cg = new MutableDouble(var2.Cv() * 100.0);
      boolean var5 = db.getInstance().getWrapper().getPermissions().contains("premiumplus");
      zu var6 = ((Ab)((Ab)new Ab().bT("popup-menu")).bT(var4 + "-popup-menu"))
         .d(
            new zu[]{
               ((Ab)((Ab)new Ab().bT("popup-menu-header")).bT(var4 + "-popup-menu-header"))
                  .d(
                     new zu[]{
                        ((Ah)new Ah(LC.b("Cloak Settings")).bT("popup-menu-header-title")).bT(var4 + "-popup-menu-header-title"),
                        new AB("popup-menu").f(() -> this.close(true))
                     }
                  ),
               new zt()
                  .bT("popup-menu-anchor")
                  .d(
                     new zu[]{
                        new zt()
                           .bT("popup-menu-anchor-spaced-start")
                           .d(
                              new zu[]{
                                 ((Ah)new Ah(LC.b("Cloak Type")).bT("popup-menu-label")).bT(var4 + "-popup-menu-label"),
                                 new Dz<>(this.Cm.bub(), dF.c.values(), var1x -> {
                                    LOGGER.info("Cloak type changed : " + var1x.name());
                                    this.Cm.c(var1x);
                                    this.Cp = true;
                                 }).bT("popup-menu-dropdown")
                              }
                           ),
                        new zt()
                           .bT("popup-menu-anchor-spaced-start")
                           .d(
                              new zu[]{
                                 ((Ah)new Ah(LC.b("Cloak Shoulders")).bT("popup-menu-label")).bT(var4 + "-popup-menu-label"),
                                 new Aw(new MutableBoolean(this.Cm.buc()), var1x -> {
                                    LOGGER.info("Cloak shoulders changed : " + var1x.booleanValue());
                                    this.Cm.hj(var1x.booleanValue());
                                    this.Cp = true;
                                 }).bT("popup-menu-toggle")
                              }
                           ),
                        !var2.brr()
                           ? null
                           : new zt()
                              .bT("popup-menu-anchor-spaced-start")
                              .d(
                                 new zu[]{
                                    ((Ah)new Ah(LC.b("Saturation")).bT("popup-menu-label")).bT("lite-popup-menu-label"),
                                    this.Ch = new Ah<Ah<?>>(String.format(Locale.ROOT, "%d", this.Cg.intValue()) + "%").bT("popup-menu-right-text")
                                 }
                              ),
                        !var2.brr() ? null : new zt().bT("popup-menu-anchor-spaced-start").d(new zu[]{new Ir((Iq.a)((var1x, var2x) -> {
                           this.Cg.setValue(var2x);
                           this.Ch.ca(String.format(Locale.ROOT, "%d", this.Cg.intValue()) + "%");
                           this.Ci = true;
                        })).D(0.0F, 120.0F).aR(1.0F).aQ(this.Cg.getValue().floatValue()).bT("lite-popup-menu-slider")}),
                        var3.bHK() == null
                           ? null
                           : new zt()
                              .bT("popup-menu-anchor-spaced-start")
                              .d(
                                 new zu[]{
                                    ((Ah)new Ah(LC.b("Show Particles")).bT("popup-menu-label")).bT(var4 + "-popup-menu-label"),
                                    new Aw(new MutableBoolean(this.oK.brI()), var1x -> {
                                       this.oK.hc(var1x.booleanValue());
                                       this.Cq = true;
                                    }).bT("popup-menu-toggle")
                                 }
                              ),
                        !var5
                           ? null
                           : new zt()
                              .bT("popup-menu-anchor-spaced-start")
                              .d(
                                 new zu[]{
                                    ((Ah)new Ah(LC.b("Glint")).bT("popup-menu-label")).bT(var4 + "-popup-menu-label"),
                                    new Aw(new MutableBoolean(this.oK.brS()), var1x -> {
                                       this.oK.hd(var1x.booleanValue());
                                       this.Cq = true;
                                    }).bT("popup-menu-toggle")
                                 }
                              ),
                        !var5
                           ? null
                           : new zt()
                              .bT("popup-menu-anchor-spaced-start")
                              .d(
                                 new zu[]{
                                    ((Ah)new Ah(LC.b("Glint Color")).bT("popup-menu-label")).bT(var4 + "-popup-menu-label"),
                                    this.Cn = new AY(this.oK.getGlintColor()).bT("popup-menu-toggle")
                                 }
                              )
                     }
                  )
            }
         );
      this.p(var6);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   @Override
   public void tick() {
      super.tick();
      if (this.oK.brr()) {
         this.oK.av(this.Cg.floatValue() / 100.0F);
      }
   }

   @Override
   public void close(boolean var1) {
      super.close(var1);
      if (this.Co != null && !this.Co.equals(this.oK.getGlintColor())) {
         this.Cq = true;
      }

      if (this.Cp) {
         db.getInstance().eY().a(aNH.CAPE, (JsonObject)db.iR.toJsonTree(this.Cm));
      }

      if (this.Cq) {
         this.oK.b(this.oK.brT());
         db.getInstance().eY().P(this.oK);
      }

      if (this.Ci) {
         this.oK.av(this.Cg.floatValue() / 100.0F);
         db.getInstance().eY().P(this.oK);
      }
   }

   @Override
   public boolean H(int var1, int var2) {
      Bb var3;
      if (this.Cn != null && (var3 = this.Cn.Cl()) instanceof zu && this.Cn.isOpen()) {
         zu var4 = (zu)var3;
         if (var4.H(var1, var2)) {
            return true;
         }
      }

      return super.H(var1, var2);
   }
}
