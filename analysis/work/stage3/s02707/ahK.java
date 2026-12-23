package net.badlion.a;
import mc.*;

public abstract class ahK<T> implements ahN<T> {
   private final ahL<T> bfg;
   private final boolean bfN;
   private final double bfO;

   public ahK(ahL<T> var1, boolean var2) {
      this(var1, var2, Double.NaN);
   }

   public ahK(ahL<T> var1, boolean var2, double var3) {
      this.bfg = var1;
      this.bfN = var2;
      this.bfO = var3;
   }

   @Override
   public ahL<T> aBv() {
      return this.bfg;
   }

   @Override
   public boolean aBw() {
      return this.bfN;
   }

   @Override
   public double aBx() {
      return this.bfO;
   }
}
