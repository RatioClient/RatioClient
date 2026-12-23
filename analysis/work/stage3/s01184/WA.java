package net.badlion.a;
import mc.*;

public enum WA {
   INTEGER,
   HEARTS;

   public <T extends Enum<T>> T toMinecraftEnum(T[] var1) {
      return (T)(this.ordinal() == 0 ? var1[0] : var1[1]);
   }

   public static WA fromMinecraftEnum(Enum<?> var0) {
      return var0.ordinal() == 0 ? INTEGER : HEARTS;
   }
}
