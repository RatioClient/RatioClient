package net.badlion.a;
import mc.*;

import java.util.EnumMap;
import java.util.Map;
import java.util.Optional;

public enum aqa {
   SULPHUR_SKITTER("Sulphur Skitter", 40, 60, 80, 120),
   OBFUSCATED_FISH_1("Obfuscated 1", 16, 24, 32, 48),
   STEAMING_HOT_FLOUNDER("Steaming Hot Flounder", 20, 28, 40, 60),
   GUSHER("Gusher", 32, 48, 64, 96),
   BLOBFISH("Blobfish", 4, 8, 12, 16),
   OBFUSCATED_FISH_2("Obfuscated 2", 40, 60, 80, 120),
   SLUGFISH("Slugfish", 40, 60, 80, 120),
   FLYFISH("Flyfish", 32, 48, 64, 96),
   OBFUSCATED_FISH_3("Obfuscated 3", 400, 700, 1000, 1300),
   LAVA_HORSE("Lavahorse", 12, 16, 20, 24),
   MANA_RAY("Mana Ray", 40, 60, 80, 120),
   VOLCANIC_STONEFISH("Volcanic Stonefish", 20, 28, 40, 60),
   VANILLE("Vanille", 80, 120, 160, 240),
   SKELETON_FISH("Skeleton Fish", 32, 48, 64, 96),
   MOLDFIN("Moldfin", 32, 48, 64, 96),
   SOUL_FISH("Soul Fish", 32, 48, 64, 96),
   KARATE_FISH("Karate Fish", 40, 60, 80, 120),
   GOLDEN_FISH("Golden Fish", 400, 700, 1000, 1300);

   private final String sackName;
   private final EnumMap<apZ, Integer> filletPerTier;

   private aqa(String var3, int var4, int var5, int var6, int var7) {
      this.sackName = var3;
      this.filletPerTier = new EnumMap<>(apZ.class);
      this.filletPerTier.put(apZ.BRONZE, var4);
      this.filletPerTier.put(apZ.SILVER, var5);
      this.filletPerTier.put(apZ.GOLD, var6);
      this.filletPerTier.put(apZ.DIAMOND, var7);
   }

   private String getSackName() {
      return this.sackName;
   }

   public int getFillet(apZ var1) {
      return this.filletPerTier.get(var1);
   }

   public static Optional<aqa> ofId(String var0) {
      try {
         return Optional.of(valueOf(var0));
      } catch (IllegalArgumentException var2) {
         return Optional.empty();
      }
   }

   public static void addSackNames(Map<String, String> var0) {
      for (aqa var4 : values()) {
         for (apZ var8 : apZ.values()) {
            var0.put(var4.getSackName() + " " + var8, var4.name() + "_" + var8);
         }
      }
   }
}
