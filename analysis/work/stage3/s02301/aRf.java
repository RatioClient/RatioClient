package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class aRf {
   public final boolean cYW;
   public double cYX;
   public double cYY;
   public final double cYZ;
   public final double cZa;
   public final Map<aRq, List<aRh>> cZb;
   public final Map<aRq, Double> cZc;

   public aRf(boolean var1, double var2, double var4) {
      this.cYW = var1;
      this.cYZ = var2;
      this.cZa = var4;
      this.cYX = var2 + var4;
      this.cYY = var2 + var4;
      this.cZb = new HashMap<>();
      this.cZc = new HashMap<>();
   }

   public void a(aRq var1, aRh var2) {
      if (var2.ceJ != 0.0) {
         List var3 = this.cZb.computeIfAbsent(var1, var0 -> new ArrayList<>());
         var3.add(var2);
         this.cYX = this.cYX + var2.ceJ;
         if (!var2.cZd) {
            this.cYY = this.cYY + var2.ceJ;
         }

         this.cZc.merge(var1, var2.ceJ, Double::sum);
      }
   }

   @Override
   public String toString() {
      return "ProfileNetworthResult{invApiEnabled="
         + this.cYW
         + ", networth="
         + this.cYX
         + ", unsoulboundedNetworth="
         + this.cYY
         + ", purse="
         + this.cYZ
         + ", bank="
         + this.cZa
         + ", itemBreakdown="
         + this.cZb
         + '}';
   }
}
