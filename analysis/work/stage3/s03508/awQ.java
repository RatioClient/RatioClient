package net.badlion.a;
import mc.*;

public enum awQ {
   ALL("All"),
   SINGLE_LAYER("Layers"),
   ALL_BELOW("All below");

   public final String name;

   public abstract boolean shouldUseLayer(awP var1, int var2);

   private awQ(String var3) {
      this.name = var3;
   }

   public static awQ next(awQ var0) {
      awQ[] var1 = values();
      return var1[(var0.ordinal() + 1) % var1.length];
   }
}
