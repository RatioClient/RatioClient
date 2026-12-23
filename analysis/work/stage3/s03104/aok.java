package net.badlion.a;
import mc.*;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class aok {
   public static final int WIDTH = 7;
   public static final int HEIGHT = 6;
   private static final long bDQ = bw(7, 6);
   private static final long bDR = bDQ * 63L;
   public long bDS;
   public long bDT;
   public int bDU = 0;

   public void clear() {
      this.bDS = 0L;
      this.bDT = 0L;
      this.bDU = 0;
   }

   public void e(aok var1) {
      this.bDS = var1.bDS;
      this.bDT = var1.bDT;
      this.bDU = var1.bDU;
   }

   public boolean gg(int var1) {
      return (this.bDT & gj(var1)) == 0L;
   }

   public void gh(int var1) {
      this.bDS = this.bDS ^ this.bDT;
      this.bDT = this.bDT | this.bDT + gk(var1);
      this.bDU++;
   }

   public void aRh() {
      this.bDS = this.bDS ^ this.bDT;
   }

   public boolean gi(int var1) {
      return T(this.bDS | this.bDT + gk(var1) & gl(var1));
   }

   public long aRi() {
      return this.bDS + this.bDT;
   }

   public int aRj() {
      return this.bDU;
   }

   public boolean aRk() {
      return this.bDU == 42;
   }

   public boolean aRl() {
      return (this.aRo() & this.aRm()) != 0L;
   }

   private long aRm() {
      return this.bDT + bDQ & bDR;
   }

   public long aRn() {
      long var1 = this.bDT + bDQ & bDR;
      long var3 = this.aRp();
      long var5 = var1 & var3;
      if (var5 != 0L) {
         if ((var5 & var5 - 1L) != 0L) {
            return 0L;
         }

         var1 = var5;
      }

      return var1 & ~(var3 >> 1);
   }

   private long aRo() {
      return d(this.bDS, this.bDT);
   }

   private long aRp() {
      return d(this.bDS ^ this.bDT, this.bDT);
   }

   public int S(long var1) {
      return Long.bitCount(d(this.bDS | var1, this.bDT));
   }

   public static boolean T(long var0) {
      return U(var0) || V(var0) || W(var0) || X(var0);
   }

   private static boolean U(long var0) {
      long var2 = var0 & var0 >> 7;
      return (var2 & var2 >> 14) != 0L;
   }

   private static boolean V(long var0) {
      long var2 = var0 & var0 >> 1;
      return (var2 & var2 >> 2) != 0L;
   }

   private static boolean W(long var0) {
      long var2 = var0 & var0 >> 6;
      return (var2 & var2 >> 12) != 0L;
   }

   private static boolean X(long var0) {
      long var2 = var0 & var0 >> 8;
      return (var2 & var2 >> 16) != 0L;
   }

   private static long gj(int var0) {
      return 32L << var0 * 7;
   }

   private static long gk(int var0) {
      return 1L << var0 * 7;
   }

   public static long gl(int var0) {
      return 63L << var0 * 7;
   }

   private static long bw(int var0, int var1) {
      return var0 == 0 ? 0L : bw(var0 - 1, var1) | 1L << (var0 - 1) * (var1 + 1);
   }

   private static long d(long var0, long var2) {
      return (Y(var0) | Z(var0) | aa(var0) | ab(var0)) & (bDR ^ var2);
   }

   private static long Y(long var0) {
      long var2 = var0 << 7 & var0 << 14;
      long var4 = var2 & var0 << 21;
      var4 |= var2 & var0 >> 7;
      var2 = var0 >> 7 & var0 >> 14;
      var4 |= var2 & var0 << 7;
      return var4 | var2 & var0 >> 21;
   }

   private static long Z(long var0) {
      return var0 << 1 & var0 << 2 & var0 << 3;
   }

   private static long aa(long var0) {
      long var2 = var0 << 8 & var0 << 16;
      long var4 = var2 & var0 << 24;
      var4 |= var2 & var0 >> 8;
      var2 = var0 >> 8 & var0 >> 16;
      var4 |= var2 & var0 << 8;
      return var4 | var2 & var0 >> 24;
   }

   private static long ab(long var0) {
      long var2 = var0 << 6 & var0 << 12;
      long var4 = var2 & var0 << 18;
      var4 |= var2 & var0 >> 6;
      var2 = var0 >> 6 & var0 >> 12;
      var4 |= var2 & var0 << 6;
      return var4 | var2 & var0 >> 18;
   }

   public static Set<aok> gm(int var0) {
      return b(new aok(), var0);
   }

   private static Set<aok> b(aok var0, int var1) {
      long var2 = var0.aRn();
      if (var2 == 0L) {
         return null;
      } else {
         HashSet var4 = new HashSet();
         aok var5 = new aok();

         for (int var6 = 0; var6 < 7; var6++) {
            if ((var2 & gl(var6)) != 0L) {
               if (var1 == 1) {
                  aok var7 = new aok();
                  var7.e(var0);
                  var7.gh(var6);
                  var4.add(var7);
               } else {
                  var5.e(var0);
                  var5.gh(var6);
                  Set var8 = b(var5, var1 - 1);
                  if (var8 != null) {
                     var4.addAll(var8);
                  }
               }
            }
         }

         return var4;
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 != null && this.getClass() == var1.getClass()) {
         aok var2 = (aok)var1;
         return this.bDS == var2.bDS && this.bDT == var2.bDT && this.bDU == var2.bDU;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.bDS, this.bDT, this.bDU);
   }
}
