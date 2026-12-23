package net.badlion.a;
import mc.*;

import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aEl implements aDA {
   private static final Logger LOGGER = LogManager.getLogger(aEl.class);
   private final aCX kd;
   private static final float cxw = 0.0625F;
   private aFo cwl;

   public aEl(aCX var1) {
      this.kd = var1;
      this.cwl = new aFo();
   }

   private void am(aCU var1) {
      if (db.getInstance().fr() != aBS.v1_7 && var1.bru() != 24 && var1.bru() != 26 && !db.getInstance().fr().is1_15AndUp()) {
         db.iW.s(0.0F, 0.2F, 0.0F);
      }
   }

   private double b(aDl var1) {
      db.iW.A(180.0F, 0.0F, 0.0F, 1.0F);
      db.iW.A(180.0F, 0.0F, 1.0F, 0.0F);
      return var1.bul();
   }

   private void a(aCU var1, aDl var2, aCZ var3) {
      db.iW.aei();
      aNM var4 = this.kd.a(var1.brK());
      boolean var5 = var4 != null && var4.bHO();
      int var6 = var4 != null ? var4.bHP() : 1;
      boolean var7 = var2.bup().bIz() || var4 != null && var4.bHM();
      boolean var8 = !var5 || var6 == 0;
      if (var7 && var8) {
         db.getInstance().eY().W(var1);
      }

      if (var1.brv() == aNH.BANDANA) {
         db.iW.y(1.01, 1.01, 1.01);
         aDC.cvy = var7;
         var2.a(0, false, var1);
         aDC.cvy = false;
         db.iW.y(0.9900990099009901, 0.9900990099009901, 0.9900990099009901);
      } else {
         aDC.cvy = var7;
         var2.a(0, false, var1);
         aDC.cvy = false;
      }

      if (var2.buq() != null) {
         for (aDl var10 : var2.buq()) {
            if (this.kd.a(var1, var10)) {
               boolean var11 = var10.bup().bIz();
               if (var11) {
                  db.getInstance().eY().W(var1);
               }

               aDC.cvy = var11;
               var10.a(0, false, var1);
               aDC.cvy = false;
            }
         }
      }

      if (var5) {
         this.c(var1, var6);
         db.iW.y(1.01, 1.01, 1.01);
         aDC.cvy = true;
         var2.a(0, false, var1);
         aDC.cvy = false;
         db.iW.y(0.9900990099009901, 0.9900990099009901, 0.9900990099009901);
         this.bvf();
      }

      if (var1.brv() == aNH.BANDANA && var4 != null && var4.bHF()) {
         this.b(var3);
      }
   }

   private Wg an(aCU var1) {
      return var1.brv() != aNH.NECK && var1.brv() != aNH.TAIL && var1.brv() != aNH.BACK && var1.brv() != aNH.BELT ? Wg.HEAD : Wg.BODY;
   }

   @Override
   public boolean a(aCZ var1, Wa var2, aCU var3) {
      Wg var4 = this.an(var3);
      if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getHeadCosmeticsWithHelmet().isFalse() && var4 == Wg.HEAD) {
         Yc var5 = db.minecraft.kA();
         if (var5 != null) {
            UP var6 = var5.q(var1.bsV());
            if (var6 != null && !var6.cI(4).isEmpty()) {
               return false;
            }
         }
      }

      aNM var17 = this.kd.a(var3.bru(), var3.brv());
      if (var17 == null) {
         return false;
      } else {
         Map var18 = this.kd.bsB().btT().get(var3.brv());
         if (var18 == null) {
            return false;
         } else {
            aDl var7 = (aDl)var18.get(var17.bHI());
            if (var17.bHG() && var7 == null) {
               LOGGER.info("Hat Missing Model: " + var3.brv() + " id: " + var3.bru());
               return false;
            } else if (var17.bHG() && !var7.bum()) {
               return false;
            } else {
               db.iW.aes();
               db.iW.aeq();
               db.iW.adZ();
               db.iW.aW(770, 771);
               db.iW.aeo();
               db.iW.adW();
               db.iW.i(516, 0.0F);
               db.iW.aes();
               if (var1.lL()) {
                  this.am(var3);
               }

               if (var2 != null) {
                  switch (var4) {
                     case HEAD:
                        var2.a(Wa.a.BIPED_HEAD, 0.0625F);
                        break;
                     case BODY:
                        if (var3.brv() == aNH.BELT && var2 instanceof VS) {
                           VS var8 = (VS)var2;
                           var8.b("body", 0.0625F);
                           db.iW.s(0.0F, -0.55F, 0.0F);
                        } else {
                           var2.a(Wa.a.BIPED_BODY, 0.0625F);
                        }
                  }
               }

               double var19 = 1.0;
               if (var17.bHG()) {
                  var19 = this.b(var7);
               }

               if (var1.bsV() != null) {
                  var19 += aEh.cxq.a(var3, var17.bHI(), var1);
               }

               db.iW.y(var19, var19, var19);
               aOa var10 = var17.bHy();
               if (var10 != null) {
                  db.iW.s(var10.bpo(), var10.bpp(), var10.bpq());
                  db.iW.r(var10.getScale(), var10.getScale(), var10.getScale());
               }

               int var11 = net.badlion.clientcommon.util.aF.cGd.x;
               int var12 = net.badlion.clientcommon.util.aF.cGd.y;
               if (var17.bHQ()) {
                  net.badlion.clientcommon.util.aF.cGd.x = 255;
                  net.badlion.clientcommon.util.aF.cGd.y = 0;
                  db.iW.dM(false);
               }

               if (var17.bHG()) {
                  this.a(var3, var7, var1);
               }

               if (var17.bHQ()) {
                  net.badlion.clientcommon.util.aF.cGd.x = var11;
                  net.badlion.clientcommon.util.aF.cGd.y = var12;
                  db.iW.dM(true);
               }

               float var13 = 0.0F;
               float var14 = 0.0F;
               float var15 = 0.0F;
               if (var17.bHG()) {
                  aNZ var16 = var7.bup();
                  var13 = var16.bIu().x;
                  var14 = var16.bIu().y;
                  var15 = var16.bIu().z;
               }

               this.cwl.o(new aFo.a(var3, var1, var13, var14, var15));
               db.iW.i(516, 0.1F);
               db.iW.adV();
               db.iW.aet();
               db.iW.de(1029);
               db.iW.aep();
               db.iW.aet();
               return true;
            }
         }
      }
   }

   private void c(aCU var1, int var2) {
      aCX var3 = db.getInstance().eY();
      aNM var4 = var3.bsD().get(var1.brK());
      int var5 = var3.a(var4, var1.brv(), var1.bru());
      String var6 = var3.a(var4, !aCX.csB ? var5 : -1) + "-1";
      if (var2 == 1) {
         var3.W(var1);
      } else {
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      }

      db.jl.lZ(var6);
      db.iW.aW(770, 771);
      db.iW.aes();
   }

   private void bvf() {
      db.iW.aet();
      db.iW.aW(770, 771);
   }

   private void b(aCZ var1) {
      int var2 = aDC.cvx ? 15728880 : net.badlion.clientcommon.util.aF.cGd.y << 16 | net.badlion.clientcommon.util.aF.cGd.x & 65535;
      db.minecraft.UM().q(db.jd.dY(var1.bsW()));
      db.iW.aes();
      db.iW.z(0.0, 0.8, 4.55);
      Wf var3 = db.ja;
      var3.a(7, aDC.cvx ? Wf.a.POSITION_TEX_COLOR : Wf.a.POSITION_TEX_COLOR_LIGHTMAP);
      if (aDC.cvx) {
         var3.A(-1.0, 1.0, 0.0).b(0.125, 0.125).p(255, 255, 255, 255).endVertex();
         var3.A(-1.0, -1.0, 0.0).b(0.125, 0.25).p(255, 255, 255, 255).endVertex();
         var3.A(1.0, -1.0, 0.0).b(0.25, 0.25).p(255, 255, 255, 255).endVertex();
         var3.A(1.0, 1.0, 0.0).b(0.25, 0.125).p(255, 255, 255, 255).endVertex();
         float var4 = 0.0625F;
         var3.A(-1.0F - var4, 1.0F + var4, 0.01).b(0.625, 0.125).p(255, 255, 255, 255).endVertex();
         var3.A(-1.0F - var4, -1.0F - var4, 0.01).b(0.625, 0.25).p(255, 255, 255, 255).endVertex();
         var3.A(1.0F + var4, -1.0F - var4, 0.01).b(0.75, 0.25).p(255, 255, 255, 255).endVertex();
         var3.A(1.0F + var4, 1.0F + var4, 0.01).b(0.75, 0.125).p(255, 255, 255, 255).endVertex();
         var3.RH();
      } else {
         var3.A(-1.0, 1.0, 0.0).b(0.125, 0.125).p(255, 255, 255, 255).dk(var2).endVertex();
         var3.A(-1.0, -1.0, 0.0).b(0.125, 0.25).p(255, 255, 255, 255).dk(var2).endVertex();
         var3.A(1.0, -1.0, 0.0).b(0.25, 0.25).p(255, 255, 255, 255).dk(var2).endVertex();
         var3.A(1.0, 1.0, 0.0).b(0.25, 0.125).p(255, 255, 255, 255).dk(var2).endVertex();
         float var5 = 0.0625F;
         var3.A(-1.0F - var5, 1.0F + var5, 0.01).b(0.625, 0.125).p(255, 255, 255, 255).dk(var2).endVertex();
         var3.A(-1.0F - var5, -1.0F - var5, 0.01).b(0.625, 0.25).p(255, 255, 255, 255).dk(var2).endVertex();
         var3.A(1.0F + var5, -1.0F - var5, 0.01).b(0.75, 0.25).p(255, 255, 255, 255).dk(var2).endVertex();
         var3.A(1.0F + var5, 1.0F + var5, 0.01).b(0.75, 0.125).p(255, 255, 255, 255).dk(var2).endVertex();
         var3.RH();
      }

      db.iW.aet();
   }
}
