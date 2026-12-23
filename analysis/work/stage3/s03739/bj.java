package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class bj {
   private final bi fy;
   private final bh fz;
   private bg fA;
   private bg fB;
   private bg fC;
   private bf fD;

   public bj() {
      this(null, null);
   }

   public bj(bi var1) {
      this(var1, null);
   }

   public bj(bh var1) {
      this(null, var1);
   }

   public bj(bi var1, bh var2) {
      this.fy = var1;
      this.fz = var2;
      this.fA = null;
      this.fB = null;
      this.fC = null;
   }

   public bj a(bg var1) {
      this.fA = var1;
      return this;
   }

   public bj b(bg var1) {
      this.fB = var1;
      return this;
   }

   public bj c(bg var1) {
      this.fC = var1;
      return this;
   }

   public bj a(bf var1) {
      this.fD = var1;
      return this;
   }

   public float k(alz var1) {
      return this.fA != null ? this.fA.e(var1) : 0.5F;
   }

   public float l(alz var1) {
      return this.fB != null ? this.fB.e(var1) : 0.5F;
   }

   public float m(alz var1) {
      return this.fC != null ? this.fC.e(var1) : 0.5F;
   }

   public int d(alz var1) {
      return this.fD != null ? this.fD.d(var1) : 0;
   }

   public boolean b(alz var1, wn var2, cj var3, adm var4) {
      return this.fy == null || this.fy.a(var1, var2, var3, var4);
   }

   public List<cq> a(List<cq> var1, alz var2) {
      Object var3 = this.fz != null ? this.fz.a(var1, var2) : new ArrayList(var1);
      Iterator var4 = var3.iterator();

      while (var4.hasNext()) {
         cq var5 = (cq)var4.next();
         if (this.fB != null) {
            float var6 = this.fB.e(var2);
            if (var6 < 0.5 && var5 == cq.b) {
               var4.remove();
            } else if (var6 > 0.5 && var5 == cq.a) {
               var4.remove();
            }
         }
      }

      return (List<cq>)var3;
   }
}
