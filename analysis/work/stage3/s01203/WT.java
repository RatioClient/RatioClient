package net.badlion.a;
import mc.*;

public class WT {
   public final int aNq;
   public final int aNr;

   public WT(int var1, int var2) {
      this.aNq = var1;
      this.aNr = var2;
   }

   public static long bc(int var0, int var1) {
      return var0 & 4294967295L | (var1 & 4294967295L) << 32;
   }

   @Override
   public int hashCode() {
      int var1 = 1664525 * this.aNq + 1013904223;
      int var2 = 1664525 * (this.aNr ^ -559038737) + 1013904223;
      return var1 ^ var2;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof WT)) {
         return false;
      } else {
         WT var2 = (WT)var1;
         return this.aNq == var2.aNq && this.aNr == var2.aNr;
      }
   }

   public int aiH() {
      return (this.aNq << 4) + 8;
   }

   public int aiI() {
      return (this.aNr << 4) + 8;
   }

   public int aiJ() {
      return this.aNq << 4;
   }

   public int aiK() {
      return this.aNr << 4;
   }

   public int aiL() {
      return (this.aNq << 4) + 15;
   }

   public int aiM() {
      return (this.aNr << 4) + 15;
   }
}
