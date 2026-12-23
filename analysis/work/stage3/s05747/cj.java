package net.badlion.clientcommon.util;
import mc.*;

import java.util.ArrayList;
import java.util.List;

public class cj {
   private List<Double> cJj = new ArrayList<>();
   private int cJk;

   public cj(int var1) {
      this.cJk = var1;
   }

   public boolean isFull() {
      return this.cJj.size() >= this.cJk;
   }

   public void clean() {
      if (this.cJj.size() > 0) {
         ArrayList var1 = new ArrayList();
         double var2 = Double.MAX_VALUE;

         for (double var5 : this.cJj) {
            if (var5 < var2) {
               var2 = var5;
            }
         }

         for (double var8 : this.cJj) {
            if (var8 != var2) {
               var1.add(var8);
            } else {
               var2 = 0.0;
            }
         }

         this.cJj = var1;
      }
   }

   public void add(double var1) {
      if (this.cJj.size() >= this.cJk) {
         ArrayList var3 = new ArrayList();
         var3.add(var1);

         for (int var4 = 1; var4 < this.cJj.size(); var4++) {
            var3.add(this.cJj.get(var4 - 1));
         }

         this.cJj = var3;
      } else {
         this.cJj.add(var1);
      }
   }

   public List<Double> bDe() {
      return this.cJj;
   }

   public double getAverage() {
      double var1 = 0.0;

      for (double var4 : this.cJj) {
         var1 += var4;
      }

      return var1 / this.cJj.size();
   }

   public double getMax() {
      double var1 = -Double.MAX_VALUE;

      for (double var4 : this.cJj) {
         if (var4 > var1) {
            var1 = var4;
         }
      }

      return var1;
   }

   public double bDf() {
      double var1 = 0.0;

      for (double var4 : this.cJj) {
         var1 += var4;
      }

      return var1;
   }

   public int size() {
      return this.cJj.size();
   }

   public void clear() {
      this.cJj.clear();
   }

   public double getMin() {
      double var1 = Double.MAX_VALUE;

      for (double var4 : this.cJj) {
         if (var4 < var1) {
            var1 = var4;
         }
      }

      return var1;
   }
}
