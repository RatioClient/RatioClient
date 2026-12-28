package net.badlion.a;
import mc.*;
import mc.dd;
import mc.jy;
import mc.zw;


import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Phaser;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ad {
   private static final Logger LOGGER = LogManager.getLogger(ad.class);

   static Logger access$000() {
      return LOGGER;
   }

   public static void a(bmh var0, bni var1, Entry<String, bmi> var2, bmf var3, CountDownLatch var4) {
      db.jp.l(new ae(var2, var0, var1, var3, var4));
   }

   public static void a(Map<jy, bgl> var0, bot var1, jy var2, bov var3, Phaser var4) {
      var4.register();
      db.jp.l(new af(var0, var2, var1, var3, var4));
   }

   public static void a(bot var0, bov var1, CountDownLatch var2) {
      db.jp.l(new ag(var0, var1, var2));
   }

   public static void a(bot var0, jy var1, bgl var2, Phaser var3) {
      var3.register();
      db.jp.l(new ah(var0, var2, var1, var3));
   }

   public static void a(bot var0, Entry<bov, bgm.d> var1, dd var2, CountDownLatch var3) {
      db.jp.l(new ai(var1, var0, var2, var3));
   }

   public static void b(bot var0, Entry<String, jy> var1, dd var2, CountDownLatch var3) {
      db.jp.l(new aj(var1, var0, var2, var3));
   }

   public static void a(bou var0) {
      db.jp.l(new ak(var0));
   }

   public static jy a(String var0, jy var1, int var2) {
      return var2 == 0 ? new jy(var1.b(), var0 + '/' + var1.a() + ".png") : new jy(var1.b(), var0 + "/mipmaps/" + var1.a() + '.' + var2 + ".png");
   }

   public static void a(bfm var0) {
      if (var0 != null) {
         db.jp.m(new al(var0));
      }
   }

   public static void a(bot var0, zw var1, Phaser var2) {
      var2.register();
      db.jp.l(new am(var0, var1, var2));
   }
}
