package net.badlion.a;
import mc.*;

class QN implements Ui<String> {
   QN(Qw var1, String[] var2) {
      this.aHM = var1;
      this.aHX = var2;
   }

   public void dx(String var1) {
      for (int var2 = 0; var2 < this.aHX.length; var2++) {
         if (this.aHX[var2].equalsIgnoreCase(var1)) {
            db.minecraft.getGameSettings().dz(var2);
            db.minecraft.Vg();
            break;
         }
      }
   }
}
