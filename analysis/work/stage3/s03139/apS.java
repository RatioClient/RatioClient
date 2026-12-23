package net.badlion.a;
import mc.*;

import java.util.Arrays;
import java.util.Objects;
import java.util.Optional;

enum apS {
   COLD_RESISTANCE(1, "❄", WY.BLUE, "Cold Resistance", "cake_cold_resistance"),
   RIFT_TIME(10, "ф", WY.GREEN, "Rift Time", "cake_rift_time"),
   FORAGING_FORTUNE(5, "☘", WY.GOLD, "Foraging Fortune", "cake_foraging_fortune"),
   INTELLIGENCE(5, "✎", WY.BLUE, "Intelligence", "cake_intelligence"),
   MINING_FORTUNE(5, "☘", WY.GOLD, "Mining Fortune", "cake_mining_fortune"),
   SEA_CREATURE_CHANCE(1, "α", WY.AQUA, "Sea Creature Chance", "cake_sea_creature_chance"),
   PET_LUCK(1, "♣", WY.LIGHT_PURPLE, "Pet Luck", "cake_pet_luck"),
   STRENGTH(2, "❁", WY.RED, "Strength", "cake_strength"),
   FEROCITY(2, "⫽", WY.RED, "Ferocity", "cake_ferocity"),
   DEFENCE(3, "❈", WY.GREEN, "Defense", "cake_defence"),
   SPEED(10, "✦", WY.WHITE, "Speed", "cake_walk_speed"),
   HEALTH(10, "❤", WY.RED, "Health", "cake_health"),
   TRUE_DEFENCE(1, "❂", WY.WHITE, "True Defense", "cake_true_defence"),
   VITALITY(1, "♨", WY.DARK_RED, "Vitality", "cake_vitality"),
   FARMING_FORTUNE(5, "☘", WY.GOLD, "Farming Fortune", "cake_farming_fortune"),
   MAGIC_FIND(1, "✯", WY.BLUE, "Magic Find", "cake_magic_find");

   private final int amt;
   private final String statIcon;
   private final WY color;
   private final String stat;
   private final String apiId;

   private apS(int var3, String var4, WY var5, String var6, String var7) {
      this.amt = var3;
      this.statIcon = var4;
      this.color = var5;
      this.stat = var6;
      this.apiId = var7;
   }

   public static Optional<apS> fromName(String var0) {
      return Arrays.stream(values()).filter(var1 -> Objects.equals(var0, var1.getStat())).findAny();
   }

   public static Optional<apS> fromApi(String var0) {
      return Arrays.stream(values()).filter(var1 -> Objects.equals(var0, var1.getApiId())).findAny();
   }

   public int getAmt() {
      return this.amt;
   }

   public String getStatIcon() {
      return this.statIcon;
   }

   public WY getColor() {
      return this.color;
   }

   public String getStat() {
      return this.stat;
   }

   public String getApiId() {
      return this.apiId;
   }
}
