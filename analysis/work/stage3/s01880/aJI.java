package net.badlion.a;
import mc.*;

import java.nio.FloatBuffer;

public final class aJI extends aJx<FloatBuffer> {
   public aJI(FloatBuffer var1, float[] var2, int var3, int var4) {
      super(var1, var2, var3, var4);
   }

   public aJI(FloatBuffer var1, float[] var2, int var3) {
      super(var1, var2, var3);
   }

   public aJI(FloatBuffer var1, float[] var2) {
      super(var1, var2);
   }

   public aJI(FloatBuffer var1, int var2) {
      super(var1, var2);
   }

   @Override
   protected void b(float[] var1, int var2, int var3) {
      this.cJN.put(var1, var2, var3);
   }
}
