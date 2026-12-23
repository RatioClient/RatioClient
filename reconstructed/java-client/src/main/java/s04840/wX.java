package net.badlion.a;
import mc.*;


import java.io.File;

class wX implements At.a {
   package final net.badlion.a.wQ RF;

   wX(wQ var1) {
      this.RF = var1;
   }

   @Override
   public void onClick() {
      if (!db.getInstance().fa().boZ().get()) {
         String var1 = wQ.c(this.RF).Eg().DU();
         if (var1 != null && !var1.trim().isEmpty()) {
            var1 = var1.trim();
            if (var1.length() > 32) {
               var1 = var1.substring(0, 32);
            }

            try {
               db.getInstance().fa().c(var1, new File(wQ.a(this.RF).DD().Eg().DU()));
            } catch (Exception var3) {
               var3.printStackTrace();
            }
         } else {
            db.getInstance().fJ().a(new aHI().lM(LC.b("Error")).lN(LC.b("Please enter a name when uploading a skin.")).a(aHH.a.ERROR).aC(3000L).byS());
         }
      }
   }
}
