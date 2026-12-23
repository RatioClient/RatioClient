package net.badlion.a;
import mc.*;

public enum amQ {
   FISHING_BAG(LC.cW("Fishing Bag")),
   ENDERCHEST(LC.cW("Enderchest")),
   ARMOR(LC.cW("Armor")),
   EQUIPMENT(LC.cW("Equipment")),
   BACKPACK(LC.cW("Backpack")),
   BACKPACK_ICONS(LC.cW("Backpack Icons")),
   WARDROBE(LC.cW("Wardrobe")),
   CANDY_BAG(LC.cW("Candy Bag")),
   PETS(LC.cW("Pets")),
   ACCESSORY_BAG(LC.cW("Accessory Bag")),
   THAUMATURGY(LC.cW("Thaumaturgy"));

   private final String name;

   private amQ(String var3) {
      this.name = var3;
   }

   public String getName() {
      return LC.translate(this.name);
   }
}
