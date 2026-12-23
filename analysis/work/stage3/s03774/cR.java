package net.badlion.a;
import mc.*;

import java.util.concurrent.atomic.AtomicBoolean;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.util.Pair;

public class cR {
   public mk a(String var1, AtomicBoolean var2, boolean var3, Pair<String, At.a> var4, boolean var5, ml var6) {
      Object var7;
      if (Launch.showQuicklaunchLoadingScreen) {
         var7 = new mm(var1, var6);
      } else {
         var7 = new mk(var1, var3, var4, var5, var6);
      }

      ((mk)var7).b(var2::get);
      ((mk)var7).a(var0 -> ave.A().onResourceLoadFinished());
      return (mk)var7;
   }

   public mk a(String var1, AtomicBoolean var2, ml var3) {
      Object var4;
      if (Launch.showQuicklaunchLoadingScreen) {
         var4 = new mm(var1, var3);
      } else {
         var4 = new mk(var1, false, var3);
      }

      ((mk)var4).b(var2::get);
      ((mk)var4).a(var0 -> ave.A().onResourceLoadFinished());
      return (mk)var4;
   }
}
