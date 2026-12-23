package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.List;
import java.util.Map.Entry;
import java.util.concurrent.CountDownLatch;
import net.optifine.util.TextureUtils;

final class aRy implements Runnable {
   aRy(Entry var1, bni var2, jy var3, bmh var4, CountDownLatch var5, int var6, jy var7, bmf var8) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
      this.d = var4;
      this.e = var5;
      this.f = var6;
      this.g = var7;
      this.h = var8;
   }

   @Override
   public void run() {
      bmi var1 = (bmi)this.a.getValue();

      try {
         bnh var2 = this.b.getResourceImage(this.c);
         BufferedImage[] var3 = new BufferedImage[1 + this.d.n];
         var3[0] = var2.readImageData().bBK();
         int var4 = var3[0].getWidth();
         int var5 = var3[0].getHeight();
         if (var4 >= 1 && var5 >= 1) {
            if (var4 < this.f || this.d.n > 0) {
               int var6 = this.d.n > 0 ? TextureUtils.scaleToGrid(var4, this.f) : TextureUtils.scaleToMin(var4, this.f);
               if (var6 != var4) {
                  if (!TextureUtils.isPowerOfTwo(var4)) {
                     Config.log("Scaled non power of 2: " + var1.i() + ", " + var4 + " -> " + var6);
                  } else {
                     Config.log("Scaled too small texture: " + var1.i() + ", " + var4 + " -> " + var6);
                  }

                  var3[0] = TextureUtils.scaleImage(var3[0], var6);
               }
            }

            bon var26 = (bon)var2.a("texture");
            if (var26 != null) {
               List var7 = var26.c();
               if (!var7.isEmpty()) {
                  int var8 = var3[0].getWidth();
                  int var9 = var3[0].getHeight();
                  if (ns.b(var8) != var8 || ns.b(var9) != var9) {
                     this.e.countDown();
                     throw new RuntimeException("Unable to load extra miplevels, source-texture is not power of two");
                  }
               }

               for (int var30 : var7) {
                  if (var30 > 0 && var30 < var3.length - 1 && var3[var30] == null) {
                     jy var10 = this.d.a(this.g, var30);

                     try {
                        var3[var30] = this.b.getResourceImage(var10).readImageData().bBK();
                     } catch (IOException var21) {
                        aRx.a().error("Unable to load miplevel {} from: {}", new Object[]{var30, var10, var21});
                     }
                  }
               }
            }

            Y.processTexture(this.g, this.c, var3);
            boa var27 = (boa)var2.a("animation");
            var1.a(var3, var27);
            synchronized (this.h) {
               this.h.a(var1);
               return;
            }
         }

         Config.warn("Invalid sprite size: " + var1);
         this.e.countDown();
      } catch (RuntimeException var22) {
         aRx.a().error("Unable to parse metadata from " + this.c, var22);
         return;
      } catch (IOException var23) {
         aRx.a().error("Using missing texture, unable to load " + this.c + ", " + var23.getClass().getName());
         return;
      } catch (Exception var24) {
         aRx.a().error("Failed to load sprite {}", this.c, var24);
         return;
      } finally {
         this.e.countDown();
      }
   }
}
