package net.badlion.a;
import mc.*;

import java.net.UnknownHostException;

class aPu implements Runnable {
   aPu(aPs var1) {
      this.cVB = var1;
   }

   @Override
   public void run() {
      try {
         aPs.a(this.cVB).a(aPs.c(this.cVB));
      } catch (UnknownHostException var2) {
         aPs.c(this.cVB).e = -1L;
         aPs.c(this.cVB).d = a.e + LC.b("Can't resolve hostname");
      } catch (Exception var3) {
         aPs.c(this.cVB).e = -1L;
         aPs.c(this.cVB).d = a.e + LC.b("Can't connect to server.");
      }
   }
}
