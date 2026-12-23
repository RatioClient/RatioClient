package net.badlion.a;
import mc.*;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public enum akj {
   FREE(0, null),
   THREE(1, new int[]{1, 1, 1, 0, 0, 0, 0, 0, 0}),
   FIVE(2, new int[]{1, 1, 1, 1, 1, 0, 0, 0, 0}),
   SIX(3, new int[]{1, 1, 1, 1, 1, 1, 0, 0, 0});

   public static final WJ ICONS = db.jd.n("skyblockaddons", "craftingpatterns.png");
   public static final String CRAFTING_TABLE_DISPLAY_NAME = "Craft Item";
   public static final int CRAFTING_RESULT_INDEX = 24;
   public static final List<Integer> CRAFTING_GRID_SLOTS = Arrays.asList(10, 11, 12, 19, 20, 21, 28, 29, 30);
   private final int index;
   private final int[] pattern;

   private akj(int var3, int[] var4) {
      this.index = var3;
      this.pattern = var4;
   }

   public int getIndex() {
      return this.index;
   }

   public int[] getPattern() {
      return this.pattern;
   }

   public boolean isSlotInPattern(int var1) {
      return var1 >= 0 && var1 <= 8 && this.pattern[var1] == 1;
   }

   public akk checkAgainstGrid(Vg[] var1) {
      if (var1 != null && var1.length >= 9) {
         boolean var2 = true;
         boolean var3 = true;
         byte var4 = 0;
         HashMap var5 = new HashMap();

         for (int var6 = 0; var6 < this.pattern.length; var6++) {
            Vg var7 = var1[var6];
            boolean var8 = !var7.isEmpty();
            boolean var9 = this.isSlotInPattern(var6);
            if (var9 && !var8) {
               var2 = false;
               var3 = false;
            } else if (!var9 && var8) {
               var3 = false;
            }

            if (var9) {
               if (var8) {
                  if (!var5.containsKey(var7.getDisplayName())) {
                     var5.put(var7.getDisplayName(), new amR(var7.getDisplayName(), null, 0));
                  }

                  amR var10 = (amR)var5.get(var7.getDisplayName());
                  var10.add(var7.getMaxStackSize() - var7.getStackSize());
               } else {
                  var4 += 64;
               }
            }
         }

         return new akk(var2, var3, var4, var5);
      } else {
         throw new IllegalArgumentException("grid cannot be null or smaller than 9.");
      }
   }

   public static int slotToCraftingGridIndex(int var0) {
      return CRAFTING_GRID_SLOTS.indexOf(var0);
   }

   public static int craftingGridIndexToSlot(int var0) {
      if (var0 >= 0 && var0 <= 8) {
         return CRAFTING_GRID_SLOTS.get(var0);
      } else {
         throw new IndexOutOfBoundsException("Crafting Grid index must be between 0 and 8");
      }
   }
}
