package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;

class aIy implements Runnable {
   aIy(aIx var1, aIM var2, BufferedImage var3) {
      this.cBD = var1;
      this.cBC = var2;
      this.cqg = var3;
   }

   @Override
   public void run() {
      db.jl.e(this.cBC.thumbnailKey, this.cqg);
      this.cBC.thumbnailLoaded = true;
   }
}
