package net.badlion.a;
import mc.*;

import java.util.Arrays;
import java.util.List;

public enum oh {
   ALL(Vl.PAPER, LC.cW("All Items"), "all", ol.ALL),
   COMBAT(Vl.GOLDEN_SWORD, LC.cW("Combat"), "weapon", ol.ALL_COMBAT, ol.SWORDS, ol.BOWS, ol.ARMOR, ol.ACCESSORIES),
   TOOLS(Vl.DIAMOND_PICKAXE, LC.cW("Tools"), "", ol.ALL_TOOLS, ol.FISHING_RODS, ol.PICKAXES, ol.AXES, ol.SHOVELS),
   PETS(Vl.BONE, LC.cW("Pets"), "pet", ol.ALL_PETS, ol.PET_ITEMS),
   CONSUMABLES(Vl.APPLE, LC.cW("Consumables"), "consumables", ol.ALL_CONSUMABLES, ol.POTIONS, ol.TRAVEL_SCROLLS),
   BLOCKS(UX.COBBLESTONE, LC.cW("Blocks"), "blocks", ol.ALL_BLOCKS),
   MISC(Vl.STICK, LC.cW("Misc"), "misc", ol.ALL_MISC, ol.REFORGE_STONE, ol.RUNES, ol.FURNITURE);

   private final Vg item;
   private final String name;
   private final List<ol> subCategories;
   private final String categoryMatch;

   private oh(Vl var3, String var4, String var5, ol... var6) {
      this.item = db.minecraft.UW().a(var3, 1);
      this.name = var4;
      this.categoryMatch = var5;
      this.subCategories = Arrays.asList(var6);
   }

   private oh(UX var3, String var4, String var5, ol... var6) {
      this.item = db.minecraft.UW().a(var3, 1);
      this.name = var4;
      this.categoryMatch = var5;
      this.subCategories = Arrays.asList(var6);
   }

   public String getCategoryMatch() {
      return this.categoryMatch;
   }

   public Vg getItem() {
      return this.item;
   }

   public String getName() {
      return LC.translate(this.name);
   }

   public List<ol> getSubCategories() {
      return this.subCategories;
   }
}
