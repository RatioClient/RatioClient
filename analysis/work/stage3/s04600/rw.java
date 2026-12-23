package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

class rw implements Runnable {
   rw(rq var1) {
      this.Mm = var1;
   }

   @Override
   public void run() {
      try {
         String var1 = db.getInstance().getWrapper().openFileSelector(0);
         aGG var2 = (aGG)db.iR.fromJson(var1, aGG.class);
         String var3 = var2.getError();
         if (var3 != null && (var3.equalsIgnoreCase("failed") || var3.equalsIgnoreCase("declined"))) {
            rq.vV().warn("Something went wrong trying to select a file: " + var3);
            db.getInstance().fJ().a(new aHI().lM(LC.b("Error")).lN(LC.b("Error selecting file: {0}", var3)).a(aHH.a.ERROR).aC(3000L).byS());
            return;
         }

         File var4 = new File(var2.getFile());
         BufferedImage var5 = ImageIO.read(var4);
         if (var5 == null) {
            throw new Exception("ImageIO#read() returned null");
         }

         db.getInstance().getModProfileManager().a(rq.d(this.Mm), var5);
         db.minecraft.q(new rx(this, var5));
      } catch (Exception var6) {
         rq.vV().warn("Something went wrong selecting a mod profile icon!", var6);
      }
   }
}
