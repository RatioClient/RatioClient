package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.io.BufferedReader;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import net.badlion.a.UP;
import net.badlion.a.WJ;
import net.badlion.a.WY;
import net.badlion.a.Wf;
import net.badlion.a.XG;
import net.badlion.a.Xk;
import net.badlion.a.Xl;
import net.badlion.a.Ys;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.aoC;
import net.badlion.a.ass;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.PersistentValuesManager;
import net.badlion.clientcommon.util.bi;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3d;

public class FairySoulWaypoints extends Ys {
   private static final Logger LOGGER = LogManager.getLogger(FairySoulWaypoints.class);
   private static final WJ bnJ = db.jd.dY("textures/entity/beacon_beam.png");
   private static final String bHO = "https://assets.badlion.net/mods/fairysouls.json";
   private static final String bHP = "blc/skyblock/fairysouls.json";
   private static String bHQ;
   private final transient Map<asw, List<FairySoulWaypoints.FairySoul>> bHR = new HashMap<>();
   private transient Map<asw, List<FairySoulWaypoints.FairySoul>> bHS = new HashMap<>();
   private transient ais skyblockAddons;
   private transient asw bHT;

   public FairySoulWaypoints() {
      super("Fairy Soul Waypoints", "", true);
      this.setShowInModslist(false);
   }

   @Override
   public void init() {
      this.skyblockAddons = this.getActiveModProfile().getSkyblockAddons();
      this.aTR();
      if (bHQ != null) {
         this.iO(bHQ);
      }
   }

   @Override
   public boolean isEnabled() {
      return this.skyblockAddons.isEnabled() && this.skyblockAddons.findFairySouls.isTrue();
   }

   public void gR(String var1) {
      if (bHQ != null) {
         this.save();
      }

      bHQ = var1;
      this.iO(var1);
   }

   public void A(Xl var1) {
      String var2 = var1.ajq();
      String var3 = WY.getTextWithoutFormattingCodes(var2);
      if (var2.contains("§d") && (var3.contains("SOUL! You found a") || var3.contains("You have already found that Fairy Soul!"))) {
         asw var4 = this.g(asw.getCurrentLocation());
         if (var4 == null || !this.bHS.containsKey(var4)) {
            return;
         }

         FairySoulWaypoints.FairySoul var5 = this.c(var4);
         if (var5 == null || this.a(this.f(var4), var5)) {
            return;
         }

         this.a(var4, Collections.singletonList(var5));
         this.save();
      }
   }

   private FairySoulWaypoints.FairySoul c(asw var1) {
      UP var2 = db.minecraft.UP();
      FairySoulWaypoints.FairySoul var3 = null;
      double var4 = Double.MAX_VALUE;

      for (FairySoulWaypoints.FairySoul var7 : this.bHS.get(var1)) {
         Xk var8 = db.minecraft.Vr().T(var7.getX(), var7.getY(), var7.getZ());
         double var9 = var2.b(var8);
         if (var9 < var4) {
            var4 = var9;
            var3 = var7;
         }
      }

      return var3;
   }

   public aoC aTO() {
      PersistentValuesManager var1 = ais.bhq;
      PersistentValuesManager.a var2 = var1.aFe();
      return var2.y(db.minecraft.lT().getPlayerUUID());
   }

   public void a(asw var1, List<FairySoulWaypoints.FairySoul> var2) {
      if (!this.bHR.containsKey(var1)) {
         this.bHR.put(var1, new ArrayList<>());
      }

      this.bHR.get(var1).addAll(var2);
   }

   public List<FairySoulWaypoints.FairySoul> d(asw var1) {
      ArrayList var2 = new ArrayList();

      for (FairySoulWaypoints.FairySoul var4 : this.bHS.get(var1)) {
         if (!this.a(this.f(var1), var4)) {
            var2.add(var4);
         }
      }

      return var2;
   }

   public void aTP() {
      this.bHR.clear();
   }

   public void e(asw var1) {
      List var2 = this.bHR.get(var1);
      if (var2 != null) {
         var2.clear();
      }
   }

   public Map<asw, List<FairySoulWaypoints.FairySoul>> aTQ() {
      return this.bHR;
   }

   public boolean a(List<FairySoulWaypoints.FairySoul> var1, FairySoulWaypoints.FairySoul var2) {
      for (FairySoulWaypoints.FairySoul var4 : var1) {
         if (var4.getX() == var2.getX() && var4.getY() == var2.getY() && var4.getZ() == var2.getZ()) {
            return true;
         }
      }

      return false;
   }

   public List<FairySoulWaypoints.FairySoul> f(asw var1) {
      List var2 = this.bHR.get(var1);
      return (List<FairySoulWaypoints.FairySoul>)(var2 == null ? new ArrayList<>() : var2);
   }

   public void save() {
      aoC var1 = this.aTO();
      if (bHQ == null) {
         if (ais.bhA.getProfileName() == null) {
            LOGGER.error("Current profile is null not saving!");
            return;
         }

         iP(ais.bhA.getProfileName());
      }

      var1.aRD().put(bHQ, new HashMap<>(this.bHR));
      ais.bhq.save();
   }

   public void render() {
      if (this.isEnabled() && asw.isOnSkyblock()) {
         if (bHQ == null) {
            if (ais.bhA.getProfileName() != null) {
               iP(ais.bhA.getProfileName());
            }
         } else {
            asw var1 = this.g(asw.getCurrentLocation());
            if (var1 != null && this.bHS.containsKey(var1)) {
               if (ais.bhD.aJe() == null) {
                  db.iW.aes();
                  db.iW.aen();
                  db.iW.dM(false);
                  db.iW.adX();
                  db.iW.adT();
                  db.iW.adZ();
                  db.iW.aW(770, 771);
                  Vector3d var2 = bi.l(db.ja.afe());
                  db.iW.b(var2.negate());
                  Wf var3 = db.ja;

                  for (FairySoulWaypoints.FairySoul var5 : this.d(var1)) {
                     this.b(var3, var5);
                     if (this.skyblockAddons.renderFairySoulBeam.booleanValue()) {
                        this.a(var3, var5);
                     }
                  }

                  db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
                  db.iW.aea();
                  db.iW.adT();
                  db.iW.aem();
                  db.iW.dM(true);
                  db.iW.adY();
                  db.iW.aet();
               }
            }
         }
      }
   }

   private void a(Wf var1, FairySoulWaypoints.FairySoul var2) {
      int var3 = 255 - (int)Math.ceil(var2.getY());
      double var4 = (float)db.minecraft.kA().anc() + db.minecraft.UR().ake();
      double var6 = XG.x(-var4 * 0.2 - XG.w(-var4 * 0.1));
      double var8 = -1.0 + var6;
      double var10 = var3 + var8;
      aCN var12 = this.skyblockAddons.fairySoulWaypointColor;
      db.minecraft.UM().q(bnJ);
      var1.a(7, Wf.a.POSITION_TEX_COLOR);
      var1.A(var2.getX() + 0.2, var2.getY() + 1, var2.getZ() + 0.2).b(1.0, var10).B(var12.bqZ(), var12.bra(), var12.brb(), var12.getAlpha()).endVertex();
      var1.A(var2.getX() + 0.2, (double)(var2.getY() + 1) + var3, var2.getZ() + 0.2)
         .b(1.0, var8)
         .B(var12.bqZ(), var12.bra(), var12.brb(), var12.getAlpha())
         .endVertex();
      var1.A(var2.getX() + 0.8, (double)(var2.getY() + 1) + var3, var2.getZ() + 0.2)
         .b(0.0, var8)
         .B(var12.bqZ(), var12.bra(), var12.brb(), var12.getAlpha())
         .endVertex();
      var1.A(var2.getX() + 0.8, var2.getY() + 1, var2.getZ() + 0.2).b(0.0, var10).B(var12.bqZ(), var12.bra(), var12.brb(), var12.getAlpha()).endVertex();
      var1.A(var2.getX() + 0.8, var2.getY() + 1, var2.getZ() + 0.8).b(1.0, var10).B(var12.bqZ(), var12.bra(), var12.brb(), var12.getAlpha()).endVertex();
      var1.A(var2.getX() + 0.8, (double)(var2.getY() + 1) + var3, var2.getZ() + 0.8)
         .b(1.0, var8)
         .B(var12.bqZ(), var12.bra(), var12.brb(), var12.getAlpha())
         .endVertex();
      var1.A(var2.getX() + 0.2, (double)(var2.getY() + 1) + var3, var2.getZ() + 0.8)
         .b(0.0, var8)
         .B(var12.bqZ(), var12.bra(), var12.brb(), var12.getAlpha())
         .endVertex();
      var1.A(var2.getX() + 0.2, var2.getY() + 1, var2.getZ() + 0.8).b(0.0, var10).B(var12.bqZ(), var12.bra(), var12.brb(), var12.getAlpha()).endVertex();
      var1.A(var2.getX() + 0.8, var2.getY() + 1, var2.getZ() + 0.2).b(1.0, var10).B(var12.bqZ(), var12.bra(), var12.brb(), var12.getAlpha()).endVertex();
      var1.A(var2.getX() + 0.8, (double)(var2.getY() + 1) + var3, var2.getZ() + 0.2)
         .b(1.0, var8)
         .B(var12.bqZ(), var12.bra(), var12.brb(), var12.getAlpha())
         .endVertex();
      var1.A(var2.getX() + 0.8, (double)(var2.getY() + 1) + var3, var2.getZ() + 0.8)
         .b(0.0, var8)
         .B(var12.bqZ(), var12.bra(), var12.brb(), var12.getAlpha())
         .endVertex();
      var1.A(var2.getX() + 0.8, var2.getY() + 1, var2.getZ() + 0.8).b(0.0, var10).B(var12.bqZ(), var12.bra(), var12.brb(), var12.getAlpha()).endVertex();
      var1.A(var2.getX() + 0.2, var2.getY() + 1, var2.getZ() + 0.8).b(1.0, var10).B(var12.bqZ(), var12.bra(), var12.brb(), var12.getAlpha()).endVertex();
      var1.A(var2.getX() + 0.2, (double)(var2.getY() + 1) + var3, var2.getZ() + 0.8)
         .b(1.0, var8)
         .B(var12.bqZ(), var12.bra(), var12.brb(), var12.getAlpha())
         .endVertex();
      var1.A(var2.getX() + 0.2, (double)(var2.getY() + 1) + var3, var2.getZ() + 0.2)
         .b(0.0, var8)
         .B(var12.bqZ(), var12.bra(), var12.brb(), var12.getAlpha())
         .endVertex();
      var1.A(var2.getX() + 0.2, var2.getY() + 1, var2.getZ() + 0.2).b(0.0, var10).B(var12.bqZ(), var12.bra(), var12.brb(), var12.getAlpha()).endVertex();
      var1.RH();
   }

   private void b(Wf var1, FairySoulWaypoints.FairySoul var2) {
      aCN var3 = this.skyblockAddons.fairySoulWaypointColor;
      ass var4 = new ass(var2.getX(), var2.getY(), var2.getZ(), var2.getX() + 1, var2.getY() + 1, var2.getZ() + 1).W(0.002F, 0.002F, 0.002F);
      var1.a(7, Wf.a.POSITION_COLOR);
      var1.A(var4.maxX, var4.minY, var4.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
      var1.A(var4.maxX, var4.maxY, var4.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
      var1.A(var4.minX, var4.maxY, var4.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
      var1.A(var4.minX, var4.minY, var4.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
      var1.A(var4.minX, var4.minY, var4.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
      var1.A(var4.minX, var4.maxY, var4.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
      var1.A(var4.maxX, var4.maxY, var4.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
      var1.A(var4.maxX, var4.minY, var4.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
      var1.A(var4.minX, var4.maxY, var4.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
      var1.A(var4.minX, var4.maxY, var4.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
      var1.A(var4.maxX, var4.maxY, var4.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
      var1.A(var4.maxX, var4.maxY, var4.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
      var1.A(var4.minX, var4.minY, var4.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
      var1.A(var4.minX, var4.minY, var4.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
      var1.A(var4.maxX, var4.minY, var4.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
      var1.A(var4.maxX, var4.minY, var4.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
      var1.A(var4.maxX, var4.minY, var4.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
      var1.A(var4.maxX, var4.minY, var4.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
      var1.A(var4.maxX, var4.maxY, var4.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
      var1.A(var4.maxX, var4.maxY, var4.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
      var1.A(var4.minX, var4.minY, var4.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
      var1.A(var4.minX, var4.minY, var4.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
      var1.A(var4.minX, var4.maxY, var4.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
      var1.A(var4.minX, var4.maxY, var4.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
      var1.RH();
   }

   public void aTR() {
      net.badlion.clientcommon.util.t.c("https://assets.badlion.net/mods/fairysouls.json", new I(this));
   }

   public void aTS() {
      InputStream var1 = net.badlion.clientcommon.util.x.getResourceAsStream("blc/skyblock/fairysouls.json");
      if (var1 != null) {
         try (BufferedReader var2 = net.badlion.clientcommon.util.x.j(var1)) {
            this.bHS = (Map<asw, List<FairySoulWaypoints.FairySoul>>)db.iQ.fromJson(var2, new K(this).getType());
         } catch (Exception var15) {
            LOGGER.error("An error occurred while trying to load the fairy souls file!", var15);
         }
      } else {
         LOGGER.error("Unable to load the fairy souls file!");
      }
   }

   public void iO(String var1) {
      this.aTP();
      aoC var2 = this.aTO();
      Object var3 = var2.iq(var1);
      if (var3 == null) {
         var2.aRD().put(var1, (Map<asw, List<FairySoulWaypoints.FairySoul>>)(var3 = new HashMap()));
      }

      int var4 = 0;
      int var5 = 0;

      for (Entry var7 : var3.entrySet()) {
         var4++;
         var5 += ((List)var7.getValue()).size();
         this.a((asw)var7.getKey(), (List<FairySoulWaypoints.FairySoul>)var7.getValue());
      }

      LOGGER.info(
         String.format(Locale.ROOT, "[FairySoulWaypoints] Loaded %d obtained fairy souls from %d different locations on profile \"%s\".", var5, var4, var1)
      );
      this.save();
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public asw g(asw var1) {
      if (var1 != null && !var1.equals(asw.NONE)) {
         asw var2;
         switch (var1) {
            case THE_BARN:
            case MUSHROOM_DESERT:
            case DESERT_SETTLEMENT:
            case OASIS:
            case TREASURE_HUNTER_CAMP:
            case MUSHROOM_GORGE:
            case GLOWING_MUSHROOM_CAVE:
            case OVERGROWN_MUSHROOM_CAVE:
            case JAKES_HOUSE:
            case DESERT_MOUNTAINS:
            case SHEPHERDS_KEEP:
            case TRAPPERS_DEN:
               var2 = asw.THE_BARN;
               break;
            case VILLAGE:
            case ARCHERY_RANGE:
            case AUCTION_HOUSE:
            case BAZAAR:
            case BANK:
            case BLACKSMITH:
            case CANVAS_ROOM:
            case COAL_MINE:
            case COLOSSEUM:
            case COLOSSEUM_ARENA:
            case COMMUNITY_CENTER:
            case DUEL_ZONE:
            case FARM:
            case FARMHOUSE:
            case FASHION_SHOP:
            case FISHERMANS_HUT:
            case FLOWER_HOUSE:
            case FOREST:
            case GRAVEYARD:
            case HEXATORUM:
            case UNINCORPORATED:
            case LIBRARY:
            case MOUNTAIN:
            case MUSEUM:
            case PLAYER_MUSEUM:
            case REGALIA_ROOM:
            case RUINS:
            case SHENS_AUCTION:
            case TAVERN:
            case WILDERNESS:
            case WIZARD_TOWER:
            case THAUMATURGIST:
            case WEAPONSMITH:
            case ARTISTS_ABODE:
               var2 = asw.VILLAGE;
               break;
            case BIRCH_PARK:
            case SPRUCE_WOODS:
            case SAVANNA_WOODLAND:
            case DARK_THICKET:
            case JUNGLE_ISLAND:
            case MELODYS_PLATEAU:
               var2 = asw.BIRCH_PARK;
               break;
            case DEEP_CAVERNS:
            case GUNPOWDER_MINES:
            case LAPIS_QUARRY:
            case PIGMAN_DEN:
            case SLIMEHILL:
            case DIAMOND_RESERVE:
            case OBSIDIAN_SANCTUARY:
               var2 = asw.DEEP_CAVERNS;
               break;
            case SPIDERS_DEN:
            case ARACHNES_BURROW:
            case ARACHNES_SANCTUARY:
            case GRANDMAS_HOUSE:
            case GRAVEL_MINE:
            case SPIDER_MOUND:
            case ARCHAEOLOGISTS_CAMP:
               var2 = asw.SPIDERS_DEN;
               break;
            case THE_END:
            case DRAGONS_NEST:
            case VOID_SEPULTURE:
            case VOID_SLATE:
            case ZEALOT_BRUISER_HIDEOUT:
               var2 = asw.THE_END;
               break;
            case THE_LIFT:
            case THE_FORGE:
            case FORGE_BASIN:
            case PALACE_BRIDGE:
            case ROYAL_PALACE:
            case ARISTOCRAT_PASSAGE:
            case HANGING_COURT:
            case DIVANS_GATEWAY:
            case FAR_RESERVE:
            case GOBLIN_BURROWS:
            case MINERS_GUILD:
            case GREAT_ICE_WALL:
            case THE_MIST:
            case C_AND_C_MINECARTS_CO:
            case GRAND_LIBRARY:
            case BARRACKS_OF_HEROES:
            case DWARVEN_VILLAGE:
            case DWARVEN_TAVERN:
            case ROYAL_QUARTERS:
            case LAVA_SPRINGS:
            case CLIFFSIDE_VEINS:
            case RAMPARTS_QUARRY:
            case UPPER_MINES:
            case ROYAL_MINES:
            case DWARVEN_MINES:
            case GATES_TO_MINES:
            case JUNGLE:
            case JUNGLE_TEMPLE:
            case MITHRIL_DEPOSITS:
            case MINES_OF_DIVAN:
            case GOBLIN_HOLDOUT:
            case GOBLIN_QUEEN_DEN:
            case PRECURSOR_REMNANTS:
            case LOST_PRECURSOR_CITY:
            case CRYSTAL_NUCLEUS:
            case MAGMA_FIELDS:
            case KHAZAD_DUM:
            case FAIRY_GROTTO:
            case DRAGONS_LAIR:
               var2 = asw.DWARVEN_MINES;
               break;
            case CRIMSON_ISLE:
            case STRONGHOLD:
            case CRIMSON_FIELDS:
            case BLAZING_VOLCANO:
            case MYSTIC_MARSH:
            case CRIMSON_COMMUNITY_CENTER:
            case SCARLETON:
            case SCARLETON_BLACKSMITH:
            case SCARLETON_PLAZA:
            case SCARLETON_BANK:
            case SCARLETON_MINION_SHOP:
            case SCARLETON_AUCTION_HOUSE:
            case SCARLETON_BAZAAR:
            case THRONE_ROOM:
            case MAGE_COUNCIL:
            case CATHEDRAL:
            case THE_WASTELAND:
            case IGRUPANS_HOUSE:
            case IGRUPANS_CHICKEN_COOP:
            case MAGE_OUTPOST:
            case DOJO:
            case DOJO_ARENA:
            case DRAGONTAIL:
            case DRAGONTAIL_TOWNSQUARE:
            case DRAGONTAIL_BAZAAR:
            case DRAGONTAIL_AUCTION_HOUSE:
            case DRAGONTAIL_BANK:
            case DRAGONTAIL_BLACKSMITH:
            case MINION_SHOP:
            case THE_BASTION:
            case RUINS_OF_ASHFANG:
            case BARBARIAN_OUTPOST:
            case BURNING_DESERT:
            case CHIEFS_HUT:
            case FORGOTTEN_SKULL:
            case THE_DUKEDOM:
            case PLHLEGBLAST_POOL:
            case MAGMA_CHAMBER:
            case ODGERS_HUT:
            case COURTYARD:
            case SMOLDERING_TOMB:
            case AURAS_LAB:
               var2 = asw.CRIMSON_ISLE;
               break;
            case JERRY_POND:
            case JERRYS_WORKSHOP:
            case EINARYS_EMPORIUM:
            case SHERRYS_SHOWROOM:
            case SUNKEN_JERRY_POND:
            case REFLECTIVE_POND:
            case MOUNT_JERRY:
            case GLACIAL_CAVE:
            case HOT_SPRINGS:
            case TERRYS_SHACK:
            case GARYS_SHACK:
               var2 = asw.JERRYS_WORKSHOP;
               break;
            default:
               var2 = null;
         }

         if (var2 != null) {
            this.bHT = var2;
            return var2;
         } else {
            return var1;
         }
      } else {
         return this.bHT != null && !asw.isGuesting() ? this.bHT : null;
      }
   }

   public static void iP(String var0) {
      if (bHQ == null || !bHQ.equals(var0) && var0 != null) {
         db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aCX().gR(var0);
      }
   }

   @aBP
   public static class FairySoul {
      @aBP
      private final int x;
      @aBP
      private final int y;
      @aBP
      private final int z;

      public FairySoul(int var1, int var2, int var3) {
         this.x = var1;
         this.y = var2;
         this.z = var3;
      }

      public int getX() {
         return this.x;
      }

      public int getY() {
         return this.y;
      }

      public int getZ() {
         return this.z;
      }
   }
}
