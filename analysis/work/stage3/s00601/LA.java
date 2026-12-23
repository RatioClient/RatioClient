package net.badlion.a;
import mc.*;

class LA implements Runnable {
   LA(Ly.a var1) {
      this.arX = var1;
   }

   @Override
   public void run() {
      Ly.a var1 = this.arX;

      try {
         Ly.a.a(var1, Ly.a.a(var1).call());
      } catch (Throwable var3) {
         Ly.a.a(var1, var3);
      }
   }
}
