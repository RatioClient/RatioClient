package net.badlion.a;
import mc.*;

public class awH {
   public static UT a(UT var0, int var1, int var2, int var3) {
      if (var0 == null) {
         return null;
      } else {
         try {
            VN var4 = db.minecraft.Vp().b(var0);
            var0 = db.minecraft.Vp().f(var4);
            Xk var5 = var0.ZB();
            var0.c(var5.M(-var1, -var2, -var3));
            return var0;
         } catch (Throwable var6) {
            throw new awG(var0, var6);
         }
      }
   }

   public static UI a(UI var0, int var1, int var2, int var3) {
      if (var0 == null) {
         return null;
      } else {
         try {
            VN var4 = db.minecraft.Vp().j(var0);
            if (var4 != null) {
               var0 = db.minecraft.Vp().a(var4, db.minecraft.Vr().anp());
               if (var0 != null) {
                  var0.x(var0.lO() - var1, var0.lP() - var2, var0.lQ() - var3);
               }
            }

            return var0;
         } catch (Throwable var5) {
            throw new awG(var0, var5);
         }
      }
   }
}
