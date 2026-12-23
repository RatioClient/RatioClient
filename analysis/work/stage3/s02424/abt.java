package net.badlion.a;
import mc.*;

class abt implements Runnable {
   abt(abq var1) {
      this.aUT = var1;
   }

   @Override
   public void run() {
      float var1 = db.minecraft.UH() / 1920.0F * 2.5F;
      db.iW.ci(abq.e(this.aUT).floatValue() * var1);
   }
}
