package net.badlion.a;
import mc.*;

public abstract class aKd<V, I> {
   public V a(aJW<I> var1) {
      this.reset();
      int var2 = var1.Uz().size();

      for (int var3 = 0; var3 < var2; var3++) {
         this.a(var1, var3);
      }

      return this.getResult();
   }

   protected abstract void reset();

   protected abstract void a(aJW<I> var1, int var2);

   protected abstract V getResult();
}
