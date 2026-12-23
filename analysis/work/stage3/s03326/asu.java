package net.badlion.a;
import mc.*;

import java.util.Locale;
import java.util.regex.Pattern;

public enum asu {
   AIMING("Aiming", 5),
   ANGLER("Angler", 6),
   AQUA_AFFINITY("Aqua Affinity", 1),
   BANE_OF_ARTHROPODS("Bane of Arthropods", 6, 7),
   BIG_BRAIN("Big Brain", 5),
   BLAST_PROTECTION("Blast Protection", 6, 7),
   BLESSING("Blessing", 5, 6),
   CASTER("Caster", 6),
   CHANCE("Chance", 5),
   CLEAVE("Cleave", 6),
   COMPACT("Compact", 6, 10),
   COUNTER_STRIKE("Counter-Strike", 5),
   CRITICAL("Critical", 6, 7),
   CUBISM("Cubism", 5, 6),
   CULTIVATING("Cultivating", 6, 10),
   DELICATE("Delicate", 5),
   DEPTH_STRIDER("Depth Strider", 3),
   DRAGON_HUNTER("Dragon Hunter", 5),
   DRAGON_TRACER("Dragon Tracer", 5),
   EFFICIENCY("Efficiency", 6, 10),
   ENDER_SLAYER("Ender Slayer", 6, 7),
   EXECUTE("Execute", 5, 6),
   EXPERIENCE("Experience", 4, 5),
   EXPERTISE("Expertise", 6, 10),
   FEATHER_FALLING("Feather Falling", 6, 10),
   FIRE_ASPECT("Fire Aspect", 2, 3),
   FIRE_PROTECTION("Fire Protection", 6, 7),
   FIRST_STRIKE("First Strike", 4, 5),
   FLAME("Flame", 1, 2),
   FORTUNE("Fortune", 4),
   FRAIL("Frail", 6),
   FROST_WALKER("Frost Walker", 2),
   GIANT_KILLER("Giant Killer", 6, 7),
   GROWTH("Growth", 6, 7),
   HARVESTING("Harvesting", 6),
   IMPALING("Impaling", 3),
   INFINITE_QUIVER("Infinite Quiver", 6, 10),
   KNOCKBACK("Knockback", 2),
   LETHALITY("Lethality", 6),
   LIFE_STEAL("Life Steal", 4, 5),
   LOOTING("Looting", 4, 5),
   LUCK_OF_THE_SEA("Luck of the Sea", 6),
   LUCK("Luck", 6, 7),
   LURE("Lure", 6),
   MANA_STEAL("Mana Steal", 3),
   MAGNET("Magnet", 6),
   OVERLOAD("Overload", 5),
   PIERCING("Piercing", 1),
   POWER("Power", 6, 7),
   PROJECTILE_PROTECTION("Projectile Protection", 6, 7),
   PROSECUTE("Prosecute", 6),
   PROTECTION("Protection", 6, 7),
   PRISTINE("Pristine", 5),
   PUNCH("Punch", 2),
   RAINBOW("Rainbow", 1),
   REJUVENATE("Rejuvenate", 5),
   REPLENISH("Replenish", 1),
   RESPIRATION("Respiration", 3, 4),
   RESPITE("Respite", 5),
   SCAVENGER("Scavenger", 4, 6),
   SHARPNESS("Sharpness", 6, 7),
   SILK_TOUCH("Silk Touch", 1),
   SMELTING_TOUCH("Smelting Touch", 1),
   SMARTY_PANTS("Smarty Pants", 5),
   SMITE("Smite", 6, 7),
   SMOLDERING("Smoldering", 5),
   SNIPE("Snipe", 3, 4),
   SPIKED_HOOK("Spiked Hook", 6),
   SUGAR_RUSH("Sugar Rush", 3),
   SYPHON("Syphon", 4, 5),
   THORNS("Thorns", 3),
   THUNDERBOLT("Thunderbolt", 6, 7),
   THUNDERLORD("Thunderlord", 6, 7),
   TITAN_KILLER("Titan Killer", 6, 7),
   TRIPLE_STRIKE("Triple-Strike", 5),
   TRUE_PROTECTION("True Protection", 1),
   TURBO_CROP("Turbo-Crop", 5),
   TURBO_CACTUS("Turbo-Cactus", 5),
   TURBO_CANE("Turbo-Cane", 5),
   TURBO_CARROT("Turbo-Carrot", 5),
   TURBO_COCOA("Turbo-Cocoa", 5),
   TURBO_MELON("Turbo-Melon", 5),
   TURBO_MUSHROOM("Turbo-Mushroom", 5),
   TURBO_POTATO("Turbo-Potato", 5),
   TURBO_PUMPKIN("Turbo-Pumpkin", 5),
   TURBO_WHEAT("Turbo-Wheat", 5),
   TURBO_WART("Turbo-Wart", 5),
   VAMPIRISM("Vampirism", 6),
   VENOMOUS("Venomous", 6),
   VICIOUS("Vicious", 4, 5),
   TRANSYLVANIAN("Transylvanian", 5),
   ICE_COLD("Ice Cold", 5),
   PESTERMINATOR("Pesterminator", 6),
   REFLECTION("Reflection", 5),
   PALEONTOLOGIST("Paleontologist", 5),
   PRISMATIC("Prismatic", 5),
   LAPIDARY("Lapidary", 5),
   DEDICATION("Dedication", 4),
   SUNDER("Sunder", 6),
   GREEN_THUMB("Green Thumb", 5),
   QUANTUM("Quantum", 5),
   ULTIMATE_BANK("Bank", 5),
   ULTIMATE_CHIMERA("Chimera", 5),
   ULTIMATE_COMBO("Combo", 5),
   ULTIMATE_LAST_STAND("Last Stand", 5),
   ULTIMATE_LEGION("Legion", 5),
   ULTIMATE_NO_PAIN_NO_GAIN("No Pain No Gain", 5),
   ULTIMATE_ONE_FOR_ALL("One For All", 1),
   ULTIMATE_REND("Rend", 5),
   ULTIMATE_SOUL_EATER("Soul Eater", 5),
   ULTIMATE_SWARM("Swarm", 5),
   ULTIMATE_JERRY("Ultimate Jerry", 5),
   ULTIMATE_WISE("Ultimate Wise", 5),
   ULTIMATE_WISDOM("Wisdom", 5),
   ULTIMATE_BOBBIN_TIME("Bobbin' Time", 5),
   ULTIMATE_DUPLEX("Duplex", 5),
   ULTIMATE_HABANERO_TACTICS("Habanero Tactics", 5),
   ULTIMATE_INFERNO("Inferno", 5),
   ULTIMATE_FLASH("Flash", 5),
   ULTIMATE_FATAL_TEMPO("Fatal Tempo", 5),
   ULTIMATE_REFRIGERATE("Refrigerate", 5),
   ULTIMATE_FLOWSTATE("Flowstate", 3),
   ULTIMATE_THE_ONE("The One", 5),
   HECATOMB("Hecatomb", 6, 10),
   CHAMPION("Champion", 6, 10),
   TOXOPHILITE("Toxophilite", 6, 10),
   PISCARY("Piscary", 5, 6),
   CAYENNE("Cayenne", 5),
   CHARM("Charm", 5),
   CORRUPTION("Corruption", 5),
   FEROCIOUS_MANA("Ferocious Mana", 6, 10),
   HARDENED_MANA("Hardened Mana", 6, 10),
   STRONG_MANA("Strong Mana", 6, 10),
   MANA_VAMPIRE("Mana Vampire", 6, 10),
   PROSPERITY("Prosperity", 5),
   TABASCO("Tabasco", 3),
   DIVINE_GIFT("Divine Gift", 3),
   GREAT_SPOOK("Great Spook", 1),
   SMALL_BRAIN("Small Brain", 5),
   CUSTOM("Custom Enchantment", 99);

   private final String displayName;
   private final int maxLevel;
   private final int hypermaxLevel;
   private final Pattern pattern;

   private asu(String var3, int var4) {
      this(var3, var4, Integer.MAX_VALUE, Pattern.compile("(?:(?:, )|^)(?<enchantName>" + var3 + ") ([0-9IVXLCDM]+(?:(?:,)|))"));
   }

   private asu(String var3, int var4, int var5) {
      this(var3, var4, var5, Pattern.compile("(?:(?:, )|^)(?<enchantName>" + var3 + ") ([0-9IVXLCDM]+(?:(?:,)|))"));
   }

   private asu(String var3, int var4, int var5, Pattern var6) {
      this.displayName = var3;
      this.maxLevel = var4;
      this.pattern = var6;
      this.hypermaxLevel = var5;
   }

   public String getDisplayName() {
      return this.displayName;
   }

   public int getMaxLevel() {
      return this.maxLevel;
   }

   public int getHypermaxLevel() {
      return this.hypermaxLevel;
   }

   public Pattern getPattern() {
      return this.pattern;
   }

   public String getTag() {
      return this.name().toLowerCase(Locale.ROOT);
   }

   public boolean isUltimate() {
      return this.name().startsWith("ULTIMATE_");
   }
}
