package net.badlion.a;
import mc.*;

import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Queue;

public class aub {
   private int button;
   private net.badlion.clientcommon.util.az showDecimal;
   private List<Long> cgI = new LinkedList<>();
   private double cgJ = 0.0;
   private Queue<Double> cgK = new LinkedList<>();
   private double cgL = 0.0;

   public aub(int var1, net.badlion.clientcommon.util.az var2) {
      this.button = var1;
      this.showDecimal = var2;
   }

   public void a(eS var1) {
      if (var1.kI() == this.button) {
         this.cgI.add(System.currentTimeMillis());
         if (this.showDecimal.booleanValue()) {
            int var2 = this.cgI.size();
            if (var2 > 1) {
               long var3 = this.cgI.get(var2 - 1) - this.cgI.get(0);
               if (var3 > 0L) {
                  double var5 = 1000.0 / var3 * var2 - 1.0;
                  this.cgK.add(var5);
               }
            } else if (var2 == 1) {
               this.cgJ = 1.0;
            }

            if (this.cgK.size() > 3) {
               this.cgK.poll();
            }

            double var8 = 0.0;

            for (double var6 : this.cgK) {
               var8 += var6;
            }

            var8 /= this.cgK.size();
            this.cgJ = this.cgJ + (var8 - this.cgJ) * 0.25;
            if (Double.isNaN(this.cgJ) || Double.isInfinite(this.cgJ)) {
               this.cgJ = 0.0;
            }

            this.cgL = this.cgJ;
         }
      }
   }

   public void Cz() {
      long var1 = System.currentTimeMillis();
      ListIterator var3 = this.cgI.listIterator();

      while (var3.hasNext()) {
         long var4 = (Long)var3.next();
         if (var1 - var4 > 1000L) {
            var3.remove();
         }
      }

      if (this.showDecimal.booleanValue() && this.cgI.isEmpty() && this.cgJ > 0.0) {
         this.bhF();
         double var6 = this.cgL - this.cgJ;
         this.cgJ = Math.max(0.0, this.cgJ - var6 / 4.0 - 0.1);
      }
   }

   public void bhF() {
      this.cgK.clear();

      for (int var1 = 0; var1 < 3; var1++) {
         this.cgK.add(1.0);
      }
   }

   public double bhG() {
      return this.showDecimal.booleanValue() ? Math.floor(this.cgJ * 10.0) / 10.0 : this.cgI.size();
   }
}
