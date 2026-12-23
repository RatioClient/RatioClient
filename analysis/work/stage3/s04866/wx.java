package net.badlion.a;
import mc.*;

import com.google.common.base.Function;
import com.google.gson.JsonObject;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.SystemUtils;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class wx extends yM {
   protected static final Logger LOGGER = LogManager.getLogger(wx.class);
   private static wx QU = null;
   protected final Map<wF, List<zV.a>> QV = new HashMap<>();
   protected EN<?> BI;
   protected zV Ew;
   protected boolean QW = false;
   protected boolean QX = false;
   protected boolean QY = false;
   protected aDi QZ = null;
   protected boolean Ra = false;
   protected JsonObject Rb = null;
   protected boolean Rc = false;
   protected JsonObject Rd = null;
   protected boolean Re = false;
   protected JsonObject Rf = null;
   protected long Rg = 0L;
   protected boolean Rh = false;
   protected JsonObject Ri = null;
   protected long Rj = 0L;
   protected wF Rk;
   protected wF Rl;
   protected boolean Rm = false;
   protected final String ED;

   public wx(String var1) {
      this.ED = var1;
      this.aM(true);
      this.aN(db.minecraft.kA() == null);
      this.b(this.sO(), null);
      QU = this;
   }

   protected abstract wF sO();

   @Override
   public void tick() {
      super.tick();
      if (!this.QW && db.getInstance().eY().bsc() == null) {
         db.getInstance().eY().brV();
         this.QW = true;
      }

      if (!this.QX && db.getInstance().eY().bsc() != null) {
         this.QX = true;

         for (aCU var3 : db.getInstance().eY().bsc().buK()) {
            switch (var3.brv()) {
               case CAPE:
                  if (!this.QY) {
                     this.QY = true;

                     try {
                        this.QZ = (aDi)db.iR.fromJson(var3.bry(), aDi.class);
                     } catch (Exception var5) {
                        LOGGER.catching(var5);
                     }
                  }
                  break;
               case SHIELD:
                  this.Ra = true;
                  this.Rb = var3.bry();
                  break;
               case BOW:
                  this.Rc = true;
                  this.Rd = var3.bry();
                  break;
               case MASK:
               case NOSE:
               case EYES:
                  this.Re = true;
                  this.Rf = var3.bry();
                  break;
               case BANDANA:
                  this.Rh = true;
                  this.Ri = var3.bry();
            }
         }

         this.qX();
      }
   }

   @Override
   public void close(boolean var1) {
      super.close(var1);
      db.getInstance().getModProfileManager().aoe();
      QU = null;
   }

   public void a(wF var1, zV.a... var2) {
      this.a(var1, Arrays.asList(var2));
   }

   public void a(wF var1, List<zV.a> var2) {
      Object var3 = this.QV.get(var1);
      if (var3 == null) {
         var3 = new ArrayList();
         this.QV.put(var1, (List<zV.a>)var3);
      }

      var3.addAll(var2);
   }

   private void qX() {
      String var1 = wF.COSMETICS.getName();
      ArrayList var2 = new ArrayList();
      if (this.QY) {
         if (this.QZ == null) {
            this.QZ = new aDi();
         }

         var2.add(this.a(var1, LC.b("Cloak Type"), this.QZ.bub(), dF.c.values(), var1x -> {
            this.QZ.c(var1x);
            db.getInstance().eY().a(aNH.CAPE, (JsonObject)db.iR.toJsonTree(this.QZ));
         }));
         var2.add(this.a(var1, LC.b("Cloak Shoulders"), LC.b("Disable/Enable the shoulder part on your cloak"), new MutableBoolean(this.QZ.buc()), var1x -> {
            this.QZ.hj(var1x.booleanValue());
            db.getInstance().eY().a(aNH.CAPE, (JsonObject)db.iR.toJsonTree(this.QZ));
         }));
      }

      if (this.Ra) {
         var2.add(this.a(var1, LC.b("Shield Location"), aDg.fromGlobalData(this.Rb), aDg.values(), var1x -> {
            if (this.Rb == null) {
               this.Rb = new JsonObject();
            }

            this.Rb.addProperty("location", var1x.name());
            db.getInstance().eY().a(aNH.SHIELD, this.Rb);
         }));
      }

      if (this.Rc) {
         var2.add(this.a(var1, LC.b("Bow Location"), aDg.fromGlobalData(this.Rd), aDg.values(), var1x -> {
            if (this.Rd == null) {
               this.Rd = new JsonObject();
            }

            this.Rd.addProperty("location", var1x.name());
            db.getInstance().eY().a(aNH.BOW, this.Rd);
         }));
      }

      if (this.Re) {
         double var3 = 0.0;
         if (this.Rf != null && this.Rf.has("location")) {
            var3 = this.Rf.get("location").getAsDouble();
         }

         var2.add(this.a(var1, LC.b("Face Cosmetic Location"), new DecimalFormat("0.0"), -1.0F, 1.0F, 0.1F, new MutableDouble(var3), (var1x, var2x) -> {
            if (System.currentTimeMillis() - 600L > this.Rg) {
               this.Rg = System.currentTimeMillis();
               db.jp.a(() -> {
                  if (this.Rf == null) {
                     this.Rf = new JsonObject();
                  }

                  this.Rf.addProperty("location", var2x);
                  db.getInstance().eY().a(aNH.EYES, this.Rf);
               }, 600L);
            }
         }));
      }

      if (this.Rh) {
         double var5 = 0.0;
         if (this.Ri != null && this.Ri.has("location")) {
            var5 = this.Ri.get("location").getAsDouble();
         }

         var2.add(this.a(var1, LC.b("Bandana Location"), new DecimalFormat("0.0"), -1.0F, 1.0F, 0.1F, new MutableDouble(var5), (var1x, var2x) -> {
            if (System.currentTimeMillis() - 600L > this.Rj) {
               this.Rj = System.currentTimeMillis();
               db.jp.a(() -> {
                  if (this.Ri == null) {
                     this.Ri = new JsonObject();
                  }

                  this.Ri.addProperty("location", var2x);
                  db.getInstance().eY().a(aNH.BANDANA, this.Ri);
               }, 600L);
            }
         }));
      }

      this.a(wF.COSMETICS, var2);
      if (this.Ew != null) {
         this.Ew.Bl();
      }
   }

   protected void bw(String var1) {
      if (!this.Rm) {
         this.Rl = this.Rk;
         this.Rm = true;
         this.Ew.n(this.xw());
      }

      this.Ew.aK(var1);
   }

   protected void xv() {
      this.Rm = false;
      this.b(this.Rl == null ? this.Rk : this.Rl, null);
   }

   protected List<zV.a> xw() {
      ArrayList var1 = new ArrayList();

      for (Entry var3 : this.QV.entrySet()) {
         if (var3.getKey() != null && !((wF)var3.getKey()).equals(wF.NONE)) {
            for (zV.a var5 : (List)var3.getValue()) {
               if (var5 != null) {
                  var1.add(var5);
               }
            }
         }
      }

      return var1;
   }

   public void b(wF var1) {
      this.b(var1, null);
   }

   protected void b(wF var1, List<zV.a> var2) {
      this.Rk = var1;
      if (this.Ew != null) {
         if (var2 != null) {
            this.Ew.n(var2);
         } else {
            this.Ew.n(this.c(var1));
            if (this.Ew.isRegistered()) {
               this.Ew.Bj().Bz().nF();
               this.Ew.reset();
            }
         }
      }

      if (this.BI != null && !this.Rm) {
         this.BI.Eg().cf(null);
      }
   }

   public static wF xx() {
      return QU == null ? wF.NONE : QU.Rk;
   }

   public void xy() {
      Yl var1 = db.getInstance().getWrapper().getActiveModProfile();
      dE var2 = db.getInstance().fu();
      dF var3 = var1.getBetterframesConfig();
      KV var4 = db.getInstance().eZ();
      dM var5 = var1.getFriendSettings();
      eb var6 = var1.getSlideoutSettings();
      OG var7 = db.getInstance().fl();
      this.a(var3);
      this.b(var3);
      this.a(var2, var3);
      this.a(var2, var4, var5, var7, var1.getLocalPartySettings(), var1.getRemotePartySettings());
      this.a(var3, var2, var6);
      this.d(var3);
      this.e(var3);
      this.xz();
   }

   private void a(dF var1) {
      String var2 = wF.GENERAL.getName();
      this.a(
         wF.GENERAL,
         this.bx(var2),
         this.a(
            var2,
            LC.b("Gui Debug"),
            LC.b("Enable / Disable Debug on GUI editor {0}Helps the developers to investigate any GUI issues", "\n"),
            var1.getGuiDebug(),
            var1x -> var1.getGuiDebug().setValue(var1x.getValue())
         ),
         this.a(
            var2,
            LC.b("Smart Disconnect"),
            LC.b("Shows a popup making sure you want to disconnect from a world / server."),
            var1.getSmartDisconnect(),
            var1x -> var1.getSmartDisconnect().setValue(var1x.getValue())
         ),
         this.a(
            var2,
            LC.b("Auto Reconnect"),
            LC.b("Automatically reconnect to servers when you get disconnected."),
            var1.getAutoReconnect(),
            var1x -> var1.getAutoReconnect().setValue(var1x.getValue())
         ),
         this.a(var2, LC.b("Badlion Logo Location"), var1.getWatermarkLocation(), dF.h.values(), var1::setWatermarkLocation),
         this.a(var2, LC.b("Auto Reconnect Seconds"), new DecimalFormat("0"), 3.0F, 15.0F, 1.0F, var1.getAutoReconnectSeconds(), null),
         db.getInstance().fr().is1_16AndUp() && db.minecraft.Vt()
            ? this.a(var2, LC.b("BLC Menu's"), LC.b("Data Pack Editor"), db.getInstance().fu().iw())
            : null
      );
      if (db.eX()) {
         this.a(
            wF.GENERAL,
            this.bx(LC.b("Mods")),
            this.a(var2, LC.b("Mod Text Shadow"), LC.b("Enable / Disable Text Shadow on mods"), var1.getLiteTextShadow(), var0 -> db.jn.clearCache()),
            this.a(var2, LC.b("Mod Badlion Font"), LC.b("Enable / Disable Badlion font on mods"), var1.getLiteFancyFont(), var0 -> {
               db.jn.clearCache();

               for (Yq var2x : db.getInstance().getActiveModProfile().getAllMods()) {
                  if (var2x instanceof net.badlion.clientcommon.mods.render.bF) {
                     ((net.badlion.clientcommon.mods.render.bF)var2x).aqW();
                  }
               }
            }),
            this.a(var2, LC.b("Mod Vanilla Font"), LC.b("Enable / Disable Vanilla font on mods"), var1.getLiteVanillaFont(), var0 -> db.jn.clearCache()),
            this.a(
               var2,
               LC.b("Hide Mods in F3"),
               LC.b("Hides mods in the debug screen that have support for it"),
               var1.getLiteHideInF3(),
               var1x -> var1.getLiteHideInF3().setValue(var1x.getValue())
            )
         );
      }

      if (SystemUtils.IS_OS_WINDOWS && !db.getInstance().fr().is1_14AndUp()) {
         this.a(wF.GENERAL, this.a(var2, LC.b("Use Raw Mouse Input"), var1.getUseRawInput(), var0 -> net.badlion.clientcommon.util.bs.hB(var0.isTrue())));
      }

      this.a(wF.GENERAL, this.a(var2, LC.b("Disable Scroll Wheel"), LC.b("Disable scrolling in the hotbar"), var1.getDisableScroll(), null));
   }

   private void b(dF var1) {
      String var2 = wF.GRAPHICS.getName();
      String var3 = LC.b("Render Options");
      this.a(
         wF.GRAPHICS,
         this.bx(var2),
         this.a(
               var2,
               LC.b("Modern Keybind Handling"),
               LC.b("Enable / Disable not having to press movement keys again after closing inventory or other GUIs."),
               var1.getPersistMovement(),
               null
            )
            .d(LC.b("Persist"), LC.b("Movement")),
         this.a(var2, LC.b("Scrollable Tooltips"), LC.b("Enable / Disable scrollable tooltips"), var1.getScrollableTooltip(), null),
         this.a(var2, LC.b("Scrollable Size Limit"), LC.b("Enable / Disable height limit for scrollables"), var1.getScrollableSizeLimit(), null),
         this.a(var2, LC.b("Scrollable Max Height"), new DecimalFormat("0"), 0.0F, 50.0F, 1.0F, var1.getScrollableMaxHeight(), null)
      );
      if (var1.getScrollableTooltip().isTrue()) {
         this.a(
            wF.GRAPHICS,
            this.a(
               var2,
               LC.b("Scrollable Tooltips Smooth Mode"),
               LC.b("Move the tooltip rendering up and down instead of removing the first lines"),
               var1.getScrollableTooltipSmooth(),
               null
            )
         );
      }

      this.a(
         wF.GRAPHICS,
         this.bx(var3),
         this.a(var3, LC.b("Fix Item Stitching"), LC.b("Removes pixel cracks in items"), var1.getItemStitching(), var0 -> db.jg.cT()),
         this.a(var3, LC.b("Weather"), LC.b("Enable / Disable the weather"), var1.isWeather(), null),
         this.a(var3, LC.b("Dirt Screen"), LC.b("Turn on/off the dirt screen you see when you change worlds."), var1.isWorldSwitchDirtScreen(), null),
         !db.getInstance().fr().is1_18AndUp()
            ? this.a(
               var3,
               LC.b("Centered Potion Inventory"),
               LC.b("Always keep your inventory center when you have potion effects."),
               var1.getCenteredPotionInventory(),
               null
            )
            : null,
         this.a(var3, LC.b("Borderless Fullscreen"), var1.getBorderlessWindow(), var0 -> {
            if (db.minecraft.UC()) {
               try {
                  db.getInstance().getWrapper().handleFullScreen();
               } catch (Exception var2x) {
               }
            }
         }),
         this.a(var3, LC.b("Block Harvest Particles"), var1.getBlockHarvestParticles(), null),
         this.a(var3, LC.b("Model Bobbing Only"), LC.b("Eliminate the world bobbing, if view bobbing is enabled."), var1.getModelBobbingOnly(), null),
         this.a(var3, LC.b("Disable Achievements"), LC.b("Disable in-game achievement notifications."), var1.isDisableAcheievements(), null),
         this.a(
            var3,
            LC.b("Crosshair in F5"),
            LC.b("Disable / enable the crosshair in F5."),
            var1.getCrosshairInF5(),
            var0 -> db.getInstance().getActiveModProfile().getCrosshair().bej().setValue(var0.getValue())
         ),
         db.getInstance().fr().is1_12AndUp()
            ? this.a(
               var3, LC.b("Hide Vanilla PotionStatus"), LC.b("Turn on/off the vanilla minecraft potionstatus hud."), var1.getRemoveVanillaPotionHud(), null
            )
            : null
      );
      boolean var4 = aKC.bEy() && db.getInstance().fr().is1_19AndUp();
      if (!db.getInstance().ft() && !var4) {
         this.a(wF.GRAPHICS, this.a(var3, LC.b("No Fog"), LC.b("Disables Fog"), var1.getNoFog(), null));
      }
   }

   private void a(dE var1, dF var2) {
      String var3 = LC.b("FPS Boost");
      String var4 = LC.b("Visuals");
      String var5 = LC.b("Render Distance");
      String var6 = LC.b("Extra");
      dF.f[] var7 = dF.f.values();
      dF.b[] var8 = dF.b.values();
      ArrayUtils.reverse(var7);
      ArrayUtils.reverse(var8);
      net.badlion.clientcommon.util.cx var9 = var0 -> {};
      this.a(
         wF.BETTER_FRAMES,
         this.bx(var3),
         this.a(
            var3,
            LC.b("FPS Boost/Improved Rendering"),
            LC.b("Speeds up the Font rendering and general miscellaneous improvements"),
            var2.getFpsBoost(),
            var0 -> db.jn.clearCache()
         ),
         this.a(
            var3,
            LC.b("Chunk Optimizations"),
            LC.b("Optimize GPU load to speed up chunk Rendering. Not recommended for integrated graphics cards"),
            var2.getWorldOptimization(),
            var0 -> {
               db.minecraft.Vg();
               db.jr.onSettingsChanged();
            },
            db.jq::Nf
         ),
         db.getInstance().fr().is1_19AndUp()
            ? this.a(
               var3,
               LC.b("Experimental Chunk Optimizations"),
               LC.b("Experimental Chunk Optimizations"),
               var2.getExperimentalWorldOptimizations(),
               var0 -> {
                  if (var0.isTrue() && db.getInstance().getActiveModProfile().getShaders().isEnabled()) {
                     db.getInstance()
                        .fI()
                        .d(new qk(LC.b("Betterframes"), LC.b("Please disable BLC Shaders to use experimental Chunk Optimisations"), null, null, null));
                     var0.setFalse();
                  } else {
                     db.minecraft.Vg();
                     db.jr.onSettingsChanged();
                  }
               },
               Mn::Nf
            )
            : null,
         this.a(
            var3,
            LC.b("Tile Entity VBOs"),
            LC.b("Enable / Disable Tile Entity VBOs"),
            var2.getTileEntityBatching(),
            null,
            () -> !aKl.cKt && !db.getInstance().fr().is1_12AndUp() ? Collections.singletonList(LC.b("Not supported on your GPU")) : Collections.emptyList()
         ),
         this.a(var3, LC.b("Buffer Improvements"), LC.b("Enable / Disable Buffer Improvements"), var2.getBufferImprovements(), var0 -> {
            if (var0.booleanValue()) {
               aJC.b(aJC.bDC());
            } else {
               aJC.b(aJE.cJW);
            }

            aJC.reload();
         }),
         this.a(var3, LC.b("MultiCore Optimization"), LC.b("Recommended for Low end systems"), var2.getMultiCoreOptimization(), var1x -> {
            var2.getMultiCoreOptimization().setValue(var1x.getValue());
            if (net.badlion.clientcommon.redirect.e.cpU != null) {
               net.badlion.clientcommon.redirect.e.cpU.boT();
            }
         }),
         this.a(
            var3,
            LC.b("Limit Unfocused FPS"),
            LC.b("Limit FPS to a custom value when the game is out of focus/minimized, to prevent unnecessary CPU usage"),
            var2.getLimitUnfocusedFPS(),
            var1x -> {
               this.close();
               yM var2x = db.getInstance().fI().k(rb());
               if (var2x != null) {
                  var2x.aY(true);
                  var2x.b(this.zH());
                  var2x.g(this.zI());
                  String var3x = this.BI.Eg().DU();
                  if (var3x != null && !var3x.trim().isEmpty()) {
                     ((wx)var2x).BI.Eg().cf(var3x);
                     ((wx)var2x).bw(var3x);
                     ((wx)var2x).Rm = false;
                  } else {
                     ((wx)var2x).b(wF.BETTER_FRAMES);
                  }
               }
            }
         ),
         var2.getLimitUnfocusedFPS().isFalse()
            ? null
            : this.a(
               var3,
               LC.b("Unfocused FPS Limit"),
               LC.b("Unfocused FPS limit value"),
               new DecimalFormat("0"),
               10.0F,
               200.0F,
               1.0F,
               var2.getUnfocusedFPSLimitValue(),
               null
            )
      );
      this.a(wF.BETTER_FRAMES, this.a(var3, LC.b("Entity FPS Boost"), LC.b("Renders Entities and Items faster"), var2.getAdvancedFpsBoost(), var9, Mx.Ok()::Nf));
      if ((SystemUtils.IS_OS_MAC || SystemUtils.IS_OS_MAC_OSX) && db.getInstance().fr().is1_14AndUp()) {
         this.a(
            wF.BETTER_FRAMES,
            this.a(
               var3,
               LC.b("Disable Retina Display"),
               LC.b(
                  "Enable / Disable MacOS Retina Display Scaling{0}This option will increase performance, but reduce the visual quality of your game.{0}{0}Note: A game restart is required to apply this setting.",
                  "\n"
               ),
               var2.getForceDisableRetina(),
               var0 -> db.getInstance()
                  .fJ()
                  .a(new aHI().lM(LC.b("Restart Required")).lN(LC.b("A restart is required to apply this setting")).a(aHH.a.INFO).byS())
            )
         );
      }

      String[] var10 = new String[]{LC.b("Default"), LC.b("Half"), LC.b("Quarter"), LC.b("Eighth"), LC.b("Sixteenth")};
      this.a(
         wF.BETTER_FRAMES,
         this.a(
            var3, LC.b("Fast Entity Collision"), LC.b("Speeds up entity collision checks, useful for Singleplayer"), var2.getOptimizedEntityMovement(), null
         ),
         this.a(var3, LC.b("Async Lighting"), LC.b("Improves FPS of lighting"), var2.getSmoothLightning(), null),
         this.a(var3, LC.b("GUI Pre Render [Experimental]"), LC.b("Improves static GUI rendering performance", "\n"), var2.getGuiPreRender(), null),
         this.a(var3, LC.b("Entity Culling"), LC.b("Prevents non-visible entities from taking up performance"), var2.getOcclusionCulling(), var7, var1x -> {
            net.badlion.clientcommon.util.by.update();
            var2.setOcclusionCulling(var1x);
         }, dF.f::toString),
         this.a(var3, LC.b("Texture Resolution"), LC.b("Adjust your texture pack resolution."), var10[Mb.Nb().Na()], var10, var2x -> {
            int var3x = 0;
            int var4x = 0;

            for (String var8x : var10) {
               if (var8x.equals(var2x)) {
                  var3x = var4x;
                  break;
               }

               var4x++;
            }

            var2.getMinLod().setValue(var3x);
            Mb.Nb().MZ();
         }, var0 -> var0),
         this.a(
            var3,
            LC.b("Improved Lazy Chunk Loading"),
            LC.b("Improved Chunk loading, loads chunks smoother over multiple ticks"),
            var2.getChunkLoadingSpeed(),
            var8,
            var1x -> {
               azX var2x = db.getInstance().fK();
               var2.setChunkLoadingSpeed(var1x);
               var2x.k("ofLazyChunkLoading", var1x != dF.b.OFF);
               var2x.save();
            },
            dF.b::toString
         )
      );
      this.a(
         wF.BETTER_FRAMES,
         this.bx(var4),
         this.a(var4, LC.b("Minimal Portal Textures"), var2.getDisablePortalTextures(), null),
         this.a(var4, LC.b("Hide Tall Grass"), var2.getDisableTallGrass(), var0 -> db.minecraft.Vg()),
         this.a(var4, LC.b("Hide Double Tall Grass"), var2.getDisableDoubleTallGrass(), var0 -> db.minecraft.Vg()),
         this.a(var4, LC.b("Hide Flowers"), var2.getDisableFlowers(), var0 -> db.minecraft.Vg()),
         this.a(var4, LC.b("Hide Double Tall Flowers"), var2.getDisableDoubleTallFlowers(), var0 -> db.minecraft.Vg()),
         this.a(var4, LC.b("Hide Fences"), var2.getDisableFences(), var0 -> db.minecraft.Vg()),
         this.a(var4, LC.b("Hide Fence Gates"), var2.getDisableFenceGates(), var0 -> db.minecraft.Vg()),
         this.a(var4, LC.b("Hide Skulls"), var2.getDisableSkulls(), var0 -> db.minecraft.Vg()),
         this.a(
            var4, LC.b("Hide Armor Stands"), LC.b("Hide armor stands and their armor/held items. Does not hide name tags."), var2.getHideArmorStands(), null
         ),
         this.a(var4, LC.b("Hide Item Frames"), var2.getHideItemFrames(), null),
         this.a(var4, LC.b("Hide Maps In Item Frames"), var2.getDisableMapRendering(), null),
         this.a(var4, LC.b("Hide Stuck Arrows"), LC.b("Hide arrows stuck in players."), var2.getHideStuckArrows(), null),
         this.a(var4, LC.b("Hide Ground Arrows"), LC.b("Hide arrows stuck in the ground."), var2.getHideGroundArrows(), null),
         this.a(
            var4,
            LC.b("Hide Particle Lighting"),
            LC.b("Make particles unaffected by world lighting (always max brightness)."),
            var2.getDisableParticleLighting(),
            null
         ),
         this.a(var4, LC.b("Hide Lava Particles"), var2.getDisableLavaParticles(), null),
         this.a(var4, LC.b("Hide Mob in Spawner"), var2.getDisableMobInSpawner(), null),
         this.a(var4, LC.b("Hide Spawner Particles"), var2.getDisableSpawnerParticles(), null)
      );
      this.a(
         wF.BETTER_FRAMES,
         this.bx(var5),
         this.a(var4, LC.b("Player Render Distance"), new DecimalFormat("0.00"), 0.1F, 1.0F, 0.01F, var2.getPlayerRenderDistanceMultiplier(), null),
         this.a(var4, LC.b("Passive Entity Render Distance"), new DecimalFormat("0.00"), 0.1F, 1.0F, 0.01F, var2.getPassiveRenderDistanceMultiplier(), null),
         this.a(var4, LC.b("Hostile Entity Render Distance"), new DecimalFormat("0.00"), 0.1F, 1.0F, 0.01F, var2.getHostileRenderDistanceMultiplier(), null),
         this.a(var4, LC.b("Misc. Entity Render Distance"), new DecimalFormat("0.00"), 0.1F, 1.0F, 0.01F, var2.getMiscRenderDistanceMultiplier(), null)
      );
      this.a(
         wF.BETTER_FRAMES,
         this.bx(var6),
         this.a(var6, LC.b("Check glError"), var2.getCheckGlError(), null),
         this.a(var6, LC.b("Do memory debug"), var1.hM(), null),
         this.a(
            var6,
            LC.b("Profiler"),
            LC.b("Start"),
            () -> db.getInstance()
               .fI()
               .d(
                  new qk(
                     LC.b("Badlion Profiler"),
                     LC.b("This will run a 1 minute performance test during gameplay.{0}Please play the game as normal if experiencing issues.", "\n"),
                     LC.b("Ok"),
                     LC.b("Cancel"),
                     var0 -> {
                        if (var0) {
                           xA();
                        }
                     }
                  )
               )
         )
      );
   }

   private void c(dF var1) {
      String var2 = LC.b("Test");
      net.badlion.clientcommon.util.az var3 = var1.getChunkBuildOptimization18();
      if (!db.getInstance().fr().is1_8()) {
         var3.a(false, LC.b("Only for 1.8"));
      }

      if (!db.getInstance().fr().is1_8() || !db.iW.aeF()) {
         var1.getAMDFSR().a(false, LC.b("Only for 1.8 for testing and OpenGL 4.3"));
      }

      if (db.getInstance().fr() != aBS.v1_19_3 || !db.getInstance().ft()) {
         var1.getDisableFrustumOptimisations().a(false, LC.b("Only for 1.19.3 OF"));
      }

      this.a(
         wF.BETTER_FRAMES,
         this.bx(var2),
         this.a(var2, LC.b("Enable AMD FSR 1.0"), LC.b("Enable / Disable AMD FSR 1.0"), var1.getAMDFSR(), null),
         this.a(
            var2,
            LC.b("AMD FSR Resolution {0}", "%"),
            LC.b("{0} of resolution to render at", "%"),
            new DecimalFormat("#.#"),
            0.1F,
            0.8F,
            0.1F,
            var1.getAmdfsrRes(),
            (var0, var1x) -> {
               if (!var0.Gr() && db.getInstance().fY().lC != null) {
                  int var2x = db.minecraft.UH();
                  int var3x = db.minecraft.UI();
                  db.getInstance().fY().lC.as((int)(var2x * var1x), (int)(var3x * var1x));
               }
            }
         ),
         this.a(var2, LC.b("Sign Text Optimization"), var1.getSignTextOptimization(), null),
         this.a(var2, LC.b("Chunk Build Optimization"), var3, null),
         db.getInstance().fr().ordinal() >= aBS.v1_21_9.ordinal()
            ? null
            : this.a(var2, LC.b("Faster World Loading"), LC.b("Skips Chunk generation to load world faster"), var1.getInstantWorldLoad(), null),
         this.a(var2, LC.b("Disable Frustum Optimisations"), var1.getDisableFrustumOptimisations(), null)
      );
   }

   private void a(dE var1, KV var2, dM var3, OG var4, dQ var5, dV var6) {
      String var7 = LC.b("Friends");
      String var8 = LC.b("Chat");
      String var9 = LC.b("Parties");
      this.a(
         wF.FRIENDS,
         this.bx(var7),
         this.a(var7, LC.b("Show Current Server to Friends"), var3.jc(), var1x -> var2.zc()),
         this.a(var7, LC.b("Notify Friend Status Change"), LC.b("Show a notification when your friend goes online or offline"), var3.jd(), null),
         this.a(
            var7,
            LC.b("Notify Only Favorite Friends"),
            LC.b("When enabled & status change notifications are enabled it will only alert you for favorite friends"),
            var3.je(),
            null
         ),
         this.a(var7, LC.b("Show last online to friends"), var3.jf(), var1x -> var2.zc()),
         this.a(
            var7,
            LC.b("Inform about offline friend requests"),
            LC.b("Shows a notification when you launch the game and you received friend requests while being offline"),
            var1.hQ(),
            null
         ),
         this.a(var7, LC.b("Friends"), LC.b("Toggle Friends"), db.getInstance().getWrapper().getActiveModProfile().getFriendSettings().iZ()),
         this.a(var7, LC.b("Allow Invites From"), var2.LG(), aGd.values(), var1x -> {
            aGd var2x = var2.LG();
            var2.a(var1x);
            if (var1x != var2x) {
               var2.zc();
            }
         }),
         this.a(var7, LC.b("Status"), var2.LD().bxo(), KV.aqI, var1x -> {
            aGe var2x = var2.LD().bxo();
            var2.b(var1x);
            if (var2x != var1x) {
               var2.zc();
            }
         })
      );
      this.a(
         wF.FRIENDS,
         this.bx(var8),
         this.a(var7, LC.b("Notify On New PM"), LC.b("Show a notification when a friend sends you a private message"), var1.hO(), null),
         this.a(var7, LC.b("Notify On New Public Message"), LC.b("Show a notification when someones sends a message in the public channels"), var1.hP(), null),
         this.a(var7, LC.b("BLC Chat"), LC.b("Open BLC Chat"), var1.hu())
      );
      this.a(
         wF.FRIENDS,
         this.bx(var9),
         this.a(var9, LC.b("Party Join/Leave Notifications"), var5.jw(), var1x -> var5.jw().setValue(var1x.booleanValue())),
         this.a(var9, LC.b("Party"), LC.b("Open Party Menu"), db.getInstance().getWrapper().getActiveModProfile().getLocalPartySettings().jv()),
         !var4.Rs() ? null : this.a(var9, LC.b("Allow Party Invites From"), var6.jz(), aHV.values(), var2x -> {
            if (var4.Rs() && var2x != var6.jz()) {
               aHV var3x = var6.jz();
               var6.a(var2x);
               if (!var4.Rx().Rm()) {
                  var6.a(var3x);
               }
            }
         }, aHV::getTranslation)
      );
   }

   private void a(dF var1, dE var2, eb var3) {
      String var4 = LC.b("Menus");
      String var5 = LC.b("Notifications");
      String var6 = LC.b("Animations");
      this.a(wF.MENUS, this.bx(var4));
      this.a(wF.MENUS, this.a(var4, LC.b("In Game Mod Menu Position"), var2.hl(), nd.getTypes(), var2x -> {
         var2.a(var2x);
         boolean var3x = db.minecraft.kA() == null;
         if (var3x || var2x == nd.SLIDEOUT_SQUARE) {
            db.getInstance().fI().o(oK.class);
         } else if (db.getInstance().fu().hz().isTrue() && asw.isOnSkyblock()) {
            db.getInstance().fI().a(oK.class, false);
         }

         if (!var3x) {
            this.close();
            yM var4x = db.getInstance().fI().k(rb());
            if (var4x != null) {
               ((wx)var4x).b(wF.MENUS);
               var4x.b(this.zH());
               var4x.g(this.zI());
            }
         }
      }, nd::getNiceName));
      this.a(
         wF.MENUS,
         db.eX() ? this.a(var4, LC.b("Vanilla ESC Menu Layout"), var1.getLiteShowVanillaEscapeMenu(), var1x -> {
            Class var2x = this.zI();
            if (hm.class.equals(var2x) || hL.class.equals(var2x)) {
               if (var1x.booleanValue()) {
                  this.g(hL.class);
               } else {
                  this.g(hm.class);
               }
            }
         }) : null,
         this.a(var4, LC.b("Badlion Button Sounds"), var1.getButtonSounds(), null),
         this.a(var4, LC.b("Menu Background Blur"), LC.b("Will reduce FPS when menus are open."), var1.getBackgroundBlur(), null),
         !db.getInstance().fr().is1_19_4AndUp()
            ? null
            : this.a(
               var4,
               LC.b("Old Single Player world Menu"),
               LC.b("Show old singleplayer world creation menu (1.19.4+ only)"),
               var1.getOldSingleplayerMenu(),
               null
            )
      );
      if (!db.eX()) {
         this.a(wF.MENUS, this.a(var4, LC.b("Show Favorite Button For Mod Menu"), var1.getShowModFavoriteButtons(), null));
      }

      this.a(
         wF.MENUS,
         this.a(var4, LC.b("BLC Menu's"), LC.b("Mod Menu Keybind"), var3.jv()),
         this.a(var4, LC.b("BLC Menu's"), LC.b("Global Search Keybind"), var2.ht()),
         this.a(var4, LC.b("UI Scale"), var2.hy(), Kb.values(), var2x -> {
            var2.a(var2x);
            this.close();
            yM var3x = db.getInstance().fI().k(rb());
            if (var3x != null) {
               ((wx)var3x).b(wF.MENUS);
               var3x.b(this.zH());
               var3x.g(this.zI());
            }
         }, Kb::getName),
         this.a(var4, LC.b("Show Skyblock Infobar Menu"), LC.b("Displays Infobar When Skyblock Menu Is Open"), var2.hz(), var0 -> {
            Nt.aAN.dn(var0.booleanValue());
            if (var0.isFalse()) {
               db.getInstance().fI().o(oK.class);
            }
         }),
         this.a(var4, LC.b("Enhanced Mod Sorting"), LC.b("Enhances mod overview by showing enabled mods first"), var1.getEnhancedModSorting(), null),
         this.a(
            var4,
            LC.b("Menu Font"),
            var1.getDefaultFont(),
            new MT[]{MT.ROBOTO_REGULAR, MT.OPEN_SANS_SEMIBOLD, MT.OPEN_SANS_REGULAR},
            var1::setDefaultFont,
            var0 -> {
               switch (var0) {
                  case ROBOTO_REGULAR:
                  default:
                     return "BLC 4.0";
                  case OPEN_SANS_SEMIBOLD:
                     return "BLC 3.0";
                  case OPEN_SANS_REGULAR:
                     return "BLC 2.0";
               }
            }
         ),
         this.bx(var5),
         this.a(var5, LC.b("Outline On Notifications"), var2.hH(), null),
         this.a(var5, LC.b("Rounded Corners On Notifications"), var2.hG(), null),
         this.a(var5, LC.b("Allow Notifications From Servers"), var2.hJ(), null),
         this.a(
            var5,
            LC.b("Show Example Notification"),
            LC.b("Show"),
            () -> db.getInstance().fJ().a(new aHI().lM(LC.b("Example Notification")).lN(LC.b("This is an example notification")).a(aHH.a.INFO).byS())
         ),
         this.a(var5, LC.b("Notification Position"), var2.hF(), new dS[]{dS.TOP_LEFT, dS.TOP_RIGHT, dS.BOTTOM_LEFT, dS.BOTTOM_RIGHT}, var2::a),
         this.a(var5, LC.b("Notification Slide Speed"), new DecimalFormat("0"), 0.0F, 1000.0F, 1.0F, var2.hI(), null),
         this.bx(var6),
         this.a(var5, LC.b("Menu Animations"), LC.b("Enable / Disable menu animations."), var2.hK(), null),
         this.a(var5, LC.b("Menu Animation Speed"), new DecimalFormat("0.0"), 0.2F, 2.0F, 0.1F, var2.hL(), null)
      );
   }

   private void d(dF var1) {
      String var2 = wF.COSMETICS.getName();
      this.a(
         wF.COSMETICS,
         this.bx(var2),
         this.a(
            var2,
            LC.b("Sprays"),
            LC.b("Turn on/off sprays."),
            new MutableBoolean(!var1.getDisableSprays().booleanValue()),
            var1x -> var1.getDisableSprays().setValue(!var1x.booleanValue())
         ),
         this.a(var2, LC.b("Spray Sound"), LC.b("Turn on/off the sound sprays make."), var1.getSpraySound(), null),
         this.a(var2, LC.b("Cloaks"), LC.b("Turn on/off cloak cosmetics."), var1.getShowCloaks(), var0 -> {
            azX var1x = db.getInstance().fK();
            var1x.k("ofShowCapes", var0.getValue());
         }),
         this.a(var2, LC.b("Elytras"), LC.b("Turn on/off elytra cosmetics."), var1.getShowElytras(), null),
         this.a(var2, LC.b("Cosmetic Particles"), LC.b("Turn on/off cosmetic particles."), var1.getShowCloakParticles(), null),
         this.a(
            var2, LC.b("Cosmetic Particles in First Person"), LC.b("Displays your own particles spawning in first person"), var1.getShowOwnParticlesFP(), null
         ),
         this.a(
            var2,
            LC.b("Cosmetic Effects"),
            LC.b("Turn on/off cosmetic effects. Not compatible with fast render and shaders."),
            var1.getShowCosmeticEffects(),
            null
         ),
         this.a(var2, LC.b("Wings"), LC.b("Turn on/off wing cosmetics."), var1.getShowWings(), null),
         this.a(var2, LC.b("Shields"), LC.b("Turn on/off shield cosmetics."), var1.getShowShield(), null),
         this.a(var2, LC.b("Hats"), LC.b("Turn on/off hats cosmetics."), var1.getShowHats(), null),
         this.a(var2, LC.b("Companions"), LC.b("Turn on/off companions."), var1.getShowPets(), null),
         this.a(var2, LC.b("Boots"), LC.b("Turn on/off boots."), var1.getShowBoots(), null),
         this.a(var2, LC.b("HD Skins"), LC.b("Turn on/off HD skins."), var1.getShowHighDefSkins(), null),
         this.a(var2, LC.b("Item Cosmetics"), LC.b("Turn on/off in-game item cosmetics."), var1.getShowItemCosmetics(), null),
         this.a(var2, LC.b("GUI Item Cosmetics"), LC.b("Turn on/off item cosmetics in your inventory."), var1.getGuiItemCosmetics(), null),
         this.a(
            var2,
            LC.b("Head Cosmetics With Helmet"),
            LC.b("Turn on/off head cosmetics when players are wearing helmets."),
            var1.getHeadCosmeticsWithHelmet(),
            null
         ),
         this.a(var2, LC.b("Item Cosmetics First-Person Scale"), new DecimalFormat("0.00"), 0.5F, 1.0F, 0.01F, var1.getItemCosmeticsScale(), null),
         this.a(var2, LC.b("Wings Scale"), new DecimalFormat("0.00"), 1.0F, 5.0F, 0.05F, var1.getWingsScaling(), null)
      );
   }

   private void e(dF var1) {
      String var2 = wF.EMOTES.getName();
      this.a(
         wF.EMOTES,
         this.bx(var2),
         this.a(
            var2,
            LC.b("Emotes"),
            LC.b("Turn on/off emote cosmetics."),
            db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings().getEnabled(),
            null
         ),
         this.a(
            var2,
            LC.b("Hide cosmetics in emotes"),
            LC.b("Hide/show cosmetics from any player while they perform emotes."),
            var1.getHideCosmeticsInEmotes(),
            null
         ),
         this.a(
            var2,
            LC.b("Hide held items in emotes"),
            LC.b("Hide/show held items from any player while they perform emotes."),
            var1.getHideHeldItemsInEmotes(),
            null
         ),
         this.a(
            var2,
            LC.b("Hide name tags in emotes"),
            LC.b("Hide/show name tags from any player while they perform emotes."),
            var1.getHideNameTagsInEmotes(),
            null
         ),
         this.a(var2, LC.b("Hide armor in emotes"), LC.b("Hide/show armor from any player while they perform emotes."), var1.getHideArmorInEmotes(), null),
         this.a(var2, LC.b("Make all emotes infinite"), LC.b("Makes all emotes infinite."), var1.getAllEmotesInfinite(), null),
         this.a(var2, LC.b("Enable running in emotes"), LC.b("Turn on/off if you want to be able to run during emotes."), var1.getAllowRunningInEmotes(), null),
         this.a(
            var2,
            LC.b("See other players emotes while running"),
            LC.b("Turn on/off if you want to see other players emotes if they are running around."),
            var1.getSeeOthersRunningEmotes(),
            null
         ),
         this.a(
            var2,
            LC.b("Default Emote Perspective"),
            LC.b("Set the default perspective for when you start playing an emote"),
            var1.getEmotePerspective(),
            new dF.d[]{dF.d.SECOND_PERSON, dF.d.THIRD_PERSON},
            var1::setEmotePerspective,
            dF.d::getName
         )
      );
   }

   private void xz() {
      ArrayList var1 = new ArrayList();
      String var2 = LC.b("Controls");
      TreeMap var3 = new TreeMap<>(String::compareTo);

      for (gn var5 : db.jI.me()) {
         if (var5.mt()) {
            String var6 = var5.mq();
            ArrayList var7 = (ArrayList)var3.get(var6);
            if (var7 == null) {
               var7 = new ArrayList();
               var3.put(var6, var7);
            }

            var7.add(var5);
         }
      }

      for (Entry var10 : var3.entrySet()) {
         var1.add(this.bx((String)var10.getKey()));

         for (gn var12 : (ArrayList)var10.getValue()) {
            zV.a var8 = this.a(var2, var12.mq(), var12.getName(), var12.mr());
            var1.add(var8);
         }
      }

      this.a(wF.CONTROLS, var1);
   }

   public List<zV.a> c(wF var1) {
      return (List<zV.a>)(this.QV.get(var1) == null ? new ArrayList<>() : this.QV.get(var1));
   }

   protected zV.a a(String var1, String var2, String var3, gm var4) {
      zu var5 = new zt()
         .c(new String[]{"mod-option-parent", this.ED + "-mod-option-parent"})
         .d(
            new zu[]{
               new Ah(var3).bT(this.ED + "-mod-option-label"),
               new AC(this.ED + "-mod-option-reset", gP.vL)
                  .f(
                     () -> {
                        qk var2x = new qk(
                           LC.b("Reset keybind"),
                           LC.b("Are you sure you want to reset the keybind for \"{0}.\"", var3),
                           LC.b("Confirm"),
                           LC.b("Cancel"),
                           qk.a.CONFIRM,
                           var1xx -> {
                              if (var1xx) {
                                 var4.reset();
                              }
                           }
                        );
                        db.getInstance().fI().a(var2x, true);
                     }
                  ),
               new Fe(var4, var2).c(new String[]{"mod-option-keybind", this.ED + "-mod-option-keybind"})
            }
         );
      return new zV.a(var3, var5, var1);
   }

   protected zV.a a(String var1, String var2, DecimalFormat var3, float var4, float var5, float var6, MutableDouble var7, Iq.a var8) {
      return this.a(var1, var2, null, var3, var4, var5, var6, var7, var8);
   }

   protected zV.a a(String var1, String var2, String var3, DecimalFormat var4, float var5, float var6, float var7, MutableDouble var8, Iq.a var9) {
      Ah var10;
      zu var11 = new zt()
         .c(new String[]{"mod-option-parent", this.ED + "-mod-option-parent"})
         .d(
            new zu[]{
               new Ah(var2).bT(this.ED + "-mod-option-label"),
               var10 = (Ah)new Ah(var4.format(var8.doubleValue())).bT(this.ED + "-mod-option-slider-value"),
               new Iw((Iq.a)((var4x, var5x) -> {
                  var8.setValue(var5x);
                  if (var9 != null) {
                     var9.slide(var4x, var5x);
                  }

                  var10.ca(var4.format(var8));
               })).D(var5, var6).aN(var8.floatValue()).aM(var7).bT(this.ED + "-mod-option-slider")
            }
         );
      if (var3 != null) {
         this.a(var11, var3);
      }

      return new zV.a(var2, var11, var1).bY("");
   }

   protected <T> zV.a a(String var1, String var2, T var3, T[] var4, net.badlion.clientcommon.util.cx<T> var5) {
      return this.a(var1, var2, var3, var4, var5, Object::toString);
   }

   protected <T> zV.a a(String var1, String var2, T var3, T[] var4, net.badlion.clientcommon.util.cx<T> var5, Function<T, String> var6) {
      return this.a(var1, var2, null, var3, var4, var5, var6);
   }

   protected <T> zV.a a(String var1, String var2, String var3, T var4, T[] var5, net.badlion.clientcommon.util.cx<T> var6, Function<T, String> var7) {
      zu var8 = new zt()
         .c(new String[]{"mod-option-parent", this.ED + "-mod-option-parent"})
         .d(new zu[]{new Ah(var2).bT(this.ED + "-mod-option-label"), new Dz<>(var4, var5, var6, var7).bT(this.ED + "-mod-option-dropdown")});
      if (var3 != null) {
         this.a(var8, var3);
      }

      return new zV.a(var2, var8, var1);
   }

   protected zV.a a(String var1, String var2, MutableBoolean var3, net.badlion.clientcommon.util.cx<MutableBoolean> var4) {
      return this.a(var1, var2, null, var3, var4);
   }

   protected zV.a a(String var1, String var2, String var3, MutableBoolean var4, net.badlion.clientcommon.util.cx<MutableBoolean> var5) {
      zu var6 = new zt()
         .c(new String[]{"mod-option-parent", this.ED + "-mod-option-parent"})
         .d(new zu[]{new Ah(LC.b(var2)).bT(this.ED + "-mod-option-label"), new Aw(var4, var5).bT(this.ED + "-mod-option-toggle")});
      if (var4 instanceof net.badlion.clientcommon.util.az
         && ((net.badlion.clientcommon.util.az)var4).bBu()
         && ((net.badlion.clientcommon.util.az)var4).getForceReason() != null) {
         this.a(var6, ((net.badlion.clientcommon.util.az)var4).getForceReason());
      } else if (var3 != null) {
         this.a(var6, var3);
      }

      return new zV.a(var2, var6, var1).bY("");
   }

   protected zV.a a(
      String var1,
      String var2,
      String var3,
      MutableBoolean var4,
      net.badlion.clientcommon.util.cx<MutableBoolean> var5,
      net.badlion.clientcommon.util.co<List<String>> var6
   ) {
      zu var7 = new zt()
         .c(new String[]{"mod-option-parent", this.ED + "-mod-option-parent"})
         .d(new zu[]{new Ah(LC.b(var2)).bT(this.ED + "-mod-option-label"), new Aw(var4, var5).bT(this.ED + "-mod-option-toggle")});
      boolean var8 = false;
      if (var4 instanceof net.badlion.clientcommon.util.az
         && ((net.badlion.clientcommon.util.az)var4).bBu()
         && ((net.badlion.clientcommon.util.az)var4).getForceReason() != null) {
         this.a(var7, ((net.badlion.clientcommon.util.az)var4).getForceReason());
         var8 = true;
      } else if (var3 != null) {
         this.a(var7, var3);
      }

      if (!var8) {
         List var9 = (List)var6.get();
         if (var9 != null && !var9.isEmpty()) {
            StringBuilder var10 = new StringBuilder();
            var10.append(LC.b("Conflicts"));
            var10.append(":\n");

            for (String var12 : var9) {
               var10.append(var12);
               var10.append("\n");
            }

            var7.a(
               1,
               new Er(this.ED, gP.uT.nz(), var10.toString(), new aCN(net.badlion.clientcommon.util.W.E(1.0F, 0.8627F, 0.3765F, 0.1412F)))
                  .bT("mod-option-error-icon")
            );
         }
      }

      return new zV.a(var2, var7, var1).bY("");
   }

   protected zV.a a(String var1, String var2, String var3, At.a var4) {
      zu var5 = new zt()
         .c(new String[]{"mod-option-parent", this.ED + "-mod-option-parent"})
         .d(new zu[]{new Ah(LC.b(var2)).bT(this.ED + "-mod-option-label"), new AO(this.ED + "-mod-option", var3).f(var4)});
      return new zV.a(var2, var5, var1).bY("");
   }

   protected zV.a bx(String var1) {
      Ab var2 = (Ab)((Ab)new Ab().bT(this.ED + "-category-container")).d(new zu[]{new Ah(var1).bT(this.ED + "-category-container-text")});
      return new zV.a("", var2, var1, true);
   }

   protected void a(zu<?> var1, String var2) {
      var1.y(new II(var2, "mod-options").a(IJ.a.LEFT));
   }

   public static void xA() {
      db.getInstance().fJ().a(new aHI().lM("Badlion Profiler").lN(LC.b("Started profiler")).a(aHH.a.INFO).byS());
      CompletableFuture var0 = db.getInstance().fX().a(20L, 60000L, TimeUnit.MILLISECONDS);
      var0.thenAccept(
         var0x -> db.getInstance()
            .fJ()
            .a(
               new aHI()
                  .lM("Badlion Profiler")
                  .lN(var0x ? LC.b("Profiler Test Complete") : LC.b("Profiler Test Failed"))
                  .a(var0x ? aHH.a.SUCCESS : aHH.a.ERROR)
                  .byS()
            )
      );
   }

   public static Class<? extends wx> rb() {
      if (db.minecraft.kA() != null) {
         nd var0 = db.getInstance().fu().hl();
         if (ais.aDz()) {
            return oX.class;
         }

         if (var0 != null) {
            return var0 == nd.CENTER ? nr.class : wG.class;
         }
      }

      return nr.class;
   }

   @Override
   protected void open() {
      super.open();
      db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Settings").Qr());
   }
}
