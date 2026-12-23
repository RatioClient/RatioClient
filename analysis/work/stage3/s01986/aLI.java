package net.badlion.a;
import mc.*;

public class aLI {
   public static net.badlion.clientcommon.util.U a(Yc var0, UI var1) {
      aLL var2 = db.jU;
      return !var2.isActive() ? null : var2.e(var0, var1);
   }

   public static net.badlion.clientcommon.util.U b(Yc var0, UI var1) {
      aLL var2 = db.jU;
      return !var2.isActive() ? null : var2.f(var0, var1);
   }

   public static Integer ag(float var0, float var1) {
      aLL var2 = db.jU;
      return !var2.isActive() ? null : var2.ah(var0, var1);
   }

   public static Integer iX(int var0) {
      aLL var1 = db.jU;
      return !var1.isActive() ? null : var1.iX(var0);
   }

   public static net.badlion.clientcommon.util.U c(Yc var0, UI var1) {
      aLL var2 = db.jU;
      return !var2.isActive() ? null : var2.g(var0, var1);
   }

   public static net.badlion.clientcommon.util.U c(XU var0) {
      aLL var1 = db.jU;
      return !var1.isActive() ? null : var1.e(var0);
   }

   public static net.badlion.clientcommon.util.U d(XU var0) {
      aLL var1 = db.jU;
      return !var1.isActive() ? null : var1.f(var0);
   }

   public static float eg(float var0) {
      aLL var1 = db.jU;
      return !var1.isActive() ? var0 : var1.ei(var0);
   }

   public static int iY(int var0) {
      aLL var1 = db.jU;
      if (!var1.isActive()) {
         return var0;
      } else {
         Integer var2 = var1.bFU();
         return var2 == null ? var0 : var2;
      }
   }

   public static int iZ(int var0) {
      aLL var1 = db.jU;
      if (!var1.isActive()) {
         return var0;
      } else {
         Integer var2 = var1.bFV();
         return var2 == null ? var0 : var2;
      }
   }

   public static int ja(int var0) {
      aLL var1 = db.jU;
      if (!var1.isActive()) {
         return var0;
      } else {
         Integer var2 = var1.bFW();
         return var2 == null ? var0 : var2;
      }
   }

   public static net.badlion.clientcommon.util.U d(Yc var0, UI var1) {
      aLL var2 = db.jU;
      return !var2.isActive() ? null : var2.h(var0, var1);
   }
}
