package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;
import java.util.concurrent.Phaser;

@aBO
public class Y {
   public static void generateMipmap(Phaser var0, bmi var1, int var2) {
      var0.register();
      db.jp.l(new Z(var1, var2, var0));
   }

   public static void processTexture(jy var0, jy var1, BufferedImage[] var2) {
      aQl var3 = new aQl(var1);
      net.badlion.clientcommon.util.bA.process(var3, var2);
      aaR.processGlassTextureStatic(var3, var2[0]);
      cy.processTexture(var2, var0);
   }
}
