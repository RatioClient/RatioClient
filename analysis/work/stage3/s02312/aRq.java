package net.badlion.a;
import mc.*;

public enum aRq {
   INVENTORY("inv_contents"),
   ARMOR("inv_armor"),
   EQUIPMENT("equipment_contents"),
   ENDER_CHEST("ender_chest_contents"),
   WARDROBE("wardrobe_contents"),
   TALISMAN_BAG("bag_contents/talisman_bag"),
   PERSONAL_VAULT("personal_vault_contents"),
   FISHING_BAG("bag_contents/fishing_bag"),
   POTION_BAG("bag_contents/potion_bag"),
   CANDY_INVENTORY("candy_inventory_contents"),
   STORAGE(null),
   MUSEUM("items"),
   PET(null),
   SACK(null),
   ESSENCE(null);

   private final String jsonKey;

   private aRq(String var3) {
      this.jsonKey = var3;
   }

   public String getKey() {
      return this.jsonKey;
   }

   public boolean sharedInv() {
      return this == CANDY_INVENTORY;
   }
}
