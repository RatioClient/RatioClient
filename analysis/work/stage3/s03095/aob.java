package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;

public class aob extends aiP {
   private final Map<Xk, Integer> bDe = new HashMap<>();
   private int count = 0;

   @aiG
   public void c(fY var1) {
      UP var2 = db.minecraft.UP();
      Yc var3 = db.minecraft.kA();
      if (var2 != null && var3 != null && this.count != 0) {
         float var4 = db.minecraft.UR().ake();
         Xw var5 = db.minecraft.UU();
         if (var5 != null && var5.ajU() == Xw.a.BLOCK) {
            Xk var6 = var5.kx();
            XX var7 = var3.k(var6);
            if (var7 != null && !var7.akK() && var7.alW() != null && var7.alW().ali()) {
               if (var7.alW().alj() && this.count < 200) {
                  this.bDe.put(var6, this.count);
               }

               Integer var8 = this.bDe.get(var6);
               if (var8 != null) {
                  ais var9 = db.getInstance().getActiveModProfile().getSkyblockAddons();
                  if (!var9.mushroomCollectHelperEnabled.isFalse()) {
                     int var10 = var8 - this.count;
                     if (var7.alW().alj()) {
                        var10 = 0;
                     }

                     while (var10 < 0) {
                        var10 += var8 + 12;
                     }

                     net.badlion.clientcommon.util.ci.a(
                        var6.getX() + 0.5, var6.getY() + 1, var6.getZ() + 0.5, String.format("%.1f", var10 / 20.0) + "s", false, true, false, var4
                     );
                  }
               }
            } else {
               this.count = 0;
            }
         } else {
            this.count = 0;
         }
      } else {
         this.count = 0;
      }
   }

   @aiG
   private void b(fR var1) {
      if (("step.ladder".equals(var1.lM()) || "block.step.ladder".equals(var1.lM()) || "block.ladder.step".equals(var1.lM())) && var1.lR() == 0.3F) {
         this.count++;
      }
   }

   @aiG
   public void e(fo var1) {
      if (var1.lb()) {
         this.bDe.clear();
      }
   }
}
