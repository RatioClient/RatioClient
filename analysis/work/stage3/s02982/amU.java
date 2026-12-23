package net.badlion.a;
import mc.*;

import org.joml.Vector3dc;

public class amU extends aiP {
   private static final float bzg = 10.0F;

   @aiG
   private void b(fY var1) {
      float var2 = db.minecraft.UR().ake();
      if (db.minecraft.UP() != null) {
         UP var3 = db.minecraft.UP();
         Vg var4 = var3.YD();
         if (var4 != null && !var4.isEmpty()) {
            if ("GYROKINETIC_WAND".equals(asA.ad(var4))) {
               Vector3dc var5 = amT.fJ(25);
               if (var5 != null) {
                  ais var6 = db.getInstance().getActiveModProfile().getSkyblockAddons();
                  int var7 = var6.gyroOverlayColor.brc();
                  if (var6.gyroOverlayColor.bqU() == aCN.a.CHROMA) {
                     var7 = net.badlion.clientcommon.util.W.getChromaColor(var6.gyroOverlayColor.brd(), 0, 0);
                  }

                  net.badlion.clientcommon.util.W.bindHexColorRGBA(var7);
                  net.badlion.clientcommon.util.ci.a(
                     (int)Math.floor(var5.x()) + 0.5, (int)Math.floor(var5.y() + 1.0), (int)Math.floor(var5.z()) + 0.5, 10.0F, 1.0F, var2
                  );
               }
            }
         }
      }
   }

   @Override
   public boolean isEnabled() {
      return super.isEnabled() && aiP.getSkyblockAddons().showGyroOverlay.isTrue();
   }
}
