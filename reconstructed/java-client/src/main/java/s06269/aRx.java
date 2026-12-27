package net.badlion.a;
import mc.jy;
import mc.*;


import java.util.Map.Entry;
import java.util.concurrent.CountDownLatch;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aRx {
   private static final Logger a = LogManager.getLogger(aRx.class);

   public static void a(bmh var0, bni var1, Entry<String, bmi> var2, jy var3, jy var4, int var5, bmf var6, CountDownLatch var7) {
      db.jp.l(new aRy(var2, var1, var4, var0, var7, var5, var3, var6));
   }

   public static void a(bfm var0) {
      if (var0 != null) {
         db.jp.m(new aRz(var0));
      }
   }

   public static org.apache.logging.log4j.Logger a() {
      return a;
   }
}
