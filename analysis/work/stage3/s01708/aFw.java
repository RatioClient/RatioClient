package net.badlion.a;
import mc.*;

import java.util.EnumMap;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public class aFw {
   public static aFA cyn = null;
   public static final aCZ cyo = new aCZ(null).bsU();
   private static final Map<UU, Wa.a> akH = new EnumMap<>(UU.class);
   private static final float cxw = 0.0625F;
   private final Wa Xf;
   private final Wa akK;
   private final aBe cyp;
   private String cyq;
   private final aFA cyr;
   public aFt cym;
   private boolean cys = false;

   public aFw() {
      this.Xf = db.jd.g(0.0F, false);
      this.akK = db.jd.g(0.0F, true);
      this.cyp = new aBe(this.Xf, this.akK);
      this.cyr = new aFA();
      boolean var1 = "slim".equals(db.getInstance().fo().R(db.minecraft.lT().getPlayerUUID()));
      if (var1) {
         this.cym = new aFt(db.getInstance().fk().oQ, db.getInstance().fk().oS);
      } else {
         this.cym = new aFt(db.getInstance().fk().oP, db.getInstance().fk().oR);
      }
   }

   public void a(
      List<aCU> var1,
      aFw.a var2,
      boolean var3,
      boolean var4,
      boolean var5,
      boolean var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12
   ) {
      this.a(var1, var2, null, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, false);
   }

   public void a(aCU var1, Vg var2, float var3, float var4, float var5, float var6, float var7) {
      int var8 = net.badlion.clientcommon.util.cb.bCT();
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      float var9 = var6 * var7;
      var6 += var9;
      var4 -= var9 / 2.0F;
      db.iW.aes();
      db.iW.s(var3, var4, 0.0F);
      db.iW.adX();
      db.iW.adY();
      db.iW.dM(true);
      db.iW.dd(518);
      db.iW.aei();
      float var10 = var8 / 0.0625F;
      float var11 = 32.0F;
      float var12 = var6 / 32.0F;
      var10 *= var12;
      float var13 = var1.brv().equals(aNH.BOW) ? 14.0F : 16.0F;
      if (var1.brv().equals(aNH.SWORD)) {
         db.iW.s(-150.0F, 100.0F, 0.0F);
      }

      db.iW.r(var10, var10, 1.0F);
      db.iW.s(var5 / 2.0F * (1.0F / var12) * 0.0625F, var13 * 0.0625F, -10.0F);
      db.iW.aes();
      db.iW.A(-90.0F, 0.0F, 1.0F, 0.0F);
      db.iW.A(var1.brv().equals(aNH.BOW) ? 225.0F : 45.0F, 1.0F, 0.0F, 0.0F);
      db.iW.r(3.0F, 3.0F, 3.0F);
      db.iW.aew();
      aEr var14 = aEq.cxG.get(new aCW(var1.bru(), var1.brv()));
      if (var14 != null) {
         db.iW.r(-0.4F, -0.4F, -0.4F);
         aEq.a(var14, null, var2, net.badlion.clientcommon.util.aV.NONE, var1);
      }

      db.iW.aet();
      db.iW.dd(515);
      db.iW.aeq();
      db.iW.adW();
      db.iW.aet();
   }

   public void a(
      List<aCU> var1,
      aFw.a var2,
      WJ var3,
      boolean var4,
      boolean var5,
      boolean var6,
      boolean var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      boolean var14
   ) {
      this.a(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, 0.0F, true, false, var14);
   }

   public void a(
      List<aCU> var1,
      aFw.a var2,
      WJ var3,
      boolean var4,
      boolean var5,
      boolean var6,
      boolean var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      boolean var15,
      boolean var16,
      boolean var17
   ) {
      this.a(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, false);
   }

   public void a(
      List<aCU> var1,
      aFw.a var2,
      WJ var3,
      boolean var4,
      boolean var5,
      boolean var6,
      boolean var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      boolean var15,
      boolean var16,
      boolean var17,
      boolean var18
   ) {
      aDC.cvx = true;
      byte var19 = 1;
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      float var20 = var11 * var12;
      var11 += var20;
      var9 -= var20 / 2.0F;
      db.iW.aes();
      if (var5) {
         db.iW.color(0.0F, 0.0F, 1.0F, 1.0F);
         this.ac(10000.0F, 10000.0F);
      }

      db.iW.s(var8, var9, 0.0F);
      if (var5) {
         db.iW.color(1.0F, 1.0F, 0.0F, 1.0F);
         this.ac(var10, var11);
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      }

      db.iW.aes();
      float var23 = 0.75F;
      var8 = var10 * ((1.0F - var23) / 2.0F) * var19;
      var9 = var11 * var19 * ((1.0F - var23) / 2.0F);
      var10 = var10 * var19 * var23;
      var11 = var11 * var19 * var23;
      db.iW.s(var8, var9, 0.0F);
      if (var5) {
         db.iW.color(0.0F, 1.0F, 0.0F, 1.0F);
         this.ac(var10, var11);
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      }

      db.iW.aet();
      db.iW.adX();
      db.iW.adY();
      db.iW.dM(true);
      db.iW.dd(518);
      db.iW.aei();
      if (var4) {
         db.iW.color(1.0F, 1.0F, 1.0F, 0.15F);
         db.iW.dM(false);
         db.iW.adZ();
         db.iW.aW(770, 771);
         db.iW.i(516, 0.003921569F);
      }

      float var24 = var19 / 0.0625F;
      float var25 = 32.0F;
      float var26 = var11 / 32.0F;
      var24 *= var26;
      float var27 = var7 ? this.aL(var1) : 0.0F;
      float var28 = 8.0F + var27;
      db.iW.r(var24, var24, 1.0F);
      db.iW.s(var10 / 2.0F * (1.0F / var26) * 0.0625F, var28 * 0.0625F, -10.0F);
      if (var18) {
         db.iW.A(-var14 % 360.0F, 1.0F, 0.0F, 0.0F);
         db.iW.A(-var13 % 360.0F, 0.0F, 1.0F, 0.0F);
         db.iW.A(180.0F, 0.0F, 0.0F, 1.0F);
         db.iW.s(0.0F, -1.0F, 0.0F);
      } else {
         db.iW.A(var14 % 360.0F, 1.0F, 0.0F, 0.0F);
         db.iW.A(var13 % 360.0F, 0.0F, 1.0F, 0.0F);
      }

      float var29 = 0.0F;
      float var30 = 0.0F;
      if (var17) {
         var29 = 0.18F;
         var30 = -0.24F;
      }

      db.iW.s(0.0F, var29, var30);
      float var31 = 0.0F;
      var6 |= var1.size() == 1;
      if (var6) {
         var31 = this.h(((aCU)var1.get(0)).brv());
         db.iW.A(var31, 0.0F, 1.0F, 0.0F);
      }

      String var32 = "";
      net.badlion.clientcommon.util.b var33 = db.getInstance().fo();
      Object var34 = db.minecraft.getGameSettings().ahE();
      UUID var35 = db.minecraft.lT().getPlayerUUID();
      String var36;
      if (this.cyq == null) {
         var36 = var33.R(var35);
      } else {
         var36 = this.cyq;
      }

      boolean var37 = "slim".equals(var36);
      if (var2 == aFw.a.SKIN) {
         WJ var38;
         if (var3 == null) {
            var38 = var33.Q(var35);
         } else {
            var38 = var3;
         }

         if (var38 != null) {
            var32 = var38.ais();
            db.minecraft.UM().q(var38);
            this.cyp.w(var38);
         } else {
            var35 = new UUID(0L, 0L);
            WJ var39 = db.jl.eN();
            db.minecraft.UM().q(var39);
            this.cyp.w(var39);
            var34 = EnumSet.allOf(UU.class);
         }

         db.iW.adZ();
         db.iW.n(770, 771, 1, 0);
         if (!db.getInstance().fr().is1_17AndUp()) {
            db.iW.adW();
         }

         a(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0625F, (Set<UU>)var34, var15, var16, var17, false, 0.0F, 0.0F, 0, false, var37 ? this.akK : this.Xf, 0.0F);
         db.getInstance().fc().a(this.cyp, var37, 655360, 15728880, true);
         if (!db.getInstance().fr().is1_17AndUp()) {
            db.iW.adV();
         }

         db.iW.aea();
      } else if (var2 == aFw.a.HEAD) {
         WJ var48;
         if (var3 == null) {
            var48 = var33.Q(var35);
         } else {
            var48 = var3;
         }

         if (var48 != null) {
            var32 = var48.ais();
            db.minecraft.UM().q(var48);
         } else {
            var35 = new UUID(0L, 0L);
            db.minecraft.UM().q(db.jl.eN());
            var34 = EnumSet.allOf(UU.class);
         }

         this.Xf.a(Wa.a.BIPED_HEAD).d(0.0625F, false);
         if (var34.contains(UU.HAT)) {
            this.Xf.a(Wa.a.BIPED_HEADWEAR).d(0.0625F, false);
         }
      } else {
         var35 = new UUID(0L, 0L);
         this.Xf.a(Wa.a.BIPED_HEADWEAR, 0.0625F);
      }

      if (var4) {
         db.iW.aea();
         db.iW.i(516, 0.1F);
         db.iW.dM(true);
      }

      db.iW.s(0.0F, -var29, -var30);
      cyn = this.cyr;
      if (xt.Sb && xt.Sc) {
         db.iW.dd(512);
         db.iW.dM(false);
      }

      this.a(var1, var35, var32, var37, var2, var17, (var13 + var31) % 360.0F);
      cyn = null;
      db.iW.adW();
      if (var6) {
         var13 = this.h(((aCU)var1.get(0)).brv());
      }

      db.iW.dd(518);
      this.cyr.dV(var13);
      db.iW.dd(515);
      db.iW.aeq();
      db.iW.aet();
      aDC.cvx = false;
   }

   public void tick() {
      if (!xt.Sb) {
         this.cyr.tick();
      }
   }

   private void a(List<aCU> var1, UUID var2, String var3, boolean var4, aFw.a var5, boolean var6, float var7) {
      aCZ var8 = cyo;
      var8.a(this.cyp, var2);
      var8.a(var3, var6, false, false, false, false, var4, false, false, false);
      var8.a(0.0, 0.0, 0.0, var7, 0.0F, 0.0, 0.0, 0.0, 0.0, var7, var7, var7, 0.0F);
      var8.a(var4 ? this.akK : this.Xf, 0.0, 0.0, 0.0, 0.0F);
      if (var1 != null && !var1.isEmpty()) {
         var8.hi(var5 != aFw.a.SKIN);
         db.getInstance().eY().a(var1, var8, var4 ? this.akK : this.Xf);

         for (aCU var10 : var1) {
            if (var10.brv().getCategory().equals(aNG.WEAPONS)) {
               if (var10.brv() == aNH.PROJECTILE) {
                  if (this.cys) {
                     aFq var15 = db.getInstance().eY().bsN();
                     var15.o(new aFq.a(var10, var8, 0.0F, 1.0F, 0.0F));
                  }
               } else {
                  db.iW.aes();
                  if (var5 == aFw.a.SKIN) {
                     this.Xf.a(Wa.a.BIPED_RIGHT_ARM, 0.0625F);
                     db.iW.s(var4 ? -0.046875F : -0.0625F, 0.5F, 0.0F);
                     db.iW.A(-90.0F, 1.0F, 0.0F, 0.0F);
                     db.iW.A(180.0F, 0.0F, 1.0F, 0.0F);
                  } else {
                     db.iW.A(var10.brv().equals(aNH.BOW) ? -90.0F : 90.0F, 0.0F, 1.0F, 0.0F);
                     db.iW.aew();
                  }

                  Vg var11;
                  if (var10.brv() == aNH.SWORD) {
                     String var12 = "";
                     if (var10.brw() != null && var10.brw().has("swordType")) {
                        var12 = var10.brw().get("swordType").getAsString();
                     } else {
                        var12 = "wood";
                     }

                     switch (var12) {
                        case "netherite":
                           var11 = aEp.cxE;
                           break;
                        case "diamond":
                        default:
                           var11 = aEp.cxD;
                           break;
                        case "gold":
                           var11 = aEp.cxC;
                           break;
                        case "iron":
                           var11 = aEp.bGt;
                           break;
                        case "stone":
                           var11 = aEp.cxB;
                           break;
                        case "wood":
                           var11 = aEp.cxA;
                     }
                  } else {
                     var11 = aEp.cxy;
                  }

                  aEr var17 = aEq.cxG.get(new aCW(var10.bru(), var10.brv()));
                  if (var17 != null) {
                     aEq.a(var17, null, var11, var5 == aFw.a.SKIN ? net.badlion.clientcommon.util.aV.NONE : net.badlion.clientcommon.util.aV.PREVIEW, var10);
                  }

                  db.iW.aet();
               }
            }
         }
      }
   }

   private void ac(float var1, float var2) {
      db.iW.aen();
      db.ja.a(7, Wf.a.POSITION);
      db.ja.A(0.0, 0.0, 0.0).endVertex();
      db.ja.A(0.0, var2, 0.0).endVertex();
      db.ja.A(var1, var2, 0.0).endVertex();
      db.ja.A(var1, 0.0, 0.0).endVertex();
      db.ja.RH();
      db.iW.aem();
   }

   public static void a(
      float var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      Set<UU> var6,
      boolean var7,
      boolean var8,
      boolean var9,
      boolean var10,
      float var11,
      float var12,
      int var13,
      boolean var14,
      Wa var15,
      float var16
   ) {
      if (var7) {
         a(var15, var0, var1, var2, var3, var4, var8, var9, var11, var12, var13, var14, var16);
      }

      var15.a(Wa.a.BIPED_HEAD).d(var5, var10);
      var15.a(Wa.a.BIPED_BODY).d(var5, var10);
      var15.a(Wa.a.BIPED_RIGHT_ARM).d(var5, var10);
      var15.a(Wa.a.BIPED_LEFT_ARM).d(var5, var10);
      var15.a(Wa.a.BIPED_RIGHT_LEG).d(var5, var10);
      var15.a(Wa.a.BIPED_LEFT_LEG).d(var5, var10);
      abL var17 = db.getInstance().getActiveModProfile().getSkinsMod();
      if (!var17.isEnabled() || !var17.asb().equals(aAz.FANCY)) {
         for (UU var19 : var6) {
            Wb var20 = var15.a(akH.get(var19));
            if (var20 != null) {
               var20.d(var5, var10);
            }
         }
      }
   }

   private static void a(
      Wa var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      boolean var6,
      boolean var7,
      float var8,
      float var9,
      int var10,
      boolean var11,
      float var12
   ) {
      Wb var13 = var0.a(Wa.a.BIPED_HEAD);
      Wb var14 = var0.a(Wa.a.BIPED_RIGHT_ARM);
      Wb var15 = var0.a(Wa.a.BIPED_LEFT_ARM);
      Wb var16 = var0.a(Wa.a.BIPED_RIGHT_LEG);
      Wb var17 = var0.a(Wa.a.BIPED_LEFT_LEG);
      Wb var18 = var0.a(Wa.a.BIPED_BODY);
      var13.ck(var4 * (float) (Math.PI / 180.0));
      if (var10 > 4) {
         var13.cj((float) (-Math.PI / 4));
      } else if (var8 > 0.0) {
         if (var11) {
            var13.cj(XG.x(var13.aeW(), (float) (-Math.PI / 4), var8));
         } else {
            var13.cj(XG.x(var13.aeW(), var5 * (float) (Math.PI / 180.0), var8));
         }
      } else {
         var13.cj(var5 * (float) (Math.PI / 180.0));
      }

      float var19 = 1.0F;
      if (var10 > 4) {
         var19 = (float)(var9 / 0.2);
         var19 *= var19 * var19;
      }

      var19 = Math.max(1.0F, var19);
      var14.cj((float)(XG.cos(var1 * 0.6662F + (float) Math.PI) * 2.0 * var2 * 0.5) / var19);
      var15.cj((float)(XG.cos(var1 * 0.6662F) * 2.0 * var2 * 0.5) / var19);
      var14.cl(0.0F);
      var15.cl(0.0F);
      var16.cj((float)(XG.cos(var1 * 0.6662F) * 1.4F * var2) / var19);
      var17.cj((float)(XG.cos(var1 * 0.6662F + (float) Math.PI) * 1.4F * var2) / var19);
      var16.ck(0.0F);
      var17.ck(0.0F);
      var14.ck(0.0F);
      var15.ck(0.0F);
      if (!(var12 <= 0.0F)) {
         var18.ck((float)(XG.sin(Math.sqrt(var12) * (float) (Math.PI * 2)) * 0.2F));
         var14.t((float)(-XG.cos(var18.aeX()) * 5.0), var14.afa(), (float)(XG.sin(var18.aeX()) * 5.0));
         var15.t((float)(XG.cos(var18.aeX()) * 5.0), var15.afa(), (float)(-XG.sin(var18.aeX()) * 5.0));
         var14.ck(var14.aeX() + var18.aeX());
         var15.ck(var15.aeX() + var18.aeX());
         var15.cj(var15.aeW() + var18.aeX());
         float var20 = 1.0F - var12;
         var20 *= var20;
         var20 *= var20;
         var20 = 1.0F - var20;
         float var21 = (float)XG.sin(var20 * (float) Math.PI);
         float var22 = (float)(XG.sin(var12 * (float) Math.PI) * -(var13.aeW() - 0.7F) * 0.75);
         var14.cj(var14.aeW() - (var21 * 1.2F + var22));
         var14.ck(var14.aeX() + var18.aeX() * 2.0F);
         var14.cl(var14.aeY() + (float)(XG.sin(var12 * (float) Math.PI) * -0.4F));
      }

      if (var7) {
         var18.cj(0.5F);
         var14.cj(var14.aeW() + 0.4F);
         var15.cj(var15.aeW() + 0.4F);
         var16.t(var16.aeZ(), 9.0F, 4.0F);
         var17.t(var17.aeZ(), 9.0F, 4.0F);
      } else {
         var18.cj(0.0F);
         var16.t(var16.aeZ(), 12.0F, 0.1F);
         var17.t(var17.aeZ(), 12.0F, 0.1F);
      }

      if (var6) {
         var14.cl((float)(var14.aeY() + XG.cos(var3 * 0.09F) * 0.05F + 0.05F));
         var15.cl((float)(var15.aeY() - XG.cos(var3 * 0.09F) * 0.05F + 0.05F));
         var14.cj((float)(var14.aeW() + XG.sin(var3 * 0.067F) * 0.05F));
         var15.cj((float)(var15.aeW() - XG.sin(var3 * 0.067F) * 0.05F));
      }

      if (var8 > 0.0F) {
         float var31 = var1 % 26.0F;
         if (var31 < 14.0F) {
            var15.cj(XG.x(var15.aeW(), 0.0F, var8));
            var14.cj(XG.e(var8, var14.aeW(), 0.0F));
            var15.ck(XG.x(var15.aeX(), (float) Math.PI, var8));
            var14.ck(XG.e(var8, var14.aeX(), (float) Math.PI));
            var15.cl(XG.x(var15.aeY(), (float) Math.PI + 1.8707964F * XG.cA(var31) / XG.cA(14.0F), var8));
            var14.cl(XG.e(var8, var14.aeY(), (float) Math.PI - 1.8707964F * XG.cA(var31) / XG.cA(14.0F)));
         } else if (var31 >= 14.0F && var31 < 22.0F) {
            float var34 = (var31 - 14.0F) / 8.0F;
            var15.cj(XG.x(var15.aeW(), (float) (Math.PI / 2) * var34, var8));
            var14.cj(XG.e(var8, var14.aeW(), (float) (Math.PI / 2) * var34));
            var15.ck(XG.x(var15.aeX(), (float) Math.PI, var8));
            var14.ck(XG.e(var8, var14.aeX(), (float) Math.PI));
            var15.cl(XG.x(var15.aeY(), 5.012389F - 1.8707964F * var34, var8));
            var14.cl(XG.e(var8, var14.aeY(), 1.2707963F + 1.8707964F * var34));
         } else if (var31 >= 22.0F) {
            float var33 = (var31 - 22.0F) / 4.0F;
            var15.cj(XG.x(var15.aeW(), (float) (Math.PI / 2) - (float) (Math.PI / 2) * var33, var8));
            var14.cj(XG.e(var8, var14.aeW(), (float) (Math.PI / 2) - (float) (Math.PI / 2) * var33));
            var15.ck(XG.x(var15.aeX(), (float) Math.PI, var8));
            var14.ck(XG.e(var8, var14.aeX(), (float) Math.PI));
            var15.cl(XG.x(var15.aeY(), (float) Math.PI, var8));
            var14.cl(XG.e(var8, var14.aeY(), (float) Math.PI));
         }

         var17.cj(XG.e(var8, var17.aeW(), (float)(0.3 * Math.cos(var1 * 0.33333334 + Math.PI))));
         var16.cj(XG.e(var8, var16.aeW(), (float)(0.3 * Math.cos(var1 * 0.33333334))));
      }

      Wb var32 = var0.a(Wa.a.BIPED_HEADWEAR);
      Wb var35 = var0.a(Wa.a.PLAYER_RIGHT_ARMWEAR);
      Wb var36 = var0.a(Wa.a.PLAYER_LEFT_ARMWEAR);
      Wb var23 = var0.a(Wa.a.PLAYER_RIGHT_LEGWEAR);
      Wb var24 = var0.a(Wa.a.PLAYER_LEFT_LEGWEAR);
      Wb var25 = var0.a(Wa.a.PLAYER_BODY_WEAR);
      a(var13, var32);
      a(var14, var35);
      a(var15, var36);
      a(var16, var23);
      a(var17, var24);
      a(var18, var25);
   }

   private static void a(Wb var0, Wb var1) {
      var1.cj(var0.aeW());
      var1.ck(var0.aeX());
      var1.cl(var0.aeY());
      var1.t(var0.aeZ(), var0.afa(), var0.afb());
   }

   private float h(aNH var1) {
      switch (var1) {
         case CAPE:
         case WINGS:
         case BOW:
         case SHIELD:
         case SWORD:
            return 210.0F;
         case HAT:
         case BANDANA:
         case EYES:
         case EARS:
         case NECK:
         case NOSE:
         case MOUTH:
         case MASK:
         case BELT:
            return 15.0F;
         default:
            return 0.0F;
      }
   }

   private float aL(List<aCU> var1) {
      float var2 = 0.0F;
      int var3 = 0;
      float var4 = 12.0F;
      float var5 = 16.0F;
      float var6 = 8.0F;
      float var7 = 0.0F;

      for (aCU var9 : var1) {
         switch (var9.brv()) {
            case CAPE:
            case BOW:
            case SHIELD:
               var2 += var7;
               break;
            case WINGS:
               var2 += var6;
            case SWORD:
            default:
               break;
            case HAT:
            case BANDANA:
               switch (var9.bru()) {
                  case 9:
                  case 12:
                  case 17:
                  case 21:
                  case 24:
                  case 25:
                  case 43:
                  case 45:
                  case 52:
                  case 55:
                  case 68:
                     var2 += 3.0F;
                  case 10:
                  case 11:
                  case 13:
                  case 14:
                  case 15:
                  case 16:
                  case 18:
                  case 19:
                  case 20:
                  case 22:
                  case 23:
                  case 26:
                  case 27:
                  case 28:
                  case 29:
                  case 30:
                  case 31:
                  case 32:
                  case 33:
                  case 34:
                  case 35:
                  case 36:
                  case 37:
                  case 38:
                  case 39:
                  case 40:
                  case 41:
                  case 42:
                  case 44:
                  case 46:
                  case 47:
                  case 48:
                  case 49:
                  case 50:
                  case 51:
                  case 53:
                  case 56:
                  case 57:
                  case 58:
                  case 59:
                  case 60:
                  case 61:
                  case 62:
                  case 63:
                  case 66:
                  case 67:
                  default:
                     break;
                  case 54:
                  case 64:
                  case 65:
                     var2 -= 2.0F;
               }

               var2 += var5;
               break;
            case EYES:
            case EARS:
            case NECK:
            case NOSE:
            case MOUTH:
            case MASK:
            case BELT:
               switch (var9.bru()) {
                  case 34:
                     var2 += 3.0F;
                     break;
                  case 46:
                     var2 -= 5.0F;
               }

               if (var9.bru() == 4) {
                  var2 += var5;
               } else if (var9.bru() == 5) {
                  var2 += var6;
               } else {
                  var2 += var4;
               }
         }

         var3++;
      }

      return var2 / var3;
   }

   public void lF(String var1) {
      this.cyq = var1;
   }

   public aFA bwd() {
      return this.cyr;
   }

   public void ho(boolean var1) {
      this.cys = var1;
   }

   static {
      akH.put(UU.HAT, Wa.a.BIPED_HEADWEAR);
      akH.put(UU.JACKET, Wa.a.PLAYER_BODY_WEAR);
      akH.put(UU.LEFT_SLEEVE, Wa.a.PLAYER_LEFT_ARMWEAR);
      akH.put(UU.RIGHT_SLEEVE, Wa.a.PLAYER_RIGHT_ARMWEAR);
      akH.put(UU.LEFT_PANTS_LEG, Wa.a.PLAYER_LEFT_LEGWEAR);
      akH.put(UU.RIGHT_PANTS_LEG, Wa.a.PLAYER_RIGHT_LEGWEAR);
      akH.put(UU.CAPE, Wa.a.PLAYER_CLOAK);
   }

   public static enum a {
      NONE,
      HEAD,
      SKIN;
   }
}
