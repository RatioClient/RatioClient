package net.badlion.a;
import mc.*;

import java.util.ArrayList;

class abn implements Runnable {
   abn(abk var1, String var2, ArrayList var3) {
      this.aUH = var1;
      this.aUJ = var2;
      this.Hk = var3;
   }

   @Override
   public void run() {
      UP var1 = db.minecraft.UP();
      Xl var2 = net.badlion.clientcommon.util.ab.a("-----------------------------------------------------", WY.YELLOW);
      var1.f(var2);
      Xl var3 = net.badlion.clientcommon.util.ab.a(this.aUJ + "'s name history", WY.AQUA);
      var1.f(var3);
      var1.f(var2);

      for (aeW var5 : this.Hk) {
         Xl var6 = net.badlion.clientcommon.util.ab.a(" - ", WY.YELLOW);
         Xl var7 = net.badlion.clientcommon.util.ab.a(var5.awA() + (var5.awB() != null ? " - " + var5.awB() : ""), WY.AQUA);
         var1.f(net.badlion.clientcommon.util.ab.a(var6, var7));
      }

      var1.f(var2);
   }
}
