package net.badlion.a;
import mc.*;


import java.awt.image.BufferedImage;
import java.io.File;
import java.util.UUID;
import javax.imageio.ImageIO;

class aEi implements Runnable {
    final aEh cxs;
   private final String cxr;
    final UUID eD;
   aEi(aEh var1, String var2, UUID var3) {
      this.cxs = var1;
      this.cxr = var2;
      this.eD = var3;
   }

   @Override
   public void run() {
      String var1 = this.cxr.substring(6);
      String var2 = var1.substring(0, 2);
      String var3 = db.minecraft.Vn().getAbsolutePath() + "/skins/" + var2 + "/" + var1;

      try {
         BufferedImage var4 = ImageIO.read(new File(var3));
         aEh.a var5 = new aEh.a();
         var5.cxu = aEh.a(this.cxs, var4);
         var5.cxv = aEh.b(this.cxs, var4);
         aEh.a(this.cxs).put(this.eD, var5);
         aEh.b(this.cxs).remove(this.eD);
      } catch (Exception var6) {
         db.jp.a(new aEj(this), 1000L);
      }
   }
}
