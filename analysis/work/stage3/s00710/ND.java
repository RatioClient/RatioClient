package net.badlion.a;
import mc.*;

final class ND implements Xg<NB> {
   public void i(NB var1) {
      var1.aBQ = false;
      var1.aBR = 0.0F;
      var1.aBS = false;
      var1.aBT = 0.0F;
      var1.aBU = 0.0F;
      var1.aBV = 0.0F;
      var1.aBW = 0.0F;
      if (NB.d(var1)) {
         String var2 = NB.e(var1).ajp();
         var1.aBZ = Math.max(0, var2.indexOf(afa.getSelfName()) - 1);
         var1.aCa = var1.aBZ + afa.getSelfName().length();
      } else {
         var1.aBZ = var1.aCa = -1;
      }

      var1.aCb = 0;
   }

   public boolean a(int var1, Xu var2, NB var3) {
      boolean var4 = var2.ajR();
      boolean var5 = var2.ajQ();
      boolean var6 = var2.ajP();
      boolean var7 = var2.isItalic();
      boolean var8 = var2.isBold();
      if (var5) {
         if (!var3.aBQ) {
            var3.aBR = var3.aBW;
         }

         var3.aBQ = true;
      } else if (var3.aBQ) {
         var3.aBQ = false;
         NB.a(var3, var3.aBR, var3.aBW, (int)NB.f(var3), NB.c(var3));
      }

      if (var6) {
         if (!var3.aBS) {
            var3.aBT = var3.aBW;
         }

         var3.aBS = true;
      } else if (var3.aBS) {
         var3.aBS = false;
         NB.b(var3, var3.aBT, var3.aBW, (int)NB.f(var3), NB.c(var3));
      }

      if (var3.aCb >= var3.aBZ && var3.aCb < var3.aCa) {
         NB.b(var3, db.getInstance().getWrapper().getActiveModProfile().getNameTags().awJ().brc() | 0xFF000000);
         NB.c(var3, NB.g(var3));
      } else if (var2.hasColor()) {
         int var9 = var2.getColor();
         NB.b(var3, var9 | 0xFF000000);
         NB.c(var3, var9 | 0xFF000000);
      } else {
         NB.b(var3, NB.h(var3));
         NB.c(var3, NB.h(var3));
      }

      boolean var14 = var1 == 32;
      if (var14 && NB.aBz) {
         var3.aBW += 4.0F;
         if (var8) {
            var3.aBW++;
         }
      } else if (var14) {
         var3.aBW = var3.aBW + db.badlionFontRenderer.x(var1);
         if (var8) {
            var3.aBW = var3.aBW + var3.aBY;
         }
      } else {
         int var10 = net.badlion.clientcommon.util.h.ib(var1);
         if (var10 == -1) {
            float var17 = NB.a(var3, new String(Character.toChars(var1)), var1, var3.aBW + NB.a(var3), (int)NB.f(var3), NB.c(var3), var2);
            if (var8) {
               var17 += var3.aBY;
            }

            var3.aBW += var17;
            var3.aCb++;
            return true;
         }

         if (var4) {
            NB.a(var3, true);
            int var11 = (int)db.badlionFontRenderer.x(var10);

            int var12;
            do {
               var12 = NB.QJ()
                  .nextInt(
                     "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
                        .length()
                  );
            } while (var11 != (int)db.badlionFontRenderer.x(var12));

            var10 = var12;
         }

         if (NB.c(var3)) {
            for (int var15 = 1; var15 < (var8 ? 3 : 2); var15++) {
               int var18 = NB.g(var3);
               NB.b(var3, (var18 & 16579836) >> 2 | var18 & 0xFF000000);
               NB.a(var3, NB.f(var3) + 1.0F);
               NB.b(var3, 0.001F);
               NB.a(var3, var10, var7, var3.aBW + 1.0F + (var15 == 2 ? var3.aBY : 0.0F), var3.aBX);
               NB.b(var3, 0.0F);
               NB.b(var3, var18);
               NB.a(var3, NB.f(var3) - 1.0F);
            }
         }

         float var16 = NB.a(var3, var10, var7, var3.aBW, var3.aBX);
         var3.aCb++;
         if (var8) {
            NB.a(var3, var10, var7, var3.aBW + var3.aBY, var3.aBX);
            var16 += var3.aBY;
         }

         var3.aBW += var16;
      }

      return true;
   }

   public void j(NB var1) {
      if (var1.aBQ) {
         NB.a(var1, var1.aBR, var1.aBW, (int)NB.f(var1), NB.c(var1));
      }

      if (var1.aBS) {
         NB.b(var1, var1.aBT, var1.aBW, (int)NB.f(var1), NB.c(var1));
      }

      NB.b(var1, NB.h(var1));
      NB.c(var1, NB.h(var1));
   }
}
