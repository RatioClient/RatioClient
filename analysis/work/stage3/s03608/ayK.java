package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

public class ayK extends CY implements zV.b {
   private final List<axS> coh;
   private final List<ayJ> coi;
   private final Runnable coj;

   public ayK(float var1, List<axS> var2, Runnable var3, Yq var4, Runnable var5) {
      this.bT("waypoint-group-list-elm");
      this.h(var1, 0.0F, var1, Float.MAX_VALUE);
      this.coh = var2;
      this.coj = var5;
      this.a((var1x, var2x, var3x) -> {
         for (ayJ var5x : this.coi) {
            var5x.aKI();
         }

         db.jp.b(() -> this.Hv.zG().aV(16), 0L);
         return true;
      });
      this.c((var2x, var3x, var4x) -> {
         db.jp.b(var3, 0L);
         if (!(var4x instanceof ayK)) {
            return false;
         } else {
            axS var5x = ((ayJ)var2x.BP()).bmW();
            axS var6x = var3x == null ? null : ((ayJ)var3x.BP()).bmW();
            var2.remove(var5x);
            int var7 = var6x == null ? 0 : var2.indexOf(var6x) + 1;
            var2.add(var7, var5x);
            return true;
         }
      });
      this.e((var1x, var2x, var3x) -> var3x == this);
      this.bR(false);
      ArrayList var6 = new ArrayList();

      for (axS var8 : this.coh) {
         ayJ var9 = ayJ.a(var1, var3, var8, this.coh, var4, this::bmX);
         var6.add(var9);
         this.d(new Da(var9));
      }

      this.coi = var6;
   }

   @Override
   public void aK(String var1) {
   }

   @Override
   public String BS() {
      return "";
   }

   @Override
   public void reset() {
   }

   public void bmX() {
      for (ayJ var2 : this.coi) {
         var2.bmX();
      }

      if (this.coj != null) {
         this.coj.run();
      }
   }
}
