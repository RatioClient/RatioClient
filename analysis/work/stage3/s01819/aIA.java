package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;

class aIA implements Runnable {
   aIA(aIz var1, aIM.a var2, BufferedImage var3) {
      this.cBF = var1;
      this.cBE = var2;
      this.cqg = var3;
   }

   @Override
   public void run() {
      db.jl.e(this.cBE.screenshotKey, this.cqg);
      this.cBE.width = this.cqg.getWidth();
      this.cBE.height = this.cqg.getHeight();
      this.cBE.loaded = true;
   }
}
