package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class aoc extends aiP {
   private static final aCN bDf = new aCN(-65536);
   private final Map<UI, net.badlion.clientcommon.util.p[]> bDg = new HashMap<>();

   @aiG
   private void a(ft var1) {
      ais var2 = aiP.getSkyblockAddons();
      if (var1.lq().XZ() && asw.isInTheRift() && asw.getCurrentRiftArea() == asw.a.WYLD_WOODS && !var2.riftOdonataHighlight.isFalse()) {
         Yc var3 = db.minecraft.kA();
         UP var4 = db.minecraft.UP();
         if (var3 != null && var4 != null) {
            double var5 = Double.POSITIVE_INFINITY;
            UI var7 = null;

            for (UI var9 : var3.e(var1.lk() - 2.0, var1.ll(), var1.lm() - 2.0, var1.lk() + 2.0, var1.ll() + 2.0, var1.lm() + 2.0)) {
               if (var9.WL()) {
                  double var10 = Math.pow(var9.lO() - var1.lk(), 2.0) + Math.pow(var9.lQ() - var1.lm(), 2.0);
                  if (var10 < var5) {
                     Vg var12 = ((UO)var9).cI(0);
                     if (!var12.isEmpty()) {
                        var5 = var10;
                        var7 = var9;
                     }
                  }
               }
            }

            if (var7 != null) {
               if (!this.bDg.containsKey(var7)) {
                  this.bDg
                     .put(
                        var7,
                        new net.badlion.clientcommon.util.p[]{
                           new net.badlion.clientcommon.util.p(var1.lk(), net.badlion.clientcommon.util.p.a.LINEAR),
                           new net.badlion.clientcommon.util.p(var1.ll(), net.badlion.clientcommon.util.p.a.LINEAR),
                           new net.badlion.clientcommon.util.p(var1.lm(), net.badlion.clientcommon.util.p.a.LINEAR)
                        }
                     );
               }

               this.bDg.get(var7)[0].d(var1.lk(), 100L);
               this.bDg.get(var7)[1].d(var1.ll(), 100L);
               this.bDg.get(var7)[2].d(var1.lm(), 100L);
            }
         }
      }
   }

   @aiG
   private void c(fY var1) {
      ais var2 = aiP.getSkyblockAddons();
      if (!var2.riftOdonataHighlight.isFalse() && asw.isInTheRift()) {
         for (net.badlion.clientcommon.util.p[] var4 : this.bDg.values()) {
            net.badlion.clientcommon.util.ci.a(
               var4[0].getValue() - 0.1, var4[1].getValue() - 0.1, var4[2].getValue() - 0.1, 0.2, 0.2, 0.2, bDf, false, true, var1.lY()
            );
         }
      }
   }

   @aiG
   private void e(fT var1) {
      if (!asw.isInTheRift()) {
         this.bDg.clear();
      } else {
         ArrayList var2 = new ArrayList();

         for (UI var4 : this.bDg.keySet()) {
            if (var4.isDead()) {
               var2.add(var4);
            }
         }

         for (UI var6 : var2) {
            this.bDg.remove(var6);
         }
      }
   }
}
