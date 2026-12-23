package net.badlion.clientcommon.util;
import mc.*;

import java.util.Collections;
import java.util.List;
import net.badlion.a.MT;
import net.badlion.a.UP;
import net.badlion.a.Vt;
import net.badlion.a.Vw;
import net.badlion.a.XG;
import net.badlion.a.aCN;
import net.badlion.a.db;
import org.joml.Vector3d;
import org.lwjgl.opengl.GL11;

public class cB {
   public static final aCN bIq = new aCN(-1);
   public static final aCN cJB = new aCN(1744830464);

   public static void a(cB.a var0, boolean var1, boolean var2, double var3, double var5, double var7) {
      a(Collections.singletonList(var0), var1, var2, var3, var5, var7);
   }

   public static void a(List<cB.a> var0, boolean var1, boolean var2, double var3, double var5, double var7) {
      a(var0, var1, var2, var3, var5, var7, false);
   }

   public static void a(List<cB.a> var0, boolean var1, boolean var2, double var3, double var5, double var7, boolean var9) {
      Vw var10 = db.minecraft.getRenderManager();
      var3 -= var10.acs();
      var5 -= var10.act();
      var7 -= var10.acu();
      double var11 = Math.sqrt(var3 * var3 + var5 * var5 + var7 * var7);
      double var13 = db.minecraft.getGameSettings().agq() * 12.0;
      if (var11 > var13) {
         var3 = var3 / var11 * var13;
         var5 = var5 / var11 * var13;
         var7 = var7 / var11 * var13;
         var11 = var13;
      }

      a(var0, var1, var2, var3, var5, var7, ((float)var11 * 0.1F + 1.0F) * 0.0266F, var9 ? cJB : null);
   }

   public static void a(cB.a var0, boolean var1, boolean var2, double var3, double var5, double var7, double var9) {
      a(Collections.singletonList(var0), var1, var2, var3, var5, var7, var9);
   }

   public static void a(List<cB.a> var0, boolean var1, boolean var2, double var3, double var5, double var7, double var9) {
      a(var0, var1, var2, var3, var5, var7, var9, null);
   }

   public static void a(List<cB.a> var0, boolean var1, boolean var2, double var3, double var5, double var7, double var9, aCN var11) {
      Vw var12 = db.minecraft.getRenderManager();
      Vt var13 = db.minecraft.UO();
      float var14 = -var12.getPlayerViewY();
      float var15 = var12.getPlayerViewX();
      float var16 = 180.0F;
      int var17 = 0;

      for (cB.a var19 : var0) {
         if (var1) {
            var17 = (int)(var17 + db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 10.0F, var19.getText()) / 2.0F);
         } else {
            var17 += var13.cq(var19.getText()) / 2;
         }
      }

      db.iW.aes();
      db.iW.s((float)var3, (float)var5, (float)var7);
      if (!db.getInstance().fr().is1_17AndUp()) {
         GL11.glNormal3f(0.0F, 1.0F, 0.0F);
      }

      db.iW.A(var14, 0.0F, 1.0F, 0.0F);
      db.iW.A(var15, 1.0F, 0.0F, 0.0F);
      db.iW.A(var16, 0.0F, 0.0F, 1.0F);
      db.iW.y(var9, var9, var9);
      db.iW.adZ();
      db.iW.n(770, 771, 1, 0);
      db.iW.aen();
      db.iW.dM(false);
      db.iW.adX();
      db.iW.aek();
      db.iW.L(1.0F, 3.0F);
      if (var11 != null && var11.isEnabled()) {
         db.iY.a(-var17 - 2, -2, var17 + 1, 9, var11);
      }

      db.iW.L(1.0F, 1.0F);
      if (var11 != null && var11.isEnabled()) {
         db.iY.f(-var17 - 1, -1, var17, 8, W.S(38, 0, 0, 0));
      }

      db.iW.L(1.0F, 7.0F);
      if (var11 != null && var11.isEnabled()) {
         db.iY.f(-var17 - 2, -2, var17, 9, W.S(40, var11.Ay().getRed(), var11.Ay().getGreen(), var11.Ay().getBlue()));
      }

      db.iW.L(1.0F, 5.0F);
      if (var11 != null && var11.isEnabled()) {
         db.iY.f(-var17 - 1, -1, var17 + 1, 8, W.S(38, 0, 0, 0));
      }

      db.iW.ael();
      db.iW.aem();
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      double var23 = -var17;

      for (cB.a var21 : var0) {
         if (var1) {
            float var22 = 2.0F * cb.bCT();
            aF.glPushMatrix();
            aF.glScalef(1.0F / var22, 1.0F / var22, 1.0F);
            var23 = db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, (float)var23 * var22, -3.0F * var22, 10.0F * var22, var21.getText(), var21.getColor(), var2)
               / var22;
            aF.glPopMatrix();
         } else {
            var23 = var13.a(var21.getText(), (int)var23, 0, var21.getColor(), var2, true);
         }
      }

      db.iW.aea();
      db.iW.adY();
      db.iW.dM(true);
      db.iW.aet();
   }

   public static boolean j(double var0, double var2, double var4, double var6) {
      UP var8 = db.minecraft.UP();
      if (var8 == null) {
         return false;
      } else {
         Vector3d var9 = db.minecraft.UP().Zm();
         Vector3d var10 = db.minecraft.UP().WJ().normalize(new Vector3d());
         Vector3d var11 = new Vector3d(var0, var2, var4).sub(var9);
         Vector3d var12 = var10.mul(var11.dot(var10), new Vector3d());
         double var13 = var11.sub(var12, new Vector3d()).lengthSquared();
         double var15 = XG.sin(var6) * var11.length() / XG.cos(var6);
         return var13 <= var15;
      }
   }

   public static class a {
      private final String text;
      private final aCN color;

      public a(String var1, aCN var2) {
         this.text = var1;
         this.color = var2 == null ? cB.bIq : var2;
      }

      public aCN getColor() {
         return this.color;
      }

      public String getText() {
         return this.text;
      }
   }
}
