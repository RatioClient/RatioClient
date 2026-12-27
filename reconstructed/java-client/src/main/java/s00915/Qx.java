package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class Qx implements Ui<String> {





   private final Qw aHM;
   private final azX aHF;
   private final String[] aHL;
   Qx(Qw var1, String[] var2, azX var3) {
      this.aHM = var1;
      this.aHL = var2;
      this.aHF = var3;
   }

   public void onChange(@Nullable String var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < this.aHL.length; var3++) {
         if (this.aHL[var3].equals(var1)) {
            var2 = var3;
            break;
         }
      }

      this.aHF.k("ofClouds", var2);
      if (var2 == 0) {
         boolean var4 = db.minecraft.getGameSettings().ahG() == 0;
         db.minecraft.getGameSettings().dy(var4 ? 1 : 2);
      } else {
         db.minecraft.getGameSettings().dy(var2 == 3 ? 0 : var2);
      }

      db.minecraft.getGameSettings().aht();
   }
}
