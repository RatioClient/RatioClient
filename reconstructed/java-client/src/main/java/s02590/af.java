package net.badlion.a;
import mc.*;
import mc.jy;


import java.util.Map;
import java.util.concurrent.Phaser;

final class af implements Runnable {
   private final Map er;
   private final jy es;
   private final bot et;
   private final bov eu;
   private final Phaser ek;
   af(Map var1, jy var2, bot var3, bov var4, Phaser var5) {
      this.er = var1;
      this.es = var2;
      this.et = var3;
      this.eu = var4;
      this.ek = var5;
   }

   @Override
   public void run() {
      try {
         this.er.put(this.es, this.et.c(this.es));
      } catch (Exception var5) {
         ad.access$000().warn("Unable to load block model: '" + this.es + "' for variant: '" + this.eu + "'", var5);
      } finally {
         this.ek.arriveAndDeregister();
      }
   }
}
