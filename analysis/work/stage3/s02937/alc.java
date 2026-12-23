package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.HashSet;
import net.badlion.clientcommon.util.Pair;

public class alc {
   private final ala buo;
   private final akV bsC;
   private double bup = 0.0;
   private double buq = 0.0;
   private alH bur;

   public alc(akV var1, ala var2) {
      this.bsC = var1;
      this.buo = var2;
   }

   public void a(alj var1, alw var2, alH var3, double var4, double var6, double var8, double var10) {
      this.bup = var8;
      this.buq = var10;
      this.bur = var3;
      if (!this.a(var3, var1)) {
         Pair var12 = this.a(var1, var2, var3, var4, var6);
         double var13 = (Double)var12.getA();
         double var15 = (Double)var12.getB();
         db.iW.aes();
         if (var1.tickOverHeads.isTrue()) {
            db.iW.s(0.0F, 0.0F, 10.0F);
         }

         alh var17 = var1.f(var3);
         double var18 = var1.spinnyMap.isTrue() && var1.orientIcons.isTrue() && var2.aKV() != null ? var2.aKV().aLp() : 0.0;
         if (var17 != null) {
            double var20 = var1.f(var2);
            this.bsC.a(var17, var13, var15, Math.min(var20, var20 * var17.getTextureWidth() / var17.getTextureHeight()), var20, var18);
         } else {
            alv var28 = var3.aLA() == alL.PUZZLE ? (alv)var1.tickStylePuzzle.getValue() : (alv)var1.tickStyle.getValue();
            WY var21 = var3.aLG().asColor();
            String[] var22 = this.a(var3, var28);
            Object var23 = var22[0];
            Object var24 = var22[1];
            Object var25 = var22[2];
            db.iW.z(var13 * this.bsC.btY, var15 * this.bsC.btY, 0.0);
            db.iW.A((float)var18, 0.0F, 0.0F, 1.0F);
            if (var23 != null) {
               double var26 = var1.tickScale.getValue() / 100.0 * 0.4;
               this.bsC.a(var21 + var23, 0.0, -(var25 == null ? 0.0 : var26 * 8.0) - (var24 == null ? 0.0 : var26 * 4.0), var26, alf.a.BORDER);
               if (var24 != null) {
                  this.bsC.a(var21 + var24, 0.0, -(var25 == null ? 0.0 : var26 * 8.0) + var26 * 4.0, var26, alf.a.BORDER);
               }
            }

            if (var25 != null) {
               double var29 = var1.tickScale.getValue() / 100.0 * 0.8;
               this.bsC.a(var21 + var25, 0.0, (var23 == null ? 0.0 : var29 * 4.0) + (var24 == null ? 0.0 : var29 * 2.0), var29, alf.a.BORDER);
            }
         }

         db.iW.aet();
      }
   }

   public void b(alj var1, alw var2, alH var3, double var4, double var6, double var8, double var10) {
      if (var3.aLA() != null) {
         this.bup = var8;
         this.buq = var10;
         this.bur = var3;
         HashSet var12 = new HashSet();

         for (net.badlion.a.ama var14 : var3.getComponents()) {
            var12.add(var14.aMc() + var14.aMd() * 10);
         }

         aCN var21 = var1.a(var3.aLA(), false);

         for (net.badlion.a.ama var15 : var3.getComponents()) {
            double var16 = var4 + var1.aKz() + var15.b(var1);
            double var18 = var6 + var1.aKz() + var15.c(var1);
            this.c(var16 + var1.e(var2) / 2.0, var18 + var1.e(var2) / 2.0, var1.c(var2), var1.c(var2), var21);
            int var20 = 0;
            if (var12.contains(var15.aMc() + 1 + var15.aMd() * 10)) {
               this.c(var16 + var1.e(var2) / 2.0 + var1.c(var2), var18 + var1.e(var2) / 2.0, var1.e(var2), var1.c(var2), var21);
               var20++;
            }

            if (var12.contains(var15.aMc() + var15.aMd() * 10 + 10)) {
               this.c(var16 + var1.e(var2) / 2.0, var18 + var1.e(var2) / 2.0 + var1.c(var2), var1.c(var2), var1.e(var2), var21);
               var20++;
            }

            if (var12.contains(var15.aMc() + 1 + var15.aMd() * 10 + 10)) {
               var20++;
            }

            if (var20 == 3) {
               this.c(var16 + var1.e(var2) / 2.0 + var1.c(var2), var18 + var1.e(var2) / 2.0 + var1.c(var2), var1.e(var2), var1.e(var2), var21);
            }
         }
      }
   }

   private void c(double var1, double var3, double var5, double var7, aCN var9) {
      this.bsC.b(var1, var3, var5, var7, var9);
      if (this.bup >= var1 && this.bup <= var1 + var5 && this.buq >= var3 && this.buq <= var3 + var7) {
         this.buo.bun = this.bur;
      }
   }

   private Pair<Double, Double> a(alj var1, alw var2, alH var3, double var4, double var6) {
      double var25;
      double var26;
      if (var1.centerTicks.isTrue()) {
         var25 = 0.0;
         var26 = 0.0;
         int var12 = var3.getComponents().size();

         for (net.badlion.a.ama var14 : var3.getComponents()) {
            var25 += var4 + var1.aKz() + var14.b(var1) + var1.c(var2) / 2.0 + var1.e(var2) / 2.0;
            var26 += var6 + var1.aKz() + var14.c(var1) + var1.c(var2) / 2.0 + var1.e(var2) / 2.0;
         }

         var25 /= var12;
         var26 /= var12;
         if (var12 == 3) {
            HashSet var28 = new HashSet();
            HashMap var30 = new HashMap();
            int var15 = 0;
            double var16 = 0.0;

            for (net.badlion.a.ama var19 : var3.getComponents()) {
               double var20 = var4 + var1.aKz() + var19.b(var1) + var1.c(var2) / 2.0 + var1.e(var2) / 2.0;
               double var22 = var6 + var1.aKz() + var19.c(var1) + var1.c(var2) / 2.0 + var1.e(var2) / 2.0;
               int var24 = var30.containsKey(var22) ? (Integer)var30.get(var22) + 1 : 1;
               var28.add(var20);
               var30.put(var22, var24);
               if (var24 > var15) {
                  var15 = var24;
                  var16 = var22;
               }
            }

            if (var28.size() == 2 && var30.keySet().size() == 2) {
               var26 = var16;
            }
         }
      } else {
         var25 = Double.POSITIVE_INFINITY;
         var26 = Double.POSITIVE_INFINITY;

         for (net.badlion.a.ama var29 : var3.getComponents()) {
            var25 = Math.min(var25, var4 + var1.aKz() + var29.b(var1) + var1.c(var2) / 2.0 + var1.e(var2) / 2.0);
            var26 = Math.min(var26, var6 + var1.aKz() + var29.c(var1) + var1.c(var2) / 2.0 + var1.e(var2) / 2.0);
         }
      }

      return Pair.of(var25, var26);
   }

   private String[] a(alH var1, alv var2) {
      String var3 = null;
      String var4 = null;
      String var5 = null;
      String var6 = var1.fu(true);
      if (var2 == alv.ROOM_NAME || var2 == alv.SECRETS_AND_NAME && var6 != null) {
         String[] var7 = (var6 == null ? "???" : var6).split(" ");
         if (var7.length > 1) {
            var4 = var7[var7.length - 1];
            var7[var7.length - 1] = "";
         }

         StringBuilder var8 = new StringBuilder();

         for (String var12 : var7) {
            var8.append(" ").append(var12);
         }

         var3 = var8.toString().trim();
      }

      if ((var2 == alv.SECRETS || var2 == alv.SECRETS_AND_NAME && var1.aLJ() != -1) && (var1.aLJ() != -1 || var1.aLG() != alE.OPENED)) {
         var5 = var1.aLJ() == -1 ? "?/?" : var1.aLI() + "/" + var1.aLJ();
      }

      return new String[]{var3, var4, var5};
   }

   private boolean a(alH var1, alj var2) {
      if (var1.aLA() == alL.SPAWN || var1.aLA() == alL.FAIRY) {
         return true;
      } else if (var1.aLA() == alL.UNKNOWN && !var2.aKC()) {
         return true;
      } else {
         return var1.aLG() == alE.OPENED && !var2.aKD() ? true : var2.aKD() && var1.aLJ() != -1 && var1.aLJ() == var1.aLI() && var1.aLG() == alE.OPENED;
      }
   }
}
