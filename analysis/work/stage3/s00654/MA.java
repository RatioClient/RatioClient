package net.badlion.a;
import mc.*;

public class MA<T> {
   int x;
   int y;
   int z;
   T axu;
   int axv;

   public MA(int var1, int var2, int var3, T var4) {
      this.b(var1, var2, var3, (T)var4);
   }

   public boolean G(int var1, int var2, int var3) {
      return var1 != this.x || var2 != this.y || var3 != this.z || net.badlion.clientcommon.hooks.f.KS() != this.axv;
   }

   public void b(int var1, int var2, int var3, T var4) {
      this.x = var1;
      this.y = var2;
      this.z = var3;
      this.axu = (T)var4;
      this.axv = net.badlion.clientcommon.hooks.f.KS();
   }

   public T Or() {
      return this.axu;
   }
}
