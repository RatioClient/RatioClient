package net.badlion.a;
import mc.*;

final class aLW implements aMo<aLV.a> {
   public aLV.a i(String var1, aMb.a var2) {
      String[] var3 = var1.split(":");
      String var4 = var3.length == 2 ? var3[0] : var3[1];
      String var5 = var3.length == 2 ? "minecraft" : var3[0];
      int var6 = Integer.parseInt(var3.length == 2 ? var3[1] : var3[2]);
      return new aLV.a(var5, var4, Math.min(15, Math.max(0, var6)));
   }
}
