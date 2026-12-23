package net.badlion.a;
import mc.*;

import com.google.common.collect.ImmutableSet;
import java.util.Set;

public class amt {
   private static final Set<UX> bxw = ImmutableSet.of(
      UX.COPPER_BLOCK,
      UX.COPPER_ORE,
      UX.RAW_COPPER_BLOCK,
      UX.CUT_COPPER,
      UX.CUT_COPPER_SLAB,
      UX.CUT_COPPER_STAIRS,
      new UX[]{UX.IRON_BLOCK, UX.IRON_ORE, UX.RAW_IRON_BLOCK, UX.LAPIS_BLOCK, UX.LAPIS_ORE, UX.LIGHTNING_ROD}
   );
   private static final Set<UX> bxx = ImmutableSet.of(
      UX.DIAMOND_ORE, UX.DIAMOND_BLOCK, UX.EMERALD_BLOCK, UX.EMERALD_ORE, UX.GOLD_BLOCK, UX.GOLD_ORE, new UX[]{UX.RAW_GOLD_BLOCK, UX.REDSTONE_ORE}
   );
   private static final Set<UX> bxy = ImmutableSet.of(UX.ANCIENT_DEBRIS, UX.NETHERITE_BLOCK, UX.CRYING_OBSIDIAN, UX.OBSIDIAN, UX.RESPAWN_ANCHOR);

   public static int f(UX var0) {
      if (bxy.contains(var0)) {
         return 3;
      } else if (bxx.contains(var0)) {
         return 2;
      } else {
         return bxw.contains(var0) ? 1 : 0;
      }
   }
}
