package net.badlion.clientcommon.mods.render;
import mc.*;

import java.awt.image.BufferedImage;
import java.io.IOException;

class bZ extends net.badlion.clientcommon.util.aY<String> {
   bZ(bY var1) {
      this.cdv = var1;
   }

   protected String run() {
      try {
         BufferedImage var1 = net.badlion.clientcommon.hooks.o.readBufferedImage(
            net.badlion.clientcommon.util.x.getResourceAsStream("/" + bY.a(this.cdv).ais())
         );
         String var2 = "defaultpack";
         net.badlion.a.db.jl.e(var2, var1);
         return var2;
      } catch (IOException var3) {
         var3.printStackTrace();
         return null;
      }
   }
}
