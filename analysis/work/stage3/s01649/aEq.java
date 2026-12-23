package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public class aEq {
   private static final Logger LOGGER = LogManager.getLogger(aEq.class);
   @aBP
   public static UUID uuid;
   private static net.badlion.clientcommon.util.aV cxF = net.badlion.clientcommon.util.aV.NONE;
   public static final Map<aCW, aEr> cxG = new HashMap<>();
   public static final List<aEt> cxH = new ArrayList<>();
   private static final WJ cxI = db.jd.n("skyblockaddons", "blank.png");

   public static void a(aCX var0) {
      for (aNM var2 : var0.bsD().values()) {
         if (var2.buI().isItemType()) {
            Object var3 = null;
            Map var4 = var0.bsB().btT().get(var2.buI());
            if (var4 == null) {
               LOGGER.error("Could not find models for type: {}", var2.buI());
            } else {
               aDl var5 = (aDl)var4.get(var2.bHI());
               if (var5 == null) {
                  LOGGER.error("Could not find model for type: {} id: {} model: '{}'", var2.buI(), var2.bru(), var2.bHI());
               } else {
                  if (var2.buI() == aNH.SWORD) {
                     if (var2.bHH() != null) {
                        var3 = new aEw(var2, var5);
                     } else {
                        Object var6;
                        if (!var2.bHA().bHY()) {
                           var6 = new aEz(var2, var5);
                           if (var2.bHA().bHU()) {
                              ((aEz)var6).bvA();
                           }
                        } else {
                           var6 = new aEx(var2, var5);
                        }

                        var3 = var6;
                     }
                  } else if (var2.buI() == aNH.BOW) {
                     if (var2.bHH() != null) {
                        var3 = new aEs(var2, var5);
                     } else {
                        var3 = new aEu(var2, var5);
                     }
                  } else if (db.getInstance().fr().is1_12AndUp() && var2.buI() == aNH.SHIELD) {
                     var3 = new aEy(var2, var5);
                  }

                  if (var3 != null) {
                     cxG.put(new aCW(var2.bru(), var2.buI()), (aEr)var3);
                  }
               }
            }
         }
      }
   }

   @aBP
   public static net.badlion.clientcommon.util.aV getTransform() {
      return cxF;
   }

   @aBP
   public static void setTransform(net.badlion.clientcommon.util.aV var0) {
      cxF = var0;
   }

   public static boolean as(Vg var0) {
      if (cxF == null) {
         return false;
      } else if (cxF == net.badlion.clientcommon.util.aV.GUI
         && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getGuiItemCosmetics().isFalse()) {
         cxF = null;
         return false;
      } else {
         boolean var1 = cxF.isFirstPerson() || cxF == net.badlion.clientcommon.util.aV.GUI;
         if (uuid == null && !var1) {
            return false;
         } else {
            Yc var2 = db.minecraft.kA();
            if (var2 == null) {
               return false;
            } else {
               UP var3 = db.minecraft.UP();
               var1 = var1 || var3.WI().equals(uuid);
               UP var4 = var1 ? var3 : var2.q(uuid);
               if (var4 == null) {
                  return false;
               } else if (var4.cB()
                  && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getHideCosmeticsInEmotes().isTrue()
                  && cxF.isThirdPerson()) {
                  return false;
               } else {
                  aNH var5 = av(var0);
                  if (var5 == null) {
                     return hn(false);
                  } else {
                     aCX var6 = db.getInstance().eY();
                     List var7 = var1 ? var6.a(var5) : var6.a(uuid, var5);
                     if (var7 != null && !var7.isEmpty()) {
                        aCU var8 = (aCU)var7.get(0);
                        aEr var9 = cxG.get(var8.brK());
                        if (var9 != null) {
                           net.badlion.clientcommon.util.aF.b var10 = null;
                           if (net.badlion.clientcommon.util.aF.cFR) {
                              net.badlion.clientcommon.util.aF.cFR = false;
                              var10 = Mx.Ok().Of();
                           }

                           boolean var11 = a(var9, var4, var0, cxF, var8);
                           if (var10 != null) {
                              var10.close();
                              net.badlion.clientcommon.util.aF.cFR = true;
                           }

                           return hn(var11);
                        }
                     }

                     return hn(false);
                  }
               }
            }
         }
      }
   }

   public static boolean at(Vg var0) {
      if (cxF == null) {
         return false;
      } else if (cxF == net.badlion.clientcommon.util.aV.GUI
         && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getGuiItemCosmetics().isFalse()) {
         cxF = null;
         return false;
      } else {
         boolean var1 = cxF.isFirstPerson() || cxF == net.badlion.clientcommon.util.aV.GUI;
         if (uuid == null && !var1) {
            return false;
         } else {
            Yc var2 = db.minecraft.kA();
            if (var2 == null) {
               return false;
            } else {
               UP var3 = db.minecraft.UP();
               var1 = var1 || var3.WI().equals(uuid);
               UP var4 = var1 ? var3 : var2.q(uuid);
               if (var4 == null) {
                  return false;
               } else if (var4.cB()
                  && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getHideCosmeticsInEmotes().isTrue()
                  && cxF.isThirdPerson()) {
                  return false;
               } else {
                  aNH var5 = av(var0);
                  if (var5 == null) {
                     return hn(false);
                  } else {
                     aCX var6 = db.getInstance().eY();
                     List var7 = var1 ? var6.a(var5) : var6.a(uuid, var5);
                     if (var7 != null && !var7.isEmpty()) {
                        aCU var8 = (aCU)var7.get(0);
                        aEr var9 = cxG.get(var8.brK());
                        if (var9 != null) {
                           boolean var10 = b(var9, var4, var0, cxF, var8);
                           return hn(var10);
                        }
                     }

                     return hn(false);
                  }
               }
            }
         }
      }
   }

   public static boolean au(Vg var0) {
      return d(var0, true);
   }

   public static boolean d(Vg var0, boolean var1) {
      dF var2 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
      if (!var2.getGuiItemCosmetics().isFalse() && !var2.getShowItemCosmetics().isFalse()) {
         aNH var3 = av(var0);
         if (var3 == null) {
            return false;
         } else {
            aCX var4 = db.getInstance().eY();
            List var5 = var1 ? var4.a(var3) : var4.a(uuid, var3);
            return var5 != null && !var5.isEmpty() ? cxG.get(((aCU)var5.get(0)).brK()) != null : false;
         }
      } else {
         return false;
      }
   }

   private static aNH av(Vg var0) {
      if (var0.kC() == null) {
         return null;
      } else {
         aNH var1 = null;
         Ve var2 = var0.kC();
         if (var2.aaj()) {
            var1 = aNH.SWORD;
         } else if (var2.aaa()) {
            var1 = aNH.BOW;
         } else if (var2.aak()) {
            var1 = aNH.SHIELD;
         }

         return var1;
      }
   }

   public static boolean a(aEr var0, UP var1, Vg var2, net.badlion.clientcommon.util.aV var3, aCU var4) {
      if (!var2.kC().aaa()
         || aDg.fromGlobalData(var4.bry()) != aDg.BACK
         || !var3.isThirdPerson() && !var3.isFirstPerson() && var3 != net.badlion.clientcommon.util.aV.NONE) {
         var0.bvL();
         db.iW.adZ();
         db.iW.adY();
         db.iW.dM(true);
         db.iW.aej();
         db.iW.dg(7425);
         db.iW.aes();
         int var5 = db.getInstance().fr().ordinal();
         boolean var6 = var3.isFirstPerson() || var3.isThirdPerson();
         if (var3 == net.badlion.clientcommon.util.aV.NONE) {
            db.iW.r(0.4F, 0.4F, 0.4F);
         } else if (var5 >= aBS.v1_12.ordinal() && var6) {
            if (var3 == net.badlion.clientcommon.util.aV.THIRD_PERSON_LEFT_HAND) {
               db.iW.r(-0.5F, 0.5F, 0.5F);
            } else {
               db.iW.r(0.5F, 0.5F, 0.5F);
            }

            db.iW.s(1.0F, 1.0F, 1.0F);
         } else if (var5 == aBS.v1_7.ordinal() && var6) {
            db.iW.r(0.4375F, 0.4375F, 0.4375F);
            db.iW.s(1.0F, 1.0F, 0.0F);
            db.iW.A(90.0F, 0.0F, 0.0F, 1.0F);
         } else {
            db.iW.r(0.25F, 0.25F, 0.25F);
         }

         if (var3.isFirstPerson()) {
            double var7 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getItemCosmeticsScale().doubleValue();
            db.iW.y(var7, var7, var7);
            if (var7 < 1.0) {
               db.iW.z(0.0, -Math.pow(1.0 - var7, 3.0) * 2.0, 0.0);
            }
         }

         boolean var9 = false;
         if (var0.a(var1, var2, var3, false, var4)) {
            var9 = true;
            if (var2.aaR() && db.getInstance().getWrapper().getActiveModProfile().getEnchantGlint().isEnabled()) {
               if (var3 != net.badlion.clientcommon.util.aV.GUI) {
                  c(var0, var1, var2, var3, var4);
               } else {
                  aw(var2);
               }

               if (db.getInstance().fr().is1_16AndUp()) {
                  db.iW.adW();
               }
            }
         }

         db.iW.aet();
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         db.iW.adZ();
         db.iW.aei();
         db.iW.dg(7424);
         return var9;
      } else {
         return false;
      }
   }

   public static boolean b(aEr var0, UP var1, Vg var2, net.badlion.clientcommon.util.aV var3, aCU var4) {
      return !var2.kC().aaa()
            || aDg.fromGlobalData(var4.bry()) != aDg.BACK
            || !var3.isThirdPerson() && !var3.isFirstPerson() && var3 != net.badlion.clientcommon.util.aV.NONE
         ? var0.b(var1, var2, var3, false, var4)
         : false;
   }

   private static void c(aEr var0, UP var1, Vg var2, net.badlion.clientcommon.util.aV var3, aCU var4) {
      float var5 = 0.5F;
      float var6 = (float)(db.minecraft.Vd() % 3000L) / 3000.0F / var5;
      float var7 = (float)(db.minecraft.Vd() % 4873L) / 4873.0F / var5;
      int var8 = db.getInstance().getWrapper().getActiveModProfile().getEnchantGlint().getGlintColor(var2.kC()).brc();
      float var9 = (var8 >> 16 & 0xFF) / 255.0F;
      float var10 = (var8 >> 8 & 0xFF) / 255.0F;
      float var11 = (var8 & 0xFF) / 255.0F;
      db.iW.color(var9, var10, var11, 1.0F);
      db.minecraft.UM().q(WN.aMz);
      db.iW.dM(false);
      db.iW.dd(514);
      db.iW.adW();
      db.iW.aW(768, 1);
      db.iW.matrixMode(5890);
      db.iW.aes();
      db.iW.A(-45.0F, 0.0F, 1.0F, 0.0F);
      db.iW.r(var5, var5, var5);
      db.iW.s(var6, 0.0F, 0.0F);
      db.iW.A(-50.0F, 0.0F, 0.0F, 1.0F);
      aDC.cvv = true;
      aDC.cH = var6;
      aDC.cI = 0.0F;
      aDC.cvw = var8;
      var0.a(var1, var2, var3, true, var4);
      db.iW.aet();
      db.iW.aes();
      db.iW.r(var5, var5, var5);
      db.iW.s(-var7, 0.0F, 0.0F);
      db.iW.A(10.0F, 0.0F, 0.0F, 1.0F);
      aDC.cH = -var7;
      aDC.cI = 0.0F;
      var0.a(var1, var2, var3, true, var4);
      aDC.cvv = false;
      if (ais.bhn.shouldRenderGreenBow(var2, var3, true)) {
         d(var0, var1, var2, var3, var4);
      }

      db.iW.aet();
      db.iW.matrixMode(5888);
      db.iW.aW(770, 771);
      db.iW.adV();
      db.iW.dd(515);
      db.iW.dM(true);
   }

   private static void aw(Vg var0) {
      int var1 = db.getInstance().getWrapper().getActiveModProfile().getEnchantGlint().getGlintColor(var0.isEmpty() ? null : var0.kC()).brc();
      db.iW.adT();
      db.iW.adY();
      db.iW.dM(false);
      db.iW.dd(514);
      db.iW.adW();
      db.iW.aW(768, 1);
      db.minecraft.UM().q(WN.aMz);
      db.iW.matrixMode(5890);
      db.iW.aes();
      db.iW.r(0.25F, 0.25F, 0.25F);
      float var2 = (float)(db.minecraft.Vd() % 3000L) / 3000.0F * 4.0F;
      db.iW.s(var2, 0.0F, 0.0F);
      db.iW.A(-50.0F, 0.0F, 0.0F, 1.0F);
      net.badlion.clientcommon.util.W.bindHexColorRGBA(var1);
      boolean var3 = db.getInstance().fr().is1_17AndUp();
      if (db.getInstance().fr().is1_12AndUp()) {
         db.iW.r(2.0F, 2.0F, 1.0F);
      }

      gI.b(-1.0F, -1.0F, var3 ? var2 : 0.0F, 0.0F, 2.0F, 2.0F);
      db.iW.aet();
      db.iW.aes();
      db.iW.r(0.25F, 0.25F, 0.25F);
      float var4 = (float)(db.minecraft.Vd() % 4873L) / 4873.0F * 4.0F;
      db.iW.s(-var4, 0.0F, 0.0F);
      db.iW.A(10.0F, 0.0F, 0.0F, 1.0F);
      net.badlion.clientcommon.util.W.bindHexColorRGBA(var1);
      if (db.getInstance().fr().is1_12AndUp()) {
         db.iW.r(2.0F, 2.0F, 1.0F);
      }

      gI.b(-1.0F, -1.0F, var3 ? -var4 : 0.0F, 0.0F, 2.0F, 2.0F);
      db.iW.aet();
      db.iW.matrixMode(5888);
      db.iW.aW(770, 771);
      db.iW.adV();
      db.iW.dd(515);
      db.iW.dM(true);
      net.badlion.clientcommon.util.W.aeq();
   }

   private static void d(aEr var0, UP var1, Vg var2, net.badlion.clientcommon.util.aV var3, aCU var4) {
      db.minecraft.UM().q(cxI);
      int var5 = -16711936;
      float var6 = (var5 >> 8 & 0xFF) / 255.0F;
      db.iW.color(0.0F, var6, 0.0F, 1.0F);
      float var7 = 0.5F;
      db.iW.dM(false);
      db.iW.dd(514);
      db.iW.adW();
      db.iW.aW(768, 1);
      db.iW.aes();
      db.iW.r(var7, var7, var7);
      var0.a(var1, var2, var3, true, var4);
      db.iW.aet();
      db.iW.aW(770, 771);
      db.iW.adV();
      db.iW.dd(515);
      db.iW.dM(true);
   }

   public static void bvG() {
      db.iW.aen();
      db.iW.adX();
      db.iW.adW();
      GL11.glLineWidth(7.0F);
      db.ja.a(1, Wf.a.POSITION_COLOR);
      db.ja.A(0.0, 0.0, 0.0).p(1, 0, 0, 1).endVertex();
      db.ja.A(1.0, 0.0, 0.0).p(1, 0, 0, 1).endVertex();
      db.ja.A(0.0, 0.0, 0.0).p(0, 1, 0, 1).endVertex();
      db.ja.A(0.0, 1.0, 0.0).p(0, 1, 0, 1).endVertex();
      db.ja.A(0.0, 0.0, 0.0).p(0, 0, 1, 1).endVertex();
      db.ja.A(0.0, 0.0, 1.0).p(0, 0, 1, 1).endVertex();
      db.ja.RH();
      GL11.glLineWidth(1.0F);
      db.iW.adV();
      db.iW.adY();
      db.iW.aem();
   }

   public static boolean hn(boolean var0) {
      cxF = net.badlion.clientcommon.util.aV.NONE;
      uuid = null;
      return var0;
   }
}
