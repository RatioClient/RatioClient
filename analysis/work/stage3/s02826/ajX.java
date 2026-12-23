package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.NotNull;

public enum ajX {
   FARMING(LC.cW("Farming"), Vl.GOLDEN_HOE, 50, 60),
   MINING(LC.cW("Mining"), Vl.DIAMOND_PICKAXE, 60, 60),
   COMBAT(LC.cW("Combat"), Vl.IRON_SWORD, 60, 60),
   FORAGING(LC.cW("Foraging"), db.getInstance().fr().is1_14AndUp() ? UX.OAK_SAPLING : UX.SAPLING, 50, 50),
   FISHING(LC.cW("Fishing"), Vl.FISHING_ROD, 50, 50),
   ENCHANTING(LC.cW("Enchanting"), UX.ENCHANTING_TABLE, 60, 60),
   ALCHEMY(LC.cW("Alchemy"), Vl.BREWING_STAND, 50, 50),
   CARPENTRY(LC.cW("Carpentry"), UX.CRAFTING_TABLE, 50, 50),
   RUNECRAFTING(LC.cW("Runecrafting"), Vl.MAGMA_CREAM, 25, 25),
   TAMING(LC.cW("Taming"), Vl.SPAWN_EGG, 50, 60),
   DUNGEONEERING(LC.cW("Dungeoneering"), db.getInstance().fr().is1_14AndUp() ? UX.DEAD_BUSH : UX.DEADBUSH, 50, 50),
   SOCIAL(LC.cW("Social"), Vl.MAGMA_CREAM, 25, 25);

   private final String skillName;
   @NotNull
   private final Vg item;
   private final int defaultLevelCap;
   private final int maxLevelCap;

   private ajX() {
      this.skillName = null;
      this.item = Vm.aLl;
      this.defaultLevelCap = 0;
      this.maxLevelCap = 0;
   }

   private ajX(String var3, Vl var4, int var5, int var6) {
      this.skillName = var3;
      this.item = db.minecraft.UW().b(var4);
      this.defaultLevelCap = var5;
      this.maxLevelCap = var6;
   }

   private ajX(String var3, UX var4, int var5, int var6) {
      this.skillName = var3;
      this.item = db.minecraft.UW().b(var4);
      this.defaultLevelCap = var5;
      this.maxLevelCap = var6;
   }

   public static ajX getFromString(String var0) {
      for (ajX var4 : values()) {
         if (var4.skillName != null && var4.skillName.equals(var0)) {
            return var4;
         }
      }

      return null;
   }

   public String getSkillName() {
      return LC.translate(this.skillName);
   }

   @NotNull
   public Vg getItem() {
      return this.item;
   }

   public int getDefaultLevelCap() {
      return this.defaultLevelCap;
   }

   public int getMaxLevelCap() {
      return this.maxLevelCap;
   }
}
