package net.badlion.a;
import mc.*;

import com.google.gson.JsonElement;
import java.lang.reflect.Field;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;
import net.badlion.clientcommon.event.Event;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class Ys implements Yq {
   private static final Logger LOGGER = LogManager.getLogger(Ys.class);
   protected transient Us gameInstance;
   protected transient String name;
   protected transient List<String> names = new ArrayList<>();
   protected transient String description;
   private transient Future<?> reloadingFuture;
   private transient boolean forceDisabled = false;
   private transient boolean forceEnabled = false;
   private transient String forceReason = "";
   private final transient boolean enableDefault;
   private transient boolean shouldUseSettingsCategorySquares;
   private transient String currentCategoryShown = "";
   @aBP
   private boolean favorite;
   @aBP
   private boolean enabled;
   @aBP
   protected int zIndex = 100;
   @Deprecated
   @aBP
   private double fontOffset;
   @aBP
   private boolean blcLiteModAdded = false;
   protected transient boolean forceAddMod = false;
   protected transient int index;
   protected transient net.badlion.clientcommon.util.aU iconDimension;
   protected transient WJ iconTexture;
   protected transient String iconTextureKey;
   protected transient boolean forceNoLiteIcon = false;
   protected transient boolean hasModOptions = true;
   public transient int offsetX;
   public transient int offsetY;
   private final transient net.badlion.clientcommon.util.az changed = new net.badlion.clientcommon.util.az(false);
   private transient boolean showInModslist = true;
   private transient String wikiUrl = null;
   private final transient List<Yu> modCredits = new ArrayList<>();
   private final transient Set<YK> modTags = new HashSet<>();
   private final transient Set<Yv> modFilters = new HashSet<>();
   private transient ayS section;
   private transient boolean implemented = true;
   private final transient Set<net.badlion.clientcommon.event.a> registeredEvents = EnumSet.noneOf(net.badlion.clientcommon.event.a.class);
   private transient boolean eventsRegistered = false;
   private transient boolean supportsDisableInF3 = true;
   private transient net.badlion.clientcommon.util.cx<?> refreshSettingsPageCallback;
   @aBP
   protected Set<String> toggledCategories;
   @aBP
   private net.badlion.clientcommon.util.ak disableInF3 = new net.badlion.clientcommon.util.ak(false);

   public Ys(String var1, String var2, boolean var3, Yv... var4) {
      this(var1, var2, var3, false, var4);
   }

   public Ys(String var1, String var2, boolean var3, boolean var4, Yv... var5) {
      this.name = var1;
      this.description = var2;
      this.enabled = var3;
      this.enableDefault = var3;
      this.shouldUseSettingsCategorySquares = var4;
      this.names.add(this.name);
      this.iconDimension = new net.badlion.clientcommon.util.aU(50, 50);
      this.modFilters.addAll(Arrays.asList(var5));
      if (!net.badlion.clientcommon.mods.render.bF.class.equals(this.getClass().getSuperclass())
         && !net.badlion.clientcommon.mods.render.aO.class.equals(this.getClass().getSuperclass())) {
         this.setSupportsDisableInF3(false);
      }
   }

   @Override
   public Set<YK> getModTags() {
      return this.modTags;
   }

   @Override
   public Set<Yv> getModFilters() {
      return this.modFilters;
   }

   @Override
   public void registerKeybinds(Yr var1) {
   }

   @Override
   public ayS getSection() {
      return this.section;
   }

   public void setSection(ayS var1) {
      var1.s(this);
      this.section = var1;
   }

   @Override
   public void init() {
      this.gameInstance = db.minecraft;
      this.getDisableInF3().ao(db.getInstance().getWrapper().getActiveModProfile().getHideModsInF3());
   }

   public void setShowInModslist(boolean var1) {
      this.showInModslist = var1;
   }

   @Override
   public boolean isShowInModslist() {
      return this.showInModslist;
   }

   @Override
   public void registerEvent(net.badlion.clientcommon.event.a var1) {
      if (this.registeredEvents.add(var1)) {
         if (this.isEnabled()) {
            this.getActiveModProfile().registerEvent(this, var1);
            this.eventsRegistered = true;
         }
      }
   }

   @Override
   public boolean isEventRegistered(net.badlion.clientcommon.event.a var1) {
      return this.registeredEvents.contains(var1);
   }

   @Override
   public void handleDisallowedMods(aGE var1) {
      if (var1 != null) {
         if (var1.Tw()) {
            this.forceDisabled = true;
         }
      } else {
         this.forceDisabled = false;
      }
   }

   @Override
   public void setForceDisabled(boolean var1) {
      this.forceDisabled = var1;
   }

   @Override
   public void setForceEnabled(boolean var1) {
      this.forceEnabled = var1;
   }

   public void setForceReason(String var1) {
      this.forceReason = var1;
   }

   @Override
   public void handleForce(String var1, boolean var2) {
      Field var3 = null;
      Class var4 = this.getClass();

      while (var3 == null) {
         try {
            var3 = var4.getDeclaredField(var1);
         } catch (NoSuchFieldException var7) {
            if (var4.isAssignableFrom(Ys.class)) {
               LOGGER.debug("Failed to force {} for mod {}", var1, this.getName());
               return;
            }

            var4 = var4.getSuperclass();
         }
      }

      var3.setAccessible(true);

      try {
         net.badlion.clientcommon.util.az var5 = (net.badlion.clientcommon.util.az)var3.get(this);
         if (var5.getForceReason() == null) {
            var5.Z(var2);
         }
      } catch (Exception var6) {
         LOGGER.debug("Failed to setForce {} for mod {}", var1, this.getName(), var6);
      }
   }

   public void setZIndex(int var1) {
      this.zIndex = var1;
   }

   @Override
   public int getZIndex() {
      return this.zIndex;
   }

   @Override
   public boolean isCurrentlyEnabled() {
      return this.enabled;
   }

   @aBP
   @Override
   public boolean isEnabled() {
      return !this.isForceDisabled() && (this.enabled || this.isForceEnabled());
   }

   @Override
   public void setEnabled(boolean var1) {
      boolean var2 = this.enabled;
      if (!var1 && this.eventsRegistered) {
         for (net.badlion.clientcommon.event.a var6 : this.registeredEvents) {
            this.getActiveModProfile().unregisterEvent(this, var6);
         }

         this.eventsRegistered = false;
      } else if (var1 && !this.eventsRegistered) {
         for (net.badlion.clientcommon.event.a var4 : this.registeredEvents) {
            this.getActiveModProfile().registerEvent(this, var4);
         }

         this.eventsRegistered = true;
      }

      this.enabled = var1;
      if (var2 != var1) {
         db.jn.clearCache();
      }
   }

   @Override
   public void toggle() {
      this.setEnabled(!this.isEnabled());
   }

   @Override
   public boolean isChanged() {
      return this.changed.isTrue();
   }

   public void setChanged(boolean var1) {
      this.changed.setValue(var1);
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      return new LinkedHashMap<>();
   }

   @Override
   public void reset() {
      this.getDisableInF3().hA(db.getInstance().getWrapper().getActiveModProfile().getHideModsInF3().getValue());
      this.refreshSettingsPage();
   }

   public void refreshSettingsPage() {
      yM var1 = db.getInstance().fI().r(nc.rb());
      if (var1 instanceof nc) {
         ((nc)var1).d(this);
      }
   }

   protected <T> net.badlion.clientcommon.util.cx<T> refreshSettingsPageCallback() {
      if (this.refreshSettingsPageCallback == null) {
         this.refreshSettingsPageCallback = var1 -> this.refreshSettingsPage();
      }

      return (net.badlion.clientcommon.util.cx<T>)this.refreshSettingsPageCallback;
   }

   @Override
   public String getName() {
      return this.name;
   }

   @Override
   public String getDescriptor() {
      Ys var1 = this.getParentMod();
      return var1 != null ? var1.getDescriptor() : this.name.replaceAll(" ", "_").toLowerCase(Locale.ROOT);
   }

   @Override
   public List<String> getNames() {
      return this.names;
   }

   @Override
   public String getDescription() {
      return LC.translate(this.description);
   }

   @Override
   public String getDisplayName() {
      return LC.translate(this.name);
   }

   @Override
   public void onEvent(Event var1, aiG.a var2) {
      if (var2 == aiG.a.MEDIUM) {
         this.onEvent(var1);
      }
   }

   @Override
   public void onEvent(Event var1) {
   }

   @Override
   public net.badlion.clientcommon.util.aU getIconDimension() {
      return this.iconDimension;
   }

   @Override
   public WJ getIconTexture() {
      this.checkTextureKey();
      return this.iconTexture;
   }

   @Override
   public String getIconTextureKey() {
      this.checkTextureKey();
      return this.iconTextureKey;
   }

   @Override
   public boolean isFavorite() {
      return this.favorite;
   }

   @Override
   public void setFavorite(boolean var1) {
      this.favorite = var1;
   }

   @Override
   public boolean isForceDisabled() {
      return this.forceDisabled;
   }

   @Override
   public boolean isForceEnabled() {
      return this.forceEnabled;
   }

   @Override
   public String getForceReason() {
      return this.forceReason;
   }

   public void setWikiUrl(String var1) {
      this.wikiUrl = var1;
   }

   @Override
   public String getWikiUrl() {
      return this.wikiUrl;
   }

   @Override
   public List<Yu> getModCredits() {
      return this.modCredits;
   }

   public void addModCredits(Yu var1) {
      this.modCredits.add(var1);
   }

   public boolean isEnabledByDefault() {
      return this.enableDefault;
   }

   @Override
   public boolean isImplemented() {
      return this.implemented;
   }

   public void setImplemented(boolean var1) {
      this.implemented = var1;
   }

   @Override
   public void clearEvents() {
      this.registeredEvents.clear();
   }

   protected Yl getActiveModProfile() {
      return db.getInstance().getWrapper().getActiveModProfile();
   }

   public void setDynamicallyEnabled() {
      this.getActiveModProfile().addDynamicallyEnabledMod(this);
   }

   @Override
   public void handleModServerSetting(String var1, JsonElement var2, boolean var3) {
   }

   @Override
   public void resetModServerSettings() {
   }

   @Override
   public void setSupportsDisableInF3(boolean var1) {
      this.supportsDisableInF3 = var1;
   }

   @Override
   public boolean doesSupportDisableInF3() {
      return this.supportsDisableInF3;
   }

   @Override
   public net.badlion.clientcommon.util.ak getDisableInF3() {
      return this.disableInF3;
   }

   public void setShouldUseSettingsCategorySquares(boolean var1) {
      this.shouldUseSettingsCategorySquares = var1;
   }

   public boolean isShouldUseSettingsCategorySquares() {
      return this.shouldUseSettingsCategorySquares;
   }

   public String getCurrentCategoryShown() {
      return this.currentCategoryShown;
   }

   public void setCurrentCategoryShown(String var1) {
      this.currentCategoryShown = var1;
   }

   public Set<String> getToggledCategories() {
      if (this.toggledCategories == null) {
         this.toggledCategories = new HashSet<>();
         this.toggledCategories.add(LC.b("Advanced Settings"));
         this.toggledCategories.add(LC.b("Glow"));
         this.toggledCategories.add(LC.b("Blood"));
         this.toggledCategories.add(LC.b("Customizer"));
      }

      return this.toggledCategories;
   }

   public static String getSinceVersion(Class<?> var0) {
      try {
         String var1 = var0.getAnnotation(aBX.class).bpW();
         if (!var1.matches("(?!\\.)(\\d+(\\.\\d+)+)(?![\\d.])$")) {
            throw new IllegalArgumentException("@SinceVersion annotation for class " + var0.getName() + " is not valid!");
         } else {
            return var1;
         }
      } catch (NullPointerException var2) {
         return null;
      }
   }

   public static String getSinceVersion(Field var0) {
      try {
         String var1 = var0.getAnnotation(aBX.class).bpW();
         if (!var1.matches("(?!\\.)(\\d+(\\.\\d+)+)(?![\\d.])$")) {
            throw new IllegalArgumentException("@SinceVersion annotation for field " + var0.getName() + " is not valid!");
         } else {
            return var1;
         }
      } catch (NullPointerException var2) {
         return null;
      }
   }

   public static Map<zu<?>, String> addOrSetCategory(Map<String, Map<zu<?>, String>> var0, YJ var1) {
      return addOrSetCategory(var0, var1.getName());
   }

   public static Map<zu<?>, String> addOrSetCategory(Map<String, Map<zu<?>, String>> var0, String var1) {
      Map var2 = (Map)var0.get(var1);
      if (var2 != null) {
         return var2;
      } else {
         LinkedHashMap var3 = new LinkedHashMap();
         var0.put(var1, var3);
         return var3;
      }
   }

   @Override
   public String getCurrentOptionsKey() {
      if (!this.shouldUseSettingsCategorySquares) {
         return this.getName();
      } else {
         String var1 = this.getName();
         if (this.currentCategoryShown != null) {
            var1 = var1 + this.currentCategoryShown;
         }

         return var1;
      }
   }

   private void checkTextureKey() {
      if (this.iconTexture == null) {
         try {
            this.iconTexture = db.jd.dY(this.getIconPath());
            URL var1 = this.getClass().getResource("/assets/minecraft/" + this.iconTexture.ais());
            if (var1 != null) {
               this.iconTextureKey = db.jl.ad("mod-icon-" + this.getName(), this.iconTexture.ais());
            }
         } catch (Exception var2) {
         }
      }
   }

   protected String getIconPath() {
      return "blc/textures/mod/menu/icon/" + this.name.replace(" ", "").toLowerCase(Locale.US) + ".png";
   }

   @Override
   public boolean isForceAdded() {
      return this.forceAddMod;
   }

   @Override
   public boolean isModAdded() {
      if (this.isEnabled() && !this.blcLiteModAdded) {
         this.blcLiteModAdded = true;
      }

      return this.forceAddMod || this.blcLiteModAdded;
   }

   @Override
   public boolean hasModOptions() {
      return this.hasModOptions;
   }

   @Override
   public void setModAdded(boolean var1) {
      this.blcLiteModAdded = var1;
   }

   public Ys getParentMod() {
      return null;
   }

   @Override
   public void setDisabled() {
      this.setEnabled(false);
   }

   public void reloadTextures() {
      if (this.reloadingFuture != null && !this.reloadingFuture.isDone()) {
         db.getInstance().fJ().a(new aHI().lM(this.getDisplayName()).lN(LC.b("Please wait for the current reload to finish.")).a(aHH.a.ERROR).byS());
      } else {
         this.reloadingFuture = db.jg.cT();
      }
   }

   @Override
   public At.a getCustomBackButtonCallback() {
      return null;
   }

   @Override
   public net.badlion.clientcommon.util.bo getCategory() {
      return db.getInstance().getActiveModProfile().getModCategories().bCi().stream().filter(var1 -> var1.bCp().contains(this)).findFirst().orElse(null);
   }

   @Override
   public boolean isSupportingModSquareSizes() {
      return false;
   }
}
