package net.badlion.a;
import mc.*;

import org.joml.Vector2f;

public class awl {
   private final awk ckg;

   public awl(awk var1) {
      this.ckg = var1;
   }

   public void L(int var1, int var2, int var3, int var4) {
      this.N(var1, var2, var3, var4);
      this.O(var1, var2, var3, var4);
      this.M(var1, var2, var3, var4);
   }

   private void M(int var1, int var2, int var3, int var4) {
      UP var5 = db.minecraft.UP();
      if (this.ckg.bka() == var5.kA().ani()) {
         aCN var6 = this.ckg.bjZ().bjE().bjI();
         float var7 = (float)var5.lO();
         float var8 = (float)var5.lQ();
         Vector2f var9 = this.ckg.a(new Vector2f(var7, var8), var3, var4);
         net.badlion.clientcommon.util.aF.glPushMatrix();
         net.badlion.clientcommon.util.aF.glTranslated(var1 + var9.x(), var2 + var9.y(), 0.0);
         float var10 = 5.0F * Math.max(4.0F, this.ckg.bjW()) * this.ckg.bjZ().bjE().bjJ().floatValue();
         gI.a(var6.Ay());
         awa var11 = this.ckg.bjZ().bjE().bjM();
         if (var11 == awa.CROSS) {
            db.iW.aen();
            db.iW.adZ();
            float var12 = this.ckg.bjZ().bjE().bjJ().floatValue();
            float var13 = var1 - var9.x();
            float var14 = var3 - var9.x();
            float var15 = var2 - var9.y();
            float var16 = var4 - var9.y();
            Wf var17 = db.ja;
            var17.a(7, Wf.a.POSITION);
            var17.A(var13, -var12, 0.0).endVertex();
            var17.A(var13, var12, 0.0).endVertex();
            var17.A(var14, var12, 0.0).endVertex();
            var17.A(var14, -var12, 0.0).endVertex();
            var17.A(-var12, var15, 0.0).endVertex();
            var17.A(-var12, var16, 0.0).endVertex();
            var17.A(var12, var16, 0.0).endVertex();
            var17.A(var12, var15, 0.0).endVertex();
            var17.RH();
         } else if (var11 == awa.ARROW) {
            net.badlion.clientcommon.util.aF.glScalef(var10, var10, 1.0F);
            net.badlion.clientcommon.util.aF.glRotatef(var5.WG(), 0.0F, 0.0F, 1.0F);
            db.iW.aen();
            db.iW.adZ();
            Wf var18 = db.ja;
            var18.a(4, Wf.a.POSITION);
            var18.A(0.0, 1.0, 0.0).endVertex();
            var18.A(0.75, -1.0, 0.0).endVertex();
            var18.A(-0.75, -1.0, 0.0).endVertex();
            var18.RH();
         } else if (var11 == awa.DOT) {
            net.badlion.clientcommon.util.aF.glScalef(var10, var10, 1.0F);
            db.iW.aem();
            db.iW.adZ();
            db.minecraft.UM().q(avQ.ciY);
            db.iY.b(-1, -1, 0.0F, 0.0F, 52, 52, 1, 1, 52.0F, 52.0F);
            db.iW.aea();
            db.iW.aen();
         } else if (var11 == awa.HEAD) {
            net.badlion.clientcommon.util.aF.glScalef(var10, var10, 1.0F);
            net.badlion.clientcommon.util.aF.glRotatef(var5.WG(), 0.0F, 0.0F, 1.0F);
            db.iW.aem();
            db.iW.adZ();
            net.badlion.clientcommon.util.aF.glPushMatrix();
            net.badlion.clientcommon.util.aF.glRotatef(-var5.WG(), 0.0F, 0.0F, 1.0F);
            this.ckg.bjZ().b(var5, -1.0F, -1.0F, 1.5F);
            net.badlion.clientcommon.util.aF.glPopMatrix();
            db.iW.aea();
            db.iW.aen();
         }

         net.badlion.clientcommon.util.aF.glPopMatrix();
      }
   }

   private void N(int var1, int var2, int var3, int var4) {
      boolean var5 = this.ckg.bjZ().getGraphicModeSettings().iG().isTrue();
      axJ var6 = db.getInstance().getActiveModProfile().getWaypoints();
      if (var6.isEnabled() && !var6.isForceDisabled()) {
         var6.blE().forEach(var6x -> {
            if (var6x.isEnabled() && !var6x.getName().equals("Deaths")) {
               for (axR var8 : var6x.bmu()) {
                  var8.i(var6x).a(net.badlion.a.ayv.WORLD_DIMENSION, var8.i(var6x).a(net.badlion.a.ayv.WORLD_DIMENSION) == this.ckg.bka());
                  var8.i(var6x).a(net.badlion.a.ayv.SERVER_DIMENSION, var8.i(var6x).a(net.badlion.a.ayv.SERVER_DIMENSION) == this.ckg.bka());
                  if (var8.h(var6x) && !var8.g(var6x).bmh().isFalse()) {
                     var8.i(var6x).c(net.badlion.a.ayv.WORLD_DIMENSION);
                     var8.i(var6x).c(net.badlion.a.ayv.SERVER_DIMENSION);
                     Vector2f var9 = this.ckg.a(new Vector2f((float)var8.getX(), (float)var8.lg()), var3, var4);
                     net.badlion.clientcommon.util.aF.glPushMatrix();
                     net.badlion.clientcommon.util.aF.glTranslated(var1 + var9.x(), var2 + var9.y(), 0.0);
                     float var10 = 5.0F * Math.max(4.0F, this.ckg.bjW());
                     net.badlion.clientcommon.util.aF.glScalef(var10, var10, 1.0F);
                     Wf var11 = db.ja;
                     gI.a(var8.g(var6x).bmi().Ay());
                     var11.a(6, Wf.a.POSITION);
                     var11.A(-1.0, 0.0, 0.0).endVertex();
                     var11.A(0.0, 1.0, 0.0).endVertex();
                     var11.A(1.0, 0.0, 0.0).endVertex();
                     var11.A(0.0, -1.0, 0.0).endVertex();
                     var11.RH();
                     net.badlion.clientcommon.util.aF.glScalef(0.1F, 0.1F, 1.0F);
                     this.b(var8.getName(), 0.0F, 15.0F, var5);
                     net.badlion.clientcommon.util.aF.glPopMatrix();
                  } else {
                     var8.i(var6x).c(net.badlion.a.ayv.WORLD_DIMENSION);
                     var8.i(var6x).c(net.badlion.a.ayv.SERVER_DIMENSION);
                  }
               }
            }
         });
      }
   }

   private void O(int var1, int var2, int var3, int var4) {
      axJ var5 = db.getInstance().getActiveModProfile().getWaypoints();
      axS var6 = var5.blH().stream().filter(var0 -> var0.getName().equals("Deaths")).findFirst().orElse(null);
      if (var6 != null && !var6.bmu().isEmpty()) {
         db.iW.adZ();
         db.iW.aem();
         db.jl.c(gP.zA);

         for (axR var8 : var6.bmu()) {
            var8.i(var6).a(net.badlion.a.ayv.WORLD_DIMENSION, var8.i(var6).a(net.badlion.a.ayv.WORLD_DIMENSION) == this.ckg.bka());
            var8.i(var6).a(net.badlion.a.ayv.SERVER_DIMENSION, var8.i(var6).a(net.badlion.a.ayv.SERVER_DIMENSION) == this.ckg.bka());
            if (var8.h(var6) && var8.g(var6).bmh().isTrue()) {
               this.a(var1, var2, var3, var4, var8);
            }

            var8.i(var6).c(net.badlion.a.ayv.WORLD_DIMENSION);
            var8.i(var6).c(net.badlion.a.ayv.SERVER_DIMENSION);
         }

         db.iW.aen();
         db.iW.aea();
      }
   }

   private void a(int var1, int var2, int var3, int var4, axR var5) {
      boolean var6 = this.ckg.bjZ().getGraphicModeSettings().iG().isTrue();
      Vector2f var7 = this.ckg.a(new Vector2f((float)var5.getX(), (float)var5.lg()), var3, var4);
      float var8 = 10.0F * Math.max(4.0F, this.ckg.bjW());
      Wf var9 = db.ja;
      gI.bindHexColorRGBA(-1);
      net.badlion.clientcommon.util.aF.glPushMatrix();
      net.badlion.clientcommon.util.aF.glTranslatef(var1 + var7.x() - var8 / 2.0F, var2 + var7.y() - var8 / 2.0F, 1.0F);
      net.badlion.clientcommon.util.aF.glScalef(var8, var8, 1.0F);
      var9.a(7, Wf.a.POSITION_TEX);
      var9.A(0.0, 0.0, 0.0).b(0.0, 0.0).endVertex();
      var9.A(1.0, 0.0, 0.0).b(1.0, 0.0).endVertex();
      var9.A(1.0, 1.0, 0.0).b(1.0, 1.0).endVertex();
      var9.A(0.0, 1.0, 0.0).b(0.0, 1.0).endVertex();
      var9.RH();
      net.badlion.clientcommon.util.aF.glScalef(0.05F, 0.05F, 1.0F);
      this.b(var5.getName(), 0.0F, 25.0F, var6);
      net.badlion.clientcommon.util.aF.glPopMatrix();
   }

   private void b(String var1, float var2, float var3, boolean var4) {
      db.iW.aem();
      if (var4) {
         float var5 = db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 11.0F, var1);
         float var6 = 11.0F;
         db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, var2 - var5 / 2.0F, var3 - var6 / 2.0F, var6, var1);
      } else {
         int var7 = db.minecraft.UO().cq(var1);
         int var8 = db.minecraft.UO().abU();
         db.minecraft.UO().a(var1, (int)var2 - var7 / 2, (int)var3 - var8 / 2, aCN.afV, 1.0F, true);
      }

      db.iW.aen();
   }
}
