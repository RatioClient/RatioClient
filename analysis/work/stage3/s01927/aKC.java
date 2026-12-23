package net.badlion.a;
import mc.*;

public final class aKC {
   private static volatile Boolean cKZ = null;

   private aKC() {
   }

   public static boolean bEy() {
      if (cKZ == null) {
         cKZ = !db.getInstance().ft() && db.getInstance().fr().is1_19AndUp();
      }

      return cKZ;
   }

   public static boolean bEz() {
      String var0 = db.getInstance().getWrapper().getVersionName();
      return "{client_version}".equals(var0) || var0.contains("TEST") || var0.contains("CUSTOM");
   }

   public static void init() {
      azX var0 = db.getInstance().fK();
      aMa.update(var0.q("ofNaturalTextures", false));
      aNx.update(var0.q("ofSmartAnimations", false));
      db.jU.hG(var0.q("ofCustomColors", true));
      db.jT.update(var0.q("ofRandomEntities", true));
      aKN.update(var0.q("ofBetterSnow", false));
      aLV.update(var0.C("ofDynamicLights", 0));
      aKF.update(var0.C("ofBetterGrass", 3));
      db.jW.update(var0.q("ofEmissiveTextures", false));
      db.jX.update(var0.q("ofCustomItems", true));
      db.jY.update(var0.C("ofConnectedTextures", 3));
   }
}
