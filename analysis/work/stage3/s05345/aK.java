package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.XG;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Yl;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.Zl;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.alo;
import net.badlion.a.fT;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.jetbrains.annotations.Nullable;

public class aK extends Ys {
   @aBP
   private aCN color = new aCN(new net.badlion.clientcommon.util.U(1.0F, 0.0F, 0.0F, 1.0F));
   @aBP
   private net.badlion.clientcommon.util.az overrideDensity = new net.badlion.clientcommon.util.az(true);
   @aBP
   private float density = 0.0F;
   @aBP
   @aBX(
      bpW = "4.3.2"
   )
   private MutableBoolean shouldOverrideVanillaFogValues = new MutableBoolean(false);

   public aK() {
      super(LC.cW("Fog Customizer"), LC.cW("Customize fog color & density"), false, Yv.VISUAL);
      this.names.add("Fog Color");
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      YQ var4 = var3.a(YJ.GENERAL);
      Yl var5 = net.badlion.a.db.getInstance().getActiveModProfile();
      if ((var5 == null || !var5.getBetterframesConfig().getNoFog().isTrue())
         && (!net.badlion.a.db.iV.isPresent() || net.badlion.a.db.iV.get().Wg().ail() != 3)) {
         if (this.overrideDensity.bBu()) {
            this.overrideDensity.Z(null);
         }
      } else {
         this.overrideDensity.a(false, LC.b("Enable Fog in your video settings for this to work."));
      }

      var4.a(
         new alo(
               new Zh(LC.b("Override Vanilla Density"), this.overrideDensity.getForceReason(), this.overrideDensity, this.refreshSettingsPageCallback()),
               "fog_customizer_density",
               this::refreshSettingsPage
            )
            .b(
               this.overrideDensity.isTrue(),
               new Zl(LC.b("Density"), (var1x, var2x) -> this.density = var2x / 100.0F, this.density * 100.0F, 0.0F, 100.0F, 1.0F)
            )
      );
      var4.a(new Zj(LC.b("Color"), this.color, false).aoK());
      var4.a(
         new Zh(LC.b("Override Vanilla Fog Values"), LC.b("Ignore additional vanilla fog calculations like nightvision"), this.shouldOverrideVanillaFogValues)
      );
      return var3.r(this);
   }

   @Override
   public void init() {
      super.init();
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
   }

   @Override
   public void reset() {
      this.overrideDensity.setTrue();
      this.density = 0.0F;
      this.color.b(new net.badlion.clientcommon.util.U(1.0F, 0.0F, 0.0F, 1.0F));
      this.shouldOverrideVanillaFogValues.setValue(false);
      super.reset();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fT) {
         this.color.awq();
      }
   }

   public float dq(float var1) {
      return !this.isEnabled() ? var1 : var1 - this.bet() * var1;
   }

   public float dr(float var1) {
      return var1;
   }

   public float ds(float var1) {
      return !this.isEnabled() ? var1 * 0.05F : (var1 - this.bet() / 2.0F * var1) * 0.05F;
   }

   public float dt(float var1) {
      return !this.isEnabled() ? var1 : var1 - XG.v(this.bet() / 2.0F, 0.0F, 0.98F) * var1;
   }

   private float bet() {
      return this.overrideDensity.isTrue() ? this.density : 0.0F;
   }

   @Nullable
   public aCN beu() {
      return !this.isEnabled() ? null : this.color;
   }

   public boolean bev() {
      return this.isEnabled() && this.shouldOverrideVanillaFogValues.isTrue();
   }

   public static aK bew() {
      return net.badlion.a.db.getInstance().getActiveModProfile().getFogCustomizer();
   }
}
