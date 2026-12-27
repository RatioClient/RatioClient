package net.badlion.a;
import mc.adf;
import mc.*;


class bM implements Runnable {
   private final bL gC;
   private final adf gy;
   private final bfd gz;
   private final bht gA;
   private final bhq gB;
   bM(bL var1, adf var2, bfd var3, bht var4, bhq var5) {
      this.gC = var1;
      this.gy = var2;
      this.gz = var3;
      this.gA = var4;
      this.gB = var5;
   }

   @Override
   public void run() {
      this.gC.a(this.gy, this.gz, this.gA, this.gB);
   }
}
