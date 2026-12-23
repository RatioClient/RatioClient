package net.badlion.a;
import mc.*;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

public class aso {
   private static final Set<String> bWP = new HashSet<>();

   public static void a(float var0, float var1, Vk var2) {
      if (var2 != null) {
         Vg var3 = var2.la();
         if (var3 != null) {
            ais var4 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if (asw.isOnSkyblock() && var4.isEnabled() && var4.highlightTrashDungeonsLootInTrade.booleanValue()) {
               Va var5 = db.minecraft.UP().Zb();
               if (var5 instanceof UZ) {
                  UZ var6 = (UZ)var5;
                  String var7 = WY.getTextWithoutFormattingCodes(var6.ZQ());
                  if (var7.equals("Booster Cookie") || var7.equals("Trades") || var7.equals("Ophelia")) {
                     String var8 = asp.ad(var3);
                     if (var8 == null) {
                        return;
                     }

                     Optional var9 = var3.aaO();
                     if (!var9.isPresent()) {
                        return;
                     }

                     VN var10 = (VN)var9.get();
                     if (var2.kX() == var2.abs()) {
                        return;
                     }

                     boolean var11 = var10.ej("dungeon_item_level");
                     boolean var12 = var10.ej("upgrade_level");
                     boolean var13 = (!var11 || var10.ek("dungeon_item_level") == 0) && (!var12 || var10.ek("upgrade_level") == 0);
                     if (var13 && bWP.contains(var8)) {
                        gI.c(var0, var1, 16.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F, var4.highlightTrashDungeonsLootColor);
                     }
                  }
               }
            }
         }
      }
   }

   static {
      bWP.add("MIDAS_JEWEL");
      bWP.add("BEATING_HEART");
      bWP.add("SILENT_DEATH");
      bWP.add("CRYPT_DREADLORD_SWORD");
      bWP.add("PREMIUM_FLESH");
      bWP.add("CRYPT_BOW");
      bWP.add("REVIVE_STONE_ORB");
      bWP.add("TRAINING_WEIGHTS");
      bWP.add("DEFUSE_KIT");
      bWP.add("ARCHER_ULTIMATE_ABILITY");
      bWP.add("SKELETON_GRUNT_HELMET");
      bWP.add("SKELETON_GRUNT_CHESTPLATE");
      bWP.add("SKELETON_GRUNT_LEGGINGS");
      bWP.add("SKELETON_GRUNT_BOOTS");
      bWP.add("SKELETON_LORD_HELMET");
      bWP.add("SKELETON_LORD_CHESTPLATE");
      bWP.add("SKELETON_LORD_LEGGINGS");
      bWP.add("SKELETON_LORD_BOOTS");
      bWP.add("SKELETON_MASTER_HELMET");
      bWP.add("SKELETON_MASTER_CHESTPLATE");
      bWP.add("SKELETON_MASTER_LEGGINGS");
      bWP.add("SKELETON_MASTER_BOOTS");
      bWP.add("SKELETON_SOLDIER_HELMET");
      bWP.add("SKELETON_SOLDIER_CHESTPLATE");
      bWP.add("SKELETON_SOLDIER_LEGGINGS");
      bWP.add("SKELETON_SOLDIER_BOOTS");
      bWP.add("SKELETOR_HELMET");
      bWP.add("SKELETOR_CHESTPLATE");
      bWP.add("SKELETOR_LEGGINGS");
      bWP.add("SKELETOR_BOOTS");
      bWP.add("SNIPER_BOW");
      bWP.add("SNIPER_HELMET");
      bWP.add("BOUNCY_HELMET");
      bWP.add("BOUNCY_CHESTPLATE");
      bWP.add("BOUNCY_LEGGINGS");
      bWP.add("BOUNCY_BOOTS");
      bWP.add("EARTH_SHARD");
      bWP.add("SUPER_HEAVY_HELMET");
      bWP.add("SUPER_HEAVY_CHESTPLATE");
      bWP.add("SUPER_HEAVY_LEGGINGS");
      bWP.add("SUPER_HEAVY_BOOTS");
      bWP.add("HEAVY_HELMET");
      bWP.add("HEAVY_CHESTPLATE");
      bWP.add("HEAVY_LEGGINGS");
      bWP.add("HEAVY_BOOTS");
      bWP.add("CONJURING_SWORD");
      bWP.add("ZOMBIE_COMMANDER_WHIP");
      bWP.add("ZOMBIE_COMMANDER_HELMET");
      bWP.add("ZOMBIE_COMMANDER_CHESTPLATE");
      bWP.add("ZOMBIE_COMMANDER_LEGGINGS");
      bWP.add("ZOMBIE_COMMANDER_BOOTS");
      bWP.add("ROTTEN_HELMET");
      bWP.add("ROTTEN_CHESTPLATE");
      bWP.add("ROTTEN_LEGGINGS");
      bWP.add("ROTTEN_BOOTS");
      bWP.add("ZOMBIE_KNIGHT_SWORD");
      bWP.add("ZOMBIE_KNIGHT_HELMET");
      bWP.add("ZOMBIE_KNIGHT_CHESTPLATE");
      bWP.add("ZOMBIE_KNIGHT_LEGGINGS");
      bWP.add("ZOMBIE_KNIGHT_BOOTS");
      bWP.add("ZOMBIE_LORD_HELMET");
      bWP.add("ZOMBIE_LORD_CHESTPLATE");
      bWP.add("ZOMBIE_LORD_LEGGINGS");
      bWP.add("ZOMBIE_LORD_BOOTS");
      bWP.add("ZOMBIE_SOLDIER_CUTLASS");
      bWP.add("ZOMBIE_SOLDIER_HELMET");
      bWP.add("ZOMBIE_SOLDIER_CHESTPLATE");
      bWP.add("ZOMBIE_SOLDIER_LEGGINGS");
      bWP.add("ZOMBIE_SOLDIER_BOOTS");
      bWP.add("ENCHANTED_ICE");
      bWP.add("DIAMOND_ATOM");
      bWP.add("ENCHANTED_BONE");
      bWP.add("POTION");
      bWP.add("RUNE");
      bWP.add("TRIPWIRE_HOOK");
      bWP.add("ENCHANTED_ROTTEN_FLESH");
      bWP.add("MACHINE_GUN_BOW");
      bWP.add("MIMIC_FRAGMENT");
      bWP.add("DUNGEON_LORE_PAPER");
      bWP.add("BUTTON");
      bWP.add("SIGN");
   }
}
