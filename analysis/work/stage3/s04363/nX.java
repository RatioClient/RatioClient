package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collection;

public class nX extends yM {
   private final aoH Hw;
   private nX.a[] HM;

   public nX(aoH var1) {
      this.Hw = var1;
      zu var2 = new zt()
         .bT("sim-crafting-main-container")
         .d(
            new zu[]{
               new Aa(false, "sim", WY.getTextWithoutFormattingCodes(var1.BB().getDisplayName())),
               ((Ab)new Ab().bT("sim-crafting-content-container"))
                  .d(
                     new zu[]{
                        new zt().bT("sim-crafting-grid").l(this.to()),
                        new Ae(gP.xs).bx(true).bT("sim-crafting-arrow"),
                        ((Ab)new Ab().bT("sim-crafting-result")).d(new zu[]{new nV(this, this.Hw)}),
                        this.tn()
                     }
                  )
            }
         );
      this.aG(true);
      this.p(var2);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   private zt tn() {
      zt var1 = new zt().bT("sim-center-menu-bottom-container");
      if (this.Hw.aSc() != null && !this.Hw.aSc().isEmpty()) {
         var1.y(new Ah(WY.AQUA + this.Hw.aSc()).bT("sim-center-menu-bottom-container-label"));
      }

      double var2 = 0.0;
      double var4 = 0.0;
      int var6 = 0;

      for (nX.a var10 : this.HM) {
         if (var10 != null) {
            net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C.a var11 = ais.bhx.aGk().get(var10.sW().getInternalName());
            if (var11 == null) {
               var6++;
            } else {
               var2 += var11.cleanAverage * var10.getSize();
               var4 += var11.average * var10.getSize();
            }
         }
      }

      if (var2 > 0.0) {
         var1.y(
            new Ah(WY.GOLD + LC.b("Total Clean Avg: {0}", net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C.format(var2)))
               .bT("sim-center-menu-bottom-container-label")
         );
      }

      if (var4 > 0.0) {
         var1.y(
            new Ah(WY.GOLD + LC.b("Total Avg: {0}", net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C.format(var4)))
               .bT("sim-center-menu-bottom-container-label")
         );
      }

      if (var6 > 0) {
         var1.y(new Ah(WY.RED + LC.b("No prices found for {0} items.", var6)).bT("sim-center-menu-bottom-container-label"));
      }

      return var1;
   }

   private Collection<zu<?>> to() {
      ArrayList var1 = new ArrayList();
      this.HM = this.tp();

      for (nX.a var5 : this.HM) {
         zu var6 = new Ab().bT("sim-crafting-grid-slot");
         var1.add(var6);
         if (var5 != null && var5.sW() != null) {
            var6.y(new nV(this, var5.sW(), var5.getSize()).bT("sim-crafting-item"));
         } else {
            var6.bT("sim-crafting-grid-slot-outline");
         }
      }

      return var1;
   }

   private nX.a[] tp() {
      String[] var1 = new String[]{"1", "2", "3"};
      String[] var2 = new String[]{"A", "B", "C"};
      nX.a[] var3 = new nX.a[9];

      for (int var4 = 0; var4 < 9; var4++) {
         String var5 = var2[var4 / 3] + var1[var4 % 3];
         int var6 = 1;
         String var7 = this.Hw.aRU().has(var5) ? this.Hw.aRU().get(var5).getAsString() : null;
         if (var7 != null) {
            String[] var8 = var7.split(":");
            if (var8.length == 2) {
               try {
                  var6 = Integer.parseInt(var8[1]);
               } catch (NumberFormatException var10) {
               }

               var7 = var8[0];
            }

            aoH var9 = ais.bhx.aFK().get(var7);
            if (var9 != null) {
               var3[var4] = new nX.a(var9, var6);
            }
         }
      }

      return var3;
   }

   @Override
   public void render() {
      if (!db.getInstance().getWrapper().getActiveModProfile().getInventoryBlur().isEnabled() && db.getInstance().fr().is1_8()) {
         db.iW.s(0.0F, 0.0F, -100.0F);
         gI.a(0.0F, 0.0F, (float)db.minecraft.UH(), (float)db.minecraft.UI(), this.TW.HJ());
         db.iW.s(0.0F, 0.0F, 100.0F);
      }

      super.render();
   }

   public aoH sW() {
      return this.Hw;
   }

   public static class a {
      private final aoH Hw;
      private final int size;

      public a(aoH var1, int var2) {
         this.Hw = var1;
         this.size = var2;
      }

      public aoH sW() {
         return this.Hw;
      }

      public int getSize() {
         return this.size;
      }
   }
}
