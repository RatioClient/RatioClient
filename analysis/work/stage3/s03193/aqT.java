package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class aqT extends aiP {
   private static final long bQI = 5000L;
   private static final long bQJ = 3500L;
   private final List<aqT.a> bQK = new ArrayList<>();

   private boolean aXH() {
      ais var1 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      return !var1.enableTerracorraRespawnTimer.isTrue() || !ais.bhD.aJu() || ais.bhD.aJe() != akB.FLOOR_VI || ais.bhD.aJh() == -1L || !asw.isOnSkyblock();
   }

   @aiG
   private void e(fT var1) {
      if (!this.aXH()) {
         long var2 = System.currentTimeMillis();
         ArrayList var4 = new ArrayList(this.bQK.size());

         for (aqT.a var6 : this.bQK) {
            if (var6.bQL > var2) {
               var4.add(var6);
            }
         }

         this.bQK.clear();
         this.bQK.addAll(var4);
      }
   }

   @aiG
   private void a(eL var1) {
      if (!this.aXH()) {
         Xk var2 = var1.kx();
         XX var3 = var1.kz();
         if (var3.alW().aad()) {
            this.bQK.add(new aqT.a(var2));
         }
      }
   }

   @aiG
   private void c(fY var1) {
      if (!this.aXH()) {
         float var2 = db.minecraft.UR().ake();

         for (aqT.a var4 : this.bQK) {
            var4.cM(var2);
         }
      }
   }

   @aiG
   public void e(fo var1) {
      if (var1.lb()) {
         this.bQK.clear();
      }
   }

   private static class a {
      private final Xk qx;
      private final long bQL;

      public a(Xk var1) {
         this.qx = var1;
         this.bQL = System.currentTimeMillis() + (ais.bhD.aJy() ? 3500L : 5000L);
      }

      public void cM(float var1) {
         String var2 = String.format(Locale.ROOT, WY.GREEN + "%.1f", (this.bQL - System.currentTimeMillis()) / 1000.0);
         net.badlion.clientcommon.util.ci.a(this.qx.getX() + 0.5, this.qx.getY() + 0.5, this.qx.getZ() + 0.5, var2, false, false, false, var1);
      }

      @Override
      public boolean equals(Object var1) {
         if (var1 == null) {
            return false;
         } else {
            return var1 instanceof aqT.a ? ((aqT.a)var1).qx.equals(this.qx) : this.qx.equals(var1);
         }
      }
   }
}
