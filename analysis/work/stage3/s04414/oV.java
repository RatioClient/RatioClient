package net.badlion.a;
import mc.*;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public enum oV {
   ALL(LC.cW("All")),
   SKYBLOCK(LC.cW("Skyblock")),
   DEFAULT(LC.cW("Default")),
   DUNGEON(LC.cW("Dungeons"), LC.cW("Dungeons"), LC.cW("Dungeon Map"), LC.cW("Secrets Guide"), LC.cW("Profit Calculator"), LC.cW("Solvers")),
   SKILLS(LC.cW("Skills"), LC.cW("Skills"), LC.cW("Farming"), LC.cW("Fishing"), LC.cW("Combat"), LC.cW("Mining")),
   MISC(
      LC.cW("Misc"),
      LC.cW("Events"),
      LC.cW("Auctions / Bazaar"),
      LC.cW("Enchant Colors"),
      LC.cW("Fairy Souls"),
      LC.cW("Items / Inventory"),
      LC.cW("Other"),
      LC.cW("Player Stats"),
      LC.cW("QoL"),
      LC.cW("Slayer"),
      LC.cW("The End"),
      LC.cW("Crimson Isle"),
      LC.cW("Rift"),
      LC.cW("Dev"),
      LC.cW("HUD")
   ),
   NONE(LC.cW("None"));

   private static final oV[] validFilters = new oV[]{ALL, SKYBLOCK, DEFAULT, DUNGEON, SKILLS, MISC};
   private final String name;
   private final List<String> categoriesToInclude;
   private String lastRegeneratedLocale = null;
   private Set<String> translatedCategoriesToInclude;
   private String translatedName;

   private oV(String var3, String... var4) {
      this.name = var3;
      this.categoriesToInclude = Arrays.asList(var4);
      this.regenerateTranslations();
   }

   private void regenerateTranslations() {
      if (!Objects.equals(this.lastRegeneratedLocale, db.jM.Mi())) {
         this.lastRegeneratedLocale = db.jM.Mi();
         this.translatedName = LC.translate(this.name);
         this.translatedCategoriesToInclude = new HashSet<>(LC.u(this.categoriesToInclude));
      }
   }

   public String getName() {
      this.regenerateTranslations();
      return this.translatedName;
   }

   public boolean shouldInclude(String var1) {
      if (this != SKYBLOCK && this != ALL) {
         this.regenerateTranslations();
         return this.translatedCategoriesToInclude.contains(var1);
      } else {
         return true;
      }
   }

   public static oV[] getFilters() {
      return validFilters;
   }
}
