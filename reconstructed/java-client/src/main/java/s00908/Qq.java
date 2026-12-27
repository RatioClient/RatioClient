package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class Qq implements Ui<String> {





   private final Qm aHE;
   private final String[] aHH;
   Qq(Qm var1, String[] var2) {
      this.aHE = var1;
      this.aHH = var2;
   }

   public void onChange(@Nullable String var1) {
      for (int var2 = 0; var2 < this.aHH.length; var2++) {
         if (this.aHH[var2].equals(var1)) {
            db.minecraft.getGameSettings().dx(var2);
            break;
         }
      }
   }
}
