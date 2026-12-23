package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;
import java.util.Locale;
import net.badlion.clientcommon.util.Pair;

class atW implements Runnable {
   atW(atV.b var1, String var2) {
      this.cgy = var1;
      this.cgx = var2;
   }

   @Override
   public void run() {
      int var1 = 0;
      boolean var2 = false;

      while (!var2) {
         BufferedImage var3 = atV.kK(String.format(Locale.ROOT, atV.a(db.getInstance().getWrapper().getActiveModProfile().getChooseMap()).bhc(), this.cgx));
         if (var3 == null) {
            var1--;

            try {
               Thread.sleep(var1 * 1000);
            } catch (Exception var5) {
            }
         } else {
            if (var1 >= 10) {
               break;
            }

            var2 = true;
            atV.bhz().offer(new Pair<>(this.cgy, var3));
         }
      }
   }
}
