package net.badlion.a;
import mc.*;


import java.util.List;

public abstract class aJX<T extends aKh<?, ?>, I> {
   private final aKg<T> cKh;
   private final aKa<T> cKi;

   public aJX(aKg<T> var1, aKa<T> var2) {
      this.cKh = var1;
      this.cKi = var2;
   }

   public aJW<I> mK(String var1) throws aKb, aKi, aJY {
      List var2 = this.cKh.mI(var1);
      aKc var3 = this.cKi.aQ(var2);
      return new aJW<>(this.a(var3));
   }

   protected abstract List<I> a(aKc<T> var1) throws aJY;
}
