package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bX {
   private static final Logger LOGGER = LogManager.getLogger(bX.class);

   public List<awO> a(wn var1, ce var2, adm var3) {
      ArrayList var4 = new ArrayList();
      if (var1 != null && var2 != null && var3 != null) {
         cj.a var5 = new cj.a();

         for (cj.a var7 : cj.b(cj.a, new cj(var2.eh().getWidth() - 1, var2.U() - 1, var2.eh().getLength() - 1))) {
            if (var2.ej().shouldUseLayer(var2, var7.o())) {
               alz var8 = var2.p(var7);
               afh var9 = var8.c();
               if (var9 != afi.a && !var2.d(var7)) {
                  var5.c(var2.em().getX() + var7.n(), var2.em().getY() + var7.o(), var2.em().getZ() + var7.p());
                  alz var10 = var3.p(var5);
                  boolean var11 = bY.a(var8, var10);
                  zx var12 = null;

                  try {
                     zw var13 = var9.c(var2, var7);
                     if (var13 != null) {
                        afh var14 = var13 instanceof yo && !var9.M() ? ((yo)var13).d() : var9;
                        var12 = new zx(var13, 1, var14.j(var2, var7));
                     }
                  } catch (Exception var15) {
                     LOGGER.debug("Could not get the pick block for: {}", var8, var15);
                  }

                  if (var9 == afi.l || var9 == afi.k) {
                     var12 = new zx(zy.ay);
                  } else if (var9 == afi.j || var9 == afi.i) {
                     var12 = new zx(zy.ax);
                  }

                  if (var12 != null && var12.b() != null) {
                     byte var23 = 1;
                     if (var9 instanceof ahh && ((ahh)var9).l()) {
                        var23 = 2;
                     }

                     awO var25 = this.a(var4, var12.getBadlionItemStack());
                     if (var11) {
                        var25.clg += var23;
                     }

                     var25.total += var23;
                  } else {
                     LOGGER.debug("Could not find the item for: {}", var8);
                  }
               }
            }
         }

         for (awO var17 : var4) {
            if (var1.bA.d) {
               var17.clh = -1;
            } else {
               zx var18 = ((aOO)var17.itemStack).bJi();
               if (var18 != null) {
                  zw var19 = var18.b();
                  int var20 = var17.itemStack.aaI();
                  int var21 = var1.bi.o_();
                  int var22 = 0;

                  for (int var24 = 0; var24 < var21; var24++) {
                     zx var26 = var1.bi.a(var24);
                     if (var26 != null && var26.b() == var19 && (var20 == -1 || var20 == var26.h())) {
                        var22 += var26.b;
                     }
                  }

                  var17.clh = var22;
               }
            }
         }

         return var4;
      } else {
         return var4;
      }
   }

   private awO a(List<awO> var1, Vg var2) {
      for (awO var4 : var1) {
         if (var4.itemStack.l(var2)) {
            return var4;
         }
      }

      awO var5 = new awO(var2.aaL());
      var1.add(var5);
      return var5;
   }
}
