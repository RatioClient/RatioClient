package net.badlion.a;
import mc.*;

import com.mlomb.freetypejni.Library;

public final class df {
   private static final df kW = new df();
   private static final ThreadLocal<df> kX = new ThreadLocal<>();
   public final net.badlion.clientcommon.util.I kY = new net.badlion.clientcommon.util.I();
   public final XH kZ = new XH();
   public Object la;
   public Library lb;
   public boolean lc;

   public static df gf() {
      return db.minecraft.isMainThread() ? kW : gg();
   }

   private static df gg() {
      ThreadLocal var0 = kX;
      df var1 = (df)var0.get();
      if (var1 == null) {
         var0.set(var1 = new df());
      }

      return var1;
   }
}
