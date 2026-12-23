package net.badlion.a;
import mc.*;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.jetbrains.annotations.NotNull;

public class abq extends Ys {
   public static final String aUQ = "pt_barrier_outline";
   public static final int aUR = 64;
   public static Object aUS = null;
   @aBP
   private final MutableBoolean customFire = new MutableBoolean(false);
   @aBP
   private final MutableDouble customFireHeight = new MutableDouble(10.0);
   @aBP
   private final MutableDouble customFireOpacity = new MutableDouble(0.9);
   @aBP
   private final MutableBoolean transparentUI = new MutableBoolean(false);
   @aBP
   private final MutableDouble transparentUIOpacity = new MutableDouble(1.0);
   @aBP
   private final MutableBoolean lowerShield = new MutableBoolean(false);
   @aBP
   private final MutableDouble shieldHeight = new MutableDouble(5.0);
   @aBP
   private final MutableBoolean hideTotemOffhand = new MutableBoolean(false);
   @aBP
   private final MutableBoolean noPumpkin = new MutableBoolean(false);
   @aBP
   private final MutableBoolean visibleString = new MutableBoolean(false);
   @aBP
   private final MutableBoolean biggerUhcItems = new MutableBoolean(false);
   @aBP
   private final aCN fishingRodColor = new aCN(-16777216);
   @aBP
   private final MutableDouble fishingRodLineWidth = new MutableDouble(1.0);
   @aBP
   private final aCN tripWireColor = new aCN(-65536);
   @aBP
   private final MutableBoolean removeFrost = new MutableBoolean(false);
   @aBP
   private final List<abq.a> itemEntries = new ArrayList<>();
   @aBP
   private final MutableDouble waterOpacity = new MutableDouble(1.0);
   @aBP
   private final transient aCN blackColor = new aCN(-16777216);
   @aBP
   private final net.badlion.clientcommon.util.az customSky = new net.badlion.clientcommon.util.az(true);
   @aBP
   @aBX(
      bpW = "3.8"
   )
   private final aCN xpOrbColor = new aCN(-65536, false);
   @aBP
   @aBX(
      bpW = "3.8"
   )
   private final MutableBoolean biomeBlending = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.9"
   )
   private final net.badlion.clientcommon.util.az enableOreOverlays = new net.badlion.clientcommon.util.az(false);
   @aBP
   @aBX(
      bpW = "3.16"
   )
   private final MutableBoolean removeMobFireOverlay = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.16"
   )
   private final MutableBoolean hideMobDeathAnimation = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.16"
   )
   private final MutableBoolean hideDamageOverlay = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "4.3.1"
   )
   private final MutableBoolean barrierOutlines = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "4.3.1"
   )
   private final MutableDouble barrierOutlineThickness = new MutableDouble(4.0);
   @aBP
   @aBX(
      bpW = "4.3.1"
   )
   private final aCN barrierOutlineColor = new aCN(-1073807360).e(aCN.a.STATIC);

   public abq() {
      super(LC.cW("Pack Tweaks"), LC.cW("Useful Resource Pack Tweaks"), false, Yv.VISUAL);
      this.iconDimension = new net.badlion.clientcommon.util.aU(86, 73);
      this.names.addAll(Arrays.asList("Resource pack tweaks", "Texture pack tweaks"));
      this.forceAddMod = true;
      this.setSection(ayT.cot);
   }

   @Override
   public void init() {
      super.init();
      if (!db.iW.aeC()) {
         this.customSky.a(false, "OpenGL 3.2 needs to be supported!");
      } else if (db.getInstance().ft()) {
         this.customSky.a(false, "Optifine overrides this setting!");
      }

      if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getEnableOreOverlays().isTrue()) {
         this.enableOreOverlays.setValue(true);
         db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getEnableOreOverlays().setValue(false);
      }

      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.barrierOutlineColor.e(aCN.a.STATIC);
   }

   @Override
   public void setEnabled(boolean var1) {
      super.setEnabled(var1);
      if (this.visibleString.booleanValue() || this.enableOreOverlays.booleanValue() || var1 && this.barrierOutlines.isTrue()) {
         this.reloadTextures();
      }

      if (this.customSky.booleanValue()) {
         db.jz.SC();
      }

      aUS = null;
      db.minecraft.Vg();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      YQ var4 = var3.fg(LC.b("Miscellaneous"));
      var4.a(
         new Zh(LC.b("Hide Pumpkin Overlay"), this.noPumpkin).aov(),
         new Zh(LC.b("Visible Tripwires"), this.visibleString, new abr(this)).aov(),
         new Zh(LC.b("Custom Skies"), LC.b("Loads in custom skies from texture packs."), this.customSky, new abu(this)).aov(),
         new Zh(LC.b("Ore Overlays"), this.enableOreOverlays, new net.badlion.a.abv(this))
      );
      if (db.getInstance().fr().is1_8AndUp()) {
         var4.a(new Zh(LC.b("Biome Blending"), this.biomeBlending, new net.badlion.a.abw(this)));
      }

      var4.a(
         new Zh(LC.b("Hide Mob Death Animation"), this.hideMobDeathAnimation),
         new Zh(LC.b("Remove Mob Damage Overlay"), LC.b("This feature only works in Singeplayer."), this.hideDamageOverlay),
         new Zh(LC.b("Remove Fire Overlay From Mobs"), this.removeMobFireOverlay)
      );
      YQ var5 = var3.fg(LC.b("Barriers"));
      Runnable var6 = () -> {
         aUS = null;
         db.minecraft.Vh();
         db.minecraft.Vg();
      };
      var5.a(
         new Zh(LC.b("Barrier Outlines"), this.barrierOutlines, var1x -> var6.run()),
         new Zj(LC.b("Barrier Outline Color"), this.barrierOutlineColor),
         new Zl(LC.b("Barrier Outline Thickness"), this.barrierOutlineThickness, 1.0F, 10.0F, 1.0F)
      );
      var5.a(LC.b("Apply & Reload Barriers"), var6::run);
      if (db.getInstance().fr().is1_17AndUp()) {
         var4.a(new Zh(LC.b("Remove Frost Effect Overlay"), this.removeFrost));
      }

      if (db.getInstance().fr().is1_12AndUp()) {
         var4.a(new Zh(LC.b("Hide Totem in Off Hand"), this.hideTotemOffhand));
         var4.a(new Zh(LC.b("Lower Shields"), this.lowerShield, this.refreshSettingsPageCallback()));
         if (this.lowerShield.isTrue()) {
            var4.a(new Zl(LC.b("Shield Height"), this.shieldHeight, 0.0F, 10.0F, 0.1F));
         }
      }

      var4.a(
         new Zj(LC.b("Trip Wire Color"), LC.b("Close the GUI for this setting to take effect."), this.tripWireColor).aov().aoK(),
         new Zj(LC.b("XP Orb Color"), this.xpOrbColor).aov().aoK(),
         new Zk(LC.b("Fishing Line"), LC.b("Use slider for line width"), this.fishingRodLineWidth, 1.0F, 5.0F, 0.01F).C(this.fishingRodColor).aov(),
         new Zl(LC.b("Water Opacity"), new abx(this), this.waterOpacity.floatValue(), 0.2F, 1.0F, 0.01F)
      );
      var3.a(YJ.ADVANCED).a(new Zh(LC.b("Custom Fire"), this.customFire, new aby(this)));
      if (this.customFire.booleanValue() || db.getInstance().fI().q(tN.class)) {
         var3.a(YJ.ADVANCED)
            .a(new Zl(LC.b("Fire Height"), this.customFireHeight, 0.0F, 10.0F, 0.1F), new Zl(LC.b("Fire Opacity"), this.customFireOpacity, 0.1F, 1.0F, 0.1F));
      }

      var3.a(YJ.ADVANCED).a(new Zo(LC.b("UI Opacity"), this.transparentUIOpacity, 0.0F, 1.0F, 0.1F).P(this.transparentUI).aov());
      net.badlion.clientcommon.mods.render.a var7 = db.getInstance().getWrapper().getActiveModProfile().getClearWater();
      var3.a(YJ.ADVANCED).a(new Zo(LC.b("Water Fog"), var7.getOpacity(), 0.0F, 100.0F, 10.0F).P(var7.getEnabled()));
      var3.fg(LC.b("Bigger Items")).a(new Zh(LC.b("Bigger Items"), this.biggerUhcItems, new abz(this)).aov());
      if (this.biggerUhcItems.isTrue()) {
         YQ var8 = var3.fg(LC.b("Bigger Items"));
         var8.K(new FC(this, var2, this.itemEntries, new abA(this), new abB(this)));
         var8.a(LC.b("Add Item Scale"), new abs(this));
      }

      return var3.r(this);
   }

   @Override
   public void reset() {
      this.customFire.setValue(false);
      this.customFireHeight.setValue(10.0);
      this.customFireOpacity.setValue(0.9);
      this.transparentUI.setValue(false);
      this.transparentUIOpacity.setValue(1.0);
      this.lowerShield.setValue(false);
      this.shieldHeight.setValue(5.0);
      this.hideTotemOffhand.setValue(false);
      this.noPumpkin.setValue(false);
      boolean var1 = this.visibleString.booleanValue();
      this.visibleString.setValue(false);
      this.biggerUhcItems.setValue(false);
      this.fishingRodColor.setColor(-16777216);
      this.tripWireColor.setColor(-65536);
      this.xpOrbColor.setColor(-65536);
      this.xpOrbColor.d(aCN.a.STATIC);
      this.xpOrbColor.setEnabled(false);
      this.biomeBlending.setValue(false);
      this.fishingRodLineWidth.setValue(1.0);
      this.removeFrost.setValue(false);
      this.waterOpacity.setValue(1.0);
      this.itemEntries.clear();
      this.enableOreOverlays.setValue(false);
      this.removeMobFireOverlay.setValue(false);
      this.hideMobDeathAnimation.setValue(false);
      this.hideDamageOverlay.setValue(false);
      this.barrierOutlines.setValue(false);
      this.barrierOutlineThickness.setValue(4.0);
      this.barrierOutlineColor.setColor(-1073807360);
      this.barrierOutlineColor.e(aCN.a.STATIC);
      db.getInstance().getWrapper().getActiveModProfile().getClearWater().reset();
      super.reset();
      if (var1) {
         this.reloadTextures();
         db.minecraft.Vg();
      }
   }

   @Override
   public void onEvent(Event var1) {
      this.tripWireColor.awq();
      this.xpOrbColor.awq();
   }

   public boolean aqY() {
      return this.isEnabled() && this.transparentUI.booleanValue();
   }

   public boolean t(Vg var1) {
      Vg var2 = db.minecraft.UW().b(Vl.SHIELD);
      return this.isEnabled() && this.lowerShield.booleanValue() && var1.aaF().equals(var2.aaF());
   }

   public float aqZ() {
      return 0.6F - (this.lowerShield.booleanValue() ? 0.060000002F * this.shieldHeight.floatValue() : 0.0F);
   }

   public boolean ara() {
      return this.isEnabled() && this.hideTotemOffhand.booleanValue();
   }

   public boolean arb() {
      return this.isEnabled() && this.noPumpkin.booleanValue();
   }

   public boolean arc() {
      return this.isEnabled() && this.biggerUhcItems.booleanValue();
   }

   public boolean ard() {
      return this.isEnabled() && this.visibleString.booleanValue();
   }

   public float are() {
      return -0.6F - (this.arl() ? -0.030000001F * this.customFireHeight.floatValue() : -0.3F);
   }

   public float arf() {
      return this.arl() ? this.customFireOpacity.floatValue() : 0.9F;
   }

   public float arg() {
      return this.aqY() ? this.transparentUIOpacity.floatValue() : 1.0F;
   }

   public boolean arh() {
      return this.isEnabled() && this.removeFrost.isTrue();
   }

   public boolean ari() {
      return this.isEnabled() && this.enableOreOverlays.isTrue();
   }

   public void arj() {
      if (this.aqY()) {
         db.iW.adZ();
      }

      db.iW.color(1.0F, 1.0F, 1.0F, this.arg());
   }

   public void ark() {
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      if (this.aqY()) {
         db.iW.aea();
      }
   }

   public float u(@NotNull Vg var1) {
      if (this.arc() && !var1.isEmpty()) {
         abq.a var2 = this.fq(this.p(var1));
         return var2 != null && var2.isEnabled() ? var2.getScale() * (db.getInstance().fr().is1_12AndUp() ? 2.0F : 1.0F) : 0.5F;
      } else {
         return 0.5F;
      }
   }

   public float v(@NotNull Vg var1) {
      if (this.arc() && !var1.isEmpty()) {
         abq.a var2 = this.fq(this.p(var1));
         return var2 != null && var2.isEnabled()
            ? var2.getScale() * (db.getInstance().fr().is1_8AndUp() ? 2.0F : 1.0F)
            : (db.getInstance().fr() == aBS.v1_7 ? 0.5F : 1.0F);
      } else {
         return db.getInstance().fr() == aBS.v1_7 ? 0.5F : 1.0F;
      }
   }

   private abq.a fq(String var1) {
      for (abq.a var3 : this.itemEntries) {
         if (var3.aqL().equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   private String p(Vg var1) {
      String var2 = var1.aaF().replace("minecraft:", "").toLowerCase(Locale.ROOT);
      return this.fo(var2);
   }

   private String fo(String var1) {
      aBS var2 = db.getInstance().fr();
      if (var2.is1_14AndUp()) {
         switch (var1) {
            case "enchanted_golden_apple":
               var1 = "golden_apple";
               break;
            case "oak_planks":
            case "spruce_planks":
            case "birch_planks":
            case "jungle_planks":
            case "acacia_planks":
            case "dark_oak_planks":
               var1 = "planks";
               break;
            case "oak_log":
            case "spruce_log":
            case "birch_log":
            case "jungle_log":
            case "acacia_log":
            case "dark_oak_log":
               var1 = "log";
               break;
            case "splash_potion":
               var1 = "potion";
         }
      } else {
         switch (var1) {
            case "splash_potion":
               var1 = "potion";
               break;
            case "oak_wood":
            case "spruce_wood":
            case "birch_wood":
            case "jungle_wood":
            case "acacia_wood":
            case "dark_oak_wood":
               var1 = "log";
               break;
            case "oak_wood_planks":
            case "spruce_wood_planks":
            case "birch_wood_planks":
            case "jungle_wood_planks":
            case "acacia_wood_planks":
            case "dark_oak_wood_planks":
               var1 = "planks";
         }
      }

      return var1;
   }

   private boolean arl() {
      return this.isEnabled() && this.customFire.booleanValue();
   }

   public aCN arm() {
      return this.isEnabled() ? this.fishingRodColor : this.blackColor;
   }

   public float arn() {
      return this.isEnabled() ? this.fishingRodLineWidth.floatValue() : 1.0F;
   }

   public MutableDouble aro() {
      return this.fishingRodLineWidth;
   }

   public aCN arp() {
      return this.tripWireColor;
   }

   public float arq() {
      return this.waterOpacity.floatValue();
   }

   public boolean arr() {
      return aKC.bEy() && db.getInstance().fK().q("ofCustomSky", true) || this.isEnabled() && this.customSky.getValue();
   }

   public net.badlion.clientcommon.util.az ars() {
      return this.customSky;
   }

   public boolean art() {
      return this.isEnabled() && this.biomeBlending.isTrue();
   }

   public boolean aru() {
      return this.isEnabled() && this.removeMobFireOverlay.isTrue();
   }

   public boolean arv() {
      return this.isEnabled() && this.hideMobDeathAnimation.isTrue();
   }

   public boolean arw() {
      return db.minecraft.Vt() && this.isEnabled() && this.hideDamageOverlay.isTrue();
   }

   public Runnable arx() {
      return new abt(this);
   }

   public int eh(int var1) {
      if (!this.isEnabled()) {
         return var1;
      } else {
         aCN var2 = this.xpOrbColor;
         return var2.isEnabled() ? net.badlion.clientcommon.util.W.c(var2.Ay()) : var1;
      }
   }

   public int j(int var1, float var2) {
      if (this.isEnabled()) {
         aCN var3 = this.xpOrbColor;
         if (var3.isEnabled()) {
            return net.badlion.clientcommon.util.W.c(var3.Ay());
         }
      }

      if (db.jU.isActive()) {
         Integer var7 = db.jU.eh(var2);
         if (var7 != null && var7 != -1) {
            int var4 = var7 >> 16 & 0xFF;
            int var5 = var7 >> 8 & 0xFF;
            int var6 = var7 & 0xFF;
            return 0xFF000000 | var4 << 16 | var5 << 8 | var6;
         }
      }

      return var1;
   }

   public boolean ary() {
      return this.isEnabled() && this.barrierOutlines.isTrue();
   }

   public BufferedImage arz() {
      byte var1 = 64;
      int var2 = this.barrierOutlineThickness.intValue();
      aCN var3 = this.barrierOutlineColor;
      BufferedImage var4 = new BufferedImage(64, 64, 2);
      Graphics var5 = var4.getGraphics();
      var5.setColor(new Color(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()));
      var5.fillRect(0, 0, var2, 64);
      var5.fillRect(var2, 0, 64 - var2, var2);
      var5.fillRect(64 - var2, var2, var2, 64 - var2);
      var5.fillRect(var2, 64 - var2, 64 - var2 * 2, var2);
      var5.dispose();
      return var4;
   }

   public static abq arA() {
      Yl var0 = db.getInstance().getWrapper().getActiveModProfile();
      return var0 == null ? null : var0.getPackTweaks();
   }

   private static class a implements aHf {
      @aBP
      private float scale = 2.0F;
      @aBP
      private String itemKey = "golden_apple";
      @aBP
      private boolean enabled;
      private transient boolean subMenuOpen = false;
      private transient boolean confirmingDeletion = false;

      private a() {
      }

      @Override
      public boolean isEnabled() {
         return this.enabled;
      }

      @Override
      public void setEnabled(boolean var1) {
         this.enabled = var1;
      }

      @Override
      public String apv() {
         StringBuilder var1 = new StringBuilder();

         for (String var5 : this.itemKey.split("_")) {
            var1.append(StringUtils.capitalize(var5)).append(" ");
         }

         return var1.toString().trim();
      }

      @Override
      public String aqI() {
         return this.apv();
      }

      @Override
      public String getName() {
         return "PackTweaks-Item-" + this.itemKey;
      }

      @Override
      public void setName(String var1) {
      }

      @Override
      public boolean aqJ() {
         return this.subMenuOpen;
      }

      @Override
      public void eH(boolean var1) {
         this.subMenuOpen = var1;
      }

      @Override
      public boolean aqK() {
         return this.confirmingDeletion;
      }

      @Override
      public void eI(boolean var1) {
         this.confirmingDeletion = var1;
      }

      public float getScale() {
         return this.scale / 2.0F;
      }

      public void setScale(float var1) {
         this.scale = var1;
      }

      public String aqL() {
         return this.itemKey;
      }

      public void fp(String var1) {
         this.itemKey = var1;
      }
   }
}
