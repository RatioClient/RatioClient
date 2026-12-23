package net.badlion.a;
import mc.*;

import com.google.common.collect.ImmutableSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class arp {
   private static final HashMap<String, Set<Integer>> bST = new HashMap<>();

   public static boolean c(Vk var0) {
      ais var1 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      if (!var1.isEnabled() || var1.middleClickSkyblockGuis.isFalse()) {
         return false;
      } else if (asw.isOnSkyblock() && var0.abu()) {
         Vg var2 = var0.la();
         if (!var2.isEmpty() && db.minecraft.UP() != null && db.minecraft.UP().Zb() != null && db.minecraft.UP().Zb() instanceof UZ) {
            UZ var3 = (UZ)db.minecraft.UP().Zb();
            String var4 = var3.ZQ();
            if (var4 != null) {
               var4 = WY.getTextWithoutFormattingCodes(var4);
               String[] var5 = var4.split(" ");
               if (var5.length > 0) {
                  Set var6 = bST.get("^" + var5[0]);
                  if (var6 == null) {
                     var6 = bST.get(var5[var5.length - 1] + "$");
                  }

                  if (var6 == null) {
                     var6 = bST.get(var4);
                  }

                  if (var6 != null) {
                     return var6.contains(var0.kX());
                  }
               }
            }

            String var8 = asA.ad(var2);
            return var8 == null || var8.isEmpty();
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   static {
      HashSet var0 = new HashSet();

      for (int var1 = 45; var1 <= 53; var1++) {
         var0.add(var1);
      }

      bST.put("^Wardrobe", var0);
      bST.put("^Abiphone", var0);
      var0 = new HashSet();
      bST.put("Change all to same color!", var0);
      bST.put("Sack$", var0);
      bST.put("Relay$", var0);
      var0 = new HashSet();

      for (int var18 = 0; var18 <= 8; var18++) {
         var0.add(var18);
      }

      for (int var19 = 18; var19 <= 26; var19++) {
         var0.add(var19);
      }

      for (int var20 = 45; var20 <= 53; var20++) {
         var0.add(var20);
      }

      bST.put("^Storage", var0);
      var0 = new HashSet();

      for (int var21 = 0; var21 <= 53; var21++) {
         if (var21 != 40 && (var21 < 10 || var21 > 16) && (var21 < 19 || var21 > 25)) {
            var0.add(var21);
         }
      }

      bST.put("Salvage Item", var0);
      var0 = new HashSet();
      var0.add(0);
      var0.add(1);
      var0.add(2);
      var0.add(3);
      var0.add(4);
      var0.add(5);
      var0.add(6);
      var0.add(7);
      var0.add(8);
      var0.add(17);
      var0.add(26);
      var0.add(35);
      var0.add(44);
      var0.add(9);
      var0.add(10);
      var0.add(18);
      var0.add(19);
      var0.add(27);
      var0.add(28);
      var0.add(36);
      var0.add(37);
      var0.add(45);
      var0.add(47);
      var0.add(48);
      var0.add(49);
      var0.add(50);
      var0.add(51);
      bST.put("Auctions Browser", var0);
      bST.put("^Auctions:", var0);
      var0 = new HashSet();

      for (int var22 = 0; var22 <= 53; var22++) {
         if (var22 != 22 && var22 != 15 && var22 != 16 && var22 != 24 && var22 != 25 && var22 != 33 && var22 != 34) {
            var0.add(var22);
         }
      }

      bST.put("The Hex", var0);
      var0 = new HashSet();

      for (int var23 = 0; var23 <= 53; var23++) {
         if (var23 != 19
            && var23 != 28
            && var23 != 48
            && var23 != 50
            && var23 != 51
            && (var23 < 12 || var23 > 17)
            && (var23 < 21 || var23 > 25)
            && (var23 < 30 || var23 > 35)) {
            var0.add(var23);
         }
      }

      bST.put("The Hex ➜ Enchant Item", var0);
      bST.put("Enchant Item", var0);
      bST.put("The Hex ➜ Books", var0);
      bST.put("The Hex ➜ Modifiers", var0);
      bST.put("The Hex ➜ Reforges", var0);
      bST.put("The Hex ➜ Item Upgrades", var0);
      var0 = new HashSet();

      for (int var24 = 0; var24 <= 53; var24++) {
         if (var24 != 22 && var24 != 13 && var24 != 33 && var24 != 29 && var24 != 9 && var24 != 18 && var24 != 27) {
            var0.add(var24);
         }
      }

      bST.put("Drill Anvil", var0);
      var0.add(9);
      var0.add(18);
      var0.add(27);
      bST.put("Anvil", var0);
      bST.put("Reforge Anvil", var0);
      bST.put("Attribute Fusion", var0);
      var0 = new HashSet();

      for (int var25 = 0; var25 <= 53; var25++) {
         if ((var25 < 19 || var25 > 22)
            && (var25 < 28 || var25 > 31)
            && var25 != 15
            && var25 != 16
            && var25 != 24
            && var25 != 25
            && var25 != 33
            && var25 != 34
            && var25 != 42
            && var25 != 43) {
            var0.add(var25);
         }
      }

      bST.put("Stats Tuning", var0);
      var0 = new HashSet();

      for (int var26 = 0; var26 <= 53; var26++) {
         if (var26 != 40 && var26 != 51 && var26 != 52 && (var26 < 10 || var26 > 16) && (var26 < 19 || var26 > 25)) {
            var0.add(var26);
         }
      }

      bST.put("Salvage Items", var0);
      var0 = new HashSet();

      for (int var27 = 0; var27 <= 44; var27++) {
         if (var27 != 22 && var27 != 13) {
            var0.add(var27);
         }
      }

      bST.put("Pet Sitter", var0);
      bST.put("Offer Pets", var0);
      bST.put("Reforge Item", var0);
      bST.put("Rune Removal", var0);
      var0 = new HashSet();

      for (int var28 = 0; var28 <= 44; var28++) {
         if (var28 != 31 && var28 != 22 && var28 != 13) {
            var0.add(var28);
         }
      }

      bST.put("Upgrade Item", var0);
      bST.put("Convert to Dungeon Item", var0);
      bST.put("^Pets", ImmutableSet.of(0, 1, 2, 3, 4, 5, new Integer[]{6, 7, 8, 9, 18, 27, 36, 17, 26, 35, 44}));
      var0 = new HashSet();

      for (int var29 = 0; var29 <= 53; var29++) {
         if (var29 != 19 && var29 != 25 && var29 != 13 && var29 != 31) {
            var0.add(var29);
         }
      }

      bST.put("Runic Pedestal", var0);
      var0 = new HashSet();

      for (int var30 = 0; var30 <= 53; var30++) {
         if (var30 != 13 && (var30 < 28 || var30 > 34)) {
            var0.add(var30);
         }
      }

      bST.put("Gemstone Grinder", var0);
      var0 = new HashSet();

      for (int var31 = 0; var31 <= 53; var31++) {
         if (var31 != 52) {
            var0.add(var31);
         }
      }

      bST.put("Tablist Widgets", var0);
      var0 = new HashSet();

      for (int var32 = 0; var32 <= 53; var32++) {
         if (var32 != 52 && var32 != 4 && (var32 < 10 || var32 > 16) && (var32 < 19 || var32 > 25) && (var32 < 28 || var32 > 34) && (var32 < 37 || var32 > 43)) {
            var0.add(var32);
         }
      }

      bST.put("^Widgets", var0);
      var0 = new HashSet();

      for (int var33 = 0; var33 <= 53; var33++) {
         if (var33 != 30 && var33 != 31 && var33 != 32) {
            var0.add(var33);
         }
      }

      bST.put("Exp Sharing", var0);
   }
}
