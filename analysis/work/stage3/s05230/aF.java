package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import net.badlion.a.UZ;
import net.badlion.a.Va;
import net.badlion.a.WD;
import net.badlion.a.WY;
import net.badlion.a.db;

public class aF {
   private static final long bLS = 250L;
   private transient long bLT = -1L;

   public void gv(int var1) {
      if (this.aVc()) {
         long var2 = System.currentTimeMillis() - this.bLT;
         if (var2 > 250L) {
            WD[] var4 = db.minecraft.getGameSettings().agN();

            for (int var5 = 0; var5 < var4.length; var5++) {
               if (var4[var5].getKeyCode() == var1) {
                  int var6 = 36 + var5;
                  db.minecraft.US().L(var6, 0, 0);
                  this.bLT = System.currentTimeMillis();
                  return;
               }
            }
         }
      }
   }

   public boolean gw(int var1) {
      return var1 == 2 && this.aVc();
   }

   private boolean aVc() {
      if (db.getInstance().getActiveModProfile().getSkyblockAddons().enableWardrobeKeybinds.isFalse()) {
         return false;
      } else {
         Va var1 = db.minecraft.UP().Zb();
         if (!(var1 instanceof UZ)) {
            return false;
         } else {
            UZ var2 = (UZ)var1;
            String var3 = WY.getTextWithoutFormattingCodes(var2.ZQ());
            return var3.startsWith("Wardrobe (");
         }
      }
   }
}
