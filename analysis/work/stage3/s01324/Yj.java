package net.badlion.a;
import mc.*;

public enum Yj {
   PICKUP,
   QUICK_MOVE,
   SWAP,
   CLONE,
   THROW,
   QUICK_CRAFT,
   PICKUP_ALL;

   private static final Yj[] VALUES = values();

   public static Yj fromMinecraftEnum(Enum<?> var0) {
      return fromMinecraftIndex(var0.ordinal());
   }

   public static Yj fromMinecraftIndex(int var0) {
      return var0 >= 0 && var0 < VALUES.length ? VALUES[var0] : null;
   }
}
