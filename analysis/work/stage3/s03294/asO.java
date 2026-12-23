package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.stream.Collectors;
import org.jetbrains.annotations.NotNull;

public class asO {
   public static asO.b b(Vg var0, int var1) {
      int var2 = var0.kC().k(var0);
      if (var2 <= 0) {
         return new asO.b();
      } else {
         asO.b var3 = new asO.b();

         for (int var4 = 0; var4 < var2 / 4; var4++) {
            for (float var5 = 1.7F; var5 < 2.3F; var5 += 0.1F) {
               int var6 = Math.round(1 + var1 + var4 * var5);
               List var7 = b(var6, var0);
               a(var7, var6, 1.0F / var7.size(), var3);
            }
         }

         return var3;
      }
   }

   private static void a(List<asO.a> var0, int var1, float var2, asO.b var3) {
      if (!var0.isEmpty()) {
         for (asO.a var5 : var0) {
            List var6 = var0.stream().filter(var1x -> var1x != var5).filter(var1x -> var5.bXO.a(var1x.bXO)).collect(Collectors.toList());
            var3.a(var5, var2);
            a(var6, var1 / 2, var2 / 50.0F, var3);
         }
      }
   }

   private static List<asO.a> b(int var0, Vg var1) {
      return db.minecraft.a(var0, var1, false);
   }

   public static class a implements Comparable<asO.a> {
      private final Vb bXO;
      private final int level;

      public a(Vb var1, int var2) {
         this.bXO = var1;
         this.level = var2;
      }

      public Vb bbo() {
         return this.bXO;
      }

      public int getLevel() {
         return this.level;
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            asO.a var2 = (asO.a)var1;
            return this.level == var2.level && this.bXO.ZX() == var2.bXO.ZX();
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return Objects.hash(this.bXO.ZX(), this.level);
      }

      public int a(@NotNull asO.a var1) {
         int var2 = Integer.compare(this.bXO.ZX(), var1.bXO.ZX());
         return var2 != 0 ? var2 : Integer.compare(this.level, var1.level);
      }
   }

   public static class b {
      private final HashMap<asO.a, Float> bXP = new HashMap<>();

      public void a(asO.a var1, float var2) {
         this.bXP.compute(var1, (var1x, var2x) -> var2x == null ? var2 : var2x + var2);
      }

      public SortedMap<asO.a, Float> bbp() {
         return new TreeMap<>(this.bXP);
      }
   }
}
