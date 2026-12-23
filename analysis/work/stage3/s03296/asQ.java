package net.badlion.a;
import mc.*;

import com.google.common.base.Strings;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@aBX(
   bpW = "3.9"
)
public class asQ extends Ys implements Yt {
   private static final Logger LOGGER = LogManager.getLogger(asQ.class);
   private static Xl bXQ;
   private static Xl bXR;
   @aBP
   private final asU survivalDeathCounter = new asU();
   @aBP
   private final net.badlion.clientcommon.util.az lockItemsInInventory = new net.badlion.clientcommon.util.az();
   @aBP
   private final net.badlion.clientcommon.util.az antiToolBreaking = new net.badlion.clientcommon.util.az();
   @aBP
   private final net.badlion.clientcommon.util.az highlightShulkerProjectiles = new net.badlion.clientcommon.util.az();
   @aBP
   private final net.badlion.clientcommon.util.az antiAmethystMining = new net.badlion.clientcommon.util.az();
   @aBP
   private final net.badlion.clientcommon.util.az showShulkerBoxInventory = new net.badlion.clientcommon.util.az();
   @aBP
   private final net.badlion.clientcommon.util.az showEnderChestInventory = new net.badlion.clientcommon.util.az();
   @aBP
   private final net.badlion.clientcommon.util.az inventorySearchBar = new net.badlion.clientcommon.util.az();
   @aBP
   private final net.badlion.clientcommon.util.az removeElderGuardianEffect = new net.badlion.clientcommon.util.az();
   @aBP
   private final net.badlion.clientcommon.util.aj searchColorMatches = new net.badlion.clientcommon.util.aj(1610678016);
   @aBP
   private final net.badlion.clientcommon.util.aj searchColorNotMatches = new net.badlion.clientcommon.util.aj(1627324416);
   @aBP
   private final MutableBoolean focusSearchBoxByDefault = new MutableBoolean();
   @aBP
   private final MutableBoolean searchInInventory = new MutableBoolean();
   @aBP
   private final net.badlion.clientcommon.util.aj shulkerHighlightColor = new net.badlion.clientcommon.util.aj(-65536);
   @aBP
   private final Map<String, Map<String, asY>> unbreakableItems = new HashMap<>();
   @aBP
   private final Set<Integer> lockedSlots = new HashSet<>();
   @aBP
   private final net.badlion.clientcommon.util.aj lockColor = new net.badlion.clientcommon.util.aj(-256);
   @aBP
   private final gm itemLockKeybind = new gm();
   @aBX(
      bpW = "3.13"
   )
   @aBP
   private final net.badlion.clientcommon.util.az antiStripLog = new net.badlion.clientcommon.util.az();
   @aBX(
      bpW = "3.13"
   )
   @aBP
   private final net.badlion.clientcommon.util.az enableDeathCounter = new net.badlion.clientcommon.util.az();
   @aBX(
      bpW = "3.13"
   )
   @aBP
   private final net.badlion.clientcommon.util.aj deathCounterTitleColor = new net.badlion.clientcommon.util.aj(-1);
   @aBX(
      bpW = "3.13"
   )
   @aBP
   private final net.badlion.clientcommon.util.aj deathCounterEntryCountColor = new net.badlion.clientcommon.util.aj(-1);
   @aBX(
      bpW = "3.13"
   )
   @aBP
   private final gm resetWorldDeathCounter = new gm();
   @aBX(
      bpW = "4.4.1"
   )
   @aBP
   private final net.badlion.clientcommon.util.az deathFinder = new net.badlion.clientcommon.util.az();
   @aBX(
      bpW = "4.4.1"
   )
   @aBP
   private final net.badlion.clientcommon.util.az toolStats = new net.badlion.clientcommon.util.az();
   @aBX(
      bpW = "4.4.3"
   )
   @aBP
   private final net.badlion.clientcommon.util.az inventoryMove = new net.badlion.clientcommon.util.az(false);
   @aBX(
      bpW = "4.4.4"
   )
   @aBP
   private final net.badlion.clientcommon.util.az enableInventoryViewer = new net.badlion.clientcommon.util.az(false);
   @aBP
   private final MutableBoolean alwaysShowRepairCost = new MutableBoolean(false);
   @aBP
   private final MutableBoolean alwaysShowEnchants = new MutableBoolean(false);
   @aBP
   private final MutableBoolean alwaysShowDurability = new MutableBoolean(false);
   @aBP
   private final MutableBoolean showHarvestLevel = new MutableBoolean(false);
   @aBP
   private final MutableBoolean showMiningEff = new MutableBoolean(false);
   @aBP
   private final MutableBoolean showRepairCost = new MutableBoolean(false);
   @aBP
   private final MutableBoolean showEnchantability = new MutableBoolean(false);
   @aBP
   private final MutableBoolean showPossibleEnchants = new MutableBoolean(false);
   @aBP
   private final MutableBoolean showDurability = new MutableBoolean(false);
   @aBP
   private final net.badlion.clientcommon.util.az breedingTimer = new net.badlion.clientcommon.util.az(false);
   @aBP
   private final asP sleepTimer = new asP();
   @aBP
   private final MutableBoolean sleepTimerEnabled = new MutableBoolean(true);
   @aBP
   private final asW inventoryViewer = new asW();
   private final transient asZ bXS = new asZ();
   private final transient asN bXT = new asN();
   private final transient asX bXU = new asX();
   private final transient Map<asV, net.badlion.clientcommon.util.az> bXV = new EnumMap<>(asV.class);
   private transient boolean bXW = false;
   private transient String bXX;
   private final transient asM bXY = new asM();
   private transient Vg bOv = null;
   private transient Xl bXZ = null;
   private transient int bYa;
   private transient int bYb;
   private transient int bYc;
   private transient int bYd;

   public asQ() {
      super(LC.cW("Survival"), LC.cW("Various quality-of-life enhancements for Survival mode."), false);
      this.forceAddMod = true;
   }

   private static Xl bbq() {
      if (bXQ == null) {
         bXQ = net.badlion.clientcommon.util.ab.a('✔', WY.GREEN);
      }

      return bXQ;
   }

   private static Xl bbr() {
      if (bXR == null) {
         bXR = net.badlion.clientcommon.util.ab.a("...", WY.YELLOW);
      }

      return bXR;
   }

   @Override
   public void init() {
      this.bXV.put(asV.LOCK_ITEMS_IN_INVENTORY, this.lockItemsInInventory);
      this.bXV.put(asV.ANTI_BREAKING_TOOL, this.antiToolBreaking);
      this.bXV.put(asV.HIGHLIGHT_SHULKER_PROJECTILES, this.highlightShulkerProjectiles);
      this.bXV.put(asV.ANTI_AMETHYST_MINING, this.antiAmethystMining);
      this.bXV.put(asV.SHOW_SHULKER_INVENTORY, this.showShulkerBoxInventory);
      this.bXV.put(asV.SHOW_ENDERCHEST_INVENTORY, this.showEnderChestInventory);
      this.bXV.put(asV.SEARCH_BAR, this.inventorySearchBar);
      this.bXV.put(asV.REMOVE_ELDER_GUARDIAN_EFFECT, this.removeElderGuardianEffect);
      this.bXV.put(asV.ANTI_STRIP_LOG, this.antiStripLog);
      this.bXV.put(asV.DEATH_COUNTER, this.enableDeathCounter);
      this.bXV.put(asV.DEATH_FINDER, this.deathFinder);
      this.bXV.put(asV.TOOL_INFO, this.toolStats);
      this.bXV.put(asV.INVENTORY_MOVE, this.inventoryMove);
      this.bXV.put(asV.BREEDING_TIMER, this.breedingTimer);
      this.bXV.put(asV.INVENTORY_VIEWER, this.enableInventoryViewer);
      this.searchColorMatches.P(new aCN(1610678016));
      this.searchColorNotMatches.P(new aCN(1627324416));
      this.shulkerHighlightColor.P(new aCN(-65536));
      this.lockColor.P(new aCN(-256));
      this.bXU.c(this);
      this.bXS.c(this);
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_SWITCH);
      this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
      this.registerEvent(net.badlion.clientcommon.event.a.CLICK_MOUSE);
      this.registerEvent(net.badlion.clientcommon.event.a.DAMAGE_BLOCK);
      this.registerEvent(net.badlion.clientcommon.event.a.USE_ITEM);
      this.registerEvent(net.badlion.clientcommon.event.a.ITEM_DROP);
      this.registerEvent(net.badlion.clientcommon.event.a.GUI_CLOSE_CONTAINER);
      this.registerEvent(net.badlion.clientcommon.event.a.INVENTORY_SLOT_CLICK);
      this.registerEvent(net.badlion.clientcommon.event.a.ITEM_TOOLTIP_RENDER);
      this.registerEvent(net.badlion.clientcommon.event.a.OFFHAND_SWAP);
      this.registerEvent(net.badlion.clientcommon.event.a.GUI_CONTAINER_RENDER_EXTRA);
      this.registerEvent(net.badlion.clientcommon.event.a.PLAYER_DEATH);
      this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
      this.registerEvent(net.badlion.clientcommon.event.a.TOOLTIP_RENDER);
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER);
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.gf(db.minecraft.Vt());
      this.sleepTimer.init();
      db.getInstance().getActiveModProfile().registerMod(this.sleepTimer);
   }

   @Override
   public void reset() {
      this.lockItemsInInventory.setValue(false);
      this.antiToolBreaking.setValue(false);
      this.highlightShulkerProjectiles.setValue(false);
      this.antiAmethystMining.setValue(false);
      this.showShulkerBoxInventory.setValue(false);
      this.showShulkerBoxInventory.setValue(false);
      this.removeElderGuardianEffect.setValue(false);
      this.inventorySearchBar.setValue(false);
      this.focusSearchBoxByDefault.setValue(false);
      this.searchInInventory.setValue(false);
      this.antiStripLog.setValue(false);
      this.enableDeathCounter.setValue(false);
      this.toolStats.setValue(false);
      this.alwaysShowRepairCost.setValue(false);
      this.alwaysShowEnchants.setValue(false);
      this.alwaysShowDurability.setFalse();
      this.showMiningEff.setFalse();
      this.showDurability.setFalse();
      this.showHarvestLevel.setFalse();
      this.showRepairCost.setFalse();
      this.showPossibleEnchants.setFalse();
      this.showEnchantability.setFalse();
      this.unbreakableItems.clear();
      this.lockedSlots.clear();
      this.itemLockKeybind.reset();
      this.survivalDeathCounter.bbO().clear();
      this.searchColorMatches.bBf();
      this.searchColorNotMatches.bBf();
      this.shulkerHighlightColor.bBf();
      this.lockColor.bBf();
      this.deathCounterTitleColor.bBf();
      this.deathCounterEntryCountColor.bBf();
      this.survivalDeathCounter.reset();
      this.survivalDeathCounter.aqX();
      this.inventoryMove.setFalse();
      this.sleepTimerEnabled.setValue(true);
      this.sleepTimer.setEnabled(true);
      this.breedingTimer.setFalse();
      this.inventoryViewer.reset();
      super.reset();
   }

   @Override
   public void onEvent(Event var1) {
      UP var2 = db.minecraft.UP();
      if (var1 instanceof fo && ((fo)var1).kw() == var2) {
         boolean var22 = db.minecraft.Vt();
         this.gf(var22);
         if (var22) {
            UP var27 = db.minecraft.UQ();
            if (var27 != null) {
               this.bXT.aA(var27.Zt());
            }
         }
      } else if (var1 instanceof fC) {
         this.searchColorMatches.awq();
         this.searchColorNotMatches.awq();
         this.lockColor.awq();
         this.shulkerHighlightColor.awq();
      } else if (var1 instanceof eS) {
         this.bXS.c((eS)var1);
      } else if (var1 instanceof eT) {
         this.bXS.a((eT)var1);
      } else if (var1 instanceof fW) {
         fW var3 = (fW)var1;
         this.bXS.b(var3);
         this.a(var3);
         if (this.a(asV.LOCK_ITEMS_IN_INVENTORY) && var2 != null && var2.Zs() == XV.SURVIVAL && !var1.isCancelled() && var3.lX() == UG.MAIN_HAND) {
            int var4 = var2.YF().abn();
            Vg var5 = var2.cI(var4);
            db.jp.b(new asR(this, var5, var4), 1L);
         }
      } else if (var1 instanceof fl) {
         if (this.a(asV.LOCK_ITEMS_IN_INVENTORY) && var2 != null && var2.Zs() == XV.SURVIVAL) {
            fl var13 = (fl)var1;
            if (this.lockedSlots.contains(var13.kW())) {
               db.minecraft.a(net.badlion.clientcommon.util.ck.BASS, 0.5F);
               var13.setCancelled(true);
            }
         }
      } else if (var1 instanceof net.badlion.a.fb) {
         this.bXX = null;
         if (db.minecraft.Vt()) {
            UP var14 = db.minecraft.UQ();
            if (var14 != null) {
               this.bXT.aA(var14.Zt());
            }
         }
      } else if (var1 instanceof net.badlion.a.fn) {
         net.badlion.a.fn var15 = (net.badlion.a.fn)var1;
         this.bOv = var15.la();
      } else if (var1 instanceof fV) {
         fV var16 = (fV)var1;
         if (!this.a(asV.TOOL_INFO)) {
            return;
         }

         this.bXU.d(var16.la(), var16.lV());
      } else if (var1 instanceof ff) {
         if (this.bOv != null) {
            try {
               Vg var17 = this.bOv;
               boolean var23 = var17.kC().a(Vn.SHULKER_BOX) && this.a(asV.SHOW_SHULKER_INVENTORY);
               boolean var28 = !var23 && var17.kC().a(Vn.ENDER_CHEST) && this.a(asV.SHOW_ENDERCHEST_INVENTORY);
               if (var23 || var28) {
                  this.bXT.al(var17);
               }
            } finally {
               this.bOv = null;
            }
         }
      } else if (var1 instanceof fk) {
         if (!this.a(asV.LOCK_ITEMS_IN_INVENTORY) && var2 != null && var2.Zs() == XV.SURVIVAL) {
            return;
         }

         fk var18 = (fk)var1;
         int var24 = var18.kU();
         int var29 = var18.kV();
         boolean var6 = var18.kS() != null && var18.kS().abt() instanceof Vi;
         boolean var7 = var18.kR() == Yj.SWAP && var18.kT() != null && var18.kT().abt() instanceof Vi;
         if (!var6 && !var7) {
            return;
         }

         if (var6 && this.lockedSlots.contains(var24) || var18.kR() == Yj.SWAP && this.lockedSlots.contains(var29)) {
            db.minecraft.a(net.badlion.clientcommon.util.ck.BASS, 0.5F);
            var18.setCancelled(true);
         }
      } else if (var1 instanceof fm) {
         if (this.lockedSlots.contains(((fm)var1).kW())) {
            db.minecraft.a(net.badlion.clientcommon.util.ck.BASS, 0.5F);
            var1.setCancelled(true);
         }
      } else if (var1 instanceof fv) {
         if (this.a(asV.DEATH_FINDER) && this.bbu()) {
            fv var19 = (fv)var1;
            this.bXZ = var19.lt();
            this.bYa = (int)Math.floor(var19.ls().lO());
            this.bYb = (int)Math.floor(var19.ls().lP());
            this.bYc = (int)Math.floor(var19.ls().lQ());
            this.bYd = var19.ls().getDimension();
         }
      } else if (var1 instanceof eO) {
         if (this.a(asV.DEATH_FINDER) && this.bbu()) {
            eO var20 = (eO)var1;
            if (var20.kE().equals(this.bXZ)) {
               Xk var25 = db.minecraft.VW().orElseGet(() -> {
                  Yc var0 = db.minecraft.kA();
                  return db.minecraft.Vr().T((int)var0.and(), (int)var0.ane(), (int)var0.anf());
               });
               int var30 = (int)Math.round(XG.distance(var25.getX(), var25.getY(), var25.getZ(), this.bYa, this.bYb, this.bYc));
               String var32 = this.bYd == 0 ? "Overworld" : (this.bYd == 1 ? "Nether" : "End");
               Xl var34 = this.bXZ.aju();
               var34.eG(" " + String.format("at [x %d, y %d, z %d] in the %s (%d blocks away)", this.bYa, this.bYb, this.bYc, var32, var30));
               var20.b(var34);
               this.bXZ = null;
            }
         }
      } else if (var1 instanceof fY) {
         Xw var21 = db.minecraft.UU();
         if (var21 != null && this.breedingTimer.isTrue()) {
            UI var26 = var21.ajV();
            if (var26 != null && !var26.isDead() && !var26.zM() && var26.XQ() && var26.e(db.minecraft.UP().YD())) {
               Xl var31 = this.bXY.ac(var26) ? bbq() : bbr();
               int var33 = this.bXY.ad(var26);
               if (var33 != 0) {
                  int var35 = var33 / 20;
                  var35 *= (int)Math.signum((float)var35);
                  int var8 = var35 / 60;
                  var35 %= 60;
                  String var9 = (var35 < 10 ? "0" : "") + var35;
                  String var10 = (var8 < 10 ? "0" : "") + var8;
                  var31 = net.badlion.clientcommon.util.ab.a(var10 + ":" + var9, WY.YELLOW);
               }

               net.badlion.clientcommon.util.aF.glPushMatrix();
               Wh.k(var26);
               Wh.a(
                  var31,
                  0,
                  var26.WM() ? 10 : 0,
                  false,
                  -1,
                  -1,
                  db.minecraft.getRenderManager().i(var26),
                  0.0F,
                  false,
                  db.getInstance().getWrapper().getActiveModProfile().getNameTags().Ic()
               );
               net.badlion.clientcommon.util.aF.glPopMatrix();
            }
         }
      } else if (var1 instanceof fT) {
         this.bXY.tick();
      }
   }

   public void M(List<Yq> var1) {
      var1.add(this.survivalDeathCounter);
      var1.add(this.inventoryViewer);
   }

   @Override
   public void registerKeybinds(Yr var1) {
      super.registerKeybinds(var1);
      var1.a(
         new gn(LC.b("Survival"), LC.b("Lock Held Item"), this.itemLockKeybind, new asS(this)),
         new gn(LC.b("Survival"), LC.b("Reset World Death Counter"), this.resetWorldDeathCounter, new asT(this))
      );
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);

      for (Entry var5 : this.bXV.entrySet()) {
         asV var6 = (asV)var5.getKey();
         if (var6 == asV.ANTI_BREAKING_TOOL) {
            var3.a(YJ.GENERAL)
               .a(
                  new Zh(
                     ((asV)var5.getKey()).getFriendlyName(),
                     ((asV)var5.getKey()).getDescription(),
                     (MutableBoolean)var5.getValue(),
                     var1x -> this.refreshSettingsPage()
                  )
               );
            if (((net.badlion.clientcommon.util.az)var5.getValue()).booleanValue()) {
               var3.a(YJ.GENERAL).b(LC.b("Select items to mark as unbreakable."), this.bXS.bbX());
            }
         } else if (var6 == asV.TOOL_INFO) {
            var3.a(YJ.GENERAL)
               .a(
                  new Zh(
                     ((asV)var5.getKey()).getFriendlyName(),
                     ((asV)var5.getKey()).getDescription(),
                     (MutableBoolean)var5.getValue(),
                     var1x -> this.refreshSettingsPage()
                  )
               );
         } else {
            var3.a(YJ.GENERAL).a(new Zh(((asV)var5.getKey()).getFriendlyName(), ((asV)var5.getKey()).getDescription(), (MutableBoolean)var5.getValue()));
         }
      }

      var3.fg(LC.b("Highlight Shulker Projectiles")).a(new Zj(LC.b("Shulker Highlight Color"), this.shulkerHighlightColor).aoK());
      var3.fg(LC.b("Item Search"))
         .a(
            new Zh(LC.b("Focus Item Search Box By Default"), this.focusSearchBoxByDefault),
            new Zh(LC.b("Item Search Includes Inventory"), this.searchInInventory),
            new Zj(LC.b("Item Search Color (Match)"), this.searchColorMatches).aoK(),
            new Zj(LC.b("Item Search Color (No Match)"), this.searchColorNotMatches).aoK()
         );
      var3.fg(LC.b("Item Locking")).a(new Zj(LC.b("Item Lock Icon Color"), this.lockColor).aoK(), new Zp(LC.b("Lock Held Item Keybind"), this.itemLockKeybind));
      var3.fg(LC.b("Tool Stats"))
         .a(
            this.toolStats.booleanValue(),
            new Zh(LC.b("Harvest Level"), this.showHarvestLevel),
            new Zh(LC.b("Mining Efficiency"), this.showMiningEff),
            new Zh(LC.b("Enchantability"), this.showEnchantability),
            new Zh(LC.b("Possible Enchants"), this.showPossibleEnchants),
            new Zh(LC.b("Always Show Enchantability"), this.alwaysShowEnchants),
            new Zh(LC.b("Repair Cost"), this.showRepairCost),
            new Zh(LC.b("Always Show Repair Costs"), this.alwaysShowRepairCost),
            new Zh(LC.b("Durability"), this.showDurability),
            new Zh(LC.b("Always Show Durability"), this.alwaysShowDurability)
         );
      var3.fg(LC.b("Death Counter"))
         .a(
            new Zh(LC.b("Text Shadow"), this.survivalDeathCounter.getGraphicModeSettings().jp()),
            new Zh(LC.b("Badlion Font"), this.survivalDeathCounter.getGraphicModeSettings().iG()),
            new Zj(LC.b("Background Color"), this.survivalDeathCounter.getGraphicModeSettings().jg()).eA(true).aoL(),
            new Zj(LC.b("Border Color"), this.survivalDeathCounter.getGraphicModeSettings().jh()).eA(true).aoL(),
            new Zj(LC.b("Header Color"), this.deathCounterTitleColor),
            new Zj(LC.b("Counter Color"), this.deathCounterEntryCountColor),
            new Zp(LC.b("Reset current world deaths counter"), this.resetWorldDeathCounter)
         );
      var3.fg(LC.b("Sleep Timer"))
         .a(
            new Zh(LC.b("Sleep Timer"), this.sleepTimerEnabled, var1x -> this.sleepTimer.setEnabled(var1x.getValue())),
            new Zj(LC.b("Background Color"), this.sleepTimer.getGraphicModeSettings().jg()).eA(true),
            new Zj(LC.b("Text Color"), this.sleepTimer.getGraphicModeSettings().ji())
         );
      var3.fg(LC.b("Inventory Viewer"))
         .a(
            new Zh(LC.b("Vanilla Style"), this.inventoryViewer.bbP()),
            new Zj(LC.b("Background Color"), this.inventoryViewer.Ic()).eA(true).aoL(),
            new Zj(LC.b("Border Color"), this.inventoryViewer.bfA()).eA(true).aoL()
         );
      return var3.r(this);
   }

   @Override
   public void setEnabled(boolean var1) {
      super.setEnabled(var1);
      this.sleepTimer.setEnabled(var1);
   }

   @Override
   public void h(JsonObject var1) {
      JsonElement var2 = var1.get("type");
      if (var2 != null && var2.isJsonPrimitive()) {
         String var3 = var2.getAsString();
         if (var3.equals("config")) {
            JsonElement var4 = var1.get("features");
            if (var4 == null || !var4.isJsonArray()) {
               return;
            }

            this.gf(false);

            for (JsonElement var7 : var4.getAsJsonArray()) {
               if (var7.isJsonPrimitive()) {
                  String var8 = var7.getAsString();

                  try {
                     asV var9 = asV.valueOf(var8);
                     this.bXV.get(var9).Z(null);
                  } catch (IllegalArgumentException var10) {
                     LOGGER.info("Server sent invalid payload {}", var10.getMessage());
                  }
               }
            }
         } else if (var3.equals("enderchest")) {
            JsonElement var11 = var1.get("value");
            if (var11 == null || !var11.isJsonPrimitive()) {
               return;
            }

            this.km(var11.getAsString());
         } else if (var3.equals("breedingTracker")) {
            JsonArray var12 = var1.getAsJsonArray("entities");
            asM.a[] var13 = new asM.a[var12.size()];

            for (int var14 = 0; var14 < var13.length; var14++) {
               JsonObject var15 = var12.get(var14).getAsJsonObject();
               var13[var14] = new asM.a(UUID.fromString(var15.get("id").getAsString()), var15.get("age").getAsInt());
            }

            db.jp.b(() -> this.bXY.a(var13), 0L);
         }

         if (!this.bXW) {
            this.bXW = true;
            db.getInstance()
               .fJ()
               .a(
                  new aHI()
                     .lM(LC.b("Survival"))
                     .lN(LC.b("This server supports the Survival mod. Check your settings for which features are allowed."))
                     .a(aHH.a.INFO)
                     .byS()
               );
         }
      }
   }

   @Override
   public void anD() {
      this.gf(db.minecraft.Vt());
      this.bXY.reset();
   }

   private void gf(boolean var1) {
      for (net.badlion.clientcommon.util.az var3 : this.bXV.values()) {
         if (var1) {
            var3.Z(null);
         } else {
            var3.a(false, LC.b("Feature is not permitted on this server."));
         }
      }
   }

   private void km(String var1) {
      ByteArrayInputStream var2 = new ByteArrayInputStream(Base64.decodeBase64(var1));

      VN var3;
      try {
         var3 = db.minecraft.Vp().f(var2);
      } catch (IOException var5) {
         LOGGER.error("Failed to load Ender Chest NBT from server", var5);
         return;
      }

      this.bXT.u(var3);
   }

   public boolean a(asV var1) {
      return this.isEnabled() && this.bXV.get(var1).isTrue();
   }

   public boolean rr() {
      return this.a(asV.SEARCH_BAR) && !Strings.isNullOrEmpty(this.bXX);
   }

   public void kn(String var1) {
      this.bXX = var1 == null ? null : var1.toLowerCase(Locale.ROOT);
   }

   public boolean ko(String var1) {
      return !Strings.isNullOrEmpty(this.bXX) && var1.toLowerCase(Locale.ROOT).contains(this.bXX);
   }

   public boolean bbs() {
      return this.focusSearchBoxByDefault.booleanValue();
   }

   public boolean bbt() {
      return this.searchInInventory.booleanValue();
   }

   public boolean gO(int var1) {
      UP var2 = db.minecraft.UP();
      return var2 != null && var2.Zs() == XV.SURVIVAL ? this.a(asV.LOCK_ITEMS_IN_INVENTORY) && this.lockedSlots.contains(var1) : false;
   }

   public boolean bbu() {
      return db.minecraft.UP().Zs() == XV.SURVIVAL && db.minecraft.Vt();
   }

   public aCN bbv() {
      return this.searchColorMatches;
   }

   public aCN bbw() {
      return this.searchColorNotMatches;
   }

   public asN bbx() {
      return this.bXT;
   }

   public aCN bby() {
      return this.lockColor;
   }

   public net.badlion.clientcommon.util.aj bbz() {
      return this.deathCounterTitleColor;
   }

   public net.badlion.clientcommon.util.aj bbA() {
      return this.deathCounterEntryCountColor;
   }

   public boolean ae(UI var1) {
      return !this.a(asV.HIGHLIGHT_SHULKER_PROJECTILES) ? false : var1.XE();
   }

   public aCN bbB() {
      return this.shulkerHighlightColor;
   }

   public Map<String, Map<String, asY>> bbC() {
      return this.unbreakableItems;
   }

   public static boolean b(asV var0) {
      asQ var1 = db.getInstance().getWrapper().getActiveModProfile().getSurvival();
      return var1.isEnabled() && var1.bXV.get(var0).isTrue();
   }

   private void a(fW var1) {
      if (this.a(asV.ANTI_STRIP_LOG)) {
         UP var2 = db.minecraft.UP();
         Vg var3 = var2.a(UF.MAINHAND);
         if (var3.isEmpty() || !var3.kC().aal()) {
            var3 = var2.a(UF.OFFHAND);
            if (var3.isEmpty()) {
               return;
            }
         }

         Ve var4 = var3.kC();
         if (var4.aai()) {
            Xw var5 = var1.lW();
            if (var5.ajU() == Xw.a.BLOCK) {
               XX var6 = db.minecraft.kA().k(var5.kx());
               if (var6.alW().alV()) {
                  var1.setCancelled(true);
               }
            }
         }
      }
   }

   public void b(UI var1, UI var2) {
      if (db.minecraft.Vt()) {
         UP var3 = db.minecraft.UP();
         if (var3 != null) {
            if (var1.WI().equals(var3.WI())) {
               asQ.a var4 = asQ.a.ENVIRONMENT;
               if (var2 != null) {
                  if (var2.Wz()) {
                     var4 = asQ.a.PVP;
                  } else {
                     var4 = asQ.a.OTHER;
                  }
               }

               String var5 = var4.getDisplayName();
               if (var4 == asQ.a.OTHER) {
                  var5 = var2.getName();
               }

               int var6 = 1;
               String var7 = db.minecraft.VK();
               Object var8 = this.survivalDeathCounter.bbO().get(var7);
               if (var8 == null) {
                  this.survivalDeathCounter.bbO().put(var7, (Map<String, Integer>)(var8 = new HashMap()));
               }

               if (var8.containsKey(var5)) {
                  var6 = (Integer)var8.get(var5) + 1;
               }

               var8.put(var5, var6);
               this.survivalDeathCounter.aqX();
            }
         }
      }
   }

   public MutableBoolean bbD() {
      return this.alwaysShowEnchants;
   }

   public MutableBoolean bbE() {
      return this.alwaysShowRepairCost;
   }

   public MutableBoolean bbF() {
      return this.alwaysShowDurability;
   }

   public MutableBoolean bbG() {
      return this.showDurability;
   }

   public MutableBoolean bbH() {
      return this.showEnchantability;
   }

   public MutableBoolean bbI() {
      return this.showHarvestLevel;
   }

   public MutableBoolean bbJ() {
      return this.showMiningEff;
   }

   public MutableBoolean bbK() {
      return this.showPossibleEnchants;
   }

   public MutableBoolean bbL() {
      return this.showRepairCost;
   }

   public boolean bbM() {
      return this.sleepTimerEnabled.getValue() && this.isEnabled();
   }

   private static enum a {
      ENVIRONMENT(LC.b("Environment")),
      PVP(LC.b("Player")),
      OTHER(LC.b(""));

      private final String displayName;

      private a(String var3) {
         this.displayName = var3;
      }

      public String getDisplayName() {
         return this.displayName;
      }
   }
}
