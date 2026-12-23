package net.badlion.clientcommon.util;
import mc.*;

import java.util.Locale;
import net.badlion.a.UX;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.Vm;
import net.badlion.a.db;
import org.jetbrains.annotations.NotNull;

public final class aW {
   @NotNull
   public static Vg H(String var0, int var1) {
      Vg var2 = Vm.aLl;

      try {
         Vl var3 = Vl.valueOf(var0.toUpperCase(Locale.ROOT));
         var2 = db.minecraft.UW().a(var3, 1, var1);
      } catch (Exception var5) {
      }

      if (var2.isEmpty()) {
         try {
            UX var6 = UX.valueOf(var0.toUpperCase(Locale.ROOT));
            var2 = db.minecraft.UW().a(var6, 1, var1);
         } catch (Exception var4) {
         }
      }

      return var2;
   }

   public static boolean mv(String var0) {
      try {
         UX var1 = UX.valueOf(var0.toUpperCase(Locale.ROOT));
         db.minecraft.UW().a(var1, 0);
         return true;
      } catch (Exception var2) {
         return false;
      }
   }
}
