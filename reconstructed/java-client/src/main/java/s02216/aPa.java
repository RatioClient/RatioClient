package net.badlion.a;
import mc.*;
import mc.abs;
import mc.abt;
import mc.abv;
import mc.abw;
import mc.afh;
import mc.yo;
import mc.zx;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class aPa implements Vv {
   @Override
   public List<aeN> acr() {
      ArrayList var1 = new ArrayList();

      for (abs var3 : abt.a().b()) {
         if (var3 instanceof abv || var3 instanceof abw) {
            zx var4 = var3.b();
            aOO var5 = new aOO(var4);
            if (var4 != null && !var5.isEmpty()) {
               aeN var6 = null;

               for (aeN var8 : (Iterable<aeN>)(var1)) {
                  if (var8.BB().l(var5)) {
                     var6 = var8;
                     break;
                  }
               }

               zx[] var17 = new zx[0];
               if (var3 instanceof abv) {
                  var17 = ((abv)var3).c;
               } else if (var3 instanceof abw) {
                  List<zx> var18 = ((abw)var3).b;
                  var17 = var18.toArray(new zx[9]);
               }

               Vg[] var19 = new Vg[var3.a()];
               int var9 = var3 instanceof abv ? ((abv)var3).a : 3;

               for (zx var13 : var17) {
                  if (var13 != null && var13.b() != null) {
                     int var14 = Arrays.asList(var17).indexOf(var13);
                     aOO var15 = new aOO(var13);
                     if (var13.b() instanceof yo) {
                        zx var16 = new zx(((yo)var13.b()).d(), var13.b, var13.h() < 30 ? var13.h() : 0);
                        var15 = new aOO(var16);
                     }

                     var19[var14] = var15;
                  }
               }

               aeL var20 = new aeL(var19, var9);
               aeN var21 = new aeN(var5, var20);
               if (var6 != null) {
                  Object var22 = var6.avZ();
                  if (var22 == null) {
                     var22 = new ArrayList();
                  }

                  ((List)var22).add(var21);
                  var6.L((List<aeN>)var22);
               } else {
                  var1.add(var21);
               }
            }
         }
      }

      Collections.sort(var1);
      return var1;
   }
}
