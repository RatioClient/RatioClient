package net.badlion.a;
import mc.*;

import java.util.Optional;
import org.jetbrains.annotations.NotNull;

public class asp {
   @NotNull
   public static Vg a(Vl var0, int var1, String var2, boolean var3) {
      Vg var4 = db.minecraft.UW().a(var0, 1, var1);
      if (var2 != null) {
         var4.dR(var2);
      }

      if (var3) {
         var4.k("protection", 1);
      }

      return var4;
   }

   @NotNull
   public static Vg a(UX var0, int var1, String var2, boolean var3) {
      if (var0 == UX.TRAPDOOR && db.getInstance().fr().is1_14AndUp()) {
         var0 = UX.OAK_TRAPDOOR;
      }

      Vg var4 = db.minecraft.UW().a(var0, 1, var1);
      if (var2 != null) {
         var4.dR(var2);
      }

      if (var3) {
         var4.k("protection", 1);
      }

      return var4;
   }

   @NotNull
   public static Vg i(String var0, String var1, String var2) {
      Vg var3;
      if (db.getInstance().fr().is1_14AndUp()) {
         var3 = db.minecraft.UW().b(UX.PLAYER_HEAD);
      } else {
         var3 = db.minecraft.UW().a(Vl.SKULL, 1, 3);
      }

      VN var4 = db.minecraft.Vp().adw();
      VN var5 = db.minecraft.Vp().adw();
      VN var6 = db.minecraft.Vp().adw();
      VO var7 = db.minecraft.Vp().adx();
      VN var8 = db.minecraft.Vp().adw();
      if (db.getInstance().fr().is1_20_6AndUp()) {
         var3.l(var1, asB.ke(var2));
      } else {
         var8.setString("Value", asB.ke(var2));
         var7.g(var8);
         var6.a("textures", var7);
         var5.a("Properties", var6);
         if (db.getInstance().fr().is1_16AndUp()) {
            var5.b("Id", ka(var1));
         } else {
            var5.setString("Id", var1);
         }

         var4.a("SkullOwner", var5);
         var3.e(var4);
      }

      if (var0 != null) {
         var3.dR(var0);
      }

      return var3;
   }

   public static String X(UI var0) {
      Vg var1 = var0.XB();
      if (var1 != null && var1.kC().aad()) {
         VN var2 = var1.aaN();
         if (var2 == null) {
            return null;
         } else {
            VN var3 = var2.en("SkullOwner");
            if (var3 == null) {
               return null;
            } else {
               VN var4 = var3.en("Properties");
               if (var4 == null) {
                  return null;
               } else {
                  VO var5 = var4.n("textures", 10);
                  return var5 == null ? null : var5.cY(0).getString("Value");
               }
            }
         }
      } else {
         return null;
      }
   }

   public static int[] ka(String var0) {
      String var1 = var0.replace("-", "");
      int[] var2 = new int[4];

      for (int var3 = 0; var3 < 4; var3++) {
         String var4 = var1.substring(var3 * 8, var3 * 8 + 8);
         int var5 = (int)Long.parseLong(var4, 16);
         var2[var3] = var5;
      }

      return var2;
   }

   @NotNull
   public static Vg c(String var0, String var1, int var2) {
      Vg var3 = a(Vl.ENCHANTED_BOOK, 0, var0, false);
      VN var4 = db.minecraft.Vp().adw();
      VN var5 = db.minecraft.Vp().adw();
      VN var6 = db.minecraft.Vp().adw();
      var6.setString(var1, Integer.toString(var2));
      var5.a("enchantments", var6);
      var3.e(var4);
      return var3;
   }

   @NotNull
   public static Vg a(String var0, int var1, String var2) {
      Vg var3;
      if (db.getInstance().fr().is1_14AndUp()) {
         var3 = a(Vl.SPLASH_POTION, 0, var0, false);
         VN var4 = null;
         if (var3.aaM()) {
            var4 = var3.aaN();
         }

         if (var4 == null) {
            var4 = db.jd.abO();
         }

         var4.setString("Potion", var2);
         var3.e(var4);
      } else {
         var3 = a(Vl.POTION, var1, var0, false);
      }

      return var3;
   }

   public static String ad(@NotNull Vg var0) {
      if (var0.isEmpty()) {
         return null;
      } else {
         if (var0.aaM()) {
            Optional var1 = var0.aaO();
            if (var1.isPresent()) {
               return ((VN)var1.get()).getString("id");
            }
         }

         return null;
      }
   }

   public static boolean ae(Vg var0) {
      String var1 = ad(var0);
      return var1 == null ? false : var1.equals("POWER_TALISMAN") || var1.equals("POWER_RING") || var1.equals("POWER_ARTIFACT");
   }
}
