package net.badlion.a;
import mc.*;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.util.zip.ZipFile;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

@aBN
@aBO
public class dF {
   private net.badlion.clientcommon.util.az itemStitching = new net.badlion.clientcommon.util.az(true);
   private dF.a renderImprovements = dF.a.EXPERIMENTAL;
   private net.badlion.clientcommon.util.az weather = new net.badlion.clientcommon.util.az(true);
   private net.badlion.clientcommon.util.az reducedChunkUpdates = new net.badlion.clientcommon.util.az(true);
   private net.badlion.clientcommon.util.az fogEnabled = new net.badlion.clientcommon.util.az(true);
   private net.badlion.clientcommon.util.az worldSwitchDirtScreen = new net.badlion.clientcommon.util.az(true);
   @Deprecated
   private aCN chatNameColor = new aCN(-1);
   @Deprecated
   private net.badlion.clientcommon.util.az newChat = new net.badlion.clientcommon.util.az(false);
   @Deprecated
   private net.badlion.clientcommon.util.az chatFpsBoost = new net.badlion.clientcommon.util.az(true);
   @Deprecated
   private net.badlion.clientcommon.util.az clearGlass = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az disableAcheievements = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az disablePortalTextures = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az disableMobInSpawner = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az disableSpawnerParticles = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az disableLavaParticles = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az disableMapRendering = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az checkGlError = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az disableParticleLighting = new net.badlion.clientcommon.util.az(false);
   private dF.c badlionCloakType = dF.c.RECTANGLE;
   private dF.e headIconType = dF.e.NONE;
   private dF.h watermarkLocation = dF.h.ABOVE_INVENTORY;
   private dF.g shieldLocation = dF.g.ARM;
   @Deprecated
   private abF.b tabIconPosition = abF.b.BEFORE_PING;
   @Deprecated
   private MutableDouble globalScale = new MutableDouble(1.0);
   @Deprecated
   private MutableDouble hotbarBonusScaling = new MutableDouble(0.0);
   @Deprecated
   private MutableDouble crosshairBonusScaling = new MutableDouble(0.0);
   private MutableDouble wingsScaling = new MutableDouble(5.0);
   private net.badlion.clientcommon.util.az blockHarvestParticles = new net.badlion.clientcommon.util.az(true);
   private net.badlion.clientcommon.util.az persistMovement = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az centeredPotionInventory = new net.badlion.clientcommon.util.az(db.getInstance().fr() == aBS.v1_8);
   private net.badlion.clientcommon.util.az removeVanillaPotionHud = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az borderlessWindow = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az snapFitting = new net.badlion.clientcommon.util.az(true);
   private net.badlion.clientcommon.util.az editAlignment = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az modLocking = new net.badlion.clientcommon.util.az(true);
   private net.badlion.clientcommon.util.az modAlignment = new net.badlion.clientcommon.util.az(true);
   @Deprecated
   private net.badlion.clientcommon.util.az disableNametagsInF1 = new net.badlion.clientcommon.util.az(false);
   @Deprecated
   private net.badlion.clientcommon.util.az pingNumbers = new net.badlion.clientcommon.util.az(true);
   @Deprecated
   private net.badlion.clientcommon.util.az badlionIconsInTab = new net.badlion.clientcommon.util.az(true);
   @Deprecated
   private net.badlion.clientcommon.util.az badlionFontNameTags = new net.badlion.clientcommon.util.az(false);
   @Deprecated
   private net.badlion.clientcommon.util.az insiderNameTagsAndIcons = new net.badlion.clientcommon.util.az(true);
   @Deprecated
   private net.badlion.clientcommon.util.az blcIcons = new net.badlion.clientcommon.util.az(true);
   @Deprecated
   private net.badlion.clientcommon.util.az nametagBorders = new net.badlion.clientcommon.util.az(true);
   private net.badlion.clientcommon.util.az showCloaks = new net.badlion.clientcommon.util.az(true);
   private net.badlion.clientcommon.util.az showElytras = new net.badlion.clientcommon.util.az(true);
   private net.badlion.clientcommon.util.az showCloakParticles = new net.badlion.clientcommon.util.az(true);
   private net.badlion.clientcommon.util.az showCosmeticEffects = new net.badlion.clientcommon.util.az(true);
   private net.badlion.clientcommon.util.az showOwnParticles = new net.badlion.clientcommon.util.az(true);
   private net.badlion.clientcommon.util.az showWings = new net.badlion.clientcommon.util.az(true);
   private net.badlion.clientcommon.util.az showShield = new net.badlion.clientcommon.util.az(true);
   private net.badlion.clientcommon.util.az showHats = new net.badlion.clientcommon.util.az(true);
   private net.badlion.clientcommon.util.az showPets = new net.badlion.clientcommon.util.az(true);
   private net.badlion.clientcommon.util.az showBoots = new net.badlion.clientcommon.util.az(true);
   private net.badlion.clientcommon.util.az showHighDefSkins = new net.badlion.clientcommon.util.az(true);
   private net.badlion.clientcommon.util.az showItemCosmetics = new net.badlion.clientcommon.util.az(true);
   private net.badlion.clientcommon.util.az guiItemCosmetics = new net.badlion.clientcommon.util.az(true);
   @Deprecated
   private net.badlion.clientcommon.util.az headCosmeticsWithHelmet = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az headCosmeticsWithHelmet2 = new net.badlion.clientcommon.util.az(true);
   private MutableDouble itemCosmeticsScale = new MutableDouble(0.65);
   private net.badlion.clientcommon.util.az hideCosmeticsInEmotes = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az hideHeldItemsInEmotes = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az hideNameTagsInEmotes = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az hideArmorInEmotes = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az allEmotesInfinite = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az fpsBoost = new net.badlion.clientcommon.util.az(true);
   @Deprecated
   private net.badlion.clientcommon.util.az showF5NameTags = new net.badlion.clientcommon.util.az(false);
   @Deprecated
   private net.badlion.clientcommon.util.az nametagsTextShadow = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az spraySound = new net.badlion.clientcommon.util.az(true);
   private net.badlion.clientcommon.util.az guiDebug = new net.badlion.clientcommon.util.az(false);
   @Deprecated
   private net.badlion.clientcommon.util.az dynamicGuiMode = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az scrollableTooltip = new net.badlion.clientcommon.util.az(true);
   private net.badlion.clientcommon.util.az scrollableTooltipSmooth = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az scrollableSizeLimit = new net.badlion.clientcommon.util.az(false);
   private MutableDouble scrollableMaxHeight = new MutableDouble(30.0);
   private net.badlion.clientcommon.util.az disableTallGrass = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az disableDoubleTallGrass = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az disableFlowers = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az disableDoubleTallFlowers = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az disableFences = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az disableFenceGates = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az disableSkulls = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az disableSprays = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az enableOreOverlays = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az hideArmorStands = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az hideItemFrames = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az modelBobbingOnly = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az crosshairInF5 = new net.badlion.clientcommon.util.az(true);
   private net.badlion.clientcommon.util.az smoothLightning = new net.badlion.clientcommon.util.az(true);
   private MutableDouble globalOpacity = new MutableDouble(0.75);
   private MutableDouble playerRenderDistanceMultiplier = new MutableDouble(1.0);
   private MutableDouble passiveRenderDistanceMultiplier = new MutableDouble(1.0);
   private MutableDouble hostileRenderDistanceMultiplier = new MutableDouble(1.0);
   private MutableDouble miscRenderDistanceMultiplier = new MutableDouble(1.0);
   private net.badlion.clientcommon.util.az worldOptimization = new net.badlion.clientcommon.util.az(true);
   private net.badlion.clientcommon.util.az experimentalWorldOptimizations = new net.badlion.clientcommon.util.az(true);
   private net.badlion.clientcommon.util.az bufferImprovements = new net.badlion.clientcommon.util.az(true);
   private net.badlion.clientcommon.util.az multiCoreOptimization = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az tileEntityBatching = new net.badlion.clientcommon.util.az(true);
   private net.badlion.clientcommon.util.az signTextOptimization = new net.badlion.clientcommon.util.az(true);
   private net.badlion.clientcommon.util.az chunkBuildOptimization18 = new net.badlion.clientcommon.util.az(true);
   private net.badlion.clientcommon.util.az preExperimentalFpsBoost = new net.badlion.clientcommon.util.az(true);
   @Deprecated
   private net.badlion.clientcommon.util.az itemBatching = new net.badlion.clientcommon.util.az(true);
   private MutableDouble waterOpacity = new MutableDouble(1.0);
   private net.badlion.clientcommon.util.az hideStuckArrows = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az hideGroundArrows = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az buttonSounds = new net.badlion.clientcommon.util.az(false);
   @Deprecated
   private net.badlion.clientcommon.util.az batchItems = new net.badlion.clientcommon.util.az(true);
   private net.badlion.clientcommon.util.az backgroundBlur = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az liteBackgroundBlur = new net.badlion.clientcommon.util.az(true);
   private net.badlion.clientcommon.util.az showModFavoriteButtons = new net.badlion.clientcommon.util.az(false);
   @Deprecated
   private net.badlion.clientcommon.util.az chunkFaceCulling = new net.badlion.clientcommon.util.az(true);
   @Deprecated
   private MutableDouble chunkGroupSize = new MutableDouble(10.0);
   private net.badlion.clientcommon.util.az optimizedEntityMovement = new net.badlion.clientcommon.util.az(false);
   @Deprecated
   private net.badlion.clientcommon.util.az transparentResourcePacksMenuBackground = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az allowRunningInEmotes = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az seeOthersRunningEmotes = new net.badlion.clientcommon.util.az(true);
   private dF.d emotePerspective = dF.d.THIRD_PERSON;
   private dF.b chunkLoadingSpeed = dF.b.OFF;
   private dF.f occlusionCulling = dF.f.QUALITY;
   private MutableDouble minLod = new MutableDouble(0.0);
   private MutableBoolean noFog = new MutableBoolean(false);
   private MutableBoolean autoReconnect = new MutableBoolean(false);
   private MutableDouble autoReconnectSeconds = new MutableDouble(5.0);
   private MutableBoolean smartDisconnect = new MutableBoolean(false);
   private final net.badlion.clientcommon.util.az instantWorldLoad = new net.badlion.clientcommon.util.az(true);
   private final net.badlion.clientcommon.util.az useRawMouseInput = new net.badlion.clientcommon.util.az(true);
   private final MutableDouble gpuFencingThreshold = new MutableDouble(4.0);
   private net.badlion.clientcommon.util.az forceDisableRetina = new net.badlion.clientcommon.util.az(false);
   private net.badlion.clientcommon.util.az guiPreRender = new net.badlion.clientcommon.util.az(false);
   private MutableBoolean liteTextShadow = new MutableBoolean(true);
   private MutableBoolean liteFancyFont = new MutableBoolean(false);
   private MutableBoolean liteVanillaFont = new MutableBoolean(true);
   private MutableBoolean liteHideInF3 = new MutableBoolean(false);
   private MutableBoolean liteShowVanillaEscapeMenu = new MutableBoolean(false);
   private final net.badlion.clientcommon.util.az amdfsr = new net.badlion.clientcommon.util.az(false);
   private final MutableDouble amdfsrRes = new MutableDouble(0.8F);
   private final MutableBoolean compactModSquares = new MutableBoolean(false);
   private final MutableBoolean enhancedModSorting = new MutableBoolean(false);
   private transient net.badlion.clientcommon.util.az disableFrustumOptimisations = new net.badlion.clientcommon.util.az(false);
   private final MutableBoolean limitUnfocusedFPS = new MutableBoolean(true);
   private final MutableDouble unfocusedFPSLimitValue = new MutableDouble(60.0);
   private final MutableBoolean disableScroll = new MutableBoolean(false);
   private final MutableBoolean oldSingleplayerMenu = new MutableBoolean(false);
   private MT defaultFont = MT.ROBOTO_REGULAR;

   public dF.b getChunkLoadingSpeed() {
      return this.chunkLoadingSpeed;
   }

   public void setChunkLoadingSpeed(dF.b var1) {
      this.chunkLoadingSpeed = var1;
   }

   public void init() {
      boolean var1 = Mx.Ok().isSupported();
      if (!var1) {
         this.preExperimentalFpsBoost.a(false, LC.b("Only on 1.8"));
      }

      if (aKC.bEy()) {
         azX var2 = db.getInstance().fK();
         this.showCloaks.setValue(var2.q("ofShowCapes", true));
      }

      if (!db.getInstance().fr().is1_8()) {
         this.guiPreRender.a(false, LC.b("Only available on 1.8"));
      }

      if (!db.getInstance().fr().is1_19AndUp()) {
         this.multiCoreOptimization.a(false, LC.b("Only available on 1.19 and above"));
      }

      if (db.getInstance().fr().is1_21_5AndUp()) {
         this.multiCoreOptimization.a(false, LC.b("Disabled on 1.21.5 due to causing lag issues"));
      }

      if (!db.getInstance().fr().is1_16AndUp()) {
         this.bufferImprovements.a(false, LC.b("Only available on 1.16 and above"));
      } else if (this.bufferImprovements.booleanValue()) {
         aJC.b(aJC.bDC());
         aJC.reload();
      }

      if (db.iV.isPresent() && db.iV.get().Wg().aim()) {
         this.itemStitching.a(false, LC.b("Item stitching is incompatible with anti aliasing / anisotropic filtering"));
      }

      if (MG.dh("experimental_co")) {
         this.experimentalWorldOptimizations.a(false, LC.b("Experimental chunk optimizations under maintenance"));
      } else {
         MG.b("experimental_co", () -> this.experimentalWorldOptimizations.a(false, LC.b("Experimental chunk optimizations under maintenance")));
      }
   }

   public net.badlion.clientcommon.util.az getItemStitching() {
      return this.itemStitching;
   }

   public net.badlion.clientcommon.util.az getButtonSounds() {
      return this.buttonSounds;
   }

   public net.badlion.clientcommon.util.az getBackgroundBlur() {
      return db.eX() ? this.liteBackgroundBlur : this.backgroundBlur;
   }

   public net.badlion.clientcommon.util.az getShowModFavoriteButtons() {
      return this.showModFavoriteButtons;
   }

   public MutableDouble getWaterOpacity() {
      return this.waterOpacity;
   }

   public void setWatermarkLocation(dF.h var1) {
      this.watermarkLocation = var1;
   }

   public dF.h getWatermarkLocation() {
      return this.watermarkLocation;
   }

   public void setHeadIconType(dF.e var1) {
      this.headIconType = var1;
   }

   public dF.e getHeadIconType() {
      return this.headIconType;
   }

   public net.badlion.clientcommon.util.az getFpsBoost() {
      return this.fpsBoost;
   }

   public net.badlion.clientcommon.util.az getWorldOptimization() {
      return this.worldOptimization;
   }

   public net.badlion.clientcommon.util.az getExperimentalWorldOptimizations() {
      return this.experimentalWorldOptimizations;
   }

   public net.badlion.clientcommon.util.az getBufferImprovements() {
      return this.bufferImprovements;
   }

   public net.badlion.clientcommon.util.az getMultiCoreOptimization() {
      return this.multiCoreOptimization;
   }

   public net.badlion.clientcommon.util.az getSignTextOptimization() {
      return this.signTextOptimization;
   }

   public net.badlion.clientcommon.util.az getChunkBuildOptimization18() {
      return this.chunkBuildOptimization18;
   }

   public net.badlion.clientcommon.util.az getTileEntityBatching() {
      return this.tileEntityBatching;
   }

   public net.badlion.clientcommon.util.az getAdvancedFpsBoost() {
      return this.preExperimentalFpsBoost;
   }

   public void setWorldOptimization(boolean var1) {
      this.worldOptimization.setValue(var1);
   }

   public void setFpsBoost(boolean var1) {
      this.fpsBoost.setValue(var1);
   }

   public net.badlion.clientcommon.util.az isWeather() {
      return this.weather;
   }

   public void setWeather(boolean var1) {
      this.weather.setValue(var1);
   }

   public net.badlion.clientcommon.util.az isReducedChunkUpdates() {
      return this.reducedChunkUpdates;
   }

   public void setReducedChunkUpdates(boolean var1) {
      this.reducedChunkUpdates.setValue(var1);
   }

   public net.badlion.clientcommon.util.az isFogEnabled() {
      return this.fogEnabled;
   }

   public void setFogEnabled(boolean var1) {
      this.fogEnabled.setValue(var1);
   }

   public net.badlion.clientcommon.util.az isWorldSwitchDirtScreen() {
      return this.worldSwitchDirtScreen;
   }

   public void setWorldSwitchDirtScreen(boolean var1) {
      this.worldSwitchDirtScreen.setValue(var1);
   }

   public net.badlion.clientcommon.util.az getPersistMovement() {
      return this.persistMovement;
   }

   public net.badlion.clientcommon.util.az getCenteredPotionInventory() {
      return this.centeredPotionInventory;
   }

   public dF.c getBadlionCloakType() {
      return this.badlionCloakType;
   }

   public void setBadlionCloakType(dF.c var1) {
      this.badlionCloakType = var1;
   }

   public net.badlion.clientcommon.util.az getBorderlessWindow() {
      return this.borderlessWindow;
   }

   @Deprecated
   public net.badlion.clientcommon.util.az isNewChat() {
      return this.newChat;
   }

   @Deprecated
   public net.badlion.clientcommon.util.az isClearGlass() {
      return this.clearGlass;
   }

   public net.badlion.clientcommon.util.az isDisableAcheievements() {
      return this.disableAcheievements;
   }

   public net.badlion.clientcommon.util.az getDisablePortalTextures() {
      return this.disablePortalTextures;
   }

   public net.badlion.clientcommon.util.az getDisableMobInSpawner() {
      return this.disableMobInSpawner;
   }

   public net.badlion.clientcommon.util.az getDisableSpawnerParticles() {
      return this.disableSpawnerParticles;
   }

   public net.badlion.clientcommon.util.az getSnapFitting() {
      return this.snapFitting;
   }

   public net.badlion.clientcommon.util.az getEditAlignment() {
      return this.editAlignment;
   }

   public net.badlion.clientcommon.util.az getModAlignment() {
      return this.modAlignment;
   }

   public net.badlion.clientcommon.util.az getModLocking() {
      return this.modLocking;
   }

   public net.badlion.clientcommon.util.az getPingNumbers() {
      return this.pingNumbers;
   }

   public net.badlion.clientcommon.util.az getBadlionIconsInTab() {
      return this.badlionIconsInTab;
   }

   public net.badlion.clientcommon.util.az getShowCloaks() {
      return this.showCloaks;
   }

   public net.badlion.clientcommon.util.az getShowElytras() {
      return this.showElytras;
   }

   public net.badlion.clientcommon.util.az getShowCloakParticles() {
      return this.showCloakParticles;
   }

   public net.badlion.clientcommon.util.az getShowCosmeticEffects() {
      return this.showCosmeticEffects;
   }

   public net.badlion.clientcommon.util.az getShowWings() {
      return this.showWings;
   }

   public net.badlion.clientcommon.util.az getShowShield() {
      return this.showShield;
   }

   public net.badlion.clientcommon.util.az getShowHats() {
      return this.showHats;
   }

   public net.badlion.clientcommon.util.az getShowPets() {
      return this.showPets;
   }

   public net.badlion.clientcommon.util.az getShowBoots() {
      return this.showBoots;
   }

   public net.badlion.clientcommon.util.az getShowHighDefSkins() {
      return this.showHighDefSkins;
   }

   public net.badlion.clientcommon.util.az getShowItemCosmetics() {
      return this.showItemCosmetics;
   }

   public net.badlion.clientcommon.util.az getGuiItemCosmetics() {
      return this.guiItemCosmetics;
   }

   public net.badlion.clientcommon.util.az getHeadCosmeticsWithHelmet() {
      return this.headCosmeticsWithHelmet2;
   }

   public MutableDouble getItemCosmeticsScale() {
      return this.itemCosmeticsScale;
   }

   public net.badlion.clientcommon.util.az getHideCosmeticsInEmotes() {
      return this.hideCosmeticsInEmotes;
   }

   public net.badlion.clientcommon.util.az getHideHeldItemsInEmotes() {
      return this.hideHeldItemsInEmotes;
   }

   public net.badlion.clientcommon.util.az getAllEmotesInfinite() {
      return this.allEmotesInfinite;
   }

   public net.badlion.clientcommon.util.az getHideNameTagsInEmotes() {
      return this.hideNameTagsInEmotes;
   }

   public net.badlion.clientcommon.util.az getHideArmorInEmotes() {
      return this.hideArmorInEmotes;
   }

   public dF.g getShieldLocation() {
      return this.shieldLocation;
   }

   public void setShieldLocation(dF.g var1) {
      this.shieldLocation = var1;
   }

   @Deprecated
   @aBP
   public MutableDouble getHotbarBonusScaling() {
      return this.hotbarBonusScaling;
   }

   @Deprecated
   @aBP
   public MutableDouble getCrosshairBonusScaling() {
      return this.crosshairBonusScaling;
   }

   @aBP
   public MutableDouble getWingsScaling() {
      return this.wingsScaling;
   }

   @aBP
   public float getActualWingsScale() {
      return XG.v((this.wingsScaling.floatValue() + 5.0F) / 10.0F, 0.5F, 1.0F);
   }

   @aBP
   public net.badlion.clientcommon.util.az getBlockHarvestParticles() {
      return this.blockHarvestParticles;
   }

   public net.badlion.clientcommon.util.az getSpraySound() {
      return this.spraySound;
   }

   public net.badlion.clientcommon.util.az getGuiDebug() {
      return this.guiDebug;
   }

   public net.badlion.clientcommon.util.az getScrollableTooltip() {
      return this.scrollableTooltip;
   }

   public net.badlion.clientcommon.util.az getScrollableTooltipSmooth() {
      return this.scrollableTooltipSmooth;
   }

   public net.badlion.clientcommon.util.az getScrollableSizeLimit() {
      return this.scrollableSizeLimit;
   }

   public MutableDouble getScrollableMaxHeight() {
      return this.scrollableMaxHeight;
   }

   public net.badlion.clientcommon.util.az getDisableTallGrass() {
      return this.disableTallGrass;
   }

   public net.badlion.clientcommon.util.az getHideArmorStands() {
      return this.hideArmorStands;
   }

   public net.badlion.clientcommon.util.az getHideItemFrames() {
      return this.hideItemFrames;
   }

   public net.badlion.clientcommon.util.az getDisableDoubleTallGrass() {
      return this.disableDoubleTallGrass;
   }

   public net.badlion.clientcommon.util.az getDisableFlowers() {
      return this.disableFlowers;
   }

   public net.badlion.clientcommon.util.az getDisableDoubleTallFlowers() {
      return this.disableDoubleTallFlowers;
   }

   public net.badlion.clientcommon.util.az getDisableFences() {
      return this.disableFences;
   }

   public net.badlion.clientcommon.util.az getDisableFenceGates() {
      return this.disableFenceGates;
   }

   public net.badlion.clientcommon.util.az getDisableSkulls() {
      return this.disableSkulls;
   }

   public net.badlion.clientcommon.util.az getEnableOreOverlays() {
      return this.enableOreOverlays;
   }

   @aBP
   public net.badlion.clientcommon.util.az getModelBobbingOnly() {
      return this.modelBobbingOnly;
   }

   public net.badlion.clientcommon.util.az getDisableSprays() {
      return this.disableSprays;
   }

   public net.badlion.clientcommon.util.az getDisableLavaParticles() {
      return this.disableLavaParticles;
   }

   public net.badlion.clientcommon.util.az getRemoveVanillaPotionHud() {
      return this.removeVanillaPotionHud;
   }

   public net.badlion.clientcommon.util.az getCrosshairInF5() {
      return this.crosshairInF5;
   }

   public net.badlion.clientcommon.util.az getSmoothLightning() {
      return this.smoothLightning;
   }

   public net.badlion.clientcommon.util.az getDisableMapRendering() {
      return this.disableMapRendering;
   }

   public net.badlion.clientcommon.util.az getCheckGlError() {
      return this.checkGlError;
   }

   public net.badlion.clientcommon.util.az getDisableParticleLighting() {
      return this.disableParticleLighting;
   }

   public MutableDouble getGlobalOpacity() {
      return this.globalOpacity;
   }

   public MutableDouble getPlayerRenderDistanceMultiplier() {
      return this.playerRenderDistanceMultiplier;
   }

   public MutableDouble getPassiveRenderDistanceMultiplier() {
      return this.passiveRenderDistanceMultiplier;
   }

   public MutableDouble getHostileRenderDistanceMultiplier() {
      return this.hostileRenderDistanceMultiplier;
   }

   public MutableDouble getMiscRenderDistanceMultiplier() {
      return this.miscRenderDistanceMultiplier;
   }

   public net.badlion.clientcommon.util.az getHideStuckArrows() {
      return this.hideStuckArrows;
   }

   public net.badlion.clientcommon.util.az getHideGroundArrows() {
      return this.hideGroundArrows;
   }

   public net.badlion.clientcommon.util.az getAllowRunningInEmotes() {
      return this.allowRunningInEmotes;
   }

   public net.badlion.clientcommon.util.az getSeeOthersRunningEmotes() {
      return this.seeOthersRunningEmotes;
   }

   public dF.d getEmotePerspective() {
      if (this.emotePerspective == dF.d.FIRST_PERSON) {
         this.emotePerspective = dF.d.THIRD_PERSON;
      }

      return this.emotePerspective;
   }

   public void setEmotePerspective(dF.d var1) {
      this.emotePerspective = var1;
   }

   public void setOcclusionCulling(dF.f var1) {
      this.occlusionCulling = var1;
   }

   public dF.f getOcclusionCulling() {
      return this.occlusionCulling;
   }

   public MutableDouble getMinLod() {
      return this.minLod;
   }

   public net.badlion.clientcommon.util.az getOptimizedEntityMovement() {
      return this.optimizedEntityMovement;
   }

   public MutableBoolean getNoFog() {
      return this.noFog;
   }

   public MutableBoolean getAutoReconnect() {
      return this.autoReconnect;
   }

   public MutableDouble getAutoReconnectSeconds() {
      return this.autoReconnectSeconds;
   }

   public MutableBoolean getSmartDisconnect() {
      return this.smartDisconnect;
   }

   public net.badlion.clientcommon.util.az getInstantWorldLoad() {
      return this.instantWorldLoad;
   }

   public MutableBoolean getLiteTextShadow() {
      return this.liteTextShadow;
   }

   public MutableBoolean getLiteFancyFont() {
      return this.liteFancyFont;
   }

   public MutableBoolean getLiteVanillaFont() {
      return this.liteVanillaFont;
   }

   public MutableBoolean getLiteHideInF3() {
      return this.liteHideInF3;
   }

   public MutableBoolean getLiteShowVanillaEscapeMenu() {
      return this.liteShowVanillaEscapeMenu;
   }

   public boolean hasAutoReconnect() {
      return this.autoReconnect.isTrue() && this.autoReconnectSeconds.getValue() > 0.0;
   }

   public boolean hasSignOptimizations() {
      return this.getFpsBoost().booleanValue() && this.signTextOptimization.booleanValue();
   }

   public boolean hasChunkBuildOptimizations18() {
      return this.getFpsBoost().booleanValue() && this.chunkBuildOptimization18.booleanValue();
   }

   public boolean hasInstanceWorldLoad() {
      return this.instantWorldLoad.booleanValue() && this.getFpsBoost().booleanValue();
   }

   public net.badlion.clientcommon.util.az getShowOwnParticlesFP() {
      return this.showOwnParticles;
   }

   public net.badlion.clientcommon.util.az getGuiPreRender() {
      return this.guiPreRender;
   }

   public MutableDouble getGpuFencingThreshold() {
      return this.gpuFencingThreshold;
   }

   public net.badlion.clientcommon.util.az getUseRawInput() {
      return this.useRawMouseInput;
   }

   public net.badlion.clientcommon.util.az getForceDisableRetina() {
      return this.forceDisableRetina;
   }

   public net.badlion.clientcommon.util.az getAMDFSR() {
      return this.amdfsr;
   }

   public MutableDouble getAmdfsrRes() {
      return this.amdfsrRes;
   }

   public MutableBoolean getCompactModSquares() {
      return this.compactModSquares;
   }

   public MutableBoolean getEnhancedModSorting() {
      return this.enhancedModSorting;
   }

   public MutableBoolean getLimitUnfocusedFPS() {
      return this.limitUnfocusedFPS;
   }

   public MutableDouble getUnfocusedFPSLimitValue() {
      return this.unfocusedFPSLimitValue;
   }

   public MT getDefaultFont() {
      return this.defaultFont;
   }

   public void setDefaultFont(MT var1) {
      this.defaultFont = var1;
   }

   public static int getUnfocusedFPSLimit() {
      Yl var0 = db.getInstance().getActiveModProfile();
      if (var0 != null) {
         dF var1 = var0.getBetterframesConfig();
         MutableBoolean var2 = var1.getLimitUnfocusedFPS();
         MutableDouble var3 = var1.getUnfocusedFPSLimitValue();
         if (var2 != null && var3 != null && var2.isTrue()) {
            return var3.intValue();
         }
      }

      return -1;
   }

   public net.badlion.clientcommon.util.az getDisableFrustumOptimisations() {
      return this.disableFrustumOptimisations;
   }

   public MutableBoolean getDisableScroll() {
      return this.disableScroll;
   }

   public MutableBoolean getOldSingleplayerMenu() {
      return this.oldSingleplayerMenu;
   }

   public static boolean isScrollingDisabled() {
      Yl var0 = db.getInstance().getWrapper().getActiveModProfile();
      return var0 == null ? false : var0.getBetterframesConfig().getDisableScroll().isTrue();
   }

   public static boolean forceReadRetinaToggle() {
      dE var0 = dE.ig();
      if (var0 == null) {
         return false;
      } else {
         File var1 = new File(db.minecraft.UE(), "BLClient-Mod-Profiles/");
         File var2 = new File(var1, var0.hN() + ".zip");
         if (!var2.exists()) {
            return false;
         } else {
            try (
               ZipFile var3 = new ZipFile(var2);
               InputStream var5 = var3.getInputStream(var3.getEntry("data.json"));
               BufferedReader var7 = net.badlion.clientcommon.util.x.j(var5);
            ) {
               String var9 = var7.readLine();
               var9 = var9.substring(var9.indexOf("\"forceDisableRetina\":"));
               var9 = var9.substring(var9.indexOf("{"), var9.indexOf("},"));
               var9 = var9.substring(var9.indexOf(":") + 1);
               return Boolean.parseBoolean(var9);
            } catch (Exception var63) {
               var63.printStackTrace();
               return false;
            }
         }
      }
   }

   private static enum a {
      EXPERIMENTAL,
      DEFAULT;
   }

   public static enum b {
      PERFORMANCE(8, LC.cW("Performance")),
      BALANCE(4, LC.cW("Balance")),
      QUALITY(2, LC.cW("Quality")),
      OFF(0, LC.cW("Off"));

      int speed;
      String niceName;

      private b(int var3, String var4) {
         this.speed = var3;
         this.niceName = var4;
      }

      public int getSpeed() {
         return this.speed;
      }

      @Override
      public String toString() {
         return LC.translate(this.niceName);
      }
   }

   public static enum c {
      RECTANGLE(LC.cW("Rectangle")),
      CURVED_RECTANGLE(LC.cW("Curved Rectangle")),
      DYNAMIC_CURVE(LC.cW("Dynamic Curved"));

      private final String niceName;

      private c(String var3) {
         this.niceName = var3;
      }

      @Override
      public String toString() {
         return LC.translate(this.niceName);
      }
   }

   public static enum d {
      @Deprecated
      FIRST_PERSON(LC.cW("First Person"), 0),
      SECOND_PERSON(LC.cW("Second Person"), 2),
      THIRD_PERSON(LC.cW("Third Person"), 1);

      private final String name;
      private final int index;

      private d(String var3, int var4) {
         this.name = var3;
         this.index = var4;
      }

      public String getName() {
         return LC.translate(this.name);
      }

      public int getIndex() {
         return this.index;
      }
   }

   public static enum e {
      NONE,
      ONE,
      TWO,
      THREE;
   }

   public static enum f {
      PERFORMANCE(1000, LC.cW("Performance")),
      BALANCE(500, LC.cW("Balance")),
      QUALITY(200, LC.cW("Quality")),
      OFF(0, LC.cW("Off"));

      int speed;
      String niceName;

      private f(int var3, String var4) {
         this.speed = var3;
         this.niceName = var4;
      }

      public int getSpeed() {
         return this.speed;
      }

      @Override
      public String toString() {
         return LC.translate(this.niceName);
      }
   }

   public static enum g {
      ARM,
      BACK;
   }

   public static enum h {
      ABOVE_INVENTORY(LC.cW("Above Inventory")),
      UNDER_INVENTORY(LC.cW("Under Inventory")),
      BOTTOM_RIGHT(LC.cW("Bottom Right"));

      private final String niceName;

      private h(String var3) {
         this.niceName = var3;
      }

      @Override
      public String toString() {
         return LC.translate(this.niceName);
      }
   }
}
