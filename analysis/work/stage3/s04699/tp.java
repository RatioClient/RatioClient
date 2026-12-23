package net.badlion.a;
import mc.*;

class tp implements Runnable {
   tp(to var1) {
      this.Oa = var1;
   }

   @Override
   public void run() {
      try {
         String var1 = db.getInstance().getWrapper().openFileSelector(2);
         aGG var2 = (aGG)db.iR.fromJson(var1, aGG.class);
         String var3 = var2.getError();
         if (var3 != null && (var3.equalsIgnoreCase("failed") || var3.equalsIgnoreCase("declined"))) {
            agf.LOGGER.warn("Something went wrong trying to select a file: " + var3);
            db.getInstance().fJ().a(new aHI().lM(LC.b("Error")).lN(LC.b("Error selecting file: {0}", var3)).a(aHH.a.ERROR).aC(3000L).byS());
            return;
         }

         sZ.a(this.Oa.NY).ge(var2.getFile());
         db.getInstance().fJ().a(new aHI().lM(LC.b("Success")).lN(LC.b("Path Selected.")).a(aHH.a.SUCCESS).aC(3000L).byS());
         sZ.b(this.Oa.NY).DD().Eg().cf(var2.getFile());
      } catch (Exception var4) {
         db.getInstance().fJ().a(new aHI().lM(LC.b("Error")).lN(LC.b("Could not select output path.")).a(aHH.a.ERROR).aC(3000L).byS());
      }
   }
}
