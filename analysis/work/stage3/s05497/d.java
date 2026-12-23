package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import net.badlion.a.AO;
import net.badlion.a.AY;
import net.badlion.a.Ah;
import net.badlion.a.FC;
import net.badlion.a.FH;
import net.badlion.a.IR;
import net.badlion.a.Iq;
import net.badlion.a.Iw;
import net.badlion.a.LC;
import net.badlion.a.YO;
import net.badlion.a.Ys;
import net.badlion.a.Yu;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.Zl;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.alo;
import net.badlion.a.aww;
import net.badlion.a.fC;
import net.badlion.a.fY;
import net.badlion.a.fx;
import net.badlion.a.mE;
import net.badlion.a.nc;
import net.badlion.a.nd;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

public abstract class d extends Ys {
   @aBP
   protected MutableBoolean sharpnessParticles = new MutableBoolean(false);
   @aBP
   protected MutableDouble particleMulti = new MutableDouble(1.0);
   @aBP
   protected MutableBoolean showCrits = new MutableBoolean(true);
   @aBP
   protected MutableBoolean affectCrits = new MutableBoolean(true);
   @aBP
   protected MutableBoolean affectSharpness = new MutableBoolean(true);
   @aBP
   protected MutableBoolean removeDefaultColorFilter = new MutableBoolean(false);
   @aBP
   protected MutableBoolean glowPotionParticles = new MutableBoolean(false);
   @aBP
   protected MutableBoolean glowSharpnessParticles = new MutableBoolean(false);
   @aBP
   protected MutableBoolean glowCloakParticles = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.16"
   )
   protected MutableDouble blurRadius = new MutableDouble(2.0);
   @aBP
   protected MutableDouble glowIntensity = new MutableDouble(1.5);
   @aBP
   @aBX(
      bpW = "3.5"
   )
   protected MutableBoolean showBloodParticles = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.5"
   )
   protected MutableBoolean onlyShowSelfBloodParticles = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.5"
   )
   protected MutableBoolean onlyShowPlayersBloodParticles = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.5"
   )
   protected MutableBoolean bloodParticlesSound = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.5"
   )
   protected MutableDouble bloodParticlesMultiplier = new MutableDouble(1.0);
   @aBP
   @aBX(
      bpW = "3.5"
   )
   protected aCN bloodParticlesColor = new aCN(-5365492);
   @aBP
   @aBX(
      bpW = "3.5"
   )
   protected MutableBoolean bloodParticlesOnHead = new MutableBoolean(true);
   @aBP
   protected final Map<aww, net.badlion.a.awv> particleAppearanceSettings = new HashMap<>();
   @aBX(
      bpW = "3.8"
   )
   @aBP
   protected final MutableBoolean ownParticles = new MutableBoolean(true);
   protected final transient Map<Class<?>, aww> particleClassTypes = new HashMap<>();
   private transient long lastBloodParticles = 0L;

   public d() {
      super(LC.cW("Particles"), LC.cW("Customize nearly all particles to your liking"), false, false, Yv.PVP, Yv.VISUAL);
      this.iconDimension = new net.badlion.clientcommon.util.aU(78, 78);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991199-Particle-Mods");
      this.addModCredits(
         new Yu(LC.cW("Particle Customiser created by powns")).a(Yu.a.YOUTUBE, "https://www.youtube.com/pownsdev").a(Yu.a.TWITTER, "https://twitter.com/P0WNS")
      );
      this.forceAddMod = true;
   }

   public abstract void createParticles(fx var1);

   @Override
   public void init() {
      for (aww var4 : aww.values()) {
         net.badlion.a.awv var5 = this.particleAppearanceSettings.get(var4);
         if (var5 == null) {
            this.particleAppearanceSettings.put(var4, new net.badlion.a.awv(var4));
         } else if (var5.bkD() == null) {
            net.badlion.a.awv var6 = new net.badlion.a.awv(var4);
            var6.setEnabled(var5.isEnabled());
            this.particleAppearanceSettings.put(var4, var6);
         }
      }

      this.initialiseParticleClassTypes();
      this.registerEvent(net.badlion.clientcommon.event.a.PLAYER_HIT_ENTITY);
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER);
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
      super.init();
   }

   @Override
   public void reset() {
      this.sharpnessParticles.setValue(false);
      this.particleMulti.setValue(1.0);
      this.showCrits.setValue(true);
      this.affectCrits.setValue(true);
      this.affectSharpness.setValue(true);
      this.glowPotionParticles.setValue(false);
      this.glowSharpnessParticles.setValue(false);
      this.glowCloakParticles.setValue(false);
      this.blurRadius.setValue(2.0);
      this.glowIntensity.setValue(1.0);
      this.showBloodParticles.setValue(false);
      this.onlyShowSelfBloodParticles.setValue(true);
      this.onlyShowPlayersBloodParticles.setValue(false);
      this.bloodParticlesSound.setValue(true);
      this.bloodParticlesMultiplier.setValue(1.0);
      this.bloodParticlesColor.setColor(-5365492);
      this.bloodParticlesOnHead.setValue(true);
      this.removeDefaultColorFilter.setValue(false);
      this.ownParticles.setValue(true);

      for (Entry var2 : this.particleAppearanceSettings.entrySet()) {
         ((net.badlion.a.awv)var2.getValue()).reset();
      }

      super.reset();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      String var4 = LC.b("Gives glow to particles. Only works with fast render off and OpenGL 3.2+");
      List var5 = this.particleAppearanceSettings
         .entrySet()
         .stream()
         .filter(var0 -> var0.getKey() != null)
         .filter(var0 -> var0.getKey().getMinimalVersion().ordinal() <= net.badlion.a.db.getInstance().fr().ordinal())
         .map(Entry::getValue)
         .sorted(Comparator.comparing(var0 -> var0.bkD().getDisplayName()))
         .collect(Collectors.toList());
      var3.fg(LC.b("Settings"))
         .a(
            new alo(LC.b("General"), (MutableBoolean)null, null)
               .b(
                  new Zh(LC.b("Show Critical Hit Particles"), this.showCrits),
                  new Zh(LC.b("Always Sharpness Particles"), this.sharpnessParticles),
                  new alo(new Zl(LC.b("Particle Multiplier"), this.particleMulti, 0.0F, 15.0F, 0.1F), "particles_multi", this::refreshSettingsPage)
                     .b(new Zh(LC.b("Affect Sharpness"), this.affectSharpness), new Zh(LC.b("Affect Criticals"), this.affectCrits)),
                  new Zh(LC.b("Remove Vanilla Color Filter"), this.removeDefaultColorFilter),
                  new Zh(LC.b("Render Own Particles"), LC.b("Prevents particles rendering from your player if this is disabled"), this.ownParticles)
               ),
            new alo(LC.b("Glow"), "particles_glow", this::refreshSettingsPage)
               .b(
                  new Zh(LC.b("Potion Particle Glow"), var4, this.glowPotionParticles, this.refreshSettingsPageCallback()),
                  new Zh(LC.b("Sharpness Particle Glow"), var4, this.glowSharpnessParticles, this.refreshSettingsPageCallback()),
                  new Zh(LC.b("Cloak Particle Glow"), var4, this.glowCloakParticles, this.refreshSettingsPageCallback())
               )
               .b(
                  this.glowPotionParticles.isTrue() || this.glowSharpnessParticles.isTrue() || this.glowCloakParticles.isTrue(),
                  new Zl(LC.b("Blur Radius"), this.blurRadius, 1.0F, 8.0F, 1.0F),
                  new Zl(LC.b("Glow Intensity"), this.glowIntensity, 0.1F, 10.0F)
               ),
            new alo(new Zh(LC.b("Blood Particles"), this.showBloodParticles, this.refreshSettingsPageCallback()), "particles_blood", this::refreshSettingsPage)
               .b(
                  this.showBloodParticles.isTrue(),
                  new Zh(LC.b("Show On Self Only"), this.onlyShowSelfBloodParticles),
                  new Zh(LC.b("Show On Players Only"), this.onlyShowPlayersBloodParticles),
                  new Zh(LC.b("Sound"), this.bloodParticlesSound),
                  new Zh(LC.b("Show On Head"), this.bloodParticlesOnHead),
                  new Zl(LC.b("Blood Multiplier"), this.bloodParticlesMultiplier, 0.0F, 5.0F, 1.0F),
                  new Zj(LC.b("Blood Color"), this.bloodParticlesColor).aoK()
               ),
            new alo(LC.b("Customise Particles"), "particles_customizer", this::refreshSettingsPage)
               .c(
                  "",
                  new FC(
                     this,
                     var2 - (net.badlion.a.db.getInstance().fu().hl() == nd.CENTER ? 8 : 4),
                     var5,
                     null,
                     (var1x, var2x) -> {
                        if (!(var1x instanceof net.badlion.a.awv)) {
                           return new ArrayList<>();
                        } else {
                           net.badlion.a.awv var3x = (net.badlion.a.awv)var1x;
                           ArrayList var4x = new ArrayList();
                           var4x.add(
                              new Ah(var3x.bkD().getDescription())
                                 .bT(nc.rb() == mE.class ? "mod-list-options-option-description-header-sidebar" : "mod-list-options-option-description-header")
                           );
                           if (var3x.bkD().isOverrideColor()) {
                              String var5x = LC.b("Particle color");
                              var4x.add(new FH(var2x, var5x, new AY(var3x.bkC())));
                           } else {
                              String var7 = LC.b("Particle opacity");
                              var4x.add(
                                 new FH(
                                    var2x, var7, new Iw((Iq.a)((var1xx, var2xx) -> var3x.bkC().dL(var2xx))).D(0.05F, 1.0F).aM(0.01F).aN(var3x.bkC().getAlpha())
                                 )
                              );
                           }

                           String var8 = LC.b("Particle scale");
                           var4x.add(
                              new FH(
                                 var2x,
                                 var8,
                                 new Iw((Iq.a)((var1xx, var2xx) -> var3x.bkB().setValue(var2xx))).D(0.05F, 0.3F).aM(0.01F).aN(var3x.bkB().getValue())
                              )
                           );
                           String var6 = LC.b("Reset Particle Style");
                           var4x.add(new FH(var2x, "", new AO(var6).f(() -> {
                              var3x.reset();
                              this.refreshSettingsPage();
                           })));
                           return var4x;
                        }
                     }
                  )
               )
         );
      return var3.r(this);
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled() && var1 instanceof fx && !net.badlion.a.db.getInstance().fC().ayv()) {
         this.createParticles((fx)var1);
      }

      if (this.hasParticleGlow() && var1 instanceof fY) {
         net.badlion.a.db.ju.G(this.blurRadius.floatValue(), this.glowIntensity.floatValue());
      }

      if (var1 instanceof fC) {
         this.bloodParticlesColor.awq();
      }

      super.onEvent(var1);
   }

   public boolean hasParticleGlow() {
      return this.glowCloakParticles.isTrue() || this.glowPotionParticles.isTrue() || this.glowSharpnessParticles.isTrue();
   }

   public int getParticleSpawnLoopAmount(boolean var1) {
      byte var2 = 16;
      return this.isEnabled() && (!var1 || !this.affectSharpness.isFalse()) && (var1 || !this.affectCrits.isFalse())
         ? (int)(var2 * this.particleMulti.doubleValue())
         : var2;
   }

   public MutableBoolean getShowCrits() {
      return this.showCrits;
   }

   public MutableBoolean getRemoveDefaultColorFilter() {
      return this.removeDefaultColorFilter;
   }

   public MutableBoolean getGlowCloakParticles() {
      return this.glowCloakParticles;
   }

   public MutableBoolean getGlowPotionParticles() {
      return this.glowPotionParticles;
   }

   public MutableBoolean getGlowSharpnessParticles() {
      return this.glowSharpnessParticles;
   }

   public boolean dontRenderOwnParticles() {
      return this.isEnabled() && this.ownParticles.isFalse();
   }

   private aww getParticleType(net.badlion.a.awv var1) {
      for (Entry var3 : this.particleAppearanceSettings.entrySet()) {
         if (((net.badlion.a.awv)var3.getValue()).equals(var1)) {
            return (aww)var3.getKey();
         }
      }

      return null;
   }

   public boolean particleTypeOverridesColor(Class<?> var1) {
      aww var2 = this.particleClassTypes.get(var1);
      return var2 == null ? true : var2.isOverrideColor();
   }

   public net.badlion.a.awv getParticleSettings(aww var1) {
      return this.particleAppearanceSettings.get(var1);
   }

   public net.badlion.a.awv getParticleSettings(Class<?> var1) {
      aww var2 = this.particleClassTypes.get(var1);
      return var2 == null ? null : this.particleAppearanceSettings.get(var2);
   }

   public abstract void initialiseParticleClassTypes();

   protected boolean checkBloodParticlesCooldown() {
      long var1 = System.currentTimeMillis();
      if (var1 < this.lastBloodParticles) {
         return false;
      } else {
         this.lastBloodParticles = var1 + 500L;
         return true;
      }
   }

   public aCN getBloodParticlesColor() {
      return this.bloodParticlesColor;
   }
}
