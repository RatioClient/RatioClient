package net.badlion.a;
import mc.*;

final class afb implements net.badlion.clientcommon.util.cx<aCN> {
   public void f(aCN var1) {
      var1.d(aCN.a.STATIC);
      int var2 = var1.brc();
      int var3 = 1073741824;
      int var4 = var2 >> 24 & 0xFF;
      int var5 = var3 >> 24 & 0xFF;
      int var6 = Math.min(var4, var5);
      var2 = var2 & 16777215 | var6 << 24;
      var1.setColor(var2);
   }
}
