package net.badlion.clientcommon.util;
import mc.*;

import net.badlion.a.Xg;
import net.badlion.a.Xu;
import net.badlion.a.aCN;
import net.badlion.a.db;

final class bX implements Xg<bV> {
   public void g(bV var1) {
      var1.aBQ = false;
      var1.aBR = 0.0F;
      var1.aBS = false;
      var1.aBT = 0.0F;
      var1.aBU = 0.0F;
      var1.aBV = 0.0F;
      var1.aBW = 0.0F;
      var1.cIT = 0.0F;
      var1.cIU = 0;
      var1.caB = var1.defaultColor;
   }

   public boolean a(int var1, Xu var2, bV var3) {
      float var4 = var3.defaultColor.getAlpha();
      boolean var5 = var2.ajR();
      boolean var6 = var2.ajQ();
      boolean var7 = var2.ajP();
      boolean var8 = var2.isItalic();
      boolean var9 = var2.isBold();
      if (var6) {
         if (!var3.aBQ) {
            var3.aBR = var3.aBW;
         }

         var3.aBQ = true;
      } else if (var3.aBQ) {
         var3.aBQ = false;
         bV.a(var3, var3.aBR, var3.aBW, (int)var3.azz, var3.shadow, var3.caB);
      }

      if (var7) {
         if (!var3.aBS) {
            var3.aBT = var3.aBW;
         }

         var3.aBS = true;
      } else if (var3.aBS) {
         var3.aBS = false;
         bV.b(var3, var3.aBT, var3.aBW, (int)var3.azz, var3.shadow, var3.caB);
      }

      if (var2.hasColor()) {
         var3.caB = new aCN(var2.getColor() | 0xFF000000);
      } else {
         var3.caB = var3.defaultColor;
      }

      float var10 = db.minecraft.UO().aca() + 1.0E-4F;
      if (var1 == 32 && !db.getInstance().ft()) {
         var3.aBW += 4.0F;
         if (var9) {
            var3.aBW++;
         }
      } else if (var1 == 32) {
         var3.aBW = var3.aBW + db.badlionFontRenderer.x(var1);
         if (var9) {
            var3.aBW += var10;
         }
      } else {
         int var11 = h.ib(var1);
         if (var11 == -1) {
            int var18 = ((int)(var4 * 255.0F) & 0xFF) << 24;
            if (var3.shadow) {
               aCN var20 = var3.caB;
               int var21 = W.c(var20.Ay());
               aCN var22 = var20.brk();
               var22.setColor((var21 & 16579836) >> 2 | var21 & 0xFF000000);
               bV.a(var3, new String(Character.toChars(var1)), var1, var3.aBW + var3.azy + 0.5F, var3.azz + 0.5F, var18 | W.c(var22.Ay()) & 16777215);
            }

            var3.aBW = var3.aBW + bV.a(var3, new String(Character.toChars(var1)), var1, var3.aBW + var3.azy, var3.azz, var18 | W.c(var3.caB.Ay()) & 16777215);
            var3.cIU++;
            return true;
         }

         if (var5) {
            var3.azN = true;
            int var12 = (int)db.badlionFontRenderer.x(var11);

            int var13;
            do {
               var13 = bV.aBD
                  .nextInt(
                     "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
                        .length()
                  );
            } while (var12 != (int)db.badlionFontRenderer.x(var13));

            var11 = var13;
         }

         if (var3.shadow) {
            for (int var16 = 1; var16 < (var9 ? 3 : 2); var16++) {
               aCN var19 = var3.caB;
               int var14 = W.c(var19.Ay());
               aCN var15 = var19.brk();
               var15.setColor((var14 & 16579836) >> 2 | var14 & 0xFF000000);
               var3.azz++;
               bV.a(var3, var1, var11, var8, var3.aBW + 1.0F + (var16 == 2 ? var10 : 0.0F), (int)var3.cIT, var15, var4, true);
               var3.cIT++;
               var3.azz--;
            }
         }

         float var17 = bV.a(var3, var1, var11, var8, var3.aBW, (int)var3.cIT, var3.caB, var4);
         if (var9) {
            var3.cIT++;
            bV.a(var3, var1, var11, var8, var3.aBW + var10, (int)var3.cIT, var3.caB, var4);
            var17 += var10;
         }

         var3.aBW += var17;
         var3.cIT++;
      }

      var3.cIU++;
      return true;
   }

   public void h(bV var1) {
      if (var1.aBQ) {
         bV.a(var1, var1.aBR, var1.aBW, (int)var1.azz, var1.shadow, var1.caB);
      }

      if (var1.aBS) {
         bV.b(var1, var1.aBT, var1.aBW, (int)var1.azz, var1.shadow, var1.caB);
      }

      var1.caB = var1.defaultColor;
   }
}
