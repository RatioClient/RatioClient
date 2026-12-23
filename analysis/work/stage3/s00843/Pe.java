package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class Pe {
   private final Map<Integer, Pj> aFj = new HashMap<>();
   private Pg aFk;
   private boolean aFl = true;

   public Pe() {
      if (!db.getInstance().ft() && db.iW.aeC()) {
         this.aFk = new Pg();
         this.SC();
      }
   }

   public boolean a(Yc var1) {
      return db.jz.cr(var1.ani().getId()) != null;
   }

   public boolean a(Yc var1, WJ var2, WJ var3, float var4) {
      Pj var5 = db.jz.cr(var1.ani().getId());
      if (var5 == null) {
         return false;
      } else {
         db.iW.aej();
         db.iW.adX();
         db.iW.aec();
         db.iW.adT();
         net.badlion.clientcommon.util.aF.matrixToBuffer(5889);
         net.badlion.clientcommon.util.aF.matrixToBuffer(5888);
         Matrix4f var6 = net.badlion.clientcommon.util.bi.e(net.badlion.clientcommon.util.aF.getMatrixBuffer(5889));
         Matrix4f var7 = net.badlion.clientcommon.util.bi.e(net.badlion.clientcommon.util.aF.getMatrixBuffer(5888));
         this.aFk.a(var6, var7, db.jy.t(var4));
         long var8 = db.jy.ep();
         float var10 = 1.0F - db.jy.r(var4);
         float var11 = db.jy.q(var4);
         this.aFk.a(var5, var6, var7, var8, var10, var11);
         abU var12 = db.getInstance().getWrapper().getActiveModProfile().getWeatherChanger();
         float var13 = 1.0F - (var12.isEnabled() ? var12.asp() : db.jy.r(var4));
         Vector4f var14 = new Vector4f(1.0F, 1.0F, 1.0F, var13);
         if (this.aFl) {
            if (db.getInstance().fr().is1_21_2AndUp()) {
               net.badlion.clientcommon.util.aF.glPushMatrix();
               net.badlion.clientcommon.util.aF.identity();
            }

            net.badlion.clientcommon.util.aF.glPushMatrix();
            net.badlion.clientcommon.util.aF.glRotatef(-90.0F, 0.0F, 1.0F, 0.0F);
            net.badlion.clientcommon.util.aF.glRotatef(db.jy.s(var4) * 360.0F, 1.0F, 0.0F, 0.0F);
            axb var15 = db.getInstance().getWrapper().getActiveModProfile().getShaders();
            if (var15.isEnabled() && var15.bkQ()) {
               net.badlion.clientcommon.util.aF.glRotatef(20.0F, 0.0F, 0.0F, -1.0F);
            }

            db.iW.adZ();
            db.iW.n(770, 1, 1, 0);
            this.a(var2, var14);
            this.b(var3, var14);
            net.badlion.clientcommon.util.aF.glPopMatrix();
            db.iW.n(770, 771, 1, 0);
            if (db.getInstance().fr().is1_21_2AndUp()) {
               net.badlion.clientcommon.util.aF.glPopMatrix();
            }
         }

         db.iW.aei();
         db.iW.adY();
         db.iW.adT();
         db.iW.aeb();
         return true;
      }
   }

   private void a(WJ var1, Vector4f var2) {
      float var3 = 30.0F;
      db.minecraft.UM().q(var1);
      db.ja.a(7, Wf.a.POSITION_TEX_COLOR);
      db.ja.A(-var3, 100.0, -var3).b(0.0, 0.0).B(var2.x, var2.y, var2.z, var2.w).endVertex();
      db.ja.A(var3, 100.0, -var3).b(1.0, 0.0).B(var2.x, var2.y, var2.z, var2.w).endVertex();
      db.ja.A(var3, 100.0, var3).b(1.0, 1.0).B(var2.x, var2.y, var2.z, var2.w).endVertex();
      db.ja.A(-var3, 100.0, var3).b(0.0, 1.0).B(var2.x, var2.y, var2.z, var2.w).endVertex();
      db.ja.RH();
   }

   private void b(WJ var1, Vector4f var2) {
      float var3 = 20.0F;
      db.minecraft.UM().q(var1);
      int var4 = db.jy.eo();
      int var5 = var4 % 4;
      int var6 = var4 / 4 % 2;
      float var7 = var5 / 4.0F;
      float var8 = var6 / 2.0F;
      float var9 = (var5 + 1) / 4.0F;
      float var10 = (var6 + 1) / 2.0F;
      db.ja.a(7, Wf.a.POSITION_TEX_COLOR);
      db.ja.A(-var3, -100.0, var3).b(var9, var10).B(var2.x, var2.y, var2.z, var2.w).endVertex();
      db.ja.A(var3, -100.0, var3).b(var7, var10).B(var2.x, var2.y, var2.z, var2.w).endVertex();
      db.ja.A(var3, -100.0, -var3).b(var7, var8).B(var2.x, var2.y, var2.z, var2.w).endVertex();
      db.ja.A(-var3, -100.0, -var3).b(var9, var8).B(var2.x, var2.y, var2.z, var2.w).endVertex();
      db.ja.RH();
   }

   public void SC() {
      if (this.aFk != null) {
         this.aFj.clear();

         for (WK var2 : db.minecraft.UZ().acC()) {
            if (!var2.aiA()) {
               for (int var3 = 0; var3 < 3; var3++) {
                  this.a(var3, var2);
               }
            }
         }
      }
   }

   private void a(int var1, WK var2) {
      Pj var3 = this.aFj.get(var1);
      if (var3 == null) {
         var3 = new Pj(var1);
         this.aFj.put(var1, var3);
      }

      var3.c(var2);
   }

   public Pj cr(int var1) {
      return this.aFj.get(var1);
   }

   public int SD() {
      Pj var1 = this.cr(0);
      return var1 != null && var1.SG().size() >= 1 ? var1.SG().get(0).Da() : -1;
   }

   public void dr(boolean var1) {
      this.aFl = var1;
   }
}
