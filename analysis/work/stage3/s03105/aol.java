package net.badlion.a;
import mc.*;

public class aol {
   private final int capacity;
   private final long[] bDV;
   private final int[] data;

   public aol(int var1) {
      this.capacity = var1;
      this.bDV = new long[var1];
      this.data = new int[var1];
   }

   public void d(long var1, int var3) {
      int var4 = (Long.hashCode(var1) % this.capacity + this.capacity) % this.capacity;
      this.bDV[var4] = var1;
      this.data[var4] = var3;
   }

   public int get(long var1) {
      int var3 = (Long.hashCode(var1) % this.capacity + this.capacity) % this.capacity;
      return this.bDV[var3] == var1 ? this.data[var3] : Integer.MIN_VALUE;
   }
}
