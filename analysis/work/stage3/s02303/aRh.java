package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class aRh {
   public String name;
   public double ceJ = 0.0;
   public final boolean cZd;
   public final Map<aRg, List<aRh.a>> cZe = new HashMap<>();
   private final transient aRe cZf;

   public aRh(String var1, boolean var2, aRe var3) {
      this.name = var1;
      this.cZd = var2;
      this.cZf = var3;
   }

   public void a(double var1, aRg var3, int var4, String var5) {
      this.ceJ += var1;
      if (this.cZf.bJV() && var1 != 0.0) {
         aRh.a var6 = new aRh.a(var4, var5, var1, var3);
         List var7 = this.cZe.computeIfAbsent(var3, var0 -> new ArrayList<>());
         var7.add(var6);
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof aRh)) {
         return false;
      } else {
         aRh var2 = (aRh)var1;
         return Double.compare(this.ceJ, var2.ceJ) == 0
            && this.cZd == var2.cZd
            && Objects.equals(this.name, var2.name)
            && Objects.equals(this.cZe, var2.cZe)
            && Objects.equals(this.cZf, var2.cZf);
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.name, this.ceJ, this.cZd, this.cZe, this.cZf);
   }

   public static class a {
      public final int count;
      public final String cZg;
      public final double cZh;
      public final aRg cZi;

      public a(int var1, String var2, double var3, aRg var5) {
         this.count = var1;
         this.cZg = var2;
         this.cZh = var3;
         this.cZi = var5;
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof aRh.a)) {
            return false;
         } else {
            aRh.a var2 = (aRh.a)var1;
            return this.count == var2.count && Double.compare(this.cZh, var2.cZh) == 0 && Objects.equals(this.cZg, var2.cZg) && this.cZi == var2.cZi;
         }
      }

      @Override
      public int hashCode() {
         return Objects.hash(this.count, this.cZg, this.cZh, this.cZi);
      }
   }
}
