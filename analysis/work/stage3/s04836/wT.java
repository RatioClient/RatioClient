package net.badlion.a;
import mc.*;

class wT implements Runnable {
   wT(wS var1) {
      this.RG = var1;
   }

   @Override
   public void run() {
      try {
         String var1 = db.getInstance().getWrapper().openFileSelector(0);
         aGG var2 = (aGG)db.iR.fromJson(var1, aGG.class);
         String var3 = var2.getError();
         if (var3 != null && (var3.equalsIgnoreCase("failed") || var3.equalsIgnoreCase("declined"))) {
            wQ.access$000().warn("Something went wrong trying to select a file: " + var3);
            db.getInstance().fJ().a(new aHI().lM(LC.b("Error")).lN(LC.b("Error selecting file: {0}", var3)).a(aHH.a.ERROR).aC(3000L).byS());
            return;
         }

         wQ.a(this.RG.RF).DD().Eg().cf(var2.getFile());
      } catch (Exception var4) {
         wQ.access$000().warn("Something went wrong selecting a file! " + var4.getMessage(), var4);
      }
   }
}
