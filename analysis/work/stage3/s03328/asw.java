package net.badlion.a;
import mc.*;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.DwarvenMinesScoreboard;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public enum asw {
   NONE("None"),
   ISLAND("Your Island"),
   THE_GARDEN("The Garden"),
   GUEST_ISLAND("'s Island", true),
   ARCHERY_RANGE("Archery Range"),
   AUCTION_HOUSE("Auction House"),
   BANK("Bank"),
   BAZAAR("Bazaar Alley"),
   BLACKSMITH("Blacksmith"),
   CANVAS_ROOM("Canvas Room"),
   COAL_MINE("Coal Mine"),
   COLOSSEUM("Colosseum"),
   COLOSSEUM_ARENA("Colosseum Arena"),
   COMMUNITY_CENTER("Community Center"),
   DUEL_ZONE("Duel Zone"),
   FARM("Farm"),
   FARMHOUSE("Farmhouse"),
   FASHION_SHOP("Fashion Shop"),
   FISHERMANS_HUT("Fisherman's Hut"),
   FLOWER_HOUSE("Flower House"),
   FOREST("Forest"),
   GRAVEYARD("Graveyard"),
   HEXATORUM("Hexatorum"),
   UNINCORPORATED("Unincorporated"),
   LIBRARY("Library"),
   MOUNTAIN("Mountain"),
   MUSEUM("Museum"),
   PLAYER_MUSEUM("'s Museum", true),
   REGALIA_ROOM("Regalia Room"),
   RUINS("Ruins"),
   SHENS_AUCTION("Shen's Auction"),
   TAVERN("Tavern"),
   VILLAGE("Village"),
   WILDERNESS("Wilderness"),
   WIZARD_TOWER("Wizard Tower"),
   THAUMATURGIST("Thaumaturgist"),
   WEAPONSMITH("Weaponsmith"),
   ARTISTS_ABODE("Artist's Abode"),
   FISHING_OUTPOST("Fishing Outpost"),
   BIRCH_PARK("Birch Park"),
   SPRUCE_WOODS("Spruce Woods"),
   SAVANNA_WOODLAND("Savanna Woodland"),
   DARK_THICKET("Dark Thicket"),
   JUNGLE_ISLAND("Jungle Island"),
   MELODYS_PLATEAU("Melody's Plateau"),
   GOLD_MINE("Gold Mine"),
   DEEP_CAVERNS("Deep Caverns"),
   GUNPOWDER_MINES("Gunpowder Mines"),
   LAPIS_QUARRY("Lapis Quarry"),
   PIGMAN_DEN("Pigmen's Den"),
   SLIMEHILL("Slimehill"),
   DIAMOND_RESERVE("Diamond Reserve"),
   OBSIDIAN_SANCTUARY("Obsidian Sanctuary"),
   DWARVEN_MINES("Dwarven Mines"),
   THE_LIFT("The Lift"),
   THE_FORGE("The Forge"),
   FORGE_BASIN("Forge Basin"),
   PALACE_BRIDGE("Palace Bridge"),
   ROYAL_PALACE("Royal Palace"),
   ARISTOCRAT_PASSAGE("Aristocrat Passage"),
   HANGING_COURT("Hanging Court"),
   DIVANS_GATEWAY("Divan's Gateway"),
   FAR_RESERVE("Far Reserve"),
   GOBLIN_BURROWS("Goblin Burrows"),
   MINERS_GUILD("Miner's Guild"),
   GREAT_ICE_WALL("Great Ice Wall"),
   THE_MIST("The Mist"),
   C_AND_C_MINECARTS_CO("CC Minecarts Co."),
   GRAND_LIBRARY("Grand Library"),
   BARRACKS_OF_HEROES("Barracks of Heroes"),
   DWARVEN_VILLAGE("Dwarven Village"),
   DWARVEN_TAVERN("Dwarven Tavern"),
   ROYAL_QUARTERS("Royal Quarters"),
   LAVA_SPRINGS("Lava Springs"),
   CLIFFSIDE_VEINS("Cliffside Veins"),
   RAMPARTS_QUARRY("Rampart's Quarry"),
   UPPER_MINES("Upper Mines"),
   ROYAL_MINES("Royal Mines"),
   GATES_TO_MINES("Gates to the Mines"),
   JUNGLE("Jungle"),
   JUNGLE_TEMPLE("Jungle Temple"),
   MITHRIL_DEPOSITS("Mithril Deposits"),
   MINES_OF_DIVAN("Mines of Divan"),
   GOBLIN_HOLDOUT("Goblin Holdout"),
   GOBLIN_QUEEN_DEN("Goblin Queen's Den"),
   PRECURSOR_REMNANTS("Precursor Remnants"),
   LOST_PRECURSOR_CITY("Lost Precursor City"),
   CRYSTAL_NUCLEUS("Crystal Nucleus"),
   MAGMA_FIELDS("Magma Fields"),
   KHAZAD_DUM("Khazaddm"),
   FAIRY_GROTTO("Fairy Grotto"),
   DRAGONS_LAIR("Dragon's Lair"),
   CRYSTAL_HOLLOWS("Crystal Hollows"),
   GLACITE_TUNNELS("Glacite Tunnels"),
   GLACITE_LAKE("Great Glacite Lake"),
   DWARVEN_BASE_CAMP("Dwarven Base Camp"),
   GLACITE_MINESHAFT("Glacite Mineshafts"),
   THE_BARN("The Barn"),
   MUSHROOM_DESERT("Mushroom Desert"),
   DESERT_SETTLEMENT("Desert Settlement"),
   OASIS("Oasis"),
   TREASURE_HUNTER_CAMP("Treasure Hunter Camp"),
   MUSHROOM_GORGE("Mushroom Gorge"),
   GLOWING_MUSHROOM_CAVE("Glowing Mushroom Cave"),
   OVERGROWN_MUSHROOM_CAVE("Overgrown Mushroom Cave"),
   JAKES_HOUSE("Jake's House"),
   DESERT_MOUNTAINS("Desert Mountains"),
   SHEPHERDS_KEEP("Shepherds Keep"),
   TRAPPERS_DEN("Trappers Den"),
   SPIDERS_DEN("Spider's Den"),
   ARACHNES_BURROW("Arachne's Burrow"),
   ARACHNES_SANCTUARY("Arachne's Sanctuary"),
   GRANDMAS_HOUSE("Grandma's House"),
   ARCHAEOLOGISTS_CAMP("Archaeologist's Camp"),
   GRAVEL_MINE("Gravel Mines"),
   SPIDER_MOUND("Spider Mound"),
   BLAZING_FORTRESS("Blazing Fortress"),
   CRIMSON_ISLE("Crimson Isle"),
   STRONGHOLD("Stronghold"),
   CRIMSON_FIELDS("Crimson Fields"),
   BLAZING_VOLCANO("Blazing Volcano"),
   MYSTIC_MARSH("Mystic Marsh"),
   CRIMSON_COMMUNITY_CENTER("Community Center"),
   SCARLETON("Scarleton"),
   SCARLETON_BLACKSMITH("Scarleton Blacksmith"),
   SCARLETON_PLAZA("Scarleton Plaza"),
   SCARLETON_BANK("Scarleton Bank"),
   SCARLETON_MINION_SHOP("Scarleton Minion Shop"),
   SCARLETON_AUCTION_HOUSE("Scarleton Auction House"),
   SCARLETON_BAZAAR("Scarleton Bazaar"),
   THRONE_ROOM("Throne Room"),
   MAGE_COUNCIL("Mage Council"),
   CATHEDRAL("Cathedral"),
   IGRUPANS_HOUSE("Igrupan's House"),
   IGRUPANS_CHICKEN_COOP("Igrupan's Chicken Coop"),
   THE_WASTELAND("The Wasteland"),
   MAGE_OUTPOST("Mage Outpost"),
   DOJO("Dojo"),
   DOJO_ARENA("Dojo Arena"),
   DRAGONTAIL("Dragontail"),
   DRAGONTAIL_TOWNSQUARE("Dragontail Townsquare"),
   DRAGONTAIL_BAZAAR("Dragontail Bazaar"),
   DRAGONTAIL_AUCTION_HOUSE("Dragontail Auction Hous"),
   DRAGONTAIL_BANK("Dragontail Bank"),
   DRAGONTAIL_BLACKSMITH("Dragontail Blacksmith"),
   MINION_SHOP("Minion Shop"),
   THE_BASTION("The Bastion"),
   RUINS_OF_ASHFANG("Ruins of Ashfang"),
   BARBARIAN_OUTPOST("Barbarian Outpost"),
   BURNING_DESERT("Burning Desert"),
   CHIEFS_HUT("Chief's Hut"),
   FORGOTTEN_SKULL("Forgotten Skull"),
   THE_DUKEDOM("The Dukedom"),
   PLHLEGBLAST_POOL("Plhlegblast Pool"),
   MAGMA_CHAMBER("Magma Chamber"),
   ODGERS_HUT("Odger's Hut"),
   COURTYARD("Courtyard"),
   SMOLDERING_TOMB("Smoldering Tomb"),
   AURAS_LAB("Aura's Lab"),
   KUUDRAS_HOLLOW("Kuudra's Hollow"),
   THE_END("The End"),
   DRAGONS_NEST("Dragon's Nest"),
   VOID_SEPULTURE("Void Sepulture"),
   VOID_SLATE("Void Slate"),
   ZEALOT_BRUISER_HIDEOUT("Zealot Bruiser Hideout"),
   JERRY_POND("Jerry Pond"),
   JERRYS_WORKSHOP("Jerry's Workshop"),
   EINARYS_EMPORIUM("Einary's Emporium"),
   SHERRYS_SHOWROOM("Sherry's Showroom"),
   SUNKEN_JERRY_POND("Sunken Jerry Pond"),
   REFLECTIVE_POND("Reflective Pond"),
   MOUNT_JERRY("Mount Jerry"),
   GLACIAL_CAVE("Glacial Cave"),
   HOT_SPRINGS("Hot Springs"),
   TERRYS_SHACK("Terry's Shack"),
   GARYS_SHACK("Gary's Shack"),
   DUNGEON_HUB("Dungeon Hub"),
   DUNGEON("Dungeon"),
   OTHERSIDE("Rift Otherside"),
   WYLD_WOODS("Rift Wyld Woods"),
   RIFT_WIZARD_TOWER("Rift Wizard Tower"),
   RIFT_BASTION("Rift The Bastion"),
   ENIGMA_CRIB("Rift Enigma's Crib"),
   SHIFTED_TAVERN("Rift Shifted Tavern"),
   PUMPGROTTO("Rift Pumpgrotto"),
   BROKEN_CAGE("Rift Broken Cage"),
   RIFT_GALLERY_ENTRANCE("Rift Rift Gallery Entrance"),
   RIFT_GALLERY("Rift Rift Gallery"),
   BLACK_LAGOON("Rift Black Lagoon"),
   LAGOON_CAVE("Rift Lagoon Cave"),
   LAGOON_HUT("Rift Lagoon Hut"),
   LEECHES_LAIR("Rift Leeches Lair"),
   WEST_VILLAGE("Rift West Village"),
   MIRROR_VERSE("Rift Mirrorverse"),
   INFESTED_HOUSE("Rift Infested House"),
   CAKE_HOUSE("Rift Cake House"),
   DOLPHIN_TRAINER("Rift Dolphin Trainer"),
   RIFT_AROUND_COLOSSEUM("Rift Around Colosseum"),
   DREADFARM("Rift DreadFarm"),
   GREAT_BEANSTALK("Rift Great Beanstalk"),
   VILLAGE_PLAZA("Rift Village Plaza"),
   EMPTY_BANK("Rift Empty Bank"),
   BARRY_CENTER("Rift Barry Center"),
   BARRY_HQ("Rift Barry HQ"),
   TAYLORS("Rift Taylor's"),
   LONELY_TARRACE("Rift Lonely Terrace"),
   DEJA_VU_ALLEY("Rift Dj Vu Alley"),
   BARRIER_STREET("Rift Barrier Street"),
   HALF_EATEN_CAVE("Rift Half-Eaten Cave"),
   BOOK_IN_A_BOOK("Rift Book in a Book"),
   MURDER_HOUSE("Rift Murder House"),
   RIFT_YOUR_ISLAND("Rift Your Island"),
   LIVING_CAVE("Rift Living Cave"),
   LIVING_STILLNESS("Rift Living Stillness"),
   RIFT_COLOSSEUM("Rift Colosseum"),
   STILLGORE_CHATEAU("Rift Stillgore Chteau"),
   OUBLIETTE("Rift Oubliette"),
   PHOTON_PATHWAY("Rift Photon Pathway"),
   FAIRYLOSPHER_TOWER("Rift Fairylosopher Tower"),
   RIFT_MOUNTAINTOP("Rift The Mountaintop"),
   WIZARDMAN_BUREAU("Rift Wizardman Bureau"),
   TRIAL_GROUNDS("Rift Trial Grounds"),
   CONTINUUM("Rift Continuum"),
   TIME_CHAMBER("Rift Time Chamber"),
   TIME_TORN_ISLES("Rift TimeTorn Isles"),
   WALK_OF_FAME("Rift Walk of Fame"),
   ROSES_END("Rift Rose's End"),
   BACKWATER_BAYOU("Backwater Bayou"),
   TANGLEBURGS_PATH("Tangleburg's Path"),
   TANGLEBURG("Tangleburg"),
   EVERGREEN_PLATEAU("Evergreen Plateau"),
   NORTH_REACHES("North Reaches"),
   RED_HOUSE("Red House"),
   MURKWATER_LOCH("Murkwater Loch"),
   NORTH_WETLANDS("North Wetlands"),
   WYRMGROVE_TOMB("Wyrmgrove Tomb"),
   TOMB_FLOODWAY("Tomb Floodway"),
   SOUTH_WETLANDS("South Wetlands"),
   MOONGLADE_MARSH("Moonglade Marsh"),
   MOONGLADES_EDGE("Moonglade's Edge"),
   TRANQUIL_PASS("Tranquil Pass"),
   TRANQUILITY_SANCTUM("Tranquility Sanctum"),
   WESTBOUND_WETLANDS("Westbound Wetlands"),
   WEST_REACHES("West Reaches"),
   VERDANT_SUMMIT("Verdant Summit"),
   MURKWATER_OUTPOST("Murkwater Outpost"),
   SOUTH_REACHES("South Reaches"),
   MURKWATER_SHALLOWS("Murkwater Shallows"),
   MURKWATER_DEPTHS("Murkwater Depths"),
   ANCIENT_RUINS("Ancient Ruins"),
   FOREST_TEMPLE("Forest Temple"),
   DRIPTOAD_PASS("Driptoad Pass"),
   REEFGUARD_PASS("Reefguard Pass"),
   DROWNED_RELIQUARY("Drowned Reliquary"),
   KELPWOVEN_TUNNELS("Kelpwoven Tunnels"),
   JADE_DRAGONS_LAIR("Dragon's Lair");

   private static final Logger LOGGER = LogManager.getLogger(asw.class);
   private static final Set<String> SKYBLOCK_NAMES = new asx();
   private static final Pattern SLAYER_SCOREBOARD_PATTERN = Pattern.compile("(?<progress>[0-9k]*)/(?<total>[0-9k]*) (?:Kills|Combat XP)$");
   public static final Pattern ALPHA_NUMERIC_PATTERN = Pattern.compile("[^a-z A-Z:0-9_/'.!§\\[\\]❤]");
   private static boolean isGuesting = false;
   private static asw currentLocation = null;
   private static asw.b currentIsland = null;
   private static String profileName = null;
   private static boolean inTheRift = false;
   private static long lastSlayerAlert = -1L;
   private final String scoreboardName;
   private final boolean playerRelative;

   private asw(String var3) {
      this(var3, false);
   }

   private asw(String var3, boolean var4) {
      this.scoreboardName = var3;
      this.playerRelative = var4;
   }

   public static boolean isOnGalatea() {
      return ais.bhA.iA("Area").map(var0 -> "Galatea".equals(var0.getValue())).orElse(false);
   }

   public String getScoreboardName() {
      return this.scoreboardName;
   }

   public boolean isDwarvenMines() {
      return this.isCrystalHollows()
         ? true
         : this == DWARVEN_MINES
            || this == THE_LIFT
            || this == THE_FORGE
            || this == FORGE_BASIN
            || this == PALACE_BRIDGE
            || this == ROYAL_PALACE
            || this == ARISTOCRAT_PASSAGE
            || this == HANGING_COURT
            || this == DIVANS_GATEWAY
            || this == FAR_RESERVE
            || this == GOBLIN_BURROWS
            || this == MINERS_GUILD
            || this == GREAT_ICE_WALL
            || this == THE_MIST
            || this == C_AND_C_MINECARTS_CO
            || this == GRAND_LIBRARY
            || this == BARRACKS_OF_HEROES
            || this == DWARVEN_VILLAGE
            || this == DWARVEN_TAVERN
            || this == ROYAL_QUARTERS
            || this == LAVA_SPRINGS
            || this == CLIFFSIDE_VEINS
            || this == RAMPARTS_QUARRY
            || this == UPPER_MINES
            || this == ROYAL_MINES
            || this == GATES_TO_MINES
            || this == GLACITE_TUNNELS
            || this == GLACITE_LAKE
            || this == DWARVEN_BASE_CAMP;
   }

   public boolean isCrystalHollows() {
      return this == JUNGLE
         || this == JUNGLE_TEMPLE
         || this == MITHRIL_DEPOSITS
         || this == MINES_OF_DIVAN
         || this == GOBLIN_HOLDOUT
         || this == GOBLIN_QUEEN_DEN
         || this == PRECURSOR_REMNANTS
         || this == LOST_PRECURSOR_CITY
         || this == CRYSTAL_NUCLEUS
         || this == MAGMA_FIELDS
         || this == KHAZAD_DUM
         || this == FAIRY_GROTTO
         || this == DRAGONS_LAIR
         || this == CRYSTAL_HOLLOWS;
   }

   public boolean isGlaciteMineshaftsArea() {
      return this == GLACITE_TUNNELS || this == DWARVEN_BASE_CAMP || this == GLACITE_MINESHAFT || this == GLACITE_LAKE;
   }

   public boolean isInSpidersDen() {
      return this == SPIDERS_DEN
         || this == ARACHNES_BURROW
         || this == ARACHNES_SANCTUARY
         || this == GRANDMAS_HOUSE
         || this == GRAVEL_MINE
         || this == SPIDER_MOUND
         || this == ARCHAEOLOGISTS_CAMP;
   }

   public boolean isInEnd() {
      return this == THE_END || this == DRAGONS_NEST || this == VOID_SEPULTURE || this == VOID_SLATE || this == ZEALOT_BRUISER_HIDEOUT;
   }

   public boolean isInHub() {
      return this == ARCHERY_RANGE
         || this == AUCTION_HOUSE
         || this == BANK
         || this == BAZAAR
         || this == BLACKSMITH
         || this == CANVAS_ROOM
         || this == COAL_MINE
         || this == COLOSSEUM
         || this == COLOSSEUM_ARENA
         || this == COMMUNITY_CENTER
         || this == DUEL_ZONE
         || this == FARM
         || this == FARMHOUSE
         || this == FASHION_SHOP
         || this == FISHERMANS_HUT
         || this == FLOWER_HOUSE
         || this == FOREST
         || this == GRAVEYARD
         || this == HEXATORUM
         || this == UNINCORPORATED
         || this == LIBRARY
         || this == MOUNTAIN
         || this == MUSEUM
         || this == PLAYER_MUSEUM
         || this == REGALIA_ROOM
         || this == RUINS
         || this == SHENS_AUCTION
         || this == TAVERN
         || this == VILLAGE
         || this == WILDERNESS
         || this == WIZARD_TOWER
         || this == THAUMATURGIST
         || this == WEAPONSMITH
         || this == FISHING_OUTPOST
         || this == ARTISTS_ABODE;
   }

   public boolean isInNether() {
      return this == BLAZING_FORTRESS
         || this == CRIMSON_ISLE
         || this == STRONGHOLD
         || this == CRIMSON_FIELDS
         || this == BLAZING_VOLCANO
         || this == MYSTIC_MARSH
         || this == CRIMSON_COMMUNITY_CENTER
         || this == SCARLETON
         || this == SCARLETON_BLACKSMITH
         || this == SCARLETON_PLAZA
         || this == SCARLETON_BANK
         || this == SCARLETON_MINION_SHOP
         || this == SCARLETON_AUCTION_HOUSE
         || this == SCARLETON_BAZAAR
         || this == THRONE_ROOM
         || this == MAGE_COUNCIL
         || this == CATHEDRAL
         || this == IGRUPANS_HOUSE
         || this == IGRUPANS_CHICKEN_COOP
         || this == THE_WASTELAND
         || this == MAGE_OUTPOST
         || this == DOJO
         || this == DOJO_ARENA
         || this == DRAGONTAIL
         || this == DRAGONTAIL_TOWNSQUARE
         || this == DRAGONTAIL_BAZAAR
         || this == DRAGONTAIL_AUCTION_HOUSE
         || this == DRAGONTAIL_BANK
         || this == DRAGONTAIL_BLACKSMITH
         || this == MINION_SHOP
         || this == THE_BASTION
         || this == RUINS_OF_ASHFANG
         || this == BARBARIAN_OUTPOST
         || this == BURNING_DESERT
         || this == CHIEFS_HUT
         || this == FORGOTTEN_SKULL
         || this == THE_DUKEDOM
         || this == PLHLEGBLAST_POOL
         || this == MAGMA_CHAMBER
         || this == ODGERS_HUT
         || this == COURTYARD
         || this == SMOLDERING_TOMB
         || this == AURAS_LAB;
   }

   public boolean isInCrystalHollows() {
      return this == JUNGLE
         || this == JUNGLE_TEMPLE
         || this == MITHRIL_DEPOSITS
         || this == MINES_OF_DIVAN
         || this == GOBLIN_HOLDOUT
         || this == GOBLIN_QUEEN_DEN
         || this == PRECURSOR_REMNANTS
         || this == LOST_PRECURSOR_CITY
         || this == CRYSTAL_NUCLEUS
         || this == MAGMA_FIELDS
         || this == KHAZAD_DUM
         || this == FAIRY_GROTTO
         || this == DRAGONS_LAIR
         || this == CRYSTAL_HOLLOWS;
   }

   public asw.a getRiftArea() {
      for (asw.a var4 : asw.a.values()) {
         if (var4.containsLocation(this)) {
            return var4;
         }
      }

      return null;
   }

   public asw.b getIsland() {
      for (asw.b var4 : asw.b.values()) {
         if (var4.containsLocation(this)) {
            return var4;
         }
      }

      return null;
   }

   public static boolean isInTheRift() {
      return isOnSkyblock() && inTheRift;
   }

   public static asw.a getCurrentRiftArea() {
      asw var0 = getCurrentLocation();
      return var0 != null ? var0.getRiftArea() : null;
   }

   public static void updateLocation() {
      boolean var0 = false;
      boolean var1 = db.getInstance().fr().ordinal() >= aBS.v1_14.ordinal();
      UP var2 = db.minecraft.UP();
      String var3 = ais.bhA.iA("Area").map(apl::getValue).orElse("");
      if (var2 != null) {
         Wy var4 = var2.YV();
         Wx var5 = var4.dr(1);
         if (var5 != null) {
            String var6 = WY.getTextWithoutFormattingCodes(var5.getDisplayName());
            boolean var7 = false;
            if (var6 != null) {
               for (String var9 : SKYBLOCK_NAMES) {
                  if (var6.startsWith(var9)) {
                     var7 = var6.contains("GUEST");
                     break;
                  }
               }
            }

            isGuesting = var7;

            for (Ww var10 : var4.a(var5)) {
               String var11 = var10.getPlayerName();
               if (var11 != null && !var11.startsWith("#")) {
                  Wz var12 = var4.eq(var11);
                  String var13 = var12 == null ? var11 : var12.bd(var1 ? "" : var11);
                  String var14 = WY.getTextWithoutFormattingCodes(var12 == null ? var11 : var12.bd(var1 ? "" : var10.agh()));
                  String var15 = ALPHA_NUMERIC_PATTERN.matcher(var14).replaceAll("");
                  String var16 = ALPHA_NUMERIC_PATTERN.matcher(var13).replaceAll("");
                  if (var14.contains("⏣")) {
                     inTheRift = false;
                  }

                  if (var14.contains("ф")) {
                     inTheRift = true;
                  }

                  if (var14.contains("⏣") || var14.contains("ф")) {
                     String var17 = var15.trim();
                     if (inTheRift) {
                        var17 = "Rift " + var17;
                     }

                     if (var17.startsWith("The Catacombs")) {
                        ais.bhD.hw(var17);
                     } else if (var17.startsWith("Kuudra's Hollow")) {
                        currentLocation = KUUDRAS_HOLLOW;
                        var0 = true;
                     } else if (ais.bhD.aJe() != null) {
                        ais.bhD.aII();
                        ais var18 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
                        var18.aCL().aTr();
                     }

                     if (!isInDungeon() && ais.bhD.aJu()) {
                        ais.bhD.fn(false);
                        ais.bhD.aIO();
                     }

                     for (asw var21 : values()) {
                        if (!var21.playerRelative && var17.equalsIgnoreCase(var21.scoreboardName)
                           || var21.playerRelative && var17.endsWith(var21.scoreboardName)) {
                           if (var21 == NONE) {
                              if (var3.equals("Hub")) {
                                 var21 = VILLAGE;
                              }

                              if (var3.equals("Spider's Den")) {
                                 var21 = SPIDERS_DEN;
                              }
                           }

                           if (var21 == COMMUNITY_CENTER && var3.equals("Crimson Isle")) {
                              var21 = CRIMSON_COMMUNITY_CENTER;
                           }

                           if (currentLocation != null) {
                              if (currentLocation.isDwarvenMines() && !var21.isDwarvenMines()) {
                                 DwarvenMinesScoreboard var22 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aDb();
                                 var22.aXY();
                              }

                              if (currentLocation == THE_MIST && var21 != THE_MIST) {
                                 asf.aRT().fM(true).aOP();
                              } else if (currentLocation.isCrystalHollows() && !var21.isCrystalHollows()) {
                                 asf.aRT().fM(true).aOU();
                              }
                           }

                           if (var21.isCrystalHollows()) {
                              db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aDg().h(var21);
                           }

                           currentLocation = var21;
                           var0 = true;
                           break;
                        }
                     }

                     if (var17.startsWith("Plot") || var17.startsWith("The Garden")) {
                        currentLocation = THE_GARDEN;
                        var0 = true;
                        break;
                     }
                  }

                  if (var15.contains("Cleared: ")) {
                     ais.bhD.hu(var15);
                     String var30 = ais.bhD.aJb();
                     if (var30 != null && !var30.equals(getServerId())) {
                        ais.bhD.aEO();
                        ais var32 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
                        if (var32.enableTerminalSolver.getValue()) {
                           var32.aCK().reset();
                        }
                     }

                     ais.bhD.hA(getServerId());
                  }

                  if (var15.endsWith("Combat XP") || var15.endsWith("Kills")) {
                     parseSlayerProgress(var15);
                  }

                  if (isInDungeon()) {
                     try {
                        ais.bhD.hz(var16);
                     } catch (NumberFormatException var23) {
                        LOGGER.error("Failed to update a dungeon player from the line " + var15 + ".", var23);
                     }
                  }
               }
            }
         }

         currentIsland = null;

         for (asw.b var29 : asw.b.values()) {
            if (var29.matches(var3)) {
               currentIsland = var29;
               break;
            }
         }

         if (isInDungeon()) {
            currentIsland = asw.b.DUNGEON;
         }

         if (currentLocation == KUUDRAS_HOLLOW) {
            currentIsland = asw.b.KUUDRA;
         }

         if (currentIsland == null && var0 && getCurrentLocation() != null) {
            currentIsland = getCurrentLocation().getIsland();
         }
      }

      if (!var0) {
         currentLocation = null;
      }
   }

   public static boolean isOnSkyblock() {
      aKv var0 = db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector();
      return var0.atA() && var0.bEb() != null && var0.bEb().bEk() != null && var0.bEb().bEk().equalsIgnoreCase("SKYBLOCK");
   }

   public static asw.b getCurrentIsland() {
      return currentIsland;
   }

   public static asw getCurrentLocation() {
      return currentLocation;
   }

   public static String getServerId() {
      aKv.b var0 = db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().bEb();
      return var0 == null ? null : var0.getServer();
   }

   public static boolean isInDungeon() {
      aKv var0 = db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector();
      if (!var0.atA()) {
         return false;
      } else {
         aKv.b var1 = var0.bEb();
         return var1 != null && var1.getMode() != null && var1.getMode().equalsIgnoreCase("dungeon");
      }
   }

   public static String getProfileName() {
      return profileName;
   }

   public static void setProfileName(String var0) {
      profileName = var0;
   }

   public static boolean isGuesting() {
      return isGuesting;
   }

   public static void parseSlayerProgress(String var0) {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      if (!var1.bossApproachAlert.isFalse() && System.currentTimeMillis() - lastSlayerAlert >= 10000L) {
         Matcher var2 = SLAYER_SCOREBOARD_PATTERN.matcher(var0);
         if (var2.find()) {
            String var3 = var2.group("progress");
            String var4 = var2.group("total");
            float var5 = Float.parseFloat(asA.kc(var3));
            float var6 = Float.parseFloat(asA.kc(var4));
            if (var3.contains("k")) {
               var5 *= 1000.0F;
            }

            if (var4.contains("k")) {
               var6 *= 1000.0F;
            }

            float var7 = var5 / var6;
            if (var7 > 0.85) {
               lastSlayerAlert = System.currentTimeMillis();
               db.minecraft.UP().b("random.orb", 1.0F, 0.5F);
               ais.bha.a(net.badlion.clientcommon.mods.misc.skyblockaddons.manager.u.a.BOSS_APPROACH_ALERT, System.currentTimeMillis());
            }
         }
      }
   }

   public static enum a {
      WYLD_WOODS(
         "Wyld Woods",
         asw.WYLD_WOODS,
         asw.RIFT_WIZARD_TOWER,
         asw.RIFT_BASTION,
         asw.ENIGMA_CRIB,
         asw.SHIFTED_TAVERN,
         asw.PUMPGROTTO,
         asw.BROKEN_CAGE,
         asw.RIFT_GALLERY_ENTRANCE,
         asw.RIFT_GALLERY
      ),
      BLACK_LAGOON("Black Lagoon", asw.BLACK_LAGOON, asw.LAGOON_CAVE, asw.LAGOON_HUT, asw.LEECHES_LAIR),
      WEST_VILLAGE("West Village", asw.WEST_VILLAGE, asw.MIRROR_VERSE, asw.INFESTED_HOUSE, asw.CAKE_HOUSE, asw.DOLPHIN_TRAINER, asw.RIFT_AROUND_COLOSSEUM),
      DREADFARM("Dreadfarm", asw.DREADFARM, asw.GREAT_BEANSTALK),
      VILLAGE_PLAZA(
         "Village Plaza",
         asw.VILLAGE_PLAZA,
         asw.EMPTY_BANK,
         asw.BARRY_CENTER,
         asw.BARRY_HQ,
         asw.TAYLORS,
         asw.LONELY_TARRACE,
         asw.DEJA_VU_ALLEY,
         asw.BARRIER_STREET,
         asw.HALF_EATEN_CAVE,
         asw.BOOK_IN_A_BOOK,
         asw.MURDER_HOUSE,
         asw.RIFT_YOUR_ISLAND
      ),
      LIVING_CAVE("Living Cave", asw.LIVING_CAVE, asw.LIVING_STILLNESS),
      COLOSSEUM("Colosseum", asw.RIFT_COLOSSEUM),
      STILLGORE_CHATEAU("Stillgore Château", asw.STILLGORE_CHATEAU, asw.OUBLIETTE, asw.PHOTON_PATHWAY, asw.FAIRYLOSPHER_TOWER),
      MOUNTAINTOP(
         "Mountaintop",
         asw.RIFT_MOUNTAINTOP,
         asw.WIZARDMAN_BUREAU,
         asw.TRIAL_GROUNDS,
         asw.CONTINUUM,
         asw.TIME_CHAMBER,
         asw.TIME_TORN_ISLES,
         asw.WALK_OF_FAME,
         asw.ROSES_END
      );

      private final String ingameName;
      private final Set<asw> locations;

      private a(String var3, asw... var4) {
         this.ingameName = var3;
         this.locations = new HashSet<>();
         this.locations.addAll(Arrays.asList(var4));
      }

      public boolean containsLocation(asw var1) {
         return this.locations.contains(var1);
      }

      public String getIngameName() {
         return this.ingameName;
      }
   }

   public static enum b {
      PRIVATE_ISLAND("Private Island", var0 -> var0 == asw.ISLAND),
      GARDEN("Garden", var0 -> var0 == asw.THE_GARDEN),
      HUB("Hub", asw::isInHub),
      FARMING_ISLANDS(
         "The Farming Islands",
         var0 -> var0 == asw.THE_BARN
            || var0 == asw.MUSHROOM_DESERT
            || var0 == asw.DESERT_SETTLEMENT
            || var0 == asw.OASIS
            || var0 == asw.TREASURE_HUNTER_CAMP
            || var0 == asw.MUSHROOM_GORGE
            || var0 == asw.GLOWING_MUSHROOM_CAVE
            || var0 == asw.OVERGROWN_MUSHROOM_CAVE
            || var0 == asw.JAKES_HOUSE
            || var0 == asw.DESERT_MOUNTAINS
            || var0 == asw.SHEPHERDS_KEEP
            || var0 == asw.TRAPPERS_DEN
      ),
      THE_PARK(
         "The Park",
         var0 -> var0 == asw.BIRCH_PARK
            || var0 == asw.SPRUCE_WOODS
            || var0 == asw.SAVANNA_WOODLAND
            || var0 == asw.DARK_THICKET
            || var0 == asw.JUNGLE_ISLAND
            || var0 == asw.MELODYS_PLATEAU
      ),
      SPIDERS_DEN("Spider's Den", asw::isInSpidersDen),
      THE_END("The End", asw::isInEnd),
      CRIMSON_ISLE("Crimson Isle", asw::isInNether),
      GOLD_MINE("Gold Mine", var0 -> var0 == asw.GOLD_MINE),
      DEEP_CAVERNS(
         "Deep Caverns",
         var0 -> var0 == asw.DEEP_CAVERNS
            || var0 == asw.GUNPOWDER_MINES
            || var0 == asw.LAPIS_QUARRY
            || var0 == asw.PIGMAN_DEN
            || var0 == asw.SLIMEHILL
            || var0 == asw.DIAMOND_RESERVE
            || var0 == asw.OBSIDIAN_SANCTUARY
      ),
      DWARVEN_MINES("Dwarven Mines", var0 -> var0.isDwarvenMines() && !var0.isCrystalHollows()),
      CRYSTAL_HOLLOWS("Crystal Hollows", asw::isInCrystalHollows),
      WINTER_ISLAND(
         "Jerry's Workshop",
         var0 -> var0 == asw.JERRYS_WORKSHOP
            || var0 == asw.JERRY_POND
            || var0 == asw.EINARYS_EMPORIUM
            || var0 == asw.SHERRYS_SHOWROOM
            || var0 == asw.SUNKEN_JERRY_POND
            || var0 == asw.REFLECTIVE_POND
            || var0 == asw.MOUNT_JERRY
            || var0 == asw.GLACIAL_CAVE
            || var0 == asw.HOT_SPRINGS
            || var0 == asw.TERRYS_SHACK
            || var0 == asw.GARYS_SHACK
      ),
      DUNGEON_HUB("Dungeon Hub", var0 -> var0 == asw.DUNGEON_HUB),
      DUNGEON("Dungeons", var0 -> var0 == asw.DUNGEON),
      RIFT("The Rift", var0 -> var0.getRiftArea() != null),
      KUUDRA("Kuudra's Hollow", var0 -> var0 == asw.KUUDRAS_HOLLOW),
      GLACIAL_MINESHAFT("Mineshaft", var0 -> var0 == asw.GLACITE_MINESHAFT),
      BACKWATER_BAYOU("Backwater Bayou", var0 -> var0 == asw.BACKWATER_BAYOU),
      GALATEA(
         "Galatea",
         var0 -> var0 == asw.TANGLEBURGS_PATH
            || var0 == asw.TANGLEBURG
            || var0 == asw.EVERGREEN_PLATEAU
            || var0 == asw.NORTH_REACHES
            || var0 == asw.RED_HOUSE
            || var0 == asw.MURKWATER_LOCH
            || var0 == asw.NORTH_WETLANDS
            || var0 == asw.WYRMGROVE_TOMB
            || var0 == asw.TOMB_FLOODWAY
            || var0 == asw.SOUTH_WETLANDS
            || var0 == asw.MOONGLADE_MARSH
            || var0 == asw.MOONGLADES_EDGE
            || var0 == asw.TRANQUIL_PASS
            || var0 == asw.TRANQUILITY_SANCTUM
            || var0 == asw.WESTBOUND_WETLANDS
            || var0 == asw.WEST_REACHES
            || var0 == asw.VERDANT_SUMMIT
            || var0 == asw.MURKWATER_OUTPOST
            || var0 == asw.SOUTH_REACHES
            || var0 == asw.MURKWATER_SHALLOWS
            || var0 == asw.MURKWATER_DEPTHS
            || var0 == asw.ANCIENT_RUINS
            || var0 == asw.FOREST_TEMPLE
            || var0 == asw.DRIPTOAD_PASS
            || var0 == asw.REEFGUARD_PASS
            || var0 == asw.DROWNED_RELIQUARY
            || var0 == asw.KELPWOVEN_TUNNELS
            || var0 == asw.JADE_DRAGONS_LAIR
      );

      private final String area;
      private final Function<asw, Boolean> isArea;

      private b(String var3, Function<asw, Boolean> var4) {
         this.area = var3;
         this.isArea = var4;
      }

      public boolean containsLocation(asw var1) {
         return this.isArea.apply(var1);
      }

      public boolean matches(String var1) {
         return this.area.equals(var1);
      }

      public String getTablistName() {
         return this.area;
      }
   }
}
