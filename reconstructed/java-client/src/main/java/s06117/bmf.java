package mc;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

public class bmf {
   private final int a;
   public final Set<bmf.a> b = Sets.newHashSetWithExpectedSize(256);
   private final List<bmf.b> c = Lists.newArrayListWithCapacity(256);
   private int d;
   private int e;
   private final int f;
   private final int g;
   private final boolean h;
   private final int i;

   public bmf(int var1, int var2, boolean var3, int var4, int var5) {
      this.a = var5;
      this.f = var1;
      this.g = var2;
      this.h = var3;
      this.i = var4;
   }

   public int a() {
      return this.d;
   }

   public int b() {
      return this.e;
   }

   public void a(bmi var1) {
      bmf.a var2 = new bmf.a(var1, this.a);
      if (this.i > 0) {
         var2.a(this.i);
      }

      this.b.add(var2);
   }

   public void c() {
      bmf.a[] var1 = this.b.toArray(new bmf.a[this.b.size()]);
      Arrays.sort(var1);

      for (bmf.a var5 : var1) {
         if (!this.a(var5)) {
            String var6 = String.format("Unable to fit: %s - size: %dx%d - Maybe try a lowerresolution resourcepack?", var5.a().i(), var5.a().c(), var5.a().d());
            throw new bmg(var5, var6);
         }
      }

      if (this.h) {
         this.d = ns.b(this.d);
         this.e = ns.b(this.e);
      }
   }

   public List<bmi> d() {
      ArrayList var1 = Lists.newArrayList();

      for (bmf.b var3 : this.c) {
         var3.a(var1);
      }

      ArrayList var7 = Lists.newArrayList();

      for (bmf.b var4 : (Iterable<b>)(var1)) {
         bmf.a var5 = var4.a();
         bmi var6 = var5.a();
         var6.a(this.d, this.e, var4.b(), var4.c(), var5.e());
         var7.add(var6);
      }

      return var7;
   }

   private static int b(int var0, int var1) {
      return (var0 >> var1) + ((var0 & (1 << var1) - 1) == 0 ? 0 : 1) << var1;
   }

   private boolean a(bmf.a var1) {
      for (int var2 = 0; var2 < this.c.size(); var2++) {
         if (this.c.get(var2).a(var1)) {
            return true;
         }

         var1.d();
         if (this.c.get(var2).a(var1)) {
            return true;
         }

         var1.d();
      }

      return this.b(var1);
   }

   private boolean b(bmf.a var1) {
      int var2 = Math.min(var1.b(), var1.c());
      boolean var3 = this.d == 0 && this.e == 0;
      boolean var4;
      if (this.h) {
         int var5 = ns.b(this.d);
         int var6 = ns.b(this.e);
         int var7 = ns.b(this.d + var2);
         int var8 = ns.b(this.e + var2);
         boolean var9 = var7 <= this.f;
         boolean var10 = var8 <= this.g;
         if (!var9 && !var10) {
            return false;
         }

         boolean var11 = var5 != var7;
         boolean var12 = var6 != var8;
         if (var11 ^ var12) {
            var4 = !var11;
         } else {
            var4 = var9 && var5 <= var6;
         }
      } else {
         boolean var13 = this.d + var2 <= this.f;
         boolean var15 = this.e + var2 <= this.g;
         if (!var13 && !var15) {
            return false;
         }

         var4 = var13 && (var3 || this.d <= this.e);
      }

      int var14 = Math.max(var1.b(), var1.c());
      if (ns.b((var4 ? this.e : this.d) + var14) > (var4 ? this.g : this.f)) {
         return false;
      } else {
         bmf.b var16;
         if (var4) {
            if (var1.b() > var1.c()) {
               var1.d();
            }

            if (this.e == 0) {
               this.e = var1.c();
            }

            var16 = new bmf.b(this.d, 0, var1.b(), this.e);
            this.d = this.d + var1.b();
         } else {
            var16 = new bmf.b(0, this.e, this.d, var1.c());
            this.e = this.e + var1.c();
         }

         var16.a(var1);
         this.c.add(var16);
         return true;
      }
   }

   public static class a implements Comparable<bmf.a> {
      private final bmi a;
      private final int b;
      private final int c;
      private final int d;
      private boolean e;
      private float f = 1.0F;

      public a(bmi var1, int var2) {
         this.a = var1;
         this.b = var1.c();
         this.c = var1.d();
         this.d = var2;
         this.e = bmf.b(this.c, var2) > bmf.b(this.b, var2);
      }

      public bmi a() {
         return this.a;
      }

      public int b() {
         return this.e ? bmf.b((int)(this.c * this.f), this.d) : bmf.b((int)(this.b * this.f), this.d);
      }

      public int c() {
         return this.e ? bmf.b((int)(this.b * this.f), this.d) : bmf.b((int)(this.c * this.f), this.d);
      }

      public void d() {
         this.e = !this.e;
      }

      public boolean e() {
         return this.e;
      }

      public void a(int var1) {
         if (this.b > var1 && this.c > var1) {
            this.f = (float)var1 / Math.min(this.b, this.c);
         }
      }

      @Override
      public String toString() {
         return "Holder{width=" + this.b + ", height=" + this.c + '}';
      }

      public int a(bmf.a var1) {
         int var2;
         if (this.c() == var1.c()) {
            if (this.b() == var1.b()) {
               if (this.a.i() == null) {
                  return var1.a.i() == null ? 0 : -1;
               }

               return this.a.i().compareTo(var1.a.i());
            }

            var2 = this.b() < var1.b() ? 1 : -1;
         } else {
            var2 = this.c() < var1.c() ? 1 : -1;
         }

         return var2;
      }

      @Override
      public int compareTo(bmf.a var1) {
         return this.a(var1);
      }
   }

   public static class b {
      private final int a;
      private final int b;
      private final int c;
      private final int d;
      private List<bmf.b> e;
      private bmf.a f;

      public b(int var1, int var2, int var3, int var4) {
         this.a = var1;
         this.b = var2;
         this.c = var3;
         this.d = var4;
      }

      public bmf.a a() {
         return this.f;
      }

      public int b() {
         return this.a;
      }

      public int c() {
         return this.b;
      }

      public boolean a(bmf.a var1) {
         int var2 = var1.b();
         int var3 = var1.c();
         ArrayDeque var4 = new ArrayDeque();
         var4.push(this);

         bmf.b var5;
         while ((var5 = (bmf.b)var4.poll()) != null) {
            if (var5.f == null && var2 <= var5.c && var3 <= var5.d) {
               if (var2 == var5.c && var3 == var5.d) {
                  var5.f = var1;
                  return true;
               }

               if (var5.e == null) {
                  var5.e = Lists.newArrayListWithCapacity(1);
                  var5.e.add(new bmf.b(var5.a, var5.b, var2, var3));
                  int var6 = var5.c - var2;
                  int var7 = var5.d - var3;
                  if (var7 > 0 && var6 > 0) {
                     int var8 = Math.max(var5.d, var6);
                     int var9 = Math.max(var5.c, var7);
                     if (var8 >= var9) {
                        var5.e.add(new bmf.b(var5.a, var5.b + var3, var2, var7));
                        var5.e.add(new bmf.b(var5.a + var2, var5.b, var6, var5.d));
                     } else {
                        var5.e.add(new bmf.b(var5.a + var2, var5.b, var6, var3));
                        var5.e.add(new bmf.b(var5.a, var5.b + var3, var5.c, var7));
                     }
                  } else if (var6 == 0) {
                     var5.e.add(new bmf.b(var5.a, var5.b + var3, var2, var7));
                  } else if (var7 == 0) {
                     var5.e.add(new bmf.b(var5.a + var2, var5.b, var6, var3));
                  }
               }

               var4.addAll(var5.e);
            }
         }

         return false;
      }

      public void a(List<bmf.b> var1) {
         if (this.f != null) {
            var1.add(this);
         } else if (this.e != null) {
            for (bmf.b var3 : this.e) {
               var3.a(var1);
            }
         }
      }

      @Override
      public String toString() {
         return "Slot{originX="
            + this.a
            + ", originY="
            + this.b
            + ", width="
            + this.c
            + ", height="
            + this.d
            + ", texture="
            + this.f
            + ", subSlots="
            + this.e
            + '}';
      }
   }
}
