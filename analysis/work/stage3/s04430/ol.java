package net.badlion.a;
import mc.*;

public enum ol {
   ALL(Vl.PAPER, LC.cW("All Items"), "all"),
   ALL_COMBAT(Vl.GOLDEN_SWORD, LC.cW("Combat"), "weapon"),
   SWORDS(Vl.DIAMOND_SWORD, LC.cW("Swords"), "sword"),
   BOWS(Vl.BOW, LC.cW("Bows"), "bow"),
   ARMOR(Vl.DIAMOND_CHESTPLATE, LC.cW("Armor"), "armor"),
   ACCESSORIES(Vl.DIAMOND, LC.cW("Accessories"), "accessories"),
   ALL_TOOLS(Vl.DIAMOND_PICKAXE, LC.cW("Tools"), ""),
   FISHING_RODS(Vl.FISHING_ROD, LC.cW("Fishing Rods"), "fishingrod"),
   PICKAXES(Vl.IRON_PICKAXE, LC.cW("Pickaxes"), "pickaxe"),
   AXES(Vl.IRON_AXE, LC.cW("Axes"), "axe"),
   SHOVELS(Vl.IRON_SHOVEL, LC.cW("Shovels"), "shovel"),
   ALL_PETS(Vl.BONE, LC.cW("Pets"), "pet"),
   PET_ITEMS(Vl.LEAD, LC.cW("Pet Items"), "petitem"),
   ALL_CONSUMABLES(Vl.APPLE, LC.cW("Consumables"), "consumables"),
   ENCHANTED_BOOKS(Vl.ENCHANTED_BOOK, LC.cW("Enchanted Books"), "ebook"),
   POTIONS(Vl.GLASS_BOTTLE, LC.cW("Potions"), "potion"),
   TRAVEL_SCROLLS(Vl.MAP, LC.cW("Travel Scrolls"), "travelscroll"),
   ALL_BLOCKS(UX.COBBLESTONE, LC.cW("Blocks"), "blocks"),
   ALL_MISC(Vl.STICK, LC.cW("Misc"), "misc"),
   REFORGE_STONE(UX.ANVIL, LC.cW("Reforge Stone"), "reforgestone"),
   RUNES(Vl.MAGMA_CREAM, LC.cW("Runes"), "rune"),
   FURNITURE(Vl.ARMOR_STAND, LC.cW("Furniture"), "furniture");

   private final Vg item;
   private final String name;
   private String categoryMatch;

   private ol(Vl var3, String var4, String var5) {
      this.item = db.minecraft.UW().a(var3, 1);
      this.name = var4;
      this.categoryMatch = var5;
   }

   private ol(UX var3, String var4, String var5) {
      this.item = db.minecraft.UW().a(var3, 1);
      this.name = var4;
      this.categoryMatch = var5;
   }

   public Vg getItem() {
      return this.item;
   }

   public String getName() {
      return LC.translate(this.name);
   }

   public String getCategoryMatch() {
      return this.categoryMatch;
   }
}
