package net.badlion.a;
import mc.*;
import mc.ave;
import mc.jy;


import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;

public class aQi implements aBq {
   @Override
   public aBo x(WJ var1) throws IOException, aBp {
      if (var1.equals(db.getInstance().fb().blv())) {
         return new aBn(db.getInstance().fb().getImage());
      } else {
         jy var2 = (jy)var1.getResourceLocation();
         bnh var3 = ave.A().Q().getResourceIfExists(var2);
         if (var3 != null) {
            return new aBn(ImageIO.read(var3.b()));
         } else {
            bmk var4 = ave.A().P().b(var2);
            if (var4 instanceof bma) {
               BufferedImage var5 = ((bma)var4).l;
               if (var5 != null) {
                  return new aBn(var5);
               }
            }

            if (var4 instanceof blz) {
               blz var7 = (blz)var4;
               BufferedImage var6 = new BufferedImage(var7.g, var7.h, 2);
               var6.setRGB(0, 0, var7.g, var7.h, var7.e(), 0, var7.g);
               return new aBn(var6);
            } else {
               throw new aBp("Resource not loaded yet");
            }
         }
      }
   }
}
