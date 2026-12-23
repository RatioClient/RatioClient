package net.badlion.a;
import mc.*;

public enum asV {
   LOCK_ITEMS_IN_INVENTORY(LC.cW("Lock items in Inventory"), LC.cW("Set certain items in your inventory as being unable to be dropped.")),
   ANTI_BREAKING_TOOL(LC.cW("Anti Breaking Tools"), LC.cW("Prevent your tools from being used at low durability.")),
   HIGHLIGHT_SHULKER_PROJECTILES(LC.cW("Highlight Shulker Projectiles"), LC.cW("Highlight shulker projectiles in the world.")),
   ANTI_AMETHYST_MINING(LC.cW("Anti Amethyst Mining"), LC.cW("Prevent you from accidentally breaking cracked amethyst blocks.")),
   SHOW_SHULKER_INVENTORY(LC.cW("Show Shulker Inventory"), LC.cW("Show the inventory of shulker boxes when you hover over them.")),
   SHOW_ENDERCHEST_INVENTORY(LC.cW("Show Ender Chest Inventory"), LC.cW("Show the inventory of ender chest when you hover over them.")),
   SEARCH_BAR(LC.cW("Inventory Search Bar"), LC.cW("Add a search bar to inventories.")),
   REMOVE_ELDER_GUARDIAN_EFFECT(LC.cW("Remove Elder Guardian Effect"), LC.cW("Disable the elder guardian curse \"jump scare\" effect.")),
   ANTI_STRIP_LOG(LC.cW("Anti Strip Log"), LC.cW("Prevent your axe from stripping logs")),
   DEATH_COUNTER(LC.cW("Death Counter"), LC.cW("Show how often you died in different ways.")),
   DEATH_FINDER(LC.cW("Death Finder"), LC.cW("Shows your death location in chat")),
   TOOL_INFO(LC.cW("Tool Stats"), LC.cW("Shows your tools information in tooltips.")),
   INVENTORY_MOVE(LC.cW("Inventory Move"), LC.cW("Adds the ability to use your movement keys when your inventory is open.")),
   BREEDING_TIMER(LC.cW("Breeding Timer"), LC.cW("Show a timer above breedable mobs when holding their breeding item.")),
   INVENTORY_VIEWER(LC.cW("Inventory Viewer"), LC.cW("Show your inventory in the HUD."));

   private final String friendlyName;
   private final String description;

   private asV(String var3, String var4) {
      this.friendlyName = var3;
      this.description = var4;
   }

   public String getFriendlyName() {
      return LC.translate(this.friendlyName);
   }

   public String getDescription() {
      return LC.translate(this.description);
   }
}
