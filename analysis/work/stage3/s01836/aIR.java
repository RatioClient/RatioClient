package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.apache.commons.codec.binary.Base64;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@aBN
public class aIR {
   private static final Logger LOGGER = LogManager.getLogger(aIR.class);
   public transient UUID uuid;
   public String name = "Unknown";
   public String profileId;
   public aIR.k generalStats = new aIR.k();
   public aIR.z playerStats = new aIR.z();
   public aIR.x playerSkills = new aIR.x();
   public aIR.i dungeonStats = new aIR.i();
   public aIR.A slayerStats = new aIR.A();
   public aIR.s overallStats = new aIR.s();
   public aIR.m inventoryStats = new aIR.m();
   public aIR.e collectionStats = new aIR.e();
   public aIR.v petsStats = new aIR.v();
   public aIR.f crimsonIsleStats = new aIR.f();
   public aIR.B thaumaturgyStats = new aIR.B();
   public aIR.b bestiaryStats = new aIR.b();
   public aIR.o levelingStats = new aIR.o();
   public aIR.q miningStats = new aIR.q();
   public List<String> missingData = new ArrayList<>();

   @aBN
   public static class A {
      public List<Integer> zombieSlayerExperienceTable = new ArrayList<>();
      public List<Integer> spiderSlayerExperienceTable = new ArrayList<>();
      public List<Integer> svenSlayerExperienceTable = new ArrayList<>();
      public int zombieKilled1 = 0;
      public int zombieKilled2 = 0;
      public int zombieKilled3 = 0;
      public int zombieKilled4 = 0;
      public int zombieKilled5 = 0;
      public int spiderKilled1 = 0;
      public int spiderKilled2 = 0;
      public int spiderKilled3 = 0;
      public int spiderKilled4 = 0;
      public int wolfKilled1 = 0;
      public int wolfKilled2 = 0;
      public int wolfKilled3 = 0;
      public int wolfKilled4 = 0;
      public int endermanKilled1 = 0;
      public int endermanKilled2 = 0;
      public int endermanKilled3 = 0;
      public int endermanKilled4 = 0;
      public int blazeKilled1 = 0;
      public int blazeKilled2 = 0;
      public int blazeKilled3 = 0;
      public int blazeKilled4 = 0;
   }

   @aBN
   public static class B {
      public String selectedPower = null;
      public int bagUpgradesPurchased = 0;
      public Map<String, Boolean> unlockedPowers = new HashMap<>();
      public List<aIR.D> tuning = new ArrayList<>();
   }

   @aBN
   public static class C {
      public int bronzeCount = 0;
      public int silverCount = 0;
      public int goldCount = 0;
      public int diamondCount = 0;
   }

   @aBN
   public static class D {
      public double health = 0.0;
      public double defense = 0.0;
      public double walkSpeed = 0.0;
      public double strength = 0.0;
      public double criticalDamage = 0.0;
      public double criticalChance = 0.0;
      public double attackSpeed = 0.0;
      public double intelligence = 0.0;
   }

   @aBN
   public static class a {
      public String name = "";
      public long level = 0L;
      public long totalKills = 0L;
      public long killsToNextLevel = 0L;
      public double progress = 0.0;
   }

   @aBN
   public static class b {
      public long totalLevel = 0L;
      public long milestone = 0L;
      public Map<String, List<aIR.a>> entries = new LinkedHashMap<>();
   }

   @aBN
   public static class c {
      public String item = "";
      public long amount = 0L;
      public int level = 0;
      public double progress = 0.0;
      public boolean maxed = false;
   }

   @aBN
   public static class d {
      public String name = "";
      public String item = "";
      public List<aIR.c> collections = new ArrayList<>();
      public List<aIR.r> minions = new ArrayList<>();
   }

   @aBN
   public static class e {
      public List<aIR.d> categories = new ArrayList<>();
   }

   @aBN
   public static class f {
      public String selectedFaction = null;
      public double magesReputation = 0.0;
      public double barbarianReputation = 0.0;
      public aIR.g dojoStats = new aIR.g();
      public aIR.n kuudraStats = new aIR.n();
      public Map<String, aIR.C> trophyFish = new HashMap<>();
      public long bladeSoulKills = 0L;
      public long mageOutlawKills = 0L;
      public long barbarianDukeKills = 0L;
      public long magmaBossKills = 0L;
      public long ashfangKills = 0L;
   }

   @aBN
   public static class g {
      public int forcePoints = 0;
      public int staminaPoints = 0;
      public int masteryPoints = 0;
      public int disciplinePoints = 0;
      public int swiftnessPoints = 0;
      public int controlPoints = 0;
      public int tenacityPoints = 0;
   }

   @aBN
   public static class h extends aIR.w {
      public boolean selected = false;
   }

   @aBN
   public static class i {
      public List<Integer> catacombsExperienceTable = new ArrayList<>();
      public int totalRuns = 0;
      public int totalHighRuns = 0;
      public int totalSecrets = 0;
      public double secretsPerRun = 0.0;
      public int totalMobKills = 0;
      public aIR.j[] floorStats = new aIR.j[]{
         new aIR.j(),
         new aIR.j(),
         new aIR.j(),
         new aIR.j(),
         new aIR.j(),
         new aIR.j(),
         new aIR.j(),
         new aIR.j(),
         new aIR.j(),
         new aIR.j(),
         new aIR.j(),
         new aIR.j(),
         new aIR.j(),
         new aIR.j()
      };
      public int bonzoKills = 0;
      public int scarfKills = 0;
      public int professorKills = 0;
      public int thornKills = 0;
      public int lividKills = 0;
      public int sadanKills = 0;
      public int necronKills = 0;
      public int bonzoMKills = 0;
      public int scarfMKills = 0;
      public int professorMKills = 0;
      public int thornMKills = 0;
      public int lividMKills = 0;
      public int sadanMKills = 0;
      public int necronMKills = 0;
      public aIR.h healer = new aIR.h();
      public aIR.h mage = new aIR.h();
      public aIR.h berserk = new aIR.h();
      public aIR.h archer = new aIR.h();
      public aIR.h tank = new aIR.h();
   }

   @aBN
   public static class j {
      public int bestTime = 0;
      public int bestSTime = 0;
      public int bestSSTime = 0;
   }

   @aBN
   public static class k {
      public boolean online = false;
      public long lastLogin = 0L;
      public long lastLogout = 0L;
      public String location = null;
      public double lowestBinNetWorth = 0.0;
      public double averageNetWorth = 0.0;
      public double skyhelperAverageNetworth = 0.0;
      public double skyhelperAverageUnsoulboundedNetworth = 0.0;
      public double skyhelperLowestBinNetworth = 0.0;
      public double skyhelperLowestBinUnsoulboundedNetworth = 0.0;
      public double skyhelperSkyhelperNetworth = 0.0;
      public double skyhelperSkyhelperUnsoulboundedNetworth = 0.0;
   }

   @aBN
   public static class l {
      public String data = "H4sIAAAAAAAAAONiYOBkYMxkAAMAxgK6Gw0AAAA=";
      private transient boolean parsed = false;
      private transient VN nbt;

      public VN bzC() {
         if (this.parsed) {
            return this.nbt;
         } else {
            try {
               this.nbt = db.minecraft.Vp().f(new ByteArrayInputStream(Base64.decodeBase64(this.data)));
            } catch (IOException var2) {
               aIR.LOGGER.warn("Failed to parse inventory info: " + var2.getMessage());
            }

            this.parsed = true;
            return this.nbt;
         }
      }
   }

   @aBN
   public static class m {
      public aIR.l inventory = new aIR.l();
      public aIR.l equipment = new aIR.l();
      public aIR.l enderChest = new aIR.l();
      public aIR.l accessory = new aIR.l();
      public aIR.l wardrobe = new aIR.l();
      public aIR.l fishingBag = new aIR.l();
      public aIR.l potionBag = new aIR.l();
      public aIR.l weapons = new aIR.l();
      public aIR.l rods = new aIR.l();
      public aIR.l armor = new aIR.l();
      public List<aIR.l> backpacks = new ArrayList<>();
      public int arrows = 0;
      public int greenCandies = 0;
      public int purpleCandies = 0;
      public Map<String, Integer> arrowTypes = new HashMap<>();
   }

   @aBN
   public static class n {
      public int basicCompletions = 0;
      public int hotCompletions = 0;
      public int burningCompletions = 0;
      public int fieryCompletions = 0;
      public int infernalCompletions = 0;
   }

   @aBN
   public static class o {
      public long totalExperience = 0L;
      public long totalLevel = 0L;
      public long highestPetScore = 0L;
      public long miningFiestaOresMined = 0L;
      public long fishingFestivalSharksKilled = 0L;
      public LinkedHashMap<String, Long> tasks = new LinkedHashMap<>();
   }

   @aBN
   public static class p {
      public int total = 0;
      public int common = 0;
      public int uncommon = 0;
      public int rare = 0;
      public int epic = 0;
      public int legendary = 0;
      public int mythic = 0;
      public int special = 0;
      public int riftPrism = 0;
   }

   @aBN
   public static class q {
      public aIR.w heartOfTheMountain = new aIR.w();
      public double mithrilPowder = 0.0;
      public double totalMithrilPowder = 0.0;
      public double gemstonePowder = 0.0;
      public double totalGemstonePowder = 0.0;
      public double glacitePowder = 0.0;
      public double totalGlacitePowder = 0.0;
      public Map<String, Object> treePerks = new LinkedHashMap<>();
      public JsonObject crystals = new JsonObject();
      public long nucleusRuns = 0L;
   }

   @aBN
   public static class r {
      public String skin = "";
      public String name = "";
      public int level = 0;
      public double progress = 0.0;
      public boolean maxed = false;
   }

   @aBN
   public static class s {
      public double bankBalance = 0.0;
      public double coinPurse = 0.0;
      public int fairySouls = 0;
      public double averageSkillLevel = 0.0;
      public double averageSlayerLevel = 0.0;
      public int auctionBids = 0;
      public double highestBid = 0.0;
      public int auctionsWon = 0;
      public int auctionsCreated = 0;
      public double goldSpent = 0.0;
      public double goldEarned = 0.0;
      public int oresMined = 0;
      public int seaCreaturesKilled = 0;
      public int itemsFished = 0;
      public int treasureFished = 0;
      public int largeTreasures = 0;
      public Map<String, Double> topKills = new LinkedHashMap<>();
      public Map<String, Double> topDeaths = new LinkedHashMap<>();
      public int jacobContests = 0;
      public int uniqueGoldMedals = 0;
      public int currentGold = 0;
      public int currentSilver = 0;
      public int currentBronze = 0;
      public Map<String, Integer> topCrops = new LinkedHashMap<>();
   }

   @aBN
   public static class t {
      public Map<Integer, aIR.l> inventories = new HashMap<>();

      public t(aIR.l var1) {
         this.inventories.put(0, var1);
      }

      public t() {
      }
   }

   @aBN
   public static class u {
      public String display = "";
      public String name = "";
      public String lore = "";
      public String texture = "";
      public boolean active = false;
      public int rarity = 0;
      public int level = 0;
      public double nextLevelProgress = 0.0;
      public double maxLevelProgress = 0.0;
      public double totalExperience = 0.0;
      public double currentLevelExperience = 0.0;
      public double requiredLevelExperience = 0.0;
      public double requiredMaxExperience = 0.0;
   }

   @aBN
   public static class v {
      public List<aIR.u> pets = new ArrayList<>();
   }

   @aBN
   public static class w {
      public int level = 0;
      public double expPercent = 0.0;
      public double currentExperience = 0.0;
      public double requiredExperience = 0.0;
      public double totalExperience = 0.0;
      public boolean maxed = false;
   }

   @aBN
   public static class x {
      public aIR.w runecrafting = new aIR.w();
      public aIR.w combat = new aIR.w();
      public aIR.w mining = new aIR.w();
      public aIR.w alchemy = new aIR.w();
      public aIR.w farming = new aIR.w();
      public aIR.w taming = new aIR.w();
      public aIR.w enchanting = new aIR.w();
      public aIR.w fishing = new aIR.w();
      public aIR.w foraging = new aIR.w();
      public aIR.w carpentry = new aIR.w();
      public aIR.w social = new aIR.w();
      public aIR.w catacombs = new aIR.w();
      public aIR.w zombieSlayer = new aIR.w();
      public aIR.w spiderSlayer = new aIR.w();
      public aIR.w wolfSlayer = new aIR.w();
      public aIR.w endermanSlayer = new aIR.w();
      public aIR.w blazeSlayer = new aIR.w();
   }

   @aBN
   public static class y {
      public final float base;
      public float passive = 0.0F;
      public float bonus = 0.0F;
      public float limit = 0.0F;
      public float total = 0.0F;

      public y(float var1) {
         this.base = var1;
      }
   }

   @aBN
   public static class z {
      public aIR.y health = new aIR.y(100.0F);
      public aIR.y defense = new aIR.y(0.0F);
      public aIR.y strength = new aIR.y(0.0F);
      public aIR.y speed = new aIR.y(100.0F);
      public aIR.y critChance = new aIR.y(30.0F);
      public aIR.y critDamage = new aIR.y(50.0F);
      public aIR.y attackSpeed = new aIR.y(0.0F);
      public aIR.y intelligence = new aIR.y(0.0F);
      public aIR.y seaCreatureChance = new aIR.y(20.0F);
      public aIR.y magicFind = new aIR.y(0.0F);
      public aIR.y petLuck = new aIR.y(0.0F);
      public aIR.y ferocity = new aIR.y(0.0F);
      public aIR.y abilityDamage = new aIR.y(0.0F);
      public aIR.p magicalPower = new aIR.p();
      public double soulflow = 0.0;
   }
}
