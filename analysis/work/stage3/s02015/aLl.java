package net.badlion.a;
import mc.*;

public class aLl extends aLb {
   @Override
   public int e(aKU var1) {
      Xk var2 = var1.qx;
      XX var3 = var1.bVJ;
      if (var1.bFh()) {
         XW var4 = var1.bVJ.alW();
         Xj var5 = var1.cLU;
         Xk var6 = var1.qx.a(Xe.DOWN, 1);

         for (XX var7 = var5.d(var6); var6.getY() >= 0 && var7.alW().equals(var4); var7 = var5.d(var6)) {
            var2 = var6;
            var3 = var7;
            var6 = var6.a(Xe.DOWN, 1);
         }
      }

      int var11 = var1.bFe().getOrdinalFacing(var1.cLZ);
      long var12 = var3.i(var2);
      if (var11 != 0) {
         var12 *= 31L * var11;
      }

      Xz var13 = var1.cMi;
      if (var13 == null) {
         var13 = var1.cMi = db.jd.abT();
      }

      var13.setSeed(var12);
      int var8 = var13.nextInt(Integer.MAX_VALUE);
      int var9 = var1.bFg();

      for (int var10 = 0; var10 < var9; var10++) {
         var8 = var13.nextInt(Integer.MAX_VALUE);
      }

      aMt var14 = var1.bFf();
      return var14 != null ? var14.jd(var8) : var8 % var1.bFa().size();
   }
}
