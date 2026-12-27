package net.badlion.a;
import mc.*;


import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;

public abstract class aak extends Ys {
   static org.apache.commons.lang3.mutable.MutableBoolean access$000(aak var0) {
      return var0.enableAllGlints;
   }

   static java.util.List access$100(aak var0) {
      return var0.glintSettings;
   }


   @aBP
   private boolean legacy;
   @aBP
   private final MutableBoolean enableAllGlints = new MutableBoolean(true);
   @aBP
   private final aCN glintColor = new aCN(-8372020);
   @aBP
   private final List<aeK> glintSettings = new ArrayList<>();
   private static final aCN DEFAULT_COLOR = new aCN(-8372020);
   public static final String ENCH_GLINT_PATH = "blc/textures/enchanted_item_glint.png";
   protected transient boolean forceUpdate = true;

   public aak() {
      super(LC.cW("Enchant Glint"), LC.cW("Customize the enchantment glint effect"), true, Yv.VISUAL);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931740-Enchant-Glint-Mod");
      this.iconDimension = new net.badlion.clientcommon.util.aU(104, 91);
      this.forceAddMod = true;
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.MOTION_UPDATE);
      this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
      super.init();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      String var3 = LC.b("Add Item Element");
      YO var4 = new YO(this, var2);
      var4.a(YJ.GENERAL).a(new Zh(LC.b("Enchantment Glints"), this.enableAllGlints, new aal(this)), new Zj(LC.b("Glint Color"), this.glintColor, false).aoK());
      var4.fg(LC.b("Item Glint Elements"))
         .b("", new FC(this, var2, this.glintSettings, new aam(this), new aan(this)))
         .b(var3, ((AO)new AO(var3).bT("mod-option-button")).f(new aaq(this)));
      this.glintColor.init();
      return var4.r(this);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC) {
         this.glintColor.awq();

         for (aeK var3 : this.glintSettings) {
            var3.avS().awq();
         }
      }

      if (var1 instanceof fq) {
         this.legacy = false;
      }

      super.onEvent(var1);
   }

   @Override
   public void reset() {
      super.reset();
      this.glintColor.setColor(-8372020);
      this.enableAllGlints.setValue(true);

      for (aeK var2 : new ArrayList<>(this.glintSettings)) {
         this.deleteSetting(var2);
      }

      this.refreshSettingsPage();
   }

   public abstract boolean renderEffect(Object var1, Object var2, Object var3);

   public aCN getGlintColor() {
      return !this.isEnabled() ? DEFAULT_COLOR : this.glintColor;
   }

   public aCN getGlintColor(Object var1) {
      if (!this.isEnabled()) {
         return DEFAULT_COLOR;
      } else {
         aeK var2 = this.getGlintSetting(var1);
         return var2 != null ? var2.avS() : this.glintColor;
      }
   }

   public boolean stackHasEnabledCustomSetting(Object var1) {
      aeK var2 = this.getGlintSetting(var1);
      return var2 != null && var2.isEnabled();
   }

   public aeK getGlintSetting(Object var1) {
      for (aeK var3 : this.glintSettings) {
         if (var3.avR() != null && var3.avR().getItem() == var1) {
            return var3;
         }
      }

      return null;
   }

   protected void deleteSetting(aeK var1) {
      this.glintSettings.remove(var1);
   }

   public void setLegacy(boolean var1) {
      this.legacy = var1;
   }

   public boolean isLegacy() {
      return this.legacy;
   }

   public boolean isDisableAllGlints() {
      return this.isEnabled() && this.enableAllGlints.isFalse();
   }
}
