package net.badlion.a;
import mc.*;

import java.nio.FloatBuffer;

public abstract class aKo<T> implements aKu<T> {
   private final int length;
   private final int step;
   private final int offset;
   private final FloatBuffer cGl;
   private int i = 0;

   public aKo(int var1, int var2, int var3, FloatBuffer var4) {
      this.length = var1;
      this.step = var2;
      this.offset = var3;
      this.cGl = var4;
   }

   @Override
   public void V(T var1) {
      this.a((T)var1, this.i * this.step + this.offset, this.cGl);
      this.i++;
   }

   public abstract void a(T var1, int var2, FloatBuffer var3);

   @Override
   public boolean hasNext() {
      return this.i < this.length;
   }
}
