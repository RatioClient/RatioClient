package net.badlion.a;
import mc.*;

public final class aEA {
   public final String key;
   public final String path;
   public final int cuW;

   public aEA(String var1, String var2, int var3) {
      this.key = var1;
      this.path = var2;
      this.cuW = var3;
   }

   public aEA(String var1, String var2) {
      this(var1, var2, -1);
   }

   public String bvR() {
      return this.path + aCX.getExtension();
   }
}
