package net.badlion.a;
import mc.*;

public class aQV {
   private final aQQ cXQ;
   private final aQS cXJ;

   public aQV(aQQ var1) {
      this.cXQ = var1;
      this.cXJ = var1.bJQ();
   }

   public aRh a(aRo var1, aRe var2) {
      aRh var3 = new aRh(var1.cZY, aRb.cYP.contains(var1.cZY), var2);
      this.a(var1, var3);
      if (var1.heldItem != null) {
         var3.a(this.cXJ.getPrice(var1.heldItem) * 1.0, aRg.PET_HELD_ITEM, 1, var1.heldItem);
      }

      double var4 = var1.bBP * 1000000;
      double var6 = var1.bBM - var4;
      if (var1.bBP > 0 && !aRb.cYQ.contains(var1.cZY) && var6 >= var1.daa) {
         double var8 = var3.ceJ * 0.65;
         double var10;
         if (var1.level == 100) {
            var10 = Math.max(var8, var3.ceJ - 5000000.0);
         } else {
            var10 = Math.max(var8, var3.ceJ - 2500000.0);
         }

         var3.a(var10 - var3.ceJ, aRg.PET_CANDY, 1, "");
      }

      return var3;
   }

   private void a(aRo var1, aRh var2) {
      aRk var3 = var1.cZZ;
      if ("PET_ITEM_TIER_BOOST".equals(var1.heldItem)) {
         var3 = var3.commoner();
      }

      aRu var4 = this.at("LVL_1_" + var3.name() + "_" + var1.cZY, var1.skin);
      aRu var5 = this.at("LVL_100_" + var3.name() + "_" + var1.cZY, var1.skin);
      aRu var6 = this.at("LVL_200_" + var3.name() + "_" + var1.cZY, var1.skin);
      double var7 = (Double)var4.getB();
      double var9 = (Double)var5.getB();
      double var11 = (Double)var6.getB();
      if (var1.level >= 200) {
         var2.a(var11, aRg.PET_BASE, 1, (String)var6.getA());
      } else if (var1.level >= 100) {
         double var15 = (var11 - var9) / 100.0;
         var2.a(var9 + var15 * (var1.level - 100), aRg.PET_BASE, 1, (String)var5.getA());
      } else {
         double var13 = (var9 - var7) / var1.daa;
         var2.a(var7 + var13 * var1.bBM, aRg.PET_BASE, 1, (String)var4.getA());
      }
   }

   private aRu<String, Double> at(String var1, String var2) {
      double var3 = this.cXJ.getPrice(var1);
      if (var2 != null) {
         String var5 = var1 + "_SKINNED_" + var2;
         double var6 = this.cXJ.getPrice(var5);
         if (var6 > var3) {
            return aRu.e(var5, var6);
         }
      }

      return aRu.e(var1, var3);
   }
}
