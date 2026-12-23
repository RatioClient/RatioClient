package net.badlion.clientcommon.hooks;
import mc.*;

import net.badlion.a.Mb;
import net.badlion.a.aCX;
import net.badlion.a.aMa;
import net.badlion.a.aNF;
import net.badlion.a.aNx;
import net.badlion.a.awB;
import net.badlion.a.db;
import net.badlion.a.yM;

public class f {
   private static int Xk;
   public static int Se;
   private static int aoL;

   public static void cU(boolean var0) {
      d.SERVER_VIEW_DISTANCE = -1;
      db var1 = db.getInstance();
      var1.getPlayerVisManager().LW();
      var1.getWrapper().getActiveModProfile().getNewMiniMap().bjB();
      db.jT.clearCache();
      aNx.bGZ();
      if (var0) {
         if (aNF.isAvailable()) {
            aNF.bHw().bHt();
         }

         aMa.clearCache();
         db.jY.clearCache();
         c.aoz.clear();
         aCX var2 = var1.eY();
         var2.bsa().invalidateAll();
         var2.bsb().clear();
         var2.bsn();
         var2.bsg();
         var2.bsr().cleanUp();
         var1.fa().boY();
         db.jn.clearCache();
         db.customFontManager.clearCache();
      }
   }

   public static void KN() {
      db.minecraft.q(new g());
      Mb.Nb().MY();
      awB.reloadTextures();
   }

   public static void KO() {
      Xk++;
      db.jT.KO();
      db.jV.tick();
      if (aNF.isAvailable()) {
         aNF.bHw().bHu();
      }

      if (!db.minecraft.Vs()) {
         aoL++;
      }
   }

   public static void KP() {
      yM.TF = 0;
   }

   public static int KQ() {
      return Xk;
   }

   public static void KR() {
      Se++;
   }

   public static int yi() {
      return Se;
   }

   public static int KS() {
      return aoL;
   }
}
