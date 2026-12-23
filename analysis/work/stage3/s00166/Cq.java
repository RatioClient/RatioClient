package net.badlion.a;
import mc.*;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;

public class Cq extends zu<Cq> {
   private final List<AO<?>> buttons = new ArrayList<>();
   private final List<Cq.a> aaz;
   private final zu<?> aaA;
   private final List<zu<?>> aaB = new ArrayList<>();
   private net.badlion.clientcommon.util.cx<Integer> aaC;
   private net.badlion.clientcommon.util.cx<Integer> aaD;
   private final List<net.badlion.clientcommon.util.co<String>> aaE = new ArrayList<>();

   public Cq() {
      this.bT("cosmetic-wheel");
      this.a(new Kc[]{Kc.RENDER, Kc.MOUSE_HOVER, Kc.MOUSE_CLICK, Kc.CURSOR_TYPE});
      this.aaz = ImmutableList.of(
         new Cq.a(gP.xm).an("cosmetic-wheel-bg"),
         new Cq.a(gP.xo).an("cosmetic-wheel-lines"),
         new Cq.a(gP.xn).an("cosmetic-wheel-center"),
         new Cq.a(gP.xp).an("cosmetic-wheel-outline")
      );
      this.y(this.aaA = new zt().n(0.33333334F, 0.33333334F).o(0.33333334F, 0.33333334F));

      for (int var1 = 0; var1 < 6; var1++) {
         float[] var2 = this.aP(var1);
         zu var3 = new zt().n(var2[0], var2[1]).o(0.33333334F, 0.33333334F);
         this.aaB.add(var3);
         this.y(var3);
         String var4 = String.valueOf(var1);
         this.aaE.add(new Cr(this, var4));
         float[] var5 = this.aQ(var1);
         AO var6 = (AO)new AO(String.valueOf(var1 + 1)).bT("cosmetic-wheel-button cosmetic-wheel-button-" + (var1 + 1));
         var6.n(var5[0], var5[1]);
         this.buttons.add(var6);
         this.y(var6);
      }
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      float var2 = this.x + this.width / 2.0F;
      float var3 = this.y + this.height / 2.0F;
      float var4 = this.height / 1150.0F;
      db.iW.adT();
      db.iW.adZ();

      for (Cq.a var6 : this.aaz) {
         gM var7 = var6.nv();
         aCN var8 = var7.getColor();
         gN var9 = var6.getTexture();
         String var10 = var9.nz();
         net.badlion.clientcommon.util.j.a var11 = db.jl.mh(var10);
         if (var11 != null) {
            float var12 = var11.getWidth() * var4;
            float var13 = var11.getHeight() * var4;
            float var14 = var2 - var12 / 2.0F;
            float var15 = var3 - var13 / 2.0F;
            gI.a(var14, var15, var12, var13, var8, var10);
         }
      }

      for (int var16 = 0; var16 < 6; var16++) {
         AO var17 = this.buttons.get(var16);
         var17.setLabel(this.aaE.get(var16).get());
         Jm var18 = var17.Ce().nv().om();
         float var19 = db.getInstance().fu().hy().getScaleFactor();
         int var20 = Math.round(var17.height * 0.7F / var19);
         if (var20 != var18.Jh()) {
            Jm var21 = new Jm(var18.getTextColor(), var18.Jg(), var20, var18.Jj());
            var17.Ce().P(true).a(var21).aa(var17.width * 0.8F).nx();
            var17.Bl();
         }
      }
   }

   @Override
   public gG.a B(int var1, int var2) {
      int var3 = this.U(var1, var2);
      return var3 >= 0 ? gG.a.HAND : super.B(var1, var2);
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      int var4 = this.U(var1, var2);
      if (this.aaC != null) {
         this.aaC.update(var4);
      }

      return super.d(var1, var2, var3);
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      int var4 = this.U(var1, var2);
      if (var4 >= 0 && this.aaD != null) {
         this.aaD.update(var4);
      }

      return super.m(var1, var2, var3);
   }

   private float[] aP(int var1) {
      switch (var1) {
         case 0:
            return new float[]{0.33333334F, -0.033333335F};
         case 1:
            return new float[]{0.6333333F, 0.18333334F};
         case 2:
            return new float[]{0.61333334F, 0.5F};
         case 3:
            return new float[]{0.33333334F, 0.68333334F};
         case 4:
            return new float[]{0.05333333F, 0.5F};
         case 5:
            return new float[]{0.033333335F, 0.18333334F};
         default:
            return new float[]{0.0F, 0.0F};
      }
   }

   private float[] aQ(int var1) {
      switch (var1) {
         case 0:
            return new float[]{0.475F, 0.24F};
         case 1:
            return new float[]{0.68F, 0.36F};
         case 2:
            return new float[]{0.68F, 0.59F};
         case 3:
            return new float[]{0.475F, 0.71F};
         case 4:
            return new float[]{0.273F, 0.59F};
         case 5:
            return new float[]{0.273F, 0.36F};
         default:
            return new float[]{0.0F, 0.0F};
      }
   }

   private int U(int var1, int var2) {
      float var3 = this.x + this.width / 2.0F;
      float var4 = this.y + this.height / 2.0F;
      float var5 = var1 - var3;
      float var6 = var2 - var4;
      double var7 = var5 * var5 + var6 * var6;
      float var9 = this.height / 1150.0F;
      double var10 = var9 * 575.0F;
      var10 *= var10;
      double var12 = var9 * 220.0F;
      var12 *= var12;
      int var14 = -1;
      if (var7 >= var12 && var7 <= var10) {
         double var15 = Math.atan2(var6, var5);
         double var17 = Math.toDegrees(var15) + 120.0;

         while (var17 < 0.0) {
            var17 += 360.0;
         }

         var14 = (int)Math.floor(var17 / 60.0);
      }

      return var14;
   }

   public zu<?> CQ() {
      return this.aaA;
   }

   public zu<?> aR(int var1) {
      return this.aaB.get(var1);
   }

   public Cq n(net.badlion.clientcommon.util.cx<Integer> var1) {
      this.aaC = var1;
      return this;
   }

   public Cq o(net.badlion.clientcommon.util.cx<Integer> var1) {
      this.aaD = var1;
      return this;
   }

   public Cq a(int var1, net.badlion.clientcommon.util.co<String> var2) {
      this.aaE.add(var1, var2);
      return this;
   }

   private static class a extends gH<Cq.a> {
      private final gN texture;

      public a(gN var1) {
         this.texture = var1;
      }

      public gN getTexture() {
         return this.texture;
      }

      @Override
      public void a(IR var1) {
      }
   }
}
