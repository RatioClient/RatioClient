package net.badlion.clientcommon.util;
import mc.*;

import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.RandomAccess;
import net.badlion.a.WX;
import net.badlion.a.WY;
import net.badlion.a.XE;
import net.badlion.a.Xg;
import net.badlion.a.Xl;
import net.badlion.a.Xu;
import net.badlion.a.db;

public class ab {
   public static final byte cEs = 1;
   public static final byte cEt = 2;
   public static final byte cEu = 4;
   public static final byte cEv = 8;
   public static final byte cEw = 16;
   public static final byte cEx = 32;
   public static final byte cEy = 63;

   public static Xl a(Xl var0, WY var1, int var2) {
      Xu var3 = var0.ajw();
      var3 = var3.f(var1);
      var3 = a(var3, var2);
      var0.c(var3);
      return var0;
   }

   public static Xl d(Xl var0, int var1) {
      Xu var2 = var0.ajw();
      var0.c(a(var2, var1));
      return var0;
   }

   public static Xl a(String var0, WY var1, int var2) {
      return a(mp(var0), var1, var2);
   }

   public static Xl F(String var0, int var1) {
      return d(mp(var0), var1);
   }

   public static Xl a(Xl var0, Xl var1) {
      Xl var2 = bBa();
      var2.s(var0);
      var2.s(var1);
      return var2;
   }

   public static Xl a(Xl var0, Xl var1, Xl var2) {
      Xl var3 = bBa();
      var3.s(var0);
      var3.s(var1);
      var3.s(var2);
      return var3;
   }

   public static Xl a(Xl var0, Xl var1, Xl var2, Xl var3) {
      Xl var4 = bBa();
      var4.s(var0);
      var4.s(var1);
      var4.s(var2);
      var4.s(var3);
      return var4;
   }

   public static Xl a(Xl var0, Xl var1, Xl var2, Xl var3, Xl var4) {
      Xl var5 = bBa();
      var5.s(var0);
      var5.s(var1);
      var5.s(var2);
      var5.s(var3);
      var5.s(var4);
      return var5;
   }

   public static Xl b(Xl... var0) {
      Xl var1 = bBa();

      for (Xl var5 : var0) {
         var1.s(var5);
      }

      return var1;
   }

   public static Xl b(Xl var0, Xl var1, Xl var2) {
      return a(var1, var0, var2);
   }

   public static Xl b(Xl var0, Xl var1, Xl var2, Xl var3) {
      return a(var1, var0, var2, var0, var3);
   }

   public static Xl a(Xl var0, Xl var1, Xl... var2) {
      Xl var3 = bBa();
      var3.s(var1);
      if (var2.length == 0) {
         return var3;
      } else {
         var3.s(var0.aju());
         return b(var0, var3, var2);
      }
   }

   public static Xl a(Xl var0, Xl... var1) {
      Xl var2 = bBa();
      return var1.length == 0 ? var2 : b(var0, var2, var1);
   }

   public static Xl a(Xl var0, Xl var1, Iterable<Xl> var2) {
      Xl var3 = bBa();
      Iterator var4 = var2.iterator();
      var3.s(var1);
      if (!var4.hasNext()) {
         return var3;
      } else {
         var3.s(var0.aju());
         a(var0, var3, var4);
         return var3;
      }
   }

   public static Xl a(Xl var0, Iterable<Xl> var1) {
      Xl var2 = bBa();
      Iterator var3 = var1.iterator();
      if (var3.hasNext()) {
         a(var0, var2, var3);
      }

      return var2;
   }

   public static Xl a(Xl var0, Xl var1, List<Xl> var2) {
      Xl var3 = bBa();
      var3.s(var1);
      return a(var0, var2, var3, true);
   }

   public static Xl a(Xl var0, List<Xl> var1) {
      Xl var2 = bBa();
      return a(var0, var1, var2, false);
   }

   public static Xl b(String var0, WY var1, int var2) {
      return a(mp(var0), var1, var2);
   }

   public static Xl G(String var0, int var1) {
      return d(mp(var0), var1);
   }

   public static Xl a(String var0, WY var1) {
      return mp(var0).e(var1);
   }

   public static Xl mp(String var0) {
      return db.jd.dU(Objects.requireNonNull(var0, "text"));
   }

   public static Xl a(char var0, WY var1, int var2) {
      return a(l(var0), var1, var2);
   }

   public static Xl a(char var0, WY var1) {
      return l(var0).e(var1);
   }

   public static Xl l(char var0) {
      return mp(Character.toString(var0));
   }

   public static Xl p(String var0, Object... var1) {
      return db.jd.e(Objects.requireNonNull(var0, "translation"), var1);
   }

   public static Xl mq(String var0) {
      return db.jd.dV(Objects.requireNonNull(var0, "keybind"));
   }

   public static Xl af(String var0, String var1) {
      return db.jd.m(Objects.requireNonNull(var0, "name"), Objects.requireNonNull(var1, "objective"));
   }

   public static Xl f(String var0, Xl var1) {
      return db.jd.b(Objects.requireNonNull(var0, "selector"), var1);
   }

   public static Xl mr(String var0) {
      return WY.getComponentWithFormattingCodesFromParagraph(Objects.requireNonNull(var0, "text"));
   }

   public static List<Xl> aO(List<String> var0) {
      return WY.transformToComponents(var0);
   }

   public static List<Xl> aP(List<String> var0) {
      return WY.convertToComponents(var0);
   }

   public static Xl bAZ() {
      return mp("\n");
   }

   public static Xl bBa() {
      return mp("");
   }

   public static <T> Xg<T> b(Xg<T> var0) {
      return db.jd.a(var0);
   }

   public static Xu bBb() {
      return db.jd.abN();
   }

   public static Xu bBc() {
      return bBb().ajN();
   }

   public static Object[] m(Object[] var0) {
      if (var0.getClass().getComponentType() != Object.class) {
         Object[] var1 = new Object[var0.length];
         System.arraycopy(var0, 0, var1, 0, var0.length);
         var0 = var1;
      }

      int var4 = 0;

      for (int var2 = var0.length; var4 < var2; var4++) {
         Object var3 = var0[var4];
         if (var3 instanceof String) {
            var3 = mp(var3.toString());
         }

         var0[var4] = db.jd.w(var3);
      }

      return var0;
   }

   public static Object[] n(Object[] var0) {
      int var1 = 0;

      for (int var2 = var0.length; var1 < var2; var1++) {
         Object var3 = var0[var1];
         if (var3 instanceof Xl) {
            var0[var1] = ((Xl)var3).ajt();
         }
      }

      return var0;
   }

   public static Xl G(Xl var0) {
      WX var1 = new WX();
      var0.b(new XE(var1));
      return var1.kE();
   }

   public static Xl H(Xl var0) {
      if (var0.ajn()) {
         WX var1 = new WX();
         var0.b(var1);
         return var1.kE();
      } else {
         return var0;
      }
   }

   private static Xu a(Xu var0, int var1) {
      if ((var1 & 32) != 0) {
         var0 = var0.ajN();
      }

      if ((var1 & 1) != 0) {
         var0 = var0.es(true);
      }

      if ((var1 & 2) != 0) {
         var0 = var0.et(true);
      }

      if ((var1 & 4) != 0) {
         var0 = var0.eu(true);
      }

      if ((var1 & 8) != 0) {
         var0 = var0.ev(true);
      }

      if ((var1 & 16) != 0) {
         var0 = var0.ew(true);
      }

      return var0;
   }

   private static Xl b(Xl var0, Xl var1, Xl[] var2) {
      int var3 = 0;

      for (int var4 = var2.length - 1; var3 < var4; var3++) {
         var1.s(var2[var3]);
         var1.s(var0.aju());
      }

      var1.s(var2[var3]);
      return var1;
   }

   private static void a(Xl var0, Xl var1, Iterator<Xl> var2) {
      boolean var3 = var2.hasNext();

      while (var3) {
         Xl var4 = (Xl)var2.next();
         var1.s(var4);
         if (var3 = var2.hasNext()) {
            var1.s(var0.aju());
         }
      }
   }

   private static Xl a(Xl var0, List<Xl> var1, Xl var2, boolean var3) {
      if (var1.size() == 0) {
         return var2;
      } else {
         if (var3) {
            var2.s(var0.aju());
         }

         if (var1 instanceof RandomAccess) {
            a(var0, var1, var2);
         } else {
            a(var2, var0, var1.iterator());
         }

         return var2;
      }
   }

   private static void a(Xl var0, List<Xl> var1, Xl var2) {
      int var3 = 0;

      for (int var4 = var1.size() - 1; var3 < var4; var3++) {
         var2.s((Xl)var1.get(var3));
         var2.s(var0.aju());
      }

      var2.s((Xl)var1.get(var3));
   }
}
