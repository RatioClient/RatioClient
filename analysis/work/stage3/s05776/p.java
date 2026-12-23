package net.badlion.clientcommon.util;
import mc.*;

import net.badlion.a.XG;

public class p {
   private final p.a cDf;
   private double value;
   private long cDg = 0L;
   private double cDh = 0.0;
   private long cDi = 0L;
   private boolean animationEnabled = true;

   public p(double var1, p.a var3) {
      this.value = var1;
      this.cDf = var3;
   }

   public void hk(boolean var1) {
      this.animationEnabled = var1;
   }

   public double getValue() {
      long var1 = System.currentTimeMillis();
      if (this.animationEnabled && var1 < this.cDg) {
         double var3 = 1.0 - ((double)this.cDg - var1) / this.cDi;
         switch (this.cDf) {
            case LINEAR:
               break;
            case SIN_OUT:
               var3 = XG.sin((Math.PI / 2) * var3);
               break;
            case SIN_IN:
               var3 = XG.sin((Math.PI / 2) * var3 - (Math.PI / 2)) + 1.0;
               break;
            case SIN_IN_OUT:
               var3 = (XG.sin(Math.PI * var3 - (Math.PI / 2)) + 1.0) / 2.0;
               break;
            default:
               throw new IllegalStateException();
         }

         return this.cDh + var3 * (this.value - this.cDh);
      } else {
         return this.value;
      }
   }

   public void d(double var1, long var3) {
      if (this.value != var1) {
         this.a(this.getValue(), var1, var3);
      }
   }

   public void a(double var1, double var3, long var5) {
      this.cDh = var1;
      this.cDi = var5;
      this.cDg = System.currentTimeMillis() + var5;
      this.value = var3;
   }

   public boolean zE() {
      long var1 = System.currentTimeMillis();
      return var1 < this.cDg;
   }

   public static enum a {
      SIN_IN_OUT,
      SIN_IN,
      SIN_OUT,
      LINEAR;
   }
}
