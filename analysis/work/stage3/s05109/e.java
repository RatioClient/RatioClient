package net.badlion.clientcommon.hooks;
import mc.*;

import net.badlion.a.Kb;
import net.badlion.a.Mu;
import net.badlion.a.OS;
import net.badlion.a.Yl;
import net.badlion.a.aBP;
import net.badlion.a.db;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class e {
   private static Logger aoK = LogManager.getLogger(e.class);

   @aBP
   public static void MinecraftHandleDisplayResize(int var0, int var1) {
      if (var0 != 0 && var1 != 0) {
         int var2 = db.minecraft.UH();
         int var3 = db.minecraft.UI();
         int var4 = db.minecraft.UF();
         int var5 = db.minecraft.UG();
         if (var4 > 0 && var5 > 0) {
            Kb.DISPLAY_MULTIPLIER = (float)var3 / var5;
         } else {
            aoK.warn("Invalid canvas dimensions! " + var0 + " : " + var1 + " : " + var2 + " : " + var3 + " : " + var4 + " : " + var5);
         }

         db var6 = db.getInstance();
         if (var6 != null) {
            if (var6.getModProfileManager() != null) {
               var6.getModProfileManager().aon().j(var2, var3);
            }

            Yl var7 = var6.getActiveModProfile();
            if (var7 != null) {
               var7.getReplay().azn().bl(var0, var1);
            }

            var6.fI().j(var2, var3);
            if (db.getInstance().fr().is1_18AndUp()) {
               OS.aD(var0, var1);
            }

            if (var7 != null && db.getInstance().fY().lC != null) {
               MutableDouble var8 = var7.getBetterframesConfig().getAmdfsrRes();
               db.getInstance().fY().lC.as((int)(var0 * var8.doubleValue()), (int)(var1 * var8.doubleValue()));
            }

            Mu.awC.resize(var2, var3);
         }
      }
   }
}
