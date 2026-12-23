package net.badlion.a;
import mc.*;

import java.util.EnumMap;
import java.util.Map;
import java.util.Optional;

public enum ast {
   REVENANT_FLESH("Revenant Flesh", "REVENANT_FLESH", asF.UNCOMMON),
   FOUL_FLESH("Foul Flesh", "FOUL_FLESH", asF.RARE),
   PESTILENCE_RUNE("Pestilence Rune", "RUNE", "ZOMBIE_SLAYER", asF.RARE),
   UNDEAD_CATALYST("Undead Catalyst", "UNDEAD_CATALYST", asF.RARE),
   SMITE_SIX("Smite 6", "ENCHANTED_BOOK", "smite;6", asF.RARE),
   BEHEADED_HORROR("Beheaded Horror", "BEHEADED_HORROR", asF.EPIC),
   REVENANT_CATALYST("Revenant Catalyst", "REVENANT_CATALYST", asF.EPIC),
   SNAKE_RUNE("Snake Rune", "RUNE", "SNAKE", asF.LEGENDARY),
   SCYTHE_BLADE("Scythe Blade", "SCYTHE_BLADE", asF.LEGENDARY),
   REVENANT_VISCERA("Revenant Viscera", "REVENANT_VISCERA", asF.RARE),
   SMITE_SEVEN("Smite 7", "ENCHANTED_BOOK", "smite;7", asF.RARE),
   SHARD_OF_THE_SHREDDED("Shard of the Shredded", "SHARD_OF_THE_SHREDDED", asF.LEGENDARY),
   WARDEN_HEART("Warden Heart", "WARDEN_HEART", asF.LEGENDARY),
   TARANTULA_WEB("Tarantula Web", "TARANTULA_WEB", asF.UNCOMMON),
   TOXIC_ARROW_POISON("Toxic Arrow Poison", "TOXIC_ARROW_POISON", asF.RARE),
   SPIDER_CATALYST("Spider Catalyst", "SPIDER_CATALYST", asF.RARE),
   BANE_OF_ARTHROPODS_SIX("Bane of Arthropods 6", "ENCHANTED_BOOK", "bane_of_arthropods;6", asF.RARE),
   BITE_RUNE("Bite Rune", "RUNE", "BITE", asF.EPIC),
   FLY_SWATTER("Fly Swatter", "FLY_SWATTER", asF.EPIC),
   TARANTULA_TALISMAN("Tarantula Talisman", "TARANTULA_TALISMAN", asF.EPIC),
   DIGESTED_MOSQUITO("Digested Mosquito", "DIGESTED_MOSQUITO", asF.LEGENDARY),
   WOLF_TOOTH("Wolf Tooth", "WOLF_TOOTH", asF.UNCOMMON),
   HAMSTER_WHEEL("Hamster Wheel", "HAMSTER_WHEEL", asF.RARE),
   SPIRIT_RUNE("Spirit Rune", "RUNE", "SPIRIT", asF.RARE),
   CRITICAL_SIX("Critical 6", "ENCHANTED_BOOK", "critical;6", asF.RARE),
   FUR_BALL("Furball", "FURBALL", asF.RARE),
   GRIZZLY_BAIT("Grizzly Bait", "GRIZZLY_BAIT", asF.RARE),
   RED_CLAW_EGG("Red Claw Egg", "RED_CLAW_EGG", asF.EPIC),
   OVERFLUX_CAPACITOR("Overflux Capacitor", "OVERFLUX_CAPACITOR", asF.EPIC),
   COUTURE_RUNE("Couture Rune", "RUNE", "COUTURE", asF.LEGENDARY),
   NULL_SPHERE("Null Sphere", "NULL_SPHERE", asF.UNCOMMON),
   TWILIGHT_ARROW_POISON("Twilight Arrow Poison", "TWILIGHT_ARROW_POISON", asF.UNCOMMON),
   ENDERSNAKE_RUNE("Endersnake Rune", "RUNE", "ENDERSNAKE", asF.EPIC),
   SUMMONING_EYE("Summoning Eye", "SUMMONING_EYE", asF.EPIC),
   MANA_STEAL_ONE("Mana Steal 1", "ENCHANTED_BOOK", "mana_steal;1", asF.RARE),
   TRANSMISSION_TUNER("Transmission Tuner", "TRANSMISSION_TUNER", asF.EPIC),
   NULL_ATOM("Null Atom", "NULL_ATOM", asF.RARE),
   HAZMAT_ENDERMAN("Hazmat Enderman", "HAZMAT_ENDERMAN", asF.LEGENDARY),
   POCKET_ESPRESSO_MACHINE("Pocket Espresso Machine", "POCKET_ESPRESSO_MACHINE", asF.COMMON),
   SMARTY_PANTS_ONE("Smarty Pants", "ENCHANTED_BOOK", "smarty_pants;1", asF.RARE),
   END_RUNE("End Rune", "RUNE", "DRAGON", asF.EPIC),
   HANDY_BLOOD_CHALICE("Handy Blood Chalice", "HANDY_BLOOD_CHALICE", asF.COMMON),
   SINFUL_DICE("Sinful Dice", "SINFUL_DICE", asF.EPIC),
   EXCEEDINGLY_RARE_ENDER_ARTIFACT_UPGRADER("Exceedingly Rare Ender Artifact Upgrader", "EXCEEDINGLY_RARE_ENDER_ARTIFACT_UPGRADER", asF.LEGENDARY),
   VOID_CONQUEROR_ENDERMAN_SKIN("Void Conqueror Enderman Skin", "PET_SKIN_ENDERMAN_SLAYER", asF.RARE),
   ETHERWARP_MERGER("Etherwarp Merger", "ETHERWARP_MERGER", asF.EPIC),
   JUDGEMENT_CORE("Judgement Core", "JUDGEMENT_CORE", asF.LEGENDARY),
   ENCHANT_RUNE("Enchant Rune", "RUNE", "ENCHANT", asF.LEGENDARY),
   ENDER_SLAYER_ONE("Ender Slayer", "ENCHANTED_BOOK", "ender_slayer;7", asF.EPIC),
   DERELICT_ASHE("Derelict Ashe", "DERELICT_ASHE", asF.UNCOMMON),
   LAVATEARS_RUNE("Lavatears Rune", "RUNE", "LAVATEARS", asF.LEGENDARY),
   WISPSP_ICE_FLAVORED_WATER_1_SPLASH_POTION("Wisp's Ice-Flavored Water I Splash Potion", "POTION", "wisp_ice;1", asF.COMMON),
   MAGMA_ARROWS_BUNDLE("Bundle of Magma Arrows", "ARROW_BUNDLE_MAGMA", asF.EPIC),
   MANA_DISINTEGRATOR("Mana Disintegrator", "MANA_DISINTEGRATOR", asF.RARE),
   SCORCHED_BOOKS("Scorched Books", "SCORCHED_BOOKS", asF.MYTHIC),
   KELVIN_INVERTER("Kelvin Inverter", "KELVIN_INVERTER", asF.RARE),
   BLAZE_ROD_DISTILLATE("Blaze Rod Distillate", "BLAZE_ROD_DISTILLATE", asF.RARE),
   GLOWSTONE_DISTILLATE("Glowstone Distillate", "GLOWSTONE_DUST_DISTILLATE", asF.RARE),
   MAGMA_CREAM_DISTILLATE("Magma Cream Distillate", "MAGMA_CREAM_DISTILLATE", asF.RARE),
   NETHER_WART_DISTILLATE("Nether Wart Distillate", "NETHER_STALK_DISTILLATE", asF.RARE),
   CRUDE_GABAGOOL_DISTILLATE("Gabagool Distillate", "CRUDE_GABAGOOL_DISTILLATE", asF.RARE),
   SCORCHED_POWER_CRYSTAL("Scorched Power Crystal", "SCORCHED_POWER_CRYSTAL", asF.LEGENDARY),
   ARCHFIEND_DICE("Archfiend Dice", "ARCHFIEND_DICE", asF.EPIC),
   FIRE_ASPECT_THREE("Fire Aspect III", "ENCHANTED_BOOK", "fire_aspect;3", asF.RARE),
   FIERY_BURST_RUNE("Fiery Burst Rune", "RUNE", "FIERY_BURST", asF.LEGENDARY),
   FLAWED_OPAL_GEMSTONE("❂ Flawed Opal Gemstone", "FLAWED_OPAL_GEM", asF.UNCOMMON),
   DONT_TELL_ME_TWICE("Duplex I", "ENCHANTED_BOOK", "ultimate_reiterate;1", asF.RARE),
   HIGH_CLASS_ARCHFIEND_DICE("High Class Archfiend Dice", "HIGH_CLASS_ARCHFIEND_DICE", asF.LEGENDARY),
   WILSONS_ENGINEERING_PLANS("Wilson's Engineering Plans", "WILSON_ENGINEERING_PLANS", asF.LEGENDARY),
   SUBZERO_INVERTER("Subzero Inverter", "SUBZERO_INVERTER", asF.LEGENDARY),
   FUMING_POTATO_BOOK("Fuming Potato Books", "FUMING_POTATO_BOOK", asF.EPIC),
   RECOMBOBULATOR("Recombobulators", "RECOMBOBULATOR_3000", asF.LEGENDARY),
   BONZOS_STAFF("Bonzo's Staff", "BONZO_STAFF", asF.RARE),
   BONZOS_MASK("Bonzo's Masks", "BONZO_MASK", asF.RARE),
   SCARFS_STUDIES("Scarf's Studies", "SCARF_STUDIES", asF.RARE),
   ADAPTIVE_BLADE("Adaptive Blades", "STONE_BLADE", asF.EPIC),
   ADAPTIVE_HELMET("Adaptive Helmets", "ADAPTIVE_HELMET", asF.EPIC),
   ADAPTIVE_CHESTPLATE("Adaptive Chestplates", "ADAPTIVE_CHESTPLATE", asF.EPIC),
   ADAPTIVE_LEGGINGS("Adaptive Leggings", "ADAPTIVE_LEGGINGS", asF.EPIC),
   ADAPTIVE_BOOTS("Adaptive Boots", "ADAPTIVE_BOOTS", asF.EPIC),
   SPIRIT_WING("Spirit Wings", "SPIRIT_WING", asF.EPIC),
   SPIRIT_BONE("Spirit Bones", "SPIRIT_BONE", asF.EPIC),
   SPIRIT_BOOTS("Spirit Boots", "THORN_BOOTS", asF.EPIC),
   SPIRIT_SWORD("Spirit Swords", "SPIRIT_SWORD", asF.EPIC),
   SPIRIT_BOW("Spirit Bows", "SPIRIT_BOW", asF.LEGENDARY),
   EPIC_SPIRIT_PET("Epic Spirit Pets", "SPIRIT;3", asF.EPIC),
   LEGENDARY_SPIRIT_PET("Legendary Spirit Pets", "SPIRIT;4", asF.LEGENDARY),
   WARPED_STONE("Warped Stones", "AOTE_STONE", asF.RARE),
   DARK_ORB("Dark Orbs", "DARK_ORB", asF.RARE),
   SHADOW_ASSASSIN_HELMET("Shadow Helmets", "SHADOW_ASSASSIN_HELMET", asF.EPIC),
   SHADOW_ASSASSIN_CHESTPLATE("Shadow Chestplates", "SHADOW_ASSASSIN_CHESTPLATE", asF.EPIC),
   SHADOW_ASSASSIN_LEGGINGS("Shadow Leggings", "SHADOW_ASSASSIN_LEGGINGS", asF.EPIC),
   SHADOW_ASSASSIN_BOOTS("Shadow Boots", "SHADOW_ASSASSIN_BOOTS", asF.EPIC),
   LAST_BREATH("Last Breaths", "LAST_BREATH", asF.LEGENDARY),
   LIVID_DAGGER("Livid Daggers", "LIVID_DAGGER", asF.LEGENDARY),
   SHADOW_FURY("Shadow Fury", "SHADOW_FURY", asF.LEGENDARY),
   ANCIENT_ROSE("Ancient Roses", "GOLEM_POPPY", asF.RARE),
   PRECURSOR_EYE("Precursor Eyes", "PRECURSOR_EYE", asF.LEGENDARY),
   GIANTS_SWORD("Giant's Swords", "GIANTS_SWORD", asF.LEGENDARY),
   NECROMANCER_LORD_HELMET("Necrolord Helmets", "NECROMANCER_LORD_HELMET", asF.LEGENDARY),
   NECROMANCER_LORD_CHESTPLATE("Necrolord Chestplates", "NECROMANCER_LORD_CHESTPLATE", asF.LEGENDARY),
   NECROMANCER_LORD_LEGGINGS("Necrolord Leggings", "NECROMANCER_LORD_LEGGINGS", asF.LEGENDARY),
   NECROMANCER_LORD_BOOTS("Necrolord Boots", "NECROMANCER_LORD_BOOTS", asF.LEGENDARY),
   NECROMANCER_SWORD("Necro Swords", "NECROMANCER_SWORD", asF.LEGENDARY),
   PRECURSOR_GEAR("Precursor Gear", "PRECURSOR_GEAR", asF.EPIC),
   WITHER_BLOOD("Wither Blood", "WITHER_BLOOD", asF.EPIC),
   WITHER_CLOAK_SWORD("Wither Cloak Swords", "WITHER_CLOAK", asF.EPIC),
   IMPLOSIONS("Implosions", "IMPLOSION_SCROLL", asF.EPIC),
   WITHER_SHIELD("Wither Shields", "WITHER_SHIELD_SCROLL", asF.EPIC),
   SHADOW_WARPS("Shadow Warps", "SHADOW_WARP_SCROLL", asF.EPIC),
   NECRONS_HANDLE("Necron's Handles", "NECRON_HANDLE", asF.EPIC),
   WITHER_HELMET("Wither Helmets", "WITHER_HELMET", asF.LEGENDARY),
   WITHER_CHESTPLATE("Wither Chestplates", "WITHER_CHESTPLATE", asF.LEGENDARY),
   WITHER_LEGGINGS("Wither Leggings", "WITHER_LEGGINGS", asF.LEGENDARY),
   WITHER_BOOTS("Wither Boots", "WITHER_BOOTS", asF.LEGENDARY),
   ROUGH_RUBY_GEM("Rough Ruby Gem", "ROUGH_RUBY_GEM", asF.COMMON),
   ROUGH_AMBER_GEM("Rough Amber Gem", "ROUGH_AMBER_GEM", asF.COMMON),
   ROUGH_SAPPHIRE_GEM("Rough Sapphire Gem", "ROUGH_SAPPHIRE_GEM", asF.COMMON),
   ROUGH_JADE_GEM("Rough Jade Gem", "ROUGH_JADE_GEM", asF.COMMON),
   ROUGH_AMETHYST_GEM("Rough Amethyst Gem", "ROUGH_AMETHYST_GEM", asF.COMMON),
   ROUGH_TOPAZ_GEM("Rough Topaz Gem", "ROUGH_TOPAZ_GEM", asF.COMMON),
   ROUGH_JASPER_GEM("Rough Jasper Gem", "ROUGH_JASPER_GEM", asF.COMMON),
   CONTROL_SWITCH("Control Switch", "CONTROL_SWITCH", asF.RARE),
   FTX_3070("FTX 3070", "FTX_3070", asF.RARE),
   ELECTRON_TRANSMITTER("Electron Transmitter", "ELECTRON_TRANSMITTER", asF.RARE),
   ROBOTRON_REFLECTOR("Robotron Reflector", "ROBOTRON_REFLECTOR", asF.RARE),
   SYNTHETIC_HEART("Synthetic Heart", "SYNTHETIC_HEART", asF.RARE),
   SUPERLITE_MOTOR("Superlite Motor", "SUPERLITE_MOTOR", asF.RARE);

   private static final Map<ast, Vg> items = new EnumMap<>(ast.class);
   private final String displayName;
   private final String skyblockID;
   private final String extraId;
   private final asF rarity;

   private ast(String var3, String var4, asF var5) {
      this(var3, var4, null, var5);
   }

   private ast(String var3, String var4, String var5, asF var6) {
      this.displayName = var3;
      this.skyblockID = var4;
      this.extraId = var5;
      this.rarity = var6;
   }

   public String getDisplayName() {
      return this.displayName;
   }

   public String getSkyblockID() {
      return this.skyblockID;
   }

   public String getExtraId() {
      return this.extraId;
   }

   public asF getRarity() {
      return this.rarity;
   }

   public static Optional<Vg> toItem(ast var0) {
      if (!ais.bhx.aGh()) {
         ais.bhx.aFY();
         return Optional.ofNullable(items.get(var0));
      } else {
         return Optional.ofNullable(items.computeIfAbsent(var0, ast::toItemInternal));
      }
   }

   private static Vg toItemInternal(ast var0) {
      aoH var1 = ais.bhx.aFK().get(var0.getSkyblockID());
      return var1 == null ? null : var1.BB();
   }

   static {
      items.put(PESTILENCE_RUNE, asp.i("", "3b525679-ed3f-31dd-8972-0fd6dd964759", "a8c4811395fbf7f620f05cc3175cef1515aaf775ba04a01045027f0693a90147"));
      items.put(SMITE_SIX, asp.c("", "smite", 6));
      items.put(SNAKE_RUNE, asp.i("", "b8480d6d-7769-33ea-8dba-3cb5a01a69c0", "2c4a65c689b2d36409100a60c2ab8d3d0a67ce94eea3c1f7ac974fd893568b5d"));
      items.put(SMITE_SEVEN, asp.c("", "smite", 7));
      items.put(BANE_OF_ARTHROPODS_SIX, asp.c("", "bane_of_arthropods", 6));
      items.put(BITE_RUNE, asp.i("", "d4f365d2-e20c-366c-8cba-653d52ace982", "43a1ad4fcc42fb63c681328e42d63c83ca193b333af2a426728a25a8cc600692"));
      items.put(SPIRIT_RUNE, asp.i("", "9e0afa8f-22b3-38d3-b5eb-b5328a73d963", "c738b8af8d7ce1a26dc6d40180b3589403e11ef36a66d7c4590037732829542e"));
      items.put(CRITICAL_SIX, asp.c("", "critical", 6));
      if (db.getInstance().fr().is1_16AndUp()) {
         items.put(GRIZZLY_BAIT, asp.a(Vl.SALMON, 0, "", false));
      } else {
         items.put(GRIZZLY_BAIT, asp.a(Vl.FISH, 1, "", false));
      }

      items.put(COUTURE_RUNE, asp.i("", "0120ccd2-5ee3-314a-b771-35128cc17d22", "734fb3203233efbae82628bd4fca7348cd071e5b7b52407f1d1d2794e31799ff"));
      items.put(ENDERSNAKE_RUNE, asp.i("", "9de9bfa4-30c2-383c-8a67-44c7ba4206ab", "c3a9acbb7d3d49b1d54d26111104d0da57d8b4ab37885b4bbd240ac71074cad2"));
      items.put(MANA_STEAL_ONE, asp.c("", "mana_steal", 1));
      items.put(SMARTY_PANTS_ONE, asp.c("", "smarty_pants", 1));
      items.put(END_RUNE, asp.i("", "9d07e315-87f9-31e7-98a2-0372ebd8e660", "3b11fb90db7f57beb435954013b1c7ef776c6bd96cbf3308aa8ebac29591ebbd"));
      items.put(ENCHANT_RUNE, asp.i("", "1a34ecd4-6a5f-35aa-b5d3-617be4684d9a", "59ffacec6ee5a23d9cb24a2fe9dc15b24488f5f71006924560bf12148421ae6d"));
      items.put(ENDER_SLAYER_ONE, asp.c("", "ender_slayer", 7));
      items.put(LAVATEARS_RUNE, asp.i("", "9a960dcb-e362-3642-bf8e-510574a20cd7", "8c8ccd5f863d82bb097b926bc5f4cca97b19f46e11b3a3a59d001adb89886773"));
      items.put(WISPSP_ICE_FLAVORED_WATER_1_SPLASH_POTION, asp.a("", 16397, "minecraft:water_breathing"));
      items.put(FIRE_ASPECT_THREE, asp.c("", "fire_aspect", 3));
      items.put(FIERY_BURST_RUNE, asp.i("", "983fd05e-d9e2-3dbc-9185-28e3138ccb34", "8d620e4e3d3abfed6ad81a58a56bcd085d9e9efc803cabb21fa6c9e3969e2d2e"));
      items.put(DONT_TELL_ME_TWICE, asp.c("", "reiterate", 1));
      if (db.getInstance().fr().is1_14AndUp()) {
         items.put(TOXIC_ARROW_POISON, asp.a(Vl.LIME_DYE, 0, "", false));
         items.put(RED_CLAW_EGG, asp.a(Vl.MOOSHROOM_SPAWN_EGG, 0, "", false));
         items.put(TWILIGHT_ARROW_POISON, asp.a(Vl.MAGENTA_DYE, 0, "", false));
      } else {
         items.put(TOXIC_ARROW_POISON, asp.a(Vl.DYE, 10, "", false));
         items.put(RED_CLAW_EGG, asp.a(Vl.SPAWN_EGG, 96, "", false));
         items.put(TWILIGHT_ARROW_POISON, asp.a(Vl.DYE, 13, "", false));
      }
   }
}
