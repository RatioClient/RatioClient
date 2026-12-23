package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class ME {
   public final HashSet<ME.a> ayD = new HashSet<>();
   public final Map<Integer, ME.a> ayE = new HashMap<>();
   public final Map<Integer, ME.a> ayF = new HashMap<>();
   public final net.badlion.clientcommon.util.aK ayG;
   public final List<ME.b> ayH = new ArrayList<>();
   private int ayI;
   private int ayJ;

   public ME(int var1) {
      this.c(new ME.a(0, var1));
      this.ayG = new net.badlion.clientcommon.util.aK(var1);
      this.ayI = var1;
   }

   public ME.a a(float[] var1, int var2, ME.a var3) {
      if (var3 != null) {
         int var10 = this.ayG.bBz().position();
         this.ayG.a(var1, 0, var2);
         this.ayH.add(new ME.b(var3.start, var10, var3.size));
         return var3;
      } else {
         ME.a var4 = null;
         int var5 = 0;

         for (ME.a var7 : this.ayD) {
            int var8 = var7.size - var2 * 4;
            if (var8 >= 0 && (var4 == null || var8 < var5)) {
               var4 = var7;
               var5 = var8;
            }
         }

         if (var4 == null) {
            ME.a var11 = this.ayF.get(this.ayI);
            int var14 = Math.max(var2 * 4 * 2, 100000);
            if (var11 == null) {
               this.c(var11 = new ME.a(this.ayI, var14));
            } else {
               this.a(var11.size + var14, var11);
            }

            this.ayI += var14;
            this.ayJ += var14;
            ME.a var16 = new ME.a(var11.start, var2 * 4);
            this.a(var11.start + var16.size, var11.size - var16.size, var11);
            int var9 = this.ayG.bBz().position();
            this.ayG.a(var1, 0, var2);
            this.ayH.add(new ME.b(var16.start, var9, var16.size));
            this.ayJ = this.ayJ - var16.size;
            return var16;
         } else if (var5 == 0) {
            this.b(var4);
            int var13 = this.ayG.bBz().position();
            this.ayG.a(var1, 0, var2);
            this.ayH.add(new ME.b(var4.start, var13, var4.size));
            return var4;
         } else {
            ME.a var12 = new ME.a(var4.start, var2 * 4);
            this.a(var4.start + var12.size, var4.size - var12.size, var4);
            int var15 = this.ayG.bBz().position();
            this.ayG.a(var1, 0, var2);
            this.ayH.add(new ME.b(var12.start, var15, var12.size));
            this.ayJ = this.ayJ - var12.size;
            return var12;
         }
      }
   }

   public void b(ME.a var1) {
      this.ayD.remove(var1);
      this.ayE.remove(var1.start);
      this.ayF.remove(var1.Pn());
   }

   public void c(ME.a var1) {
      ME.a var2 = this.ayF.get(var1.start);
      ME.a var3 = this.ayE.get(var1.Pn());
      if (var2 != null) {
         if (var3 != null) {
            this.b(var3);
            this.a(var2.size + var1.size + var3.size, var2);
         } else {
            this.a(var2.size + var1.size, var2);
         }
      } else if (var3 != null) {
         this.b(var3);
         var1.size = var1.size + var3.size;
         this.ayE.put(var1.start, var1);
         this.ayF.put(var1.Pn(), var1);
         this.ayD.add(var1);
      } else {
         this.ayE.put(var1.start, var1);
         this.ayF.put(var1.Pn(), var1);
         this.ayD.add(var1);
      }

      this.ayJ = this.ayJ + var1.size;
   }

   public void a(int var1, int var2, ME.a var3) {
      this.ayD.remove(var3);
      this.ayE.remove(var3.start);
      this.ayF.remove(var3.Pn());
      var3.start = var1;
      var3.size = var2;
      this.ayD.add(var3);
      this.ayE.put(var1, var3);
      this.ayF.put(var3.Pn(), var3);
   }

   public void a(int var1, ME.a var2) {
      this.ayF.remove(var2.Pn());
      var2.size = var1;
      this.ayF.put(var2.Pn(), var2);
   }

   public List<ME.b> Pl() {
      if (this.ayH.size() > 1) {
         ME.b var1 = this.ayH.get(0);
         ArrayList var2 = new ArrayList();
         int var3 = 1;

         for (int var4 = this.ayH.size(); var3 < var4; var3++) {
            ME.b var5 = this.ayH.get(var3);
            if (var1.Po() == var5.ayK && var1.Pp() == var5.start) {
               var1.size = var1.size + var5.size;
               var2.add(var3);
            } else {
               var1 = var5;
            }
         }

         for (int var6 = var2.size() - 1; var6 > -1; var6--) {
            int var7 = (Integer)var2.get(var6);
            this.ayH.remove(var7);
         }
      }

      return this.ayH;
   }

   public int Pm() {
      return this.ayI;
   }

   public static class a {
      public int start;
      public int size;

      public a(int var1, int var2) {
         this.start = var1;
         this.size = var2;
      }

      public int Pn() {
         return this.start + this.size;
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof ME.a)) {
            return false;
         } else {
            ME.a var2 = (ME.a)var1;
            return this.start == var2.start && this.size == var2.size;
         }
      }

      @Override
      public int hashCode() {
         return Objects.hash(this.start);
      }
   }

   public static class b {
      public int start;
      public int ayK;
      public int size;

      public b(int var1, int var2, int var3) {
         this.start = var1;
         this.ayK = var2;
         this.size = var3;
      }

      public int Po() {
         return this.ayK + (this.size >>> 2);
      }

      public int Pp() {
         return this.start + this.size;
      }
   }
}
