package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;

class aAl implements Runnable {
   aAl(aAk var1, aAj.a var2, BufferedImage var3) {
      this.cqh = var1;
      this.cqf = var2;
      this.cqg = var3;
   }

   @Override
   public void run() {
      WJ var1 = db.minecraft.UM().c("hd_skin_" + this.cqf.getId(), this.cqg);
      aAj.b(this.cqh.cqe).put(this.cqf.getId(), var1);
      aAj.c(this.cqh.cqe).remove(this.cqf.getId());
   }
}
