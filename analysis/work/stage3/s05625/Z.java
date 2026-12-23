package net.badlion.clientcommon.util;
import mc.*;

import net.badlion.a.Vt;
import net.badlion.a.WV;
import net.badlion.a.WY;
import net.badlion.a.Xg;
import net.badlion.a.Xl;
import net.badlion.a.Xu;
import net.badlion.a.db;
import org.apache.commons.lang3.mutable.MutableInt;

public class Z {
   private static final Xg<MutableInt> cEq = db.jd.a(new Z.a(null));

   public static void a(Xl var0, MutableInt var1) {
      var0.a(cEq, var1);
   }

   public static int E(Xl var0) {
      WV var1 = var0.ajF();
      if (var1.aNw.isSet()) {
         return var1.aNw.get();
      } else {
         MutableInt var2 = new MutableInt();
         var0.a(cEq, var2);
         return var1.aNw.A(var2.intValue());
      }
   }

   public static <T> void a(Xl var0, Xg<T> var1, T var2) {
      var1.o(var2);
      boolean var3 = false;

      label37:
      for (Xl var5 : var0.er(true)) {
         Xu var6 = var5.ajw();
         String var7 = var5.getString();
         int var8 = 0;

         for (int var9 = var7.length(); var8 < var9; var8++) {
            char var10 = var7.charAt(var8);
            if (var3) {
               char var11 = var7.charAt(var8);
               WY var12 = WY.getValueByCode(var11);
               if (var12 != null) {
                  var6 = var12 == WY.RESET ? ab.bBc() : var6.g(var12);
               }

               var3 = false;
            } else if (var10 == 167) {
               var3 = true;
            } else if (!var1.a(var10, var6, var2)) {
               break label37;
            }
         }
      }

      var1.n(var2);
   }

   public static String F(Xl var0) {
      StringBuilder var1 = new StringBuilder();
      boolean var2 = false;

      for (Xl var4 : var0.er(true)) {
         String var5 = var4.getString();
         Xu var6 = var4.ajw();
         String var7 = var6.ajO();
         if (var2) {
            if (!var6.hasColor()) {
               var1.append('§').append('r');
            }

            if (!var5.isEmpty()) {
               var1.append(var5.charAt(0));
               if (var7.length() > 2) {
                  var1.append(var7, 2, var7.length());
               }

               if (var5.length() > 1) {
                  var1.append(var5, 1, var5.length());
               }
            }

            var2 = false;
         } else {
            var1.append(var7);
            if (!var5.isEmpty() && var5.charAt(var5.length() - 1) == 167) {
               var2 = true;
            }

            var1.append(var5);
         }
      }

      return var1.toString();
   }

   private static final class a implements Xg<MutableInt> {
      private static final Vt cEr = db.minecraft.UO();

      private a() {
      }

      public void c(MutableInt var1) {
      }

      public boolean a(int var1, Xu var2, MutableInt var3) {
         int var4 = cEr.h((char)var1);
         if (var4 > 0 && var2.isBold()) {
            var4 = (int)(var4 + cEr.acb());
         }

         var3.setValue(var3.intValue() + var4);
         return true;
      }

      public void d(MutableInt var1) {
      }
   }
}
