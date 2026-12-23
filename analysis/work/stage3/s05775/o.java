package net.badlion.clientcommon.util;
import mc.*;

import java.util.concurrent.TimeUnit;

public class o {
   private long tL = -1L;
   private double cDd = 0.0;
   private long cDe;

   public void tick() {
      long var1 = this.cDe = System.nanoTime();
      if (this.tL == -1L) {
         this.tL = var1;
      } else {
         long var3 = var1 - this.tL;
         this.tL = var1;
         double var5 = var3 / 1.0E9;
         this.cDd += var5;
      }
   }

   public float ea(float var1) {
      double var2 = this.cDd * var1;
      return (float)(var2 % 1.0);
   }

   public float eb(float var1) {
      double var2 = this.cDd * var1;
      var2 %= 2.0;
      float var4 = (float)(var2 <= 1.0 ? var2 : 2.0 - var2);
      var4 *= var4 * var4;
      return 1.0F - var4;
   }

   public double bAp() {
      return this.cDd;
   }

   public long bAq() {
      return TimeUnit.NANOSECONDS.toMillis(this.cDe);
   }
}
