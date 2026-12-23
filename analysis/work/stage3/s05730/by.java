package net.badlion.clientcommon.util;
import mc.*;

import net.badlion.a.UI;
import net.badlion.a.VN;
import net.badlion.a.Vg;
import net.badlion.a.WF;
import net.badlion.a.Wf;
import net.badlion.a.Xi;
import net.badlion.a.Yl;
import net.badlion.a.aBS;
import net.badlion.a.dF;
import net.badlion.a.db;
import org.joml.Vector3dc;

public class by {
   private static final boolean cHk = db.getInstance().fr().is1_12AndUp();
   private static final boolean aUw = db.getInstance().fr().is1_17AndUp();

   public static boolean ak(UI var0) {
      db var1 = db.getInstance();
      Yl var2 = var1.getWrapper().getActiveModProfile();
      if (var2.getBetterframesConfig().getOcclusionCulling() == dF.f.OFF) {
         return false;
      } else if (WF.aif()) {
         return false;
      } else {
         aBS var3 = var1.fr();
         if (var3.is1_7()) {
            return false;
         } else if (var3.is1_18AndUp() && var2.getShaders().isEnabled()) {
            return false;
         } else {
            boolean var4 = var0.WL();
            if ((!var4 || var0.WM()) && !var0.Xa() && !var0.WW()) {
               return false;
            } else {
               Vg var5 = var0.Xb();
               if (var5 != null) {
                  VN var6 = var5.aaN();
                  if (var6 != null && var6.ej("CustomModelData")) {
                     return false;
                  }
               }

               Xi var9 = var0.XC();
               if (var4) {
                  var9 = var9.C(0.3, 0.3, 0.3);
                  if (!cHk) {
                     var9 = var9.B(0.0, 1.8, 0.0);
                  }

                  if (aUw) {
                     var9 = var9.C(0.3, 0.3, 0.3);
                  }
               }

               boolean var7 = db.minecraft.getRenderManager().a(var9);
               boolean var8 = var0.XH();
               var0.dz(var7);
               return a(var0, var9, !var8 && var7);
            }
         }
      }
   }

   private static boolean a(UI var0, Xi var1, boolean var2) {
      boolean var3 = false;
      bK var4 = var0.XI();
      if (var4 == null) {
         var4 = new bK();
         var0.a(var4);
         var3 = true;
      }

      if (!var3 && var4.hD(var2)) {
         return true;
      } else {
         if (!var4.bCJ()) {
            Vector3dc var5 = db.ja.afe();
            double var6 = var5.x();
            double var8 = var5.y();
            double var10 = var5.z();
            var1 = var1.D(-var6, -var8, -var10);
            var4.start();
            e(var1);
            var4.end();
         }

         return false;
      }
   }

   public static void update() {
      db.minecraft.q(new bz());
   }

   private static void e(Xi var0) {
      db.iW.adS();
      db.iW.aej();
      db.iW.dM(false);
      db.iW.b(false, false, false, false);
      Wf var1 = db.ja;
      double var2 = var0.aje();
      double var4 = var0.ajf();
      double var6 = var0.ajg();
      double var8 = var0.ajh();
      double var10 = var0.aji();
      double var12 = var0.ajj();
      var1.a(8, Wf.a.POSITION);
      var1.A(var8, var10, var12).endVertex();
      var1.A(var8, var10, var6).endVertex();
      var1.A(var2, var10, var12).endVertex();
      var1.A(var2, var10, var6).endVertex();
      var1.A(var2, var4, var12).endVertex();
      var1.A(var2, var4, var6).endVertex();
      var1.A(var2, var10, var6).endVertex();
      var1.A(var2, var4, var6).endVertex();
      var1.A(var8, var10, var6).endVertex();
      var1.A(var8, var4, var6).endVertex();
      var1.A(var8, var10, var12).endVertex();
      var1.A(var8, var4, var12).endVertex();
      var1.A(var2, var10, var12).endVertex();
      var1.A(var2, var4, var12).endVertex();
      var1.A(var2, var4, var12).endVertex();
      var1.A(var8, var4, var12).endVertex();
      var1.A(var2, var4, var6).endVertex();
      var1.A(var8, var4, var6).endVertex();
      var1.RH();
      db.iW.b(true, true, true, true);
      db.iW.dM(true);
      db.iW.aei();
      db.iW.adT();
   }
}
