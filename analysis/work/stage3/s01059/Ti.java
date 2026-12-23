package net.badlion.a;
import mc.*;

import java.io.IOException;

class Ti implements Uk {
   Ti(SZ var1, aNr var2, aMQ var3) {
      this.aJK = var1;
      this.aJQ = var2;
      this.aJJ = var3;
   }

   @Override
   public void c(PO var1) {
      if (this.aJQ == null) {
         this.aJJ.eT(false);

         try {
            this.aJJ.close();
         } catch (IOException var4) {
            SZ.LC().throwing(var4);
         }

         if (db.jV.b(this.aJJ)) {
            try {
               this.aJJ.bGF();
            } catch (Exception var3) {
               SZ.LC().throwing(var3);
            }
         }
      }
   }
}
