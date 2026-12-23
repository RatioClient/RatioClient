package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

class wV implements Runnable {
   wV(wU var1) {
      this.RH = var1;
   }

   @Override
   public void run() {
      try {
         File var1 = new File(wQ.a(this.RH.RF).DD().Eg().DU());
         BufferedImage var2 = db.getInstance().fa().l(ImageIO.read(var1));
         db.minecraft.q(new wW(this, var2));
      } catch (Exception var3) {
         wQ.access$000().error("Something went wrong trying to preview a skin!");
         db.getInstance().fJ().a(new aHI().lM(LC.b("Error")).lN(LC.b("Could not preview the skin file.")).a(aHH.a.ERROR).aC(3000L).byS());
      }
   }
}
