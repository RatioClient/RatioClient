package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.NotNull;

public class adQ implements Comparable<adQ> {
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

   public int d(@NotNull adQ var1) {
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
      return this == var1 || var1 != null && this.getClass() == var1.getClass() && this.d((adQ)var1) == 0;
   }

   @Override
   public String toString() {
      return this.get();
   }
}
