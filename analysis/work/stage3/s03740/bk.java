package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class bk {
   public static final bk fE = new bk();
   private final Map<Class<? extends afh>, bj> fF = new LinkedHashMap<>();
   private final Map<afh, bj> fG = new HashMap<>();
   private final Map<zw, bj> fH = new HashMap<>();

   private void dW() {
      this.fF.clear();
      this.fG.clear();
      this.fH.clear();
      bl var1 = new bl(this);
      bv var2 = new bv(this);
      bw var3 = new bw(this);
      bx var4 = new bx(this);
      by var5 = new by(this);
      bz var6 = new bz(this);
      bA var7 = new bA(this);
      bB var8 = new bB(this);
      bC var9 = new bC(this);
      bm var10 = new bm(this);
      bn var11 = new bn(this);
      bo var12 = new bo(this);
      bp var13 = new bp(this);
      bq var14 = new bq(this);
      br var15 = new br(this);
      bs var16 = new bs(this);
      bt var17 = new bt(this);
      bu var18 = new bu(this);
      this.a(ahw.class, new bj(var11));
      this.a(afn.class, new bj(var13));
      this.a(afs.class, new bj(var2));
      this.a(agg.class, new bj(var3));
      this.a(agh.class, new bj(var1));
      this.a(agp.class, new bj(var2));
      this.a(agu.class, new bj(var1));
      this.a(ahb.class, new bj(var2));
      this.a(ahn.class, new bj(var15));
      this.a(als.class, new bj(var3));
      this.a(aiv.class, new bj(var2));
      this.a(ajg.class, new bj(var12));
      this.a(ahh.class, new bj().b(var8).a(var18));
      this.a(aju.class, new bj(var1).b(var9));
      this.a(akf.class, new bj(var13));
      this.a(akh.class, new bj(var13).b(var10));
      this.a(afi.cf, new bj(var4));
      this.a(afi.bN, new bj(var14));
      this.a(afi.bG, new bj(var2));
      this.a(afi.au, new bj(var13));
      this.a(afi.ay, new bj(var5, var16));
      this.a(afi.cq, new bj(var17));
      this.a(afi.an, new bj(var6));
      this.a(afi.bR, new bj(var13));
      this.a(afi.ax, new bj(var13));
      this.a(zy.ce, new bj(var2));
      this.a(zy.bb, new bj(var2));
      this.a(afi.C, new bj(var7));
      this.a(afi.bF, new bj(var7));
      this.a(afi.M, new bj(var7));
      this.a(afi.K, new bj(var7));
      this.a(afi.aY, new bj(var7));
      this.a(afi.ce, new bj(var7));
      this.a(afi.cK, new bj(var7));
      this.a(afi.cL, new bj(var7));
   }

   private bj a(Class<? extends afh> var1, bj var2) {
      return var1 != null && var2 != null ? this.fF.put(var1, var2) : null;
   }

   private bj a(afh var1, bj var2) {
      return var1 != null && var2 != null ? this.fG.put(var1, var2) : null;
   }

   private bj a(zw var1, bj var2) {
      return var1 != null && var2 != null ? this.fH.put(var1, var2) : null;
   }

   public bj a(alz var1, zx var2) {
      zw var3 = var2.b();
      bj var4 = this.fH.get(var3);
      if (var4 != null) {
         return var4;
      } else {
         afh var5 = var1.c();
         bj var6 = this.fG.get(var5);
         if (var6 != null) {
            return var6;
         } else {
            for (Class var8 : this.fF.keySet()) {
               if (var8.isInstance(var5)) {
                  return this.fF.get(var8);
               }
            }

            return null;
         }
      }
   }

   static {
      fE.dW();
   }
}
