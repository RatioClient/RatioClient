package net.badlion.a;
import mc.*;

public enum UY {
   PROTECTION(aBS.v1_7),
   FIRE_PROTECTION(aBS.v1_7),
   FEATHER_FALLING(aBS.v1_7),
   BLAST_PROTECTION(aBS.v1_7),
   PROJECTILE_PROTECTION(aBS.v1_7),
   RESPIRATION(aBS.v1_7),
   AQUA_AFFINITY(aBS.v1_7),
   THORNS(aBS.v1_7),
   DEPTH_STRIDER(aBS.v1_8),
   FROST_WALKER(aBS.v1_12),
   BINDING_CURSE(aBS.v1_12),
   SOUL_SPEED(aBS.v1_16),
   SWIFT_SNEAK(aBS.v1_19),
   SHARPNESS(aBS.v1_7),
   SMITE(aBS.v1_7),
   BANE_OF_ARTHROPODS(aBS.v1_7),
   KNOCKBACK(aBS.v1_7),
   FIRE_ASPECT(aBS.v1_7),
   LOOTING(aBS.v1_7),
   SWEEPING(aBS.v1_12),
   EFFICIENCY(aBS.v1_7),
   SILK_TOUCH(aBS.v1_7),
   UNBREAKING(aBS.v1_7),
   FORTUNE(aBS.v1_7),
   POWER(aBS.v1_7),
   PUNCH(aBS.v1_7),
   FLAME(aBS.v1_7),
   INFINITY(aBS.v1_7),
   LUCK_OF_THE_SEA(aBS.v1_8),
   LURE(aBS.v1_8),
   LOYALTY(aBS.v1_14),
   IMPALING(aBS.v1_14),
   RIPTIDE(aBS.v1_14),
   CHANNELING(aBS.v1_14),
   MULTISHOT(aBS.v1_14),
   QUICK_CHARGE(aBS.v1_14),
   PIERCING(aBS.v1_14),
   MENDING(aBS.v1_12),
   VANISHING_CURSE(aBS.v1_12),
   SWEEPING_EDGE(aBS.v1_20_6),
   DENSITY(aBS.v1_21),
   BREACH(aBS.v1_21),
   WIND_BURST(aBS.v1_21);

   public final aBS version;
   public Object cachedEnchant;

   private UY(aBS var3) {
      this.version = var3;
   }
}
