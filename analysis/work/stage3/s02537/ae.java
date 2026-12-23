package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.List;
import java.util.Map.Entry;
import java.util.concurrent.CountDownLatch;

final class ae implements Runnable {
   ae(Entry var1, bmh var2, bni var3, bmf var4, CountDownLatch var5) {
      this.em = var1;
      this.en = var2;
      this.eo = var3;
      this.ep = var4;
      this.eq = var5;
   }

   @Override
   public void run() {
      bmi var1 = (bmi)this.em.getValue();
      jy var2 = new jy(var1.i());
      jy var3 = this.en.a(var2, 0);

      try {
         bnh var4 = this.eo.getResourceImage(var3);
         BufferedImage[] var5 = new BufferedImage[1 + this.en.n];
         var5[0] = var4.readImageData().bBK();
         bon var6 = var4.a("texture");
         if (var6 != null) {
            List var7 = var6.c();
            if (!var7.isEmpty()) {
               int var8 = var5[0].getWidth();
               int var9 = var5[0].getHeight();
               if (ns.b(var8) != var8 || ns.b(var9) != var9) {
                  throw new RuntimeException("Unable to load extra miplevels, source-texture is not power of two");
               }
            }

            for (int var29 : var7) {
               if (var29 > 0 && var29 < var5.length - 1 && var5[var29] == null) {
                  jy var10 = this.en.a(var2, var29);

                  try {
                     var5[var29] = this.eo.getResourceImage(var10).readImageData().bBK();
                  } catch (IOException var21) {
                     ad.access$000().error("Unable to load miplevel {} from: {}", new Object[]{var29, var10, var21});
                  }
               }
            }
         }

         Y.processTexture(var2, var3, var5);
         boa var26 = var4.a("animation");
         var1.a(var5, var26);
         synchronized (this.ep) {
            this.ep.a(var1);
         }
      } catch (RuntimeException var22) {
         ad.access$000().error("Unable to parse metadata from " + var3, var22);
      } catch (IOException var23) {
         ad.access$000().error("Using missing texture, unable to load " + var3, var23);
      } catch (Exception var24) {
         ad.access$000().error("Failed to load sprite {}", var3, var24);
      } finally {
         this.eq.countDown();
      }
   }
}
