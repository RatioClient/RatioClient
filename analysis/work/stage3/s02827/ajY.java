package net.badlion.a;
import mc.*;

import java.util.HashSet;
import java.util.Set;

public enum ajY {
   SOFTCORE("Softcore", ajY.a.HARDCORE, "You have 1 life", "Dying will remove your softcore status", "Deaths to the void or unknown sources don't count"),
   HARDCORE("Hardcore", ajY.a.HARDCORE, "You have 1 life", "Dying will remove your hardcore status"),
   IRONMAN("Ironman", ajY.a.IRONMAN, "You aren't allowed to trade", "You aren't allowed to use the auction house"),
   IRONMAN_PLUS("Ironman+", ajY.a.IRONMAN, "You aren't allowed to trade", "You aren't allowed to use the auction house", "You aren't allowed to use the bazaar"),
   ULTIMATE_IRONMAN(
      "Ultimate Ironman",
      ajY.a.IRONMAN,
      "You aren't allowed to trade",
      "You aren't allowed to use the auction house",
      "You are restricted to your player inventory (no containers, enderchest, etc.)"
   ),
   ULTIMATE_IRONMAN_PLUS(
      "Ultimate Ironman+",
      ajY.a.IRONMAN,
      "You aren't allowed to trade",
      "You aren't allowed to use the auction house",
      "You aren't allowed to use the bazaar",
      "You are restricted to your player inventory (no containers, enderchest, etc.)"
   ),
   DEVILISH("Devilish", null, "You aren't allowed to redeem fairy souls"),
   NO_BANK("No Bank", null, "You aren't allowed to use the bank"),
   SMALL_ISLAND("Small Island", null, "Your island's area is 1/4 the usual size");

   private final String name;
   private final ajY.a category;
   private final String[] rules;

   private ajY(String var3, ajY.a var4, String... var5) {
      this.name = var3;
      this.category = var4;

      for (int var6 = 0; var6 < var5.length; var6++) {
         var5[var6] = " - " + var5[var6];
      }

      this.rules = var5;
   }

   public String getName() {
      return this.name;
   }

   public String[] getRules() {
      return this.rules;
   }

   public ajY.a getCategory() {
      return this.category;
   }

   public static enum a {
      HARDCORE,
      IRONMAN;

      public Set<ajY> getCategoryChallenges() {
         HashSet var1 = new HashSet();

         for (ajY var5 : ajY.values()) {
            if (var5.getCategory() == this) {
               var1.add(var5);
            }
         }

         return var1;
      }
   }
}
