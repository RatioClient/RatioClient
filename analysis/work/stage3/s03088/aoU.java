package net.badlion.a;
import mc.*;

public enum aoU {
   REVENANT(
      "Zombie",
      LC.cW("Revenant Horror"),
      ast.REVENANT_FLESH,
      ast.FOUL_FLESH,
      ast.PESTILENCE_RUNE,
      ast.UNDEAD_CATALYST,
      ast.SMITE_SIX,
      ast.BEHEADED_HORROR,
      ast.REVENANT_CATALYST,
      ast.SNAKE_RUNE,
      ast.SCYTHE_BLADE,
      ast.REVENANT_VISCERA,
      ast.SMITE_SEVEN,
      ast.SHARD_OF_THE_SHREDDED,
      ast.WARDEN_HEART
   ),
   TARANTULA(
      "Spider",
      LC.cW("Tarantula Broodfather"),
      ast.TARANTULA_WEB,
      ast.TOXIC_ARROW_POISON,
      ast.SPIDER_CATALYST,
      ast.BANE_OF_ARTHROPODS_SIX,
      ast.BITE_RUNE,
      ast.FLY_SWATTER,
      ast.TARANTULA_TALISMAN,
      ast.DIGESTED_MOSQUITO
   ),
   SVEN(
      "Wolf",
      LC.cW("Sven Packmaster"),
      ast.WOLF_TOOTH,
      ast.HAMSTER_WHEEL,
      ast.SPIRIT_RUNE,
      ast.CRITICAL_SIX,
      ast.FUR_BALL,
      ast.GRIZZLY_BAIT,
      ast.RED_CLAW_EGG,
      ast.OVERFLUX_CAPACITOR,
      ast.COUTURE_RUNE
   ),
   VOIDGLOOM(
      "Enderman",
      LC.cW("Voidgloom Seraph"),
      ast.NULL_SPHERE,
      ast.TWILIGHT_ARROW_POISON,
      ast.ENDERSNAKE_RUNE,
      ast.SUMMONING_EYE,
      ast.MANA_STEAL_ONE,
      ast.TRANSMISSION_TUNER,
      ast.NULL_ATOM,
      ast.HAZMAT_ENDERMAN,
      ast.POCKET_ESPRESSO_MACHINE,
      ast.SMARTY_PANTS_ONE,
      ast.END_RUNE,
      ast.HANDY_BLOOD_CHALICE,
      ast.SINFUL_DICE,
      ast.EXCEEDINGLY_RARE_ENDER_ARTIFACT_UPGRADER,
      ast.VOID_CONQUEROR_ENDERMAN_SKIN,
      ast.ETHERWARP_MERGER,
      ast.JUDGEMENT_CORE,
      ast.ENCHANT_RUNE,
      ast.ENDER_SLAYER_ONE
   ),
   INFERNO_DEMONLORD(
      "Blaze",
      LC.cW("Inferno Demonlord"),
      ast.DERELICT_ASHE,
      ast.LAVATEARS_RUNE,
      ast.WISPSP_ICE_FLAVORED_WATER_1_SPLASH_POTION,
      ast.MAGMA_ARROWS_BUNDLE,
      ast.MANA_DISINTEGRATOR,
      ast.SCORCHED_BOOKS,
      ast.KELVIN_INVERTER,
      ast.BLAZE_ROD_DISTILLATE,
      ast.GLOWSTONE_DISTILLATE,
      ast.MAGMA_CREAM_DISTILLATE,
      ast.NETHER_WART_DISTILLATE,
      ast.CRUDE_GABAGOOL_DISTILLATE,
      ast.SCORCHED_POWER_CRYSTAL,
      ast.ARCHFIEND_DICE,
      ast.FIRE_ASPECT_THREE,
      ast.FIERY_BURST_RUNE,
      ast.FLAWED_OPAL_GEMSTONE,
      ast.DONT_TELL_ME_TWICE,
      ast.HIGH_CLASS_ARCHFIEND_DICE,
      ast.WILSONS_ENGINEERING_PLANS,
      ast.SUBZERO_INVERTER
   ),
   RIFTSTALKER_BLOODFIEND("Vampire", LC.cW("Riftstalker Bloodfiend"));

   private final String mobType;
   private final String displayName;
   private final ast[] drops;

   private aoU(String var3, String var4, ast... var5) {
      this.mobType = var3;
      this.displayName = var4;
      this.drops = var5;
   }

   public static aoU fromMobType(String var0) {
      for (aoU var4 : values()) {
         if (var4.mobType.equals(var0)) {
            return var4;
         }
      }

      return null;
   }

   public String getDisplayName() {
      return LC.translate(this.displayName);
   }

   public ast[] getDrops() {
      return this.drops;
   }
}
