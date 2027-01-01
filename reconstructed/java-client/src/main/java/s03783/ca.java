package net.badlion.a;
import mc.*;
import mc.ahu;
import mc.afh;
import mc.ahu;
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

public class ca {
   public static final ca gH = new ca();

   public boolean a(awP var1, cq var2, boolean var3) {
      if (var1 == null) {
         return false;
      } else {
         try {
            awF var4 = var1.eh();
            net.badlion.a.axa var5 = this.a(var4, var2, var3);
            var1.a(var5);

            for (UT var7 : var1.eh().bkN()) {
               var1.a(var7);
            }

            return true;
         } catch (ca.a var8) {
            LogManager.getLogger().error(var8.getMessage());
         } catch (Exception var9) {
            LogManager.getLogger().fatal("Something went wrong!", var9);
         }

         return false;
      }
   }

   public net.badlion.a.axa a(awF var1, cq var2, boolean var3) throws ca.a {
      df var4 = new df(var1.getWidth(), var1.getHeight(), var1.getLength());
      net.badlion.a.axa var5 = new net.badlion.a.axa(var1.getIcon(), var4.n(), var4.o(), var4.p());
      XH var6 = new XH();
      XH var7 = new XH();

      for (cj var9 : cj.b(new cj(0, 0, 0), new cj(var1.getWidth() - 1, var1.getHeight() - 1, var1.getLength() - 1))) {
         var7.Q(var9.n(), var9.o(), var9.p());
         alz var10 = ((aQE)var1.k(var7)).bJL();
         alz var11 = this.a(var10, var2, var3);
         var5.a(this.a(var7, var2, var4, var6), new aQE(var11));
      }

      for (UT var14 : var1.bkN()) {
         Xk var15 = var14.ZB();
         var14.c(this.a(var15, var2, var4, var6));
         var5.a(var14.ZB(), var14);
      }

      return var5;
   }

   private XH a(Xk var1, cq var2, df var3, XH var4) throws ca.a {
      switch (var2) {
         case a:
         case b:
            return var4.Q(var1.getX(), var3.o() - 1 - var1.getY(), var1.getZ());
         case c:
         case d:
            return var4.Q(var1.getX(), var1.getY(), var3.p() - 1 - var1.getZ());
         case e:
         case f:
            return var4.Q(var3.n() - 1 - var1.getX(), var1.getY(), var1.getZ());
         default:
            throw new ca.a("'%s' is not a valid axis!", var2.l());
      }
   }

   private alz a(alz var1, cq var2, boolean var3) throws ca.a {
      amo var4 = bY.a(var1, "facing");
      if (var4 instanceof aml) {
         Comparable var5 = var1.b(var4);
         if (var5 instanceof cq) {
            cq var6 = a(var2, (cq)var5);
            if (var4.c().contains(var6)) {
               return var1.a(var4, var6);
            }
         }
      } else if (var4 instanceof amm) {
         if (ahu.a.class.isAssignableFrom(var4.b())) {
            ahu.a var7 = (ahu.a)var1.b(var4);
            ahu.a var8 = a(var2, var7);
            if (var4.c().contains(var8)) {
               return var1.a(var4, var8);
            }
         }
      } else if (var4 != null) {
         LogManager.getLogger().error("'{}': found 'facing' property with unknown type {}", afh.c.c(var1.c()), var4.getClass().getSimpleName());
      }

      if (!var3 && var4 != null) {
         throw new ca.a("'%s' cannot be flipped across '%s'", afh.c.c(var1.c()), var2);
      } else {
         return var1;
      }
   }

   private static cq a(cq var0, cq var1) {
      return var0.k() == var1.k() ? var1.d() : var1;
   }

   private static ahu.a ahu_a_bridge(cq var0, cq var1) {
      try {
         return (ahu.a)Class.forName("ahu$a")
            .getDeclaredMethod("a", cq.class, cq.class)
            .invoke(null, var0, var1);
      } catch (Throwable var2) {
         throw new RuntimeException(var2);
      }
   }

   private static ahu.a a(cq var0, ahu.a var1) {
      if (var0.k() != var1.c().k()) {
         return var1;
      } else {
         ahu.a F = Enum.valueOf(ahu.a.class, "f");
         ahu.a H = Enum.valueOf(ahu.a.class, "h");
         ahu.a G = Enum.valueOf(ahu.a.class, "g");
         ahu.a A = Enum.valueOf(ahu.a.class, "a");
         cq var2;
         if (var1 == F || var1 == H) {
            var2 = cq.c;
         } else if (var1 != G && var1 != A) {
            var2 = var1.c();
         } else {
            var2 = cq.e;
         }

         cq var3 = a(var0, var1.c());
         return ahu_a_bridge(var3, var2);
      }
   }

   public static class a extends Exception {
      a(String var1, Object... var2) {
         super(String.format(Locale.ROOT, var1, var2));
      }
   }
}
