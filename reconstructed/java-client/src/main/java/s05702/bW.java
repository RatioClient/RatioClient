package net.badlion.clientcommon.util;
import mc.*;


import net.badlion.a.Xg;
import net.badlion.a.Xu;

final class bW implements Xg<bV> {

   public void n(bV var1) {
      this.h(var1);
   }

   public void o(bV var1) {
   }

   public boolean a(int var1, Xu var2, bV var3) {
      if (var1 != 32) {
         int var4 = "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
            .indexOf(var1);
         if (var4 == -1) {
            return true;
         }

         int var5 = bV.f(var3);
         boolean var6 = var2.isBold();
         if (var6) {
            var5++;
         }

         if (var3.shadow) {
            var5++;
            if (var6) {
               var5++;
            }
         }

         bV.a(var3, ++var5);
      }

      return true;
   }

   public void h(bV var1) {
   }
}
