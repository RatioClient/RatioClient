package net.badlion.a;
import mc.*;
import mc.ave;
import mc.b;
import mc.c;


import java.util.concurrent.Phaser;

final class Z implements Runnable {
    final bmi ei;
   private final int ej;
   private final Phaser ek;
   Z(bmi var1, int var2, Phaser var3) {
      this.ei = var1;
      this.ej = var2;
      this.ek = var3;
   }

   @Override
   public void run() {
      try {
         this.ei.d(this.ej);
      } catch (Throwable var7) {
         b var2 = b.a(var7, "Applying mipmap");
         c var3 = var2.a("Sprite being mipmapped");
         var3.a("Sprite name", new aa(this));
         var3.a("Sprite size", new ab(this));
         var3.a("Sprite frames", new ac(this));
         var3.a("Mipmap levels", this.ej);
         ave.A().a(var2);
      } finally {
         this.ek.arriveAndDeregister();
      }
   }
}
