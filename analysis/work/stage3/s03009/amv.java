package net.badlion.a;
import mc.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public enum amv {
   WOOD(2, 0, "WOOD"),
   STONE(4, 1, "STONE"),
   IRON(6, 2, "IRON"),
   GOLD(12, 0, "GOLD"),
   DIAMOND(8, 3, "DIAMOND", "EMERALD");

   private final int miningSpeedMulti;
   private final int miningLevel;
   private final List<String> toolMaterial;

   private amv(int var3, int var4, String... var5) {
      this.miningSpeedMulti = var3;
      this.miningLevel = var4;
      this.toolMaterial = Arrays.asList(var5);
   }

   public static Optional<amv> of(Ve var0) {
      String var1 = var0.aaw();
      return Arrays.stream(values()).filter(var1x -> var1x.toolMaterial.contains(var1)).findFirst();
   }

   public int getMiningSpeedMulti() {
      return this.miningSpeedMulti;
   }

   public int getMiningLevel() {
      return this.miningLevel;
   }
}
