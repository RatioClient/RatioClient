package net.badlion.a;
import mc.*;

public class Wh {
   private static final Wj aLF = new Wj().dN(true).q(770, 771, 1, 0);
   private static final Wj aLG = new Wj().dO(false).dP(false);
   private static final Wj aLH = new Wj().dP(true);

   public static void k(UI var0) {
      l(var0);
      net.badlion.clientcommon.util.aF.glRotatef(-db.minecraft.getRenderManager().acy(), 0.0F, 1.0F, 0.0F);
      net.badlion.clientcommon.util.aF.glRotatef(db.minecraft.getRenderManager().acx(), 1.0F, 0.0F, 0.0F);
      float var1 = aff();
      net.badlion.clientcommon.util.aF.glScalef(-var1, -var1, var1);
   }

   public static void a(Xl var0, int var1, int var2, boolean var3, int var4, int var5, int var6, float var7, boolean var8, aCN var9) {
      int var10 = db.minecraft.UO().g(var0);
      float var11 = var1 - var10 / 2.0F;
      int var12 = (int)(var11 - 1.0F);
      int var13 = var2 - 1;
      if (var8) {
         aLH.setup();
      } else {
         aLG.setup();
      }

      aLF.setup();
      if (var7 != 0.0F) {
         gI.b(var12, var13, var10 + 2, 10.0F, var7, var9);
      } else {
         gI.a((float)var12, (float)var13, (float)(var10 + 2), 10.0F, var9);
      }

      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      if (db.getInstance().fr().is1_16AndUp()) {
         if (var8) {
            aLH.clear();
         } else {
            aLG.clear();
         }
      }

      db.minecraft.UO().a(var0, var11, (float)var2, net.badlion.clientcommon.util.W.bW(var4, 32), var3, var6, !var8);
      if (!db.getInstance().fr().is1_16AndUp()) {
         if (var8) {
            aLH.clear();
         } else {
            aLG.clear();
         }
      }

      if (!var8) {
         db.minecraft.UO().a(var0, var11, (float)var2, var5, var3, var6, false);
      }

      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      aLF.clear();
   }

   public static void l(UI var0) {
      float var1 = db.minecraft.UR().ake();
      if (db.minecraft.Vs()) {
         var1 = db.minecraft.VT();
      }

      float var2 = var0.getHeight() + 0.5F;
      double var3 = var0.Xu() + (var0.lO() - var0.Xu()) * var1;
      double var5 = var0.Xv() + (var0.lP() - var0.Xv()) * var1 + var2;
      double var7 = var0.Xw() + (var0.lQ() - var0.Xw()) * var1;
      Vw var9 = db.minecraft.getRenderManager();
      net.badlion.clientcommon.util.aF.glTranslatef((float)(var3 - var9.acs()), (float)(var5 - var9.act()), (float)(var7 - var9.acu()));
   }

   public static float aff() {
      return db.getInstance().fr().is1_12AndUp() ? 0.025F : 0.02666667F;
   }
}
