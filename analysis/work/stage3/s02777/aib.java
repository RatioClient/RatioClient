package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collection;

public class aib extends aia {
   private final agw bgp;
   private final double bgq;
   private final float bgr;
   private final float bgs;
   private final int gr;

   public aib(long var1, long var3, agw var5, double var6, float var8, float var9, int var10) {
      super(var1, var3);
      this.bgp = var5;
      this.bgq = var6;
      this.bgr = var8;
      this.bgs = var9;
      this.gr = var10;
   }

   @Override
   public Collection<aia.a> aBU() {
      ArrayList var1 = new ArrayList();
      long var2 = this.startTime;
      long var4 = (this.endTime - this.startTime) / this.gr;
      double var6 = Math.toRadians(this.bgr);
      double var8 = Math.toRadians(this.bgs);
      double var10 = var6;

      for (int var12 = 0; var12 < this.gr; var12++) {
         double var13 = this.bgq * Math.cos(var10);
         double var15 = this.bgq * Math.sin(var10);
         double var17 = Math.toDegrees(var10);
         agw var19 = new agw(this.bgp.bdI.x + var13, this.bgp.bdI.y, this.bgp.bdI.z + var15, (float)var17 + 90.0F, this.bgp.bdJ.aAd(), ahU.aBC());
         var1.add(new aia.a(var2, var19));
         var10 += var8 / (this.gr - 1);
         var2 += var4;
      }

      return var1;
   }
}
