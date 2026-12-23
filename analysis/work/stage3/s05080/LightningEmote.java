package net.badlion.clientcommon.emotes.emotes.emoticons;
import mc.*;

import java.util.Random;
import net.badlion.a.Wf;
import net.badlion.a.aBP;
import net.badlion.a.db;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.Emote;

@aBP
public class LightningEmote extends Emote {
   @Override
   public void progressAnimation(eH var1, eA var2, int var3, float var4) {
      if (var3 > 70 && var3 < 90) {
         renderLightning(-0.3F, 0.0, -0.5);
      }
   }

   public static void renderLightning(double var0, double var2, double var4) {
      Wf var6 = db.ja;
      db.iW.aen();
      db.iW.adW();
      db.iW.adZ();
      db.iW.aW(770, 1);
      long var7 = Emote.rand.nextLong();
      double[] var9 = new double[8];
      double[] var10 = new double[8];
      double var11 = 0.0;
      double var13 = 0.0;
      Random var15 = new Random(var7);

      for (int var16 = 7; var16 >= 0; var16--) {
         var9[var16] = var11;
         var10[var16] = var13;
         var11 += var15.nextInt(7) - 3;
         var13 += var15.nextInt(7) - 3;
      }

      for (int var43 = 0; var43 < 2; var43++) {
         Random var17 = new Random(var7);

         for (int var18 = 0; var18 < 3; var18++) {
            int var19 = 7;
            int var20 = 0;
            if (var18 > 0) {
               var19 = 7 - var18;
            }

            if (var18 > 0) {
               var20 = var19 - 2;
            }

            double var21 = var9[var19] - var11;
            double var23 = var10[var19] - var13;

            for (int var25 = var19; var25 >= var20; var25--) {
               double var26 = var21;
               double var28 = var23;
               if (var18 == 0) {
                  var21 += var17.nextInt(7) - 3;
                  var23 += var17.nextInt(7) - 3;
               } else {
                  var21 += var17.nextInt(17) - 8;
                  var23 += var17.nextInt(17) - 8;
               }

               var6.a(5, Wf.a.POSITION_COLOR);
               double var30 = 0.1 + var43 * 0.2;
               if (var18 == 0) {
                  var30 *= var25 * 0.1 + 1.0;
               }

               double var32 = 0.1 + var43 * 0.2;
               if (var18 == 0) {
                  var32 *= (var25 - 1) * 0.1 + 1.0;
               }

               for (int var34 = 0; var34 < 5; var34++) {
                  double var35 = var0 + 0.5 - var30;
                  double var37 = var4 + 0.5 - var30;
                  if (var34 == 1 || var34 == 2) {
                     var35 += var30 * 2.0;
                  }

                  if (var34 == 2 || var34 == 3) {
                     var37 += var30 * 2.0;
                  }

                  double var39 = var0 + 0.5 - var32;
                  double var41 = var4 + 0.5 - var32;
                  if (var34 == 1 || var34 == 2) {
                     var39 += var32 * 2.0;
                  }

                  if (var34 == 2 || var34 == 3) {
                     var41 += var32 * 2.0;
                  }

                  var6.A(var39 + var21, var2 + var25 * 6, var41 + var23).B(0.45F, 0.45F, 0.5F, 0.3F).endVertex();
                  var6.A(var35 + var26, var2 + (var25 + 1) * 6, var37 + var28).B(0.45F, 0.45F, 0.5F, 0.3F).endVertex();
               }

               var6.RH();
            }
         }
      }

      db.iW.aea();
      db.iW.adV();
      db.iW.aem();
   }
}
