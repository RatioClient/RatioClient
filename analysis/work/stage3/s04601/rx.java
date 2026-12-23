package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;

class rx implements Runnable {
   rx(rw var1, BufferedImage var2) {
      this.Mp = var1;
      this.Mo = var2;
   }

   @Override
   public void run() {
      String var1 = db.jl.bAb();
      db.jl.e(var1, this.Mo);
      rq.d(this.Mp.Mm).fb(var1);
      rq.e(this.Mp.Mm).cb(var1);
      rq.f(this.Mp.Mm).Ft().cb(var1);
   }
}
