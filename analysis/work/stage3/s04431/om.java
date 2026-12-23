package net.badlion.a;
import mc.*;

public enum om {
   NO_FILTER(LC.cW("No Filter")),
   COMMON(LC.cW("Common")),
   UNCOMMON(LC.cW("Uncommon")),
   RARE(LC.cW("Rare")),
   EPIC(LC.cW("Epic")),
   LEGENDARY(LC.cW("Legendary")),
   MYTHIC(LC.cW("Mythic")),
   DIVINE(LC.cW("Divine")),
   SPECIAL(LC.cW("Special")),
   VERY_SPECIAL(LC.cW("Very Special"));

   private final String name;

   private om(String var3) {
      this.name = var3;
   }

   public String getName() {
      return LC.translate(this.name);
   }
}
