package net.badlion.a;
import mc.*;

public enum amB {
   ENCHANTMENT_TABLE("Enchant Item"),
   BASIC_REFORGING("Reforge Item"),
   ADVANCED_REFORGING("Reforge Item"),
   BASIC_ACCESSORY_BAG_REFORGING("Reforge Accessory Bag"),
   ADVANCED_ACCESSORY_BAG_REFORGING("Reforge Accessory Bag"),
   BAKER("Baker"),
   CRAFTING_TABLE("Craft Item"),
   BAZAAR("Bazaar"),
   BAZAAR_ORDERS("Bazaar Orders"),
   SALVAGING("Salvage Dungeon Item");

   private static amB currentInventoryType;
   private final String inventoryName;

   public static void resetCurrentInventoryType() {
      currentInventoryType = null;
   }

   public static amB getCurrentInventoryType() {
      return currentInventoryType;
   }

   public static amB getCurrentInventoryType(Va var0) {
      if (!(var0 instanceof UZ)) {
         currentInventoryType = null;
         return null;
      } else {
         String var1 = ((UZ)var0).ZQ();
         if (var1 == null) {
            return null;
         } else {
            var1 = WY.getTextWithoutFormattingCodes(var1);

            for (amB var5 : values()) {
               if (var5.inventoryName.equals(var1)) {
                  if (var5 != BASIC_REFORGING && var5 != BASIC_ACCESSORY_BAG_REFORGING) {
                     currentInventoryType = var5;
                     return var5;
                  }

                  return currentInventoryType = getReforgeInventoryType(var5, var0);
               }
            }

            if (var1.startsWith("Bazaar")
               || var1.equalsIgnoreCase("How many do you want?")
               || var1.equalsIgnoreCase("How much do you want to pay?")
               || var1.matches("Confirm (Buy|Sell) (Order|Offer)")) {
               return currentInventoryType = BAZAAR;
            } else if (var1.contains("Bazaar Orders")) {
               return currentInventoryType = BAZAAR_ORDERS;
            } else {
               currentInventoryType = null;
               return null;
            }
         }
      }
   }

   private static amB getReforgeInventoryType(amB var0, Va var1) {
      Vg var2 = var1.cJ(13);
      Vg var3 = var1.cJ(14);
      if ((var2.isEmpty() || !var2.kC().aaq())
         && (var3.isEmpty() || !var3.aaG() || !WY.getTextWithoutFormattingCodes(var3.getDisplayName()).equals("Reforge Stone"))) {
         return var0 == BASIC_REFORGING ? BASIC_REFORGING : BASIC_ACCESSORY_BAG_REFORGING;
      } else {
         return var0 == BASIC_REFORGING ? ADVANCED_REFORGING : ADVANCED_ACCESSORY_BAG_REFORGING;
      }
   }

   private amB(String var3) {
      this.inventoryName = var3;
   }
}
