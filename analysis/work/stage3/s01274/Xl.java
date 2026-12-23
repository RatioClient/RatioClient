package net.badlion.a;
import mc.*;

import com.google.common.collect.Iterators;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public abstract class Xl implements Iterable<Xl.a> {
   static final boolean aNG = db.getInstance().fr().is1_16AndUp();
   private final WV aNH = new WV();
   private Boolean aNI = null;

   public abstract boolean ajn();

   public abstract String getString();

   public abstract String ajo();

   public String ajp() {
      String var1 = this.ajo();
      return var1 == null ? null : var1.replaceAll("(?i)§[0-9A-FK-OR]", "");
   }

   public abstract String ajq();

   public abstract List<Xl> ajr();

   public abstract void ajs();

   public abstract Date getDate();

   public abstract Object ajt();

   public Xl eG(String var1) {
      this.s(net.badlion.clientcommon.util.ab.mp(var1));
      return this;
   }

   public abstract Xl aju();

   public abstract Xl ajv();

   public abstract Xu ajw();

   public abstract void c(Xu var1);

   public abstract boolean ajx();

   public abstract boolean ajy();

   public abstract String ajz();

   public abstract Xl s(Xl var1);

   public abstract void setDate(Date var1);

   public abstract String ajA();

   public abstract Xl a(String var1, Xu var2);

   public abstract <T> void a(Xg<T> var1, T var2);

   public abstract void a(WW var1);

   public void b(WW var1) {
      this.a(var1);

      for (Xl var3 : this.ajr()) {
         WW var4 = var1.ajb();
         if (var4 != null) {
            var3.b(var4);
         }
      }

      var1.visitEnd();
   }

   public List<Xl> ajB() {
      ArrayList var1 = new ArrayList();
      Xl var2 = this.aju();
      var2.ajs();
      var1.add(var2);

      for (Xl var5 : this.ajr()) {
         var1.addAll(var5.ajB());
      }

      return var1;
   }

   public Iterable<? extends Xl> er(boolean var1) {
      return new Xm(this, var1);
   }

   public Xl bd(int var1, int var2) {
      MutableInt var3 = new MutableInt(var1);
      MutableInt var4 = new MutableInt(var2);
      MutableBoolean var5 = new MutableBoolean(false);
      return this.b(new Xn(this, var5, var3, var4));
   }

   public Xl a(char var1, char var2) {
      return this.a(new Xo(this, var1, var2));
   }

   public Xl r(String var1, String var2) {
      return this.b(new Xp(this, var1, var2));
   }

   public List<Xl> q(String var1, int var2) {
      ArrayList var3 = new ArrayList();
      AtomicReference var4 = new AtomicReference(null);
      if (var2 < 0) {
         var2 = Integer.MAX_VALUE;
      }

      for (Xl.a var6 : this) {
         Xu var7 = net.badlion.clientcommon.util.ab.bBb();
         if (var6.aNY != null) {
            var7 = var6.aNY;
         }

         String[] var8 = var6.text.split(var1, var2 + 1);
         Xl var9 = net.badlion.clientcommon.util.ab.mp(var8[0]);
         var9.c(var7);
         if (var4.get() == null) {
            var4.set(var9);
         } else {
            ((Xl)var4.get()).s(var9);
         }

         if (var8.length > 1) {
            var2 -= var8.length - 1;

            for (int var10 = 1; var10 < var8.length; var10++) {
               var3.add(var4.get());
               Xl var11 = net.badlion.clientcommon.util.ab.mp(var8[var10]);
               var11.c(var7);
               var4.set(var11);
            }
         }
      }

      if (var4.get() != null) {
         var3.add(var4.get());
      }

      return var3;
   }

   public Xl ajC() {
      Pattern var1 = Pattern.compile("\\s");
      String var2 = this.ajo();
      int var3 = -1;
      int var4 = -1;
      boolean var5 = false;

      for (int var6 = 0; var6 < var2.length(); var6++) {
         char var7 = var2.charAt(var6);
         if (!var1.matcher(Character.toString(var7)).find()) {
            if (var5 && var7 == 'r') {
               var5 = false;
            } else if (Character.toString(var7).equals("§") && !var5) {
               var5 = true;
            } else {
               var5 = false;
               if (var3 == -1) {
                  var3 = var6;
               }

               var4 = var6;
            }
         }
      }

      if (var3 == -1) {
         return net.badlion.clientcommon.util.ab.bBa();
      } else {
         return var3 <= 0 && var4 >= var2.length() - 1 ? this : this.bd(var3, var4);
      }
   }

   public Xl a(Xu var1, int var2, int var3) {
      MutableInt var4 = new MutableInt(0);
      return this.a(new Xq(this, var4, var2, var3, var1));
   }

   public Xl a(Xl.b var1) {
      return this.a(var1, true);
   }

   public Xl b(Xl.b var1) {
      return this.a(var1, false);
   }

   public Xl a(Xl.b var1, boolean var2) {
      AtomicReference var3 = new AtomicReference(null);
      AtomicReference var4 = new AtomicReference<>(new Xl.a("", this.ajw()));

      label36:
      for (Xl.a var6 : this) {
         if (var2) {
            String var13 = var6.text;
            int var8 = 0;

            for (int var9 = var13.length(); var8 < var9; var8++) {
               char var10 = var13.charAt(var8);
               List var11 = var1.apply(new Xl.a(Character.toString(var10), var6.aNY));
               if (this.a(var11, var3, var4)) {
                  break label36;
               }
            }
         } else {
            List var7 = var1.apply(var6);
            if (this.a(var7, var3, var4)) {
               break;
            }
         }
      }

      if (((Xl.a)var4.get()).text != null) {
         Xl var12 = this.a(((Xl.a)var4.get()).text, ((Xl.a)var4.get()).aNY);
         if (var3.get() == null) {
            var3.set(var12);
         } else {
            ((Xl)var3.get()).s(var12);
         }
      }

      return (Xl)var3.get();
   }

   private boolean a(List<Xl.a> var1, AtomicReference<Xl> var2, AtomicReference<Xl.a> var3) {
      if (var1 == null) {
         return true;
      } else {
         for (Xl.a var5 : var1) {
            if (var5.text != null) {
               if (!Objects.equals(((Xl.a)var3.get()).aNY, var5.aNY)) {
                  Xl var6 = this.a(((Xl.a)var3.get()).text, ((Xl.a)var3.get()).aNY);
                  if (var2.get() == null) {
                     var2.set(var6);
                  } else {
                     ((Xl)var2.get()).s(var6);
                  }

                  var3.set(new Xl.a("", var5.aNY));
               }

               StringBuilder var10000 = new StringBuilder();
               Xl.a var10002 = (Xl.a)var3.get();
               var10002.text = var10000.append(var10002.text).append(var5.text).toString();
            }
         }

         return false;
      }
   }

   public boolean a(Xl.c var1, boolean var2) {
      return this.a(var1, var2, false);
   }

   public boolean a(Xl.c var1, boolean var2, boolean var3) {
      for (Xl.a var5 : this) {
         if (var3) {
            String var11 = var5.text;
            int var7 = 0;

            for (int var8 = var11.length(); var7 < var8; var7++) {
               char var9 = var11.charAt(var7);
               Xl.d var10 = var1.a(new Xl.a(Character.toString(var9), var5.aNY));
               if (var10.aOd) {
                  return var10.state;
               }

               var2 &= var10.state;
            }
         } else {
            Xl.d var6 = var1.a(var5);
            if (var6.aOd) {
               return var6.state;
            }

            var2 &= var6.state;
         }
      }

      return var2;
   }

   public abstract Iterator<Xl> ajD();

   @Override
   public Iterator<Xl.a> iterator() {
      Iterator var1 = !this.ajy() && !db.getInstance().fr().is1_19AndUp() ? null : this.ajD();
      Iterator var2;
      if (var1 != null) {
         var2 = var1;
      } else {
         var2 = a(null, this, !this.ajn() && aNG);
      }

      return new Xr(this, var2);
   }

   public Xl e(WY var1) {
      this.c(this.ajw().f(var1));
      return this;
   }

   public Xl dI(int var1) {
      this.c(this.ajw().dK(var1));
      return this;
   }

   public Xl b(UW.a var1, Xl var2) {
      this.c(this.ajw().c(var1, var2));
      return this;
   }

   public Xl b(UV.a var1, String var2) {
      this.c(this.ajw().c(var1, var2));
      return this;
   }

   public Xl a(WY var1, int var2) {
      return net.badlion.clientcommon.util.ab.a(this, var1, var2);
   }

   public Xl dJ(int var1) {
      return net.badlion.clientcommon.util.ab.d(this, var1);
   }

   public List<Xl> H(List<String> var1) {
      if (var1.isEmpty()) {
         return Collections.emptyList();
      } else {
         ArrayList var2 = new ArrayList();
         Xl var3 = this.r("\n", "");
         Object var4 = var3.ajB();
         String var5 = WY.getTextWithoutFormattingCodes(var3.ajq());
         Xl var6 = null;
         int var7 = 0;
         int var8 = 0;

         for (String var10 : var1) {
            String var11 = WY.getTextWithoutFormattingCodes(var10);
            if (var5.contains(var11)) {
               while (var7 < var4.size()) {
                  Xl var12 = (Xl)var4.get(var7);
                  var7++;
                  String var13 = var12.ajq();
                  String var14 = WY.getTextWithoutFormattingCodes(var13);
                  if (var8 + var14.length() > var11.length()) {
                     StringBuilder var15 = new StringBuilder();
                     StringBuilder var16 = new StringBuilder();
                     int var17 = 0;

                     for (int var18 = var14.length(); var17 < var18; var17++) {
                        char var19 = var14.charAt(var17);
                        if (var8 + var17 < var11.length()) {
                           var15.append(var19);
                        } else {
                           var16.append(var19);
                        }
                     }

                     Xl var21 = net.badlion.clientcommon.util.ab.mp(var15.toString());
                     Xl var22 = net.badlion.clientcommon.util.ab.mp(var16.toString());
                     var21.c(var12.ajw());
                     var22.c(var12.ajw());
                     if (var6 == null) {
                        var6 = var21;
                     } else {
                        var6.s(var21);
                     }

                     var2.add(var6);
                     var6 = null;
                     var8 = 0;
                     ArrayList var23 = new ArrayList();

                     for (int var20 = var7; var20 < var4.size(); var20++) {
                        if (var20 == var7) {
                           var23.add(var22);
                        }

                        var23.add(var4.get(var20));
                     }

                     var7 = 0;
                     var4 = var23;
                     break;
                  }

                  if (var6 == null) {
                     var6 = var12;
                  } else {
                     var6.s(var12);
                  }

                  var8 += var14.length();
                  if (var8 == var11.length()) {
                     var2.add(var6);
                     var6 = null;
                     var8 = 0;
                     break;
                  }
               }
            }
         }

         return var2;
      }
   }

   public boolean ajE() {
      if (this.aNH.aNv.isSet()) {
         return this.aNH.aNv.get();
      } else {
         if (db.getInstance().fr().is1_16AndUp()) {
            for (Xl.a var2 : this) {
               if (var2.aNY != null && var2.aNY.ajE()) {
                  return this.aNH.aNv.A(true);
               }
            }
         }

         return this.aNH.aNv.A(false);
      }
   }

   public WV ajF() {
      return this.aNH;
   }

   public boolean ajG() {
      if (!db.getInstance().fr().is1_16AndUp()) {
         return false;
      } else if (this.aNI != null) {
         return this.aNI;
      } else {
         for (Xl.a var2 : this) {
            String var3 = var2.text;

            for (int var4 = 0; var4 < var3.length(); var4++) {
               int var5 = var3.codePointAt(var4);
               if (var5 > 255 && !Character.isLetterOrDigit(var5) && net.badlion.clientcommon.util.h.ic(var5)) {
                  this.aNI = Boolean.TRUE;
                  return true;
               }
            }
         }

         this.aNI = Boolean.FALSE;
         return false;
      }
   }

   private static Iterator<Xl> a(Xl var0, Xl var1, boolean var2) {
      if (var2 && var0 != null) {
         Xu var4 = var0.ajw();
         if (var4.isPresent()) {
            Xl var3 = var1.ajv();
            var3.c(var3.ajw().d(var4));
            return Iterators.concat(Iterators.singletonIterator(var3), a(var3, var1.ajr(), var2));
         }
      }

      return Iterators.concat(Iterators.singletonIterator(var1), a(var1, var1.ajr(), var2));
   }

   private static Iterator<Xl> a(Xl var0, Iterable<Xl> var1, boolean var2) {
      return Iterators.concat(Iterators.transform(var1.iterator(), new Xs(var0, var2)));
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 instanceof Xl) {
         Xl var2 = (Xl)var1;
         Iterator var3 = this.iterator();
         Iterator var4 = var2.iterator();
         if (var3.hasNext() && var4.hasNext()) {
            Xl.a var5 = (Xl.a)var3.next();
            Xl.a var6 = (Xl.a)var4.next();
            return var5.equals(var6);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static class a {
      public Xu aNY;
      public String text;

      public a(String var1, Xu var2) {
         this.aNY = var2;
         this.text = var1;
      }

      @Override
      public int hashCode() {
         int var1 = this.text == null ? 0 : this.text.hashCode();
         int var2 = this.aNY == null ? 0 : this.aNY.hashCode();
         return var1 ^ var2;
      }

      @Override
      public boolean equals(Object var1) {
         if (!(var1 instanceof Xl.a)) {
            return false;
         } else {
            Xl.a var2 = (Xl.a)var1;
            return Objects.equals(var2.text, this.text) && Objects.equals(var2.aNY, this.aNY);
         }
      }
   }

   public interface b {
      List<Xl.a> apply(Xl.a var1);
   }

   public interface c {
      Xl.d a(Xl.a var1);
   }

   public static final class d {
      public static final Xl.d aNZ = new Xl.d(true, true);
      public static final Xl.d aOa = new Xl.d(false, true);
      public static final Xl.d aOb = new Xl.d(true, false);
      public static final Xl.d aOc = new Xl.d(false, false);
      public final boolean state;
      public final boolean aOd;

      private d(boolean var1, boolean var2) {
         this.state = var1;
         this.aOd = var2;
      }
   }
}
