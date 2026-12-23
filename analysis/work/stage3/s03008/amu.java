package net.badlion.a;
import mc.*;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public enum amu {
   NONE(0, 0, 0),
   ANY(0, 0, 0, UX.IRON_BARS),
   GOLD_EFF5(5, 6, 6, UX.STAINED_HARDENED_CLAY),
   GOLD_EFF6(6, 6, 7, UX.STONE, UX.STONEBRICK, UX.STONE_BRICK_STAIRS),
   GOLD_EFF7(
      7,
      8,
      8,
      UX.STONE_SLAB,
      UX.DOUBLE_STONE_SLAB,
      UX.STONE_SLAB2,
      UX.DOUBLE_STONE_SLAB2,
      UX.STONE_STAIRS,
      UX.COBBLESTONE,
      UX.MOSSY_COBBLESTONE,
      UX.COBBLESTONE_WALL,
      UX.CAULDRON
   ),
   GOLD_EFF9(9, 9, 10, UX.HOPPER),
   DIA_EFF9(999, 9, 999, UX.GOLD_BLOCK, UX.LAPIS_BLOCK);

   private final int goldEff;
   private final int diaEff;
   private final int woodEff;
   private final Set<UX> breakableBlocks;

   private amu(int var3, int var4, int var5, UX... var6) {
      this.goldEff = var3;
      this.diaEff = var4;
      this.woodEff = var5;
      this.breakableBlocks = new HashSet<>(Arrays.asList(var6));
   }

   public static amu from(UX var0) {
      for (amu var4 : values()) {
         if (var4.breakableBlocks.contains(var0)) {
            return var4;
         }
      }

      return NONE;
   }

   public static amu from(Vg var0) {
      if (!var0.isEmpty() && var0.kC().aah()) {
         String var1 = var0.kC().aaw();
         if (var1 == null) {
            return ANY;
         } else {
            boolean var2 = var1.equals("GOLD");
            boolean var3 = var1.equals("DIAMOND") || var1.equals("EMERALD");
            boolean var4 = var1.equals("WOOD");
            int var5 = var0.b(UY.EFFICIENCY);
            amu var6 = ANY;

            for (amu var10 : values()) {
               int var11 = 999;
               if (var2) {
                  var11 = var10.goldEff;
               } else if (var3) {
                  var11 = var10.diaEff;
               } else if (var4) {
                  var11 = var10.woodEff;
               }

               if (var5 >= var11) {
                  var6 = var10;
               }
            }

            return var6;
         }
      } else {
         return NONE;
      }
   }

   public String getFullDisplayString() {
      if (this == NONE) {
         return WY.WHITE + "None";
      } else if (this == ANY) {
         return WY.GREEN + "Any";
      } else {
         return this == DIA_EFF9
            ? WY.YELLOW + "Diamond Eff 9"
            : WY.YELLOW
               + "Gold Eff "
               + this.goldEff
               + " "
               + WY.GRAY
               + "OR"
               + WY.YELLOW
               + " Diamond Eff "
               + this.diaEff
               + " "
               + WY.GRAY
               + "OR"
               + WY.YELLOW
               + " Wood Eff "
               + this.woodEff;
      }
   }
}
