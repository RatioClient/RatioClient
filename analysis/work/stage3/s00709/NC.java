package net.badlion.a;
import mc.*;

final class NC implements Xg<NB> {
   public void i(NB var1) {
   }

   public boolean a(int var1, Xu var2, NB var3) {
      if (var1 != 32) {
         int var4 = "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
            .indexOf(var1);
         if (var4 == -1) {
            return true;
         }

         int var5 = NB.b(var3);
         boolean var6 = var2.isBold();
         if (var6) {
            var5++;
         }

         if (NB.c(var3)) {
            var5++;
            if (var6) {
               var5++;
            }
         }

         NB.a(var3, ++var5);
      }

      return true;
   }

   public void j(NB var1) {
   }
}
