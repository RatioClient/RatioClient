package net.badlion.a;
import mc.*;

public class aFP implements aDA {
   private Wb czh;
   private Wb czi;
   private Wb czj;
   private Wb czk;
   private double czl;
   private double czm;

   public void c(Wa var1) {
      this.czh = db.jd.a(var1, -56, 0);
      this.czh.t(-12.0F, 5.0F, 2.0F);
      this.czh.aZ(254, 256);
      this.czh.b(-112.0F, 0.0F, 2.0F, 112, 0, 56);
      var1.a(this.czh);
      this.czi = db.jd.a(var1, -56, 56);
      this.czi.t(-12.0F, 5.0F, 2.0F);
      this.czi.aZ(254, 256);
      this.czi.b(-112.0F, 0.0F, 2.0F, 112, 0, 56);
      var1.a(this.czi);
      this.czj = db.jd.a(var1, -56, 112);
      this.czj.t(-12.0F, 5.0F, 2.0F);
      this.czj.aZ(254, 256);
      this.czj.b(-112.0F, 0.0F, 2.0F, 112, 0, 56);
      var1.a(this.czj);
      this.czk = db.jd.a(var1, -56, 168);
      this.czk.t(-12.0F, 5.0F, 2.0F);
      this.czk.aZ(254, 256);
      this.czk.b(-112.0F, 0.0F, 2.0F, 112, 0, 56);
      var1.a(this.czk);
   }

   @Override
   public boolean a(aCZ var1, Wa var2, aCU var3) {
      db.iW.aes();
      db.iW.aeq();
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      db.iW.adZ();
      db.iW.aW(770, 771);
      db.iW.aeo();
      db.iW.adW();
      if (var1.cB()) {
         var2.a(Wa.a.BIPED_BODY, 0.0625F);
      }

      double var4 = var1.bte();
      double var6 = var1.btg();
      float var8 = var1.bth();
      double var9 = XG.sin(var8 * (float) Math.PI / 180.0F);
      double var11 = -XG.cos(var8 * (float) Math.PI / 180.0F);
      float var13 = (float)(var4 * var9 + var6 * var11);
      float var14 = 1.0F;
      long var15 = System.currentTimeMillis();
      if (xt.Sb) {
         this.czm = 1000.0;
      } else if (!db.minecraft.Vs()) {
         this.czm = (var15 - this.czl + this.czm) % 10000.0;
      }

      this.czl = var15;
      var14 = (float)(var14 + this.czm / 2000.0 % 1.0);
      var14 = net.badlion.a.aip.cW(var14);
      db.iW.s(0.0F, -2.05F, -2.98F);
      float var17 = 1.5F;
      float var18 = 0.0F;
      db.iW.aes();
      float var19 = var1.lL() ? 0.2F : 0.0F;
      boolean var20 = var1.bsZ();
      db.iW.s(-0.04F, 1.1F + var19, !var20 ? -0.04F : 0.0F);
      db.iW.A(-var18 * var17 * 1.0F, 0.0F, 0.0F, 1.0F);
      db.iW.s(0.0F, -0.9F, 0.0F);
      db.iW.A(-50.0F, 1.0F, 0.0F, 0.0F);
      db.iW.s(0.043F, -1.25F, 3.43F);
      boolean var21 = db.getInstance().fr().ordinal() >= aBS.v1_15.ordinal();
      double var22 = var21 ? 0.16 : 0.01;
      db.iW.y(var22, var22, var22);
      float var24 = db.getInstance().getActiveModProfile().getBetterframesConfig().getActualWingsScale();
      db.iW.r(var24, var24, var24);
      db.iW.aei();

      for (int var25 = 0; var25 < 2; var25++) {
         float var26 = var14 * (float) Math.PI * 4.0F;
         this.czk.cj(0.025F - (float)XG.cos(var26) * 0.2F);
         this.czk.ck(Math.min(var13, 0.2F) % 1.0F);
         this.czk.cl((float)(XG.sin(var26) / 2.0 + 0.65) * 0.8F);
         this.czk.d(1.0F, var1.dH());
         this.czj.cj(0.025F - (float)XG.cos(var26) * 0.2F + 0.05F);
         this.czj.ck(Math.min(var13, 0.2F) % 1.0F);
         this.czj.cl((float)(XG.sin(var26) / 2.0 + 0.65) * 0.8F);
         this.czj.d(1.0F, var1.dH());
         this.czi.cj(0.025F - (float)XG.cos(var26) * 0.2F + 0.1F);
         this.czi.ck(Math.min(var13, 0.2F) % 1.0F);
         this.czi.cl((float)(XG.sin(var26) / 2.0 + 0.65) * 0.8F);
         this.czi.d(1.0F, var1.dH());
         this.czh.cj(0.025F - (float)XG.cos(var26) * 0.2F + 0.15F);
         this.czh.ck(Math.min(var13, 0.2F) % 1.0F);
         this.czh.cl((float)(XG.sin(var26) / 2.0 + 0.65) * 0.8F);
         this.czh.d(1.0F, var1.dH());
         db.iW.s(var21 ? -0.16875F : -2.7F, 0.0F, 0.0F);
         db.iW.r(-1.0F, 1.0F, 1.0F);
         if (var25 == 0) {
            db.iW.de(1028);
         }
      }

      db.iW.adV();
      db.iW.y(1.0 / var22, 1.0 / var22, 1.0 / var22);
      db.iW.aet();
      db.iW.de(1029);
      db.iW.aep();
      db.iW.aet();
      return true;
   }
}
