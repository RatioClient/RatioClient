package net.badlion.client.mods.misc;
import mc.*;

import net.badlion.a.db;

public class b {
   private static final double[] eZ = new double[]{0.125, 0.1875, 0.25, 0.3125, 0.375, 0.4375, 0.5, 0.5725};
   private static final double[] fa = new double[]{0.125, 0.25, 0.375, 0.5, 0.625, 0.75, 0.875, 1.0};
   private static final double[] fb = new double[]{0.3125, 0.5, 0.6875, 0.875};

   public static void a(adm var0, cj var1, afh var2) {
      if (db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().updatedCropHitboxesInOtherGames.getValue()
         || db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().updatedCropHitboxes.getValue()
            && db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atA()) {
         alz var3 = var0.p(var1);
         Integer var4 = (Integer)var3.b(afz.a);
         if (!(var3.c() instanceof afq) && !(var3.c() instanceof aiq)) {
            var2.F = fa[var4];
         } else {
            var2.F = eZ[var4];
         }
      } else {
         var2.F = 0.25;
      }
   }

   public static void b(adm var0, cj var1, afh var2) {
      if (!db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().updatedCropHitboxesInOtherGames.getValue()
         && (
            !db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().updatedCropHitboxes.getValue()
               || !db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atA()
         )) {
         var2.F = 0.25;
      } else {
         alz var3 = var0.p(var1);
         Integer var4 = (Integer)var3.b(aid.a);
         var2.F = fb[var4];
      }
   }
}
