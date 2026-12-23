package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.TreeMap;

public class Mp {
   private final TreeMap<Long, List<Mp.a>> awh = new TreeMap<>(Comparator.reverseOrder());
   private final TreeMap<Long, Mp.a> awi = new TreeMap<>();
   private final TreeMap<Long, Mp.a> awj = new TreeMap<>();
   private long size;

   public Mp(long var1) {
      this.size = var1;
      Mp.a var3 = new Mp.a(0L, var1);
      this.a(var3);
   }

   public long l(long var1) {
      Mp.a var3 = this.m(var1);
      if (var3 == null) {
         return -1L;
      } else if (var3.size == var1) {
         this.awi.put(var3.ath, var3);
         return var3.ath;
      } else {
         Mp.a var4 = new Mp.a(var3.ath, var1);
         Mp.a var5 = new Mp.a(var3.ath + var1, var3.size - var1);
         this.a(var5);
         this.awi.put(var4.ath, var4);
         return var4.ath;
      }
   }

   public void free(long var1) {
      Mp.a var3 = this.awi.remove(var1);
      Long var4 = this.awj.floorKey(var1);
      Mp.a var5 = var4 != null ? this.awj.get(var4) : null;
      if (var5 != null) {
         long var6 = var5.ath + var5.size;
         if (var6 != var1) {
            var5 = null;
         }
      }

      Mp.a var9 = this.awj.get(var3.ath + var3.size);
      if (var5 != null) {
         this.b(var5);
         long var7 = var3.size + var5.size;
         if (var9 != null) {
            var7 += var9.size;
            this.b(var9);
         }

         this.a(new Mp.a(var5.ath, var7));
      } else if (var9 != null) {
         this.b(var9);
         long var10 = var9.size + var3.size;
         this.a(new Mp.a(var3.ath, var10));
      } else {
         this.a(var3);
      }
   }

   private void a(Mp.a var1) {
      this.awj.put(var1.ath, var1);
      this.awh.computeIfAbsent(var1.size, var0 -> new ArrayList<>()).add(var1);
   }

   private Mp.a m(long var1) {
      Long var3 = this.awh.floorKey(var1);
      if (var3 == null) {
         return null;
      } else {
         List var4 = this.awh.get(var3);
         Mp.a var5 = (Mp.a)var4.remove(var4.size() - 1);
         this.b(var5);
         return var5;
      }
   }

   private void b(Mp.a var1) {
      this.awj.remove(var1.ath);
      List var2 = this.awh.get(var1.size);
      var2.remove(var1);
      if (var2.isEmpty()) {
         this.awh.remove(var1.size);
      }
   }

   public void bJ(int var1) {
      this.awi.put(this.size, new Mp.a(this.size, var1));
      this.free(this.size);
      this.size += var1;
   }

   public TreeMap<Long, Mp.a> NO() {
      return this.awj;
   }

   public TreeMap<Long, Mp.a> NP() {
      return this.awi;
   }

   public TreeMap<Long, List<Mp.a>> NQ() {
      return this.awh;
   }

   public static class a {
      public long ath;
      public long size;

      public a(long var1, long var3) {
         this.ath = var1;
         this.size = var3;
      }
   }
}
