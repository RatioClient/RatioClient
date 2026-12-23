package net.badlion.a;
import mc.*;

import java.util.function.Supplier;

public final class akb {
   public static final Supplier<Boolean> bqA = () -> db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().isEnabled();
   public static final Supplier<Boolean> bqB = asw::isOnSkyblock;
   public static final Supplier<Boolean> bqC = asw::isInDungeon;
   public static final Supplier<Boolean> bqD = asw::isInTheRift;
   public static final Supplier<Boolean> bqE = () -> db.minecraft.kA() != null;
   public static final Supplier<Boolean> bqF = () -> db.minecraft.UP() != null;
   public static final Supplier<Boolean> bqG = () -> db.minecraft.Vt();
   public static final Supplier<Boolean> bqH = () -> !db.minecraft.Vt();
   public static final Supplier<Boolean> bqI = () -> {
      aKv var0 = db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector();
      aKv.b var1 = var0.bEb();
      return var1 != null && var1.beL() != null && var1.bEk() != null && var1.bEk().equalsIgnoreCase("bedwars");
   };
}
