package net.badlion.a;
import mc.*;

import java.io.IOException;

class agX implements Runnable {
   agX(agW var1, boolean var2) {
      this.beK = var1;
      this.beJ = var2;
   }

   @Override
   public void run() {
      try {
         if (agW.a(this.beK) != null) {
            agW.b(this.beK).c(agW.a(this.beK));
         }

         if (agW.c(this.beK) != null) {
            agW.b(this.beK).l(agW.c(this.beK));
         }

         if (agW.d(this.beK) != null) {
            agW.b(this.beK).O(agW.d(this.beK));
         }

         if (agW.e(this.beK) != null) {
            agW.b(this.beK).b(agW.e(this.beK));
         }

         this.beK.close();
         if (!this.beJ) {
            agW.f(this.beK);
         }
      } catch (IOException var2) {
         var2.printStackTrace();
      }

      afR.bch = false;
   }
}
