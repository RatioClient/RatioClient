package net.badlion.a;
import mc.*;

import java.util.Optional;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class amT extends aiP {
   private static final double bzf = 0.02;

   @aiG
   private void b(fY var1) {
      if (db.minecraft.UP() != null) {
         UP var2 = db.minecraft.UP();
         if (var2.lL()) {
            Vg var3 = var2.YD();
            if (var3 != null && !var3.isEmpty()) {
               Optional var4 = var3.aaO();
               if (var4.isPresent()) {
                  VN var5 = (VN)var4.get();
                  boolean var6 = var5.ek("ethermerge") == 1;
                  if (var6) {
                     int var7 = 57 + var5.ek("tuned_transmission");
                     Vector3dc var8 = fJ(var7);
                     if (var8 != null) {
                        this.a((int)Math.floor(var8.x()), (int)Math.floor(var8.y()), (int)Math.floor(var8.z()), aiP.getSkyblockAddons());
                     }
                  }
               }
            }
         }
      }
   }

   public static Vector3dc fJ(int var0) {
      UP var1 = db.minecraft.UP();
      Yc var2 = db.minecraft.kA();
      Vector3d var3 = var1.WJ().normalize(net.badlion.clientcommon.util.bi.bBS()).mul(0.02);
      Object var4 = asA.bbe();
      int var5 = 0;
      int var6 = 0;
      int var7 = 0;

      for (double var8 = 0.0; var8 < var0; var8 += 0.02) {
         var4 = var4.add(var3, net.badlion.clientcommon.util.bi.bBS());
         if (var5 != (int)Math.floor(var4.x()) || var6 != (int)Math.floor(var4.y()) || var7 != (int)Math.floor(var4.z())) {
            var5 = (int)Math.floor(var4.x());
            var6 = (int)Math.floor(var4.y());
            var7 = (int)Math.floor(var4.z());
            XX var10 = var2.k(db.minecraft.Vr().T(var5, var6, var7));
            if (var10 != null && !var10.alW().akK()) {
               return (Vector3dc)var4;
            }
         }
      }

      return null;
   }

   private void a(int var1, int var2, int var3, ais var4) {
      net.badlion.clientcommon.util.U var5 = var4.etherwarpOverlayAllowed.Ay();
      Yc var6 = db.minecraft.kA();
      XX var7 = var6.k(db.minecraft.Vr().T(var1, var2, var3));
      if (var7 != null && (!var7.amn() || var7.amB())) {
         var5 = var4.etherwarpOverlayDenied.Ay();
      }

      XX var8 = var6.k(db.minecraft.Vr().T(var1, var2 + 1, var3));
      if (var8 != null && var8.amn() && !var8.amB()) {
         var5 = var4.etherwarpOverlayDenied.Ay();
      }

      XX var9 = var6.k(db.minecraft.Vr().T(var1, var2 + 2, var3));
      if (var9 != null && var9.amn() && !var9.amB()) {
         var5 = var4.etherwarpOverlayDenied.Ay();
      }

      db.iW.adZ();
      db.iW.aen();
      db.iW.adT();
      db.iW.adZ();
      db.iW.n(770, 771, 1, 0);
      db.iW.aes();
      Vector3d var10 = net.badlion.clientcommon.util.bi.l(db.ja.afe());
      db.iW.b(var10.negate());
      Wf var11 = db.ja;
      net.badlion.clientcommon.util.W.a(var5);
      var11.a(7, Wf.a.POSITION);
      var11.A(var1 - 0.01, var2 - 0.01, var3 - 0.01).endVertex();
      var11.A(var1 - 0.01, var2 - 0.01, var3 + 1.01).endVertex();
      var11.A(var1 - 0.01, var2 + 1.01, var3 + 1.01).endVertex();
      var11.A(var1 - 0.01, var2 + 1.01, var3 - 0.01).endVertex();
      var11.A(var1 - 0.01, var2 - 0.01, var3 + 1.01).endVertex();
      var11.A(var1 - 0.01, var2 - 0.01, var3 - 0.01).endVertex();
      var11.A(var1 + 1.01, var2 - 0.01, var3 - 0.01).endVertex();
      var11.A(var1 + 1.01, var2 - 0.01, var3 + 1.01).endVertex();
      var11.A(var1 - 0.01, var2 - 0.01, var3 - 0.01).endVertex();
      var11.A(var1 - 0.01, var2 + 1.01, var3 - 0.01).endVertex();
      var11.A(var1 + 1.01, var2 + 1.01, var3 - 0.01).endVertex();
      var11.A(var1 + 1.01, var2 - 0.01, var3 - 0.01).endVertex();
      var11.A(var1 + 1.01, var2 - 0.01, var3 + 1.01).endVertex();
      var11.A(var1 + 1.01, var2 - 0.01, var3 - 0.01).endVertex();
      var11.A(var1 + 1.01, var2 + 1.01, var3 - 0.01).endVertex();
      var11.A(var1 + 1.01, var2 + 1.01, var3 + 1.01).endVertex();
      var11.A(var1 + 1.01, var2 + 1.01, var3 + 1.01).endVertex();
      var11.A(var1 + 1.01, var2 + 1.01, var3 - 0.01).endVertex();
      var11.A(var1 - 0.01, var2 + 1.01, var3 - 0.01).endVertex();
      var11.A(var1 - 0.01, var2 + 1.01, var3 + 1.01).endVertex();
      var11.A(var1 + 1.01, var2 - 0.01, var3 + 1.01).endVertex();
      var11.A(var1 + 1.01, var2 + 1.01, var3 + 1.01).endVertex();
      var11.A(var1 - 0.01, var2 + 1.01, var3 + 1.01).endVertex();
      var11.A(var1 - 0.01, var2 - 0.01, var3 + 1.01).endVertex();
      var11.RH();
      db.iW.aet();
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      db.iW.aea();
      db.iW.adT();
      db.iW.aem();
   }

   @Override
   public boolean isEnabled() {
      return super.isEnabled() && aiP.getSkyblockAddons().showEtherwarpOverlay.isTrue();
   }
}
