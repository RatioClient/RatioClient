package net.badlion.a;
import mc.*;

import java.io.File;
import java.io.IOException;

class afS implements Runnable {
   afS(afR var1) {
      this.bcC = var1;
   }

   @Override
   public void run() {
      synchronized (afR.b(this.bcC).bdm) {
         try {
            if (db.getInstance().getWrapper().getActiveModProfile().getReplay().azZ()) {
               File var2 = this.bcC.bcp.getFile();
               afR.a(this.bcC, var2).startRecording();
            } else {
               afR.c(this.bcC).startRecording();
            }
         } catch (IOException var4) {
            var4.printStackTrace();
         }
      }
   }
}
