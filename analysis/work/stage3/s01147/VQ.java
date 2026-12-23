package net.badlion.a;
import mc.*;

public class VQ {
   private static final boolean aLB = !db.getInstance().fr().is1_17AndUp();
   private static final boolean aLC = db.getInstance().fr().is1_19AndUp();
   private static float aug;
   private static float auh;
   private static float aui;
   private static float auj;

   public static boolean adC() {
      if (aLB) {
         return db.iW.adC();
      } else if (db.iV.isPresent()) {
         return db.iV.get().Wg().ail() != 3;
      } else {
         return !aLC ? true : aKC.bEy() && db.getInstance().fK().C("ofFogType", 1) != 3;
      }
   }

   public static float adD() {
      return aLB ? aug : net.badlion.clientcommon.util.V.RGBA.getRedF(db.iW.aeh());
   }

   public static float adE() {
      return aLB ? auh : net.badlion.clientcommon.util.V.RGBA.getGreenF(db.iW.aeh());
   }

   public static float adF() {
      return aLB ? aui : net.badlion.clientcommon.util.V.RGBA.getBlueF(db.iW.aeh());
   }

   public static float adG() {
      return aLB ? auj : net.badlion.clientcommon.util.V.RGBA.getAlphaF(db.iW.aeh());
   }

   public static void y(float var0, float var1, float var2, float var3) {
      aug = XG.v(var0, 0.0F, 1.0F);
      auh = XG.v(var1, 0.0F, 1.0F);
      aui = XG.v(var2, 0.0F, 1.0F);
      auj = XG.v(var3, 0.0F, 1.0F);
   }
}
