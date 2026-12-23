package net.badlion.a;
import mc.*;



public enum awQ {
   ALL("All") {
      @Override
      public boolean shouldUseLayer(awP var1, int var2) {
         return true;
      }
   },
   SINGLE_LAYER("Layers") {
      @Override
      public boolean shouldUseLayer(awP var1, int var2) {
         return var2 == var1.el();
      }
   },
   ALL_BELOW("All") {
      @Override
      public boolean shouldUseLayer(awP var1, int var2) {
         return var2 <= var1.el();
      }
   };

   public final String name;

   private awQ(String var3) {
      this.name = var3;
   }

   public abstract boolean shouldUseLayer(awP var1, int var2);

   public static awQ next(awQ var0) {
      awQ[] var1 = values();
      return var1[(var0.ordinal() + 1) % var1.length];
   }
}
