package net.badlion.a;
import mc.AhuNames;
import mc.CqANames;
import mc.*;
import static mc.cq.a.values;
import static mc.cq.a.a;
import static mc.cq.a.b;
import static mc.cq.a.c;
import mc.afh;
import mc.ahu;
import mc.ahw;
import mc.aiw;
import mc.alz;
import mc.aml;
import mc.amm;
import mc.amo;
import mc.cj;
import mc.co;
import mc.cq;
import mc.df;


import java.util.Locale;
import org.apache.logging.log4j.LogManager;

public class cc {
   public static final cc gI = new cc();
   private static final cq[][] gJ = new cq[cq.n.length][];
   private static final ahw.a[][] gL = new ahw.a[CqANames.size()][];
   private static final aiw.a[][] gM = new aiw.a[values().length][];

   public boolean b(awP var1, cq var2, boolean var3) {
      if (var1 == null) {
         return false;
      } else {
         try {
            awF var4 = var1.eh();
            net.badlion.a.axa var5 = this.b(var4, var2, var3);
            this.a(var1, var2);
            var1.a(var5);

            for (UT var7 : var1.eh().bkN()) {
               var1.a(var7);
            }

            return true;
         } catch (cc.a var8) {
            LogManager.getLogger().error(var8.getMessage());
         } catch (Exception var9) {
            LogManager.getLogger().fatal("Something went wrong!", var9);
         }

         return false;
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void a(awP var1, cq var2) {
      XH var3 = var1.em();
      switch (var2) {
         case a:
         case b:
            int var6 = (var1.eh().getWidth() - var1.eh().getLength()) / 2;
            var3.Q(var3.getX() + var6, var3.getY(), var3.getZ() - var6);
            break;
         case c:
         case d:
            int var5 = (var1.eh().getWidth() - var1.eh().getHeight()) / 2;
            var3.Q(var3.getX() + var5, var3.getY() - var5, var3.getZ());
            break;
         case e:
         case f:
            int var4 = (var1.eh().getHeight() - var1.eh().getLength()) / 2;
            var3.Q(var3.getX(), var3.getY() + var4, var3.getZ() - var4);
      }
   }

   public net.badlion.a.axa b(awF var1, cq var2, boolean var3) throws cc.a {
      df var4 = this.a(var2, var1.getWidth(), var1.getHeight(), var1.getLength());
      net.badlion.a.axa var5 = new net.badlion.a.axa(var1.getIcon(), var4.n(), var4.o(), var4.p());
      XH var6 = new XH();
      XH var7 = new XH();

      for (cj var9 : cj.b(new cj(0, 0, 0), new cj(var1.getWidth() - 1, var1.getHeight() - 1, var1.getLength() - 1))) {
         var7.Q(var9.n(), var9.o(), var9.p());
         alz var10 = ((aQE)var1.k(var7)).bJL();
         alz var11 = this.b(var10, var2, var3);
         var5.a(this.b(var7, var2, var4, var6), new aQE(var11));
      }

      for (UT var14 : var1.bkN()) {
         Xk var15 = var14.ZB();
         var14.c(this.b(var15, var2, var4, var6));
         var5.a(var14.ZB(), var14);
      }

      return var5;
   }

   private df a(cq var1, int var2, int var3, int var4) throws cc.a {
      switch (var1) {
         case a:
         case b:
            return new df(var4, var3, var2);
         case c:
         case d:
            return new df(var3, var2, var4);
         case e:
         case f:
            return new df(var2, var4, var3);
         default:
            throw new cc.a("'%s' is not a valid axis!", var1.l());
      }
   }

   private Xk b(Xk var1, cq var2, df var3, XH var4) throws cc.a {
      switch (var2) {
         case a:
            return var4.Q(var1.getZ(), var1.getY(), var3.p() - 1 - var1.getX());
         case b:
            return var4.Q(var3.n() - 1 - var1.getZ(), var1.getY(), var1.getX());
         case c:
            return var4.Q(var3.n() - 1 - var1.getY(), var1.getX(), var1.getZ());
         case d:
            return var4.Q(var1.getY(), var3.o() - 1 - var1.getX(), var1.getZ());
         case e:
            return var4.Q(var1.getX(), var3.o() - 1 - var1.getZ(), var1.getY());
         case f:
            return var4.Q(var1.getX(), var1.getZ(), var3.p() - 1 - var1.getY());
         default:
            throw new cc.a("'%s' is not a valid axis!", var2.l());
      }
   }

   private alz b(alz var1, cq var2, boolean var3) throws cc.a {
      amo var4 = bY.a(var1, "facing");
      if (var4 instanceof aml) {
         Comparable var5 = var1.b(var4);
         if (var5 instanceof cq) {
            cq var6 = b(var2, (cq)var5);
            if (var4.c().contains(var6)) {
               return var1.a(var4, var6);
            }
         }
      } else if (var4 instanceof amm) {
         if (ahu.a.class.isAssignableFrom(var4.b())) {
            ahu.a var9 = (ahu.a)var1.b(var4);
            ahu.a var11 = b(var2, var9);
            if (var4.c().contains(var11)) {
               return var1.a(var4, var11);
            }
         }
      } else if (var4 != null) {
         LogManager.getLogger().error("'{}': found 'facing' property with unknown type {}", afh.c.c(var1.c()), var4.getClass().getSimpleName());
      }

      amo var10 = bY.a(var1, "axis");
      if (var10 instanceof amm) {
         if (cq.a.class.isAssignableFrom(var10.b())) {
            cq.a var13 = (cq.a)var1.b(var10);
            cq.a var15 = a(var2, var13);
            return var1.a(var10, var15);
         }

         if (ahw.a.class.isAssignableFrom(var10.b())) {
            ahw.a var12 = (ahw.a)var1.b(var10);
            ahw.a var7 = a(var2, var12);
            return var1.a(var10, var7);
         }
      } else if (var10 != null) {
         LogManager.getLogger().error("'{}': found 'axis' property with unknown type {}", afh.c.c(var1.c()), var10.getClass().getSimpleName());
      }

      amo var14 = bY.a(var1, "variant");
      if (var14 instanceof amm && aiw.a.class.isAssignableFrom(var14.b())) {
         aiw.a var16 = (aiw.a)var1.b(var14);
         aiw.a var8 = a(var2, var16);
         return var1.a(var14, var8);
      } else if (var3 || var4 == null && var10 == null) {
         return var1;
      } else {
         throw new cc.a("'%s' cannot be rotated around '%s'", afh.c.c(var1.c()), var2);
      }
   }

   private static cq b(cq var0, cq var1) {
      return gJ[var0.ordinal()][var1.ordinal()];
   }

   private static cq.a a(cq var0, cq.a var1) {
      return CqANames.row(var0.k().ordinal())[var1.ordinal()];
   }

   private static ahw.a a(cq var0, ahw.a var1) {
      return gL[var0.k().ordinal()][var1.ordinal()];
   }

   private static aiw.a a(cq var0, aiw.a var1) {
      return gM[var0.k().ordinal()][var1.ordinal()];
   }

   private static ahu.a b(cq var0, ahu.a var1) {
      cq var2;
      if (var0.k().b() && var1.c().k().b()) {
         var2 = var1 != AhuNames.gConst() && var1 != AhuNames.aConst() ? cq.e : cq.c;
      } else {
         var2 = var1.c();
      }

      cq var3 = b(var0, var1.c());
      return AhuNames.resolve(var3, var2);
   }

   static {
      gJ[cq.a.ordinal()] = new cq[]{cq.a, cq.b, cq.e, cq.f, cq.d, cq.c};
      gJ[cq.b.ordinal()] = new cq[]{cq.a, cq.b, cq.f, cq.e, cq.c, cq.d};
      gJ[cq.c.ordinal()] = new cq[]{cq.f, cq.e, cq.c, cq.d, cq.a, cq.b};
      gJ[cq.d.ordinal()] = new cq[]{cq.e, cq.f, cq.c, cq.d, cq.b, cq.a};
      gJ[cq.e.ordinal()] = new cq[]{cq.c, cq.d, cq.b, cq.a, cq.e, cq.f};
      gJ[cq.f.ordinal()] = new cq[]{cq.d, cq.c, cq.a, cq.b, cq.e, cq.f};
      CqANames.row(0, CqANames.of(CqANames.c(0), CqANames.c(2), CqANames.c(1)));
      CqANames.row(1, CqANames.of(CqANames.c(2), CqANames.c(1), CqANames.c(0)));
      CqANames.row(2, CqANames.of(CqANames.c(1), CqANames.c(0), CqANames.c(2)));
      gL[0] = new ahw.a[]{CqANames.ahwC(0), CqANames.ahwC(2), CqANames.ahwC(1), CqANames.ahwC(3)};
      gL[1] = new ahw.a[]{CqANames.ahwC(2), CqANames.ahwC(1), CqANames.ahwC(0), CqANames.ahwC(3)};
      gL[2] = new ahw.a[]{CqANames.ahwC(1), CqANames.ahwC(0), CqANames.ahwC(2), CqANames.ahwC(3)};
      gM[a.ordinal()] = new aiw.a[]{aiwNames.A, aiwNames.B, aiwNames.E, aiwNames.D, aiwNames.C};
      gM[b.ordinal()] = new aiw.a[]{aiwNames.A, aiwNames.B, aiwNames.C, aiwNames.E, aiwNames.D};
      gM[c.ordinal()] = new aiw.a[]{aiwNames.A, aiwNames.B, aiwNames.D, aiwNames.C, aiwNames.E};
   }

   public static class a extends Exception {
      a(String var1, Object... var2) {
         super(String.format(Locale.ROOT, var1, var2));
      }
   }
}
