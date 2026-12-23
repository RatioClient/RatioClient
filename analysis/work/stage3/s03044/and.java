package net.badlion.a;
import mc.*;

import java.util.Optional;
import java.util.function.Predicate;

public enum and {
   HARD_STONE(50, var0 -> (var0.alW().alL() || var0.alW().e(UX.MONSTER_EGG)) && var0.t("variant", "stone"), and::isHardstoneSpawningArea),
   PURE_COAL(600, var0 -> var0.alW().e(UX.COAL_BLOCK), and::isMithrilSpawningArea),
   PURE_IRON(600, var0 -> var0.alW().e(UX.IRON_BLOCK), and::isMithrilSpawningArea),
   PURE_GOLD(600, var0 -> var0.alW().e(UX.GOLD_BLOCK), and::isMithrilSpawningArea),
   PURE_LAPIS(600, var0 -> var0.alW().e(UX.LAPIS_BLOCK), and::isMithrilSpawningArea),
   PURE_REDSTONE(600, var0 -> var0.alW().e(UX.REDSTONE_BLOCK), and::isMithrilSpawningArea),
   PURE_EMERALD(600, var0 -> var0.alW().e(UX.EMERALD_BLOCK), and::isMithrilSpawningArea),
   PURE_DIAMOND(600, var0 -> var0.alW().e(UX.DIAMOND_BLOCK), and::isMithrilSpawningArea),
   MITHRIL_GREY(
      500,
      var0 -> var0.alW().e(UX.WOOL) && var0.amk() == XU.GRAY
         || var0.alW().e(UX.GRAY_WOOL)
         || (var0.alW().e(UX.STAINED_HARDENED_CLAY) || var0.alW().e(UX.TERRACOTTA)) && var0.amk() == XU.CYAN
         || var0.alW().e(UX.CYAN_TERRACOTTA),
      and::isMithrilSpawningArea
   ),
   MITHRIL_GREEN(800, var0 -> var0.alW().e(UX.PRISMARINE) || var0.alW().e(UX.PRISMARINE_BRICKS) || var0.alW().e(UX.DARK_PRISMARINE), and::isMithrilSpawningArea),
   MITHRIL_BLUE(1500, var0 -> var0.alW().e(UX.WOOL) && var0.amk() == XU.LIGHT_BLUE || var0.alW().e(UX.LIGHT_BLUE_WOOL), and::isMithrilSpawningArea),
   TITANIUM(2000, XX::amm, and::isMithrilSpawningArea),
   RUBY(2300, var0 -> var0.alW().aaZ() && var0.amk() == XU.RED, and::isNormalGemstoneSpawningArea),
   AMBER(3000, var0 -> var0.alW().aaZ() && var0.amk() == XU.ORANGE, and::isNormalGemstoneSpawningArea),
   AMETHYST(3000, var0 -> var0.alW().aaZ() && var0.amk() == XU.PURPLE, and::isNormalGemstoneSpawningArea),
   JADE(3000, var0 -> var0.alW().aaZ() && var0.amk() == XU.LIME, and::isNormalGemstoneSpawningArea),
   SAPPHIRE(3000, var0 -> var0.alW().aaZ() && var0.amk() == XU.LIGHT_BLUE, and::isNormalGemstoneSpawningArea),
   OPAL(3000, var0 -> var0.alW().aaZ() && var0.amk() == XU.WHITE, asw::isInNether),
   TOPAZ(3800, var0 -> var0.alW().aaZ() && var0.amk() == XU.YELLOW, and::isNormalGemstoneSpawningArea),
   JASPER(4800, var0 -> var0.alW().aaZ() && var0.amk() == XU.PINK, and::isNormalGemstoneSpawningArea),
   GLACITE(6000, var0 -> var0.alW().akQ(), and::isTunnelsArea),
   UMBER(
      5600,
      var0 -> var0.alW().e(UX.STAINED_HARDENED_CLAY) && var0.amk() == XU.BROWN || var0.alW().e(UX.HARDENED_CLAY) || var0.alW().e(UX.DOUBLE_STONE_SLAB2),
      and::isTunnelsArea
   ),
   TUNGSTEN(5600, var0 -> var0.alW().e(UX.MONSTER_EGG) && var0.t("variant", "cobblestone") || var0.alW().e(UX.CLAY), and::isTunnelsArea),
   ONYX(5200, var0 -> var0.alW().aaZ() && var0.amk() == XU.BLACK, and::isNormalGemstoneSpawningArea),
   AQUAMARINE(5200, var0 -> var0.alW().aaZ() && var0.amk() == XU.BLUE, and::isNormalGemstoneSpawningArea),
   CITRINE(5200, var0 -> var0.alW().aaZ() && var0.amk() == XU.BROWN, and::isNormalGemstoneSpawningArea),
   PERIDOT(5200, var0 -> var0.alW().aaZ() && var0.amk() == XU.GREEN, and::isNormalGemstoneSpawningArea),
   SULPHUR(500, var0 -> var0.alW().e(UX.SPONGE) || var0.alW().e(UX.WET_SPONGE), asw::isInNether);

   private final int blockStrength;
   private final Predicate<XX> isType;
   private final Predicate<asw> spawnsOnIsland;

   private and(int var3, Predicate<XX> var4) {
      this(var3, var4, var0 -> true);
   }

   private and(int var3, Predicate<XX> var4, Predicate<asw> var5) {
      this.blockStrength = var3;
      this.isType = var4;
      this.spawnsOnIsland = var5;
   }

   public int getBlockStrength() {
      return this.blockStrength;
   }

   public static Optional<and> getType(XX var0) {
      asw var1 = asw.getCurrentLocation();
      if (var1 == null) {
         return Optional.empty();
      } else {
         for (and var5 : values()) {
            if (var5.spawnsOnIsland.test(var1) && var5.isType.test(var0)) {
               return Optional.of(var5);
            }
         }

         return Optional.empty();
      }
   }

   private static boolean isMithrilSpawningArea(asw var0) {
      return var0.isDwarvenMines() || var0 == asw.GLACITE_MINESHAFT;
   }

   private static boolean isNormalGemstoneSpawningArea(asw var0) {
      return var0.isCrystalHollows() || var0.isGlaciteMineshaftsArea() || var0 == asw.GLACITE_MINESHAFT;
   }

   private static boolean isTunnelsArea(asw var0) {
      return var0.isGlaciteMineshaftsArea() || var0 == asw.GLACITE_MINESHAFT;
   }

   private static boolean isHardstoneSpawningArea(asw var0) {
      return var0.isCrystalHollows() || var0.isGlaciteMineshaftsArea() || var0 == asw.GLACITE_MINESHAFT;
   }
}
