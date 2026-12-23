package net.badlion.clientcommon.hooks;
import mc.*;

import java.util.List;
import net.badlion.a.Uw;
import net.badlion.a.Wf;
import net.badlion.a.XG;
import net.badlion.a.XX;
import net.badlion.a.Xe;
import net.badlion.a.Xk;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.db;
import net.badlion.clientcommon.util.W;

public class b {
   public static void a(XX var0, Xk var1, double var2, double var4, double var6) {
      List var8 = ais.bhn.b(var0, var1);
      Xe var9 = db.minecraft.UU().ajX();
      boolean var10 = db.iW.adU();
      if (var10) {
         db.iW.adW();
      }

      db.iW.aen();
      db.iW.adZ();
      ais var12 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      aCN var13 = var12.jungleAxeAOEIndicatorColor;
      if (var8 != null) {
         for (Xk var15 : (List)var8.get(0)) {
            Uw var11 = new Uw(var15).u(0.002F, 0.002F, 0.002F).v(-var2, -var4, -var6);
            a(var9, var11, var13, true);
         }

         for (Xk var27 : (List)var8.get(1)) {
            aCN var16 = var12.jungleAxeAOEIndicatorColor.brk();
            var16.dL(var13.getAlpha());
            Uw var19 = new Uw(var27).u(0.002F, 0.002F, 0.002F).v(-var2, -var4, -var6);
            a(var9, var19, var13, true);
         }
      }

      List var25 = ais.bhn.a(var1, var9);
      var13 = var12.showBuildersWandOverlayColor;

      for (Xk var30 : var25) {
         Uw var20 = new Uw(var30).u(0.002F, 0.002F, 0.002F).v(-var2, -var4, -var6);
         a(var9, var20, var13, false);
      }

      float var29 = db.minecraft.Vj().WG();
      Xe var31 = Xe.getHorizontal(XG.w(var29 * 4.0F / 360.0F + 0.5) & 3);
      var13 = var12.showBuildersRulerOverlayColor;
      if (db.minecraft.UP().lL()) {
         var13 = var12.showBuildersRulerOverlayRemoveColor;
      }

      var25 = ais.bhn.b(var1, var31);
      if (!var25.isEmpty()) {
         Xk var17 = (Xk)var25.get(var25.size() - 1);
         Uw var18 = new Uw(var17).u(0.002F, 0.002F, 0.002F);
         Uw var21 = new Uw((Xk)var25.get(0)).u(0.002F, 0.002F, 0.002F).a(var18).v(-var2, -var4, -var6);
         a(var31, var21, var13, false);
      }

      db.iW.aem();
      if (var10) {
         db.iW.adV();
      }
   }

   private static void a(Xe var0, Uw var1, aCN var2, boolean var3) {
      Wf var4 = db.ja;
      boolean var5 = !var3 && db.getInstance().getWrapper().getActiveModProfile().getBlockOverlay().getOneSideOnly().booleanValue();
      float var6 = var2.bqZ();
      float var7 = var2.bra();
      float var8 = var2.brb();
      float var9 = var2.getAlpha();
      if (var2.brj()) {
         var6 = (W.getChromaColor(var2.brd(), var1.minX, var1.minY, var1.minZ) >> 16 & 0xFF) / 255.0F;
         var7 = (W.getChromaColor(var2.brd(), var1.maxX, var1.minY, var1.maxZ) >> 8 & 0xFF) / 255.0F;
         var8 = (W.getChromaColor(var2.brd(), var1.minX, var1.maxY, var1.maxZ) & 0xFF) / 255.0F;
      }

      var4.a(7, Wf.a.POSITION_COLOR);
      if (var0 == Xe.SOUTH || !var5) {
         var4.A(var1.maxX, var1.minY, var1.maxZ).B(var6, var7, var8, var9).endVertex();
         var4.A(var1.maxX, var1.maxY, var1.maxZ).B(var6, var7, var8, var9).endVertex();
         var4.A(var1.minX, var1.maxY, var1.maxZ).B(var6, var7, var8, var9).endVertex();
         var4.A(var1.minX, var1.minY, var1.maxZ).B(var6, var7, var8, var9).endVertex();
         if (var5) {
            var4.RH();
            return;
         }
      }

      if (var0 == Xe.NORTH || !var5) {
         var4.A(var1.minX, var1.minY, var1.minZ).B(var6, var7, var8, var9).endVertex();
         var4.A(var1.minX, var1.maxY, var1.minZ).B(var6, var7, var8, var9).endVertex();
         var4.A(var1.maxX, var1.maxY, var1.minZ).B(var6, var7, var8, var9).endVertex();
         var4.A(var1.maxX, var1.minY, var1.minZ).B(var6, var7, var8, var9).endVertex();
         if (var5) {
            var4.RH();
            return;
         }
      }

      if (var0 == Xe.UP || !var5) {
         var4.A(var1.minX, var1.maxY, var1.minZ).B(var6, var7, var8, var9).endVertex();
         var4.A(var1.minX, var1.maxY, var1.maxZ).B(var6, var7, var8, var9).endVertex();
         var4.A(var1.maxX, var1.maxY, var1.maxZ).B(var6, var7, var8, var9).endVertex();
         var4.A(var1.maxX, var1.maxY, var1.minZ).B(var6, var7, var8, var9).endVertex();
         if (var5) {
            var4.RH();
            return;
         }
      }

      if (var0 == Xe.DOWN || !var5) {
         var4.A(var1.minX, var1.minY, var1.maxZ).B(var6, var7, var8, var9).endVertex();
         var4.A(var1.minX, var1.minY, var1.minZ).B(var6, var7, var8, var9).endVertex();
         var4.A(var1.maxX, var1.minY, var1.minZ).B(var6, var7, var8, var9).endVertex();
         var4.A(var1.maxX, var1.minY, var1.maxZ).B(var6, var7, var8, var9).endVertex();
         if (var5) {
            var4.RH();
            return;
         }
      }

      if (var0 == Xe.EAST || !var5) {
         var4.A(var1.maxX, var1.minY, var1.maxZ).B(var6, var7, var8, var9).endVertex();
         var4.A(var1.maxX, var1.minY, var1.minZ).B(var6, var7, var8, var9).endVertex();
         var4.A(var1.maxX, var1.maxY, var1.minZ).B(var6, var7, var8, var9).endVertex();
         var4.A(var1.maxX, var1.maxY, var1.maxZ).B(var6, var7, var8, var9).endVertex();
         if (var5) {
            var4.RH();
            return;
         }
      }

      if (var0 == Xe.WEST || !var5) {
         var4.A(var1.minX, var1.minY, var1.minZ).B(var6, var7, var8, var9).endVertex();
         var4.A(var1.minX, var1.minY, var1.maxZ).B(var6, var7, var8, var9).endVertex();
         var4.A(var1.minX, var1.maxY, var1.maxZ).B(var6, var7, var8, var9).endVertex();
         var4.A(var1.minX, var1.maxY, var1.minZ).B(var6, var7, var8, var9).endVertex();
      }

      var4.RH();
   }
}
