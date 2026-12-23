package net.badlion.a;
import mc.*;

import java.net.UnknownHostException;

class aPt implements Runnable {
   aPt(aPs var1, bde var2) {
      this.cVB = var1;
      this.cVA = var2;
   }

   @Override
   public void run() {
      try {
         aPs.a(this.cVB).a(this.cVA);
      } catch (UnknownHostException var2) {
         this.cVA.e = -1L;
         this.cVA.d = a.e + LC.b("Can't resolve hostname");
      } catch (Exception var3) {
         this.cVA.e = -1L;
         this.cVA.d = a.e + LC.b("Can't connect to server.");
      }

      aPs.b(this.cVB).set(true);
   }
}
