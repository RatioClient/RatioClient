package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.NotNull;

public class adQ implements Comparable<adQ> {
   public int d(adQ var0) {
      String[] var1 = this.get().split("\\.");
      String[] var2 = var0.get().split("\\.");
      int var3 = Math.max(var1.length, var2.length);

      for (int var4 = 0; var4 < var3; ++var4) {
         int var5 = var4 < var1.length ? Integer.parseInt(var1[var4]) : 0;
         int var6 = var4 < var2.length ? Integer.parseInt(var2[var4]) : 0;
         if (var5 < var6) {
            return -1;
         }

         if (var5 > var6) {
            return 1;
         }
      }

      return 0;
   }


   @aBP
   private final String version;

   public adQ(String var1) {
      if (var1 == null) {
         throw new IllegalArgumentException("Version can not be null");
      } else if (!var1.matches("[0-9]+(\\.[0-9]+)*")) {
         throw new IllegalArgumentException("Invalid version format");
      } else {
         this.version = var1;
      }
   }

   public final String get() {
      return this.version;
   }

   public int compareTo(@NotNull adQ var1) {
      String[] var2 = this.get().split("\\.");
      String[] var3 = var1.get().split("\\.");
      int var4 = Math.max(var2.length, var3.length);

      for (int var5 = 0; var5 < var4; var5++) {
         int var6 = var5 < var2.length ? Integer.parseInt(var2[var5]) : 0;
         int var7 = var5 < var3.length ? Integer.parseInt(var3[var5]) : 0;
         if (var6 < var7) {
            return -1;
         }

         if (var6 > var7) {
            return 1;
         }
      }

      return 0;
   }

   @Override
   public boolean equals(Object var1) {
      return this == var1 || var1 != null && this.getClass() == var1.getClass() && this.compareTo((adQ)var1) == 0;
   }

   @Override
   public String toString() {
      return this.get();
   }
}
