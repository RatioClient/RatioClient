package net.badlion.a;
import mc.*;

import java.util.BitSet;
import java.util.concurrent.ThreadLocalRandom;

public class avB implements net.badlion.clientcommon.mods.render.keystrokes.animations.e {
   private final BitSet ciM = new BitSet(64);
   private long ciN = System.nanoTime();
   private int count = 0;

   @Override
   public void a(net.badlion.a.avo var1, float var2, aCN var3) {
      long var4 = System.nanoTime();

      while (var4 - this.ciN > 10000000L) {
         this.bjw();
         if (this.count < 64) {
            int var6 = ThreadLocalRandom.current().nextInt(2) + 3;
            if (this.ciM.get(ap(var6, 7))) {
               do {
                  var6 = ThreadLocalRandom.current().nextInt(8);
               } while (this.ciM.get(ap(var6, 7)));
            }

            this.ciM.set(ap(var6, 7));
            this.count++;
         }

         this.ciN += 10000000L;
      }

      net.badlion.clientcommon.util.aF.glPushMatrix();
      f var7 = var1.mz();
      net.badlion.clientcommon.util.aF.glScalef(var7.getWidth() / 8.0F, var7.getHeight() / 8.0F, 1.0F);
      net.badlion.clientcommon.util.aF.glRotatef(180.0F, 0.0F, 0.0F, 1.0F);
      net.badlion.clientcommon.util.aF.glTranslatef(-8.0F, -8.0F, 0.0F);
      this.H(var3);
      net.badlion.clientcommon.util.aF.glPopMatrix();
   }

   private void H(aCN var1) {
      for (int var2 = 0; var2 < 8; var2++) {
         for (int var3 = 0; var3 < 8; var3++) {
            if (this.ciM.get(ap(var2, var3))) {
               gI.a((float)var2, (float)var3, 1.0F, 1.0F, var1);
            }
         }
      }
   }

   private void bjw() {
      for (int var1 = 0; var1 < 8; var1++) {
         for (int var2 = 0; var2 < 8; var2++) {
            boolean var3 = this.ciM.get(ap(var1, var2));
            if (var3) {
               boolean var4 = var2 == 0;
               if (!var4) {
                  boolean var5 = this.ciM.get(ap(var1, var2 - 1));
                  if (!var5) {
                     this.ciM.set(ap(var1, var2 - 1));
                     this.ciM.clear(ap(var1, var2));
                  } else {
                     if (var1 > 0) {
                        boolean var6 = this.ciM.get(ap(var1 - 1, var2 - 1));
                        if (!var6) {
                           this.ciM.set(ap(var1 - 1, var2 - 1));
                           this.ciM.clear(ap(var1, var2));
                           continue;
                        }
                     }

                     if (var1 < 7) {
                        boolean var7 = this.ciM.get(ap(var1 + 1, var2 - 1));
                        if (!var7) {
                           this.ciM.set(ap(var1 + 1, var2 - 1));
                           this.ciM.clear(ap(var1, var2));
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static int ap(int var0, int var1) {
      return var1 * 8 + var0;
   }
}
