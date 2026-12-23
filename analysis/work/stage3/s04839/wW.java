package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;
import java.util.UUID;

class wW implements Runnable {
   wW(wV var1, BufferedImage var2) {
      this.RI = var1;
      this.Mo = var2;
   }

   @Override
   public void run() {
      WJ var1 = db.minecraft.UM().c("hd_skin_preview_" + UUID.randomUUID().toString(), this.Mo);
      this.RI.RH.RF.e(var1);
   }
}
