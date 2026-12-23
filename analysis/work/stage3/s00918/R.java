package net.badlion.a;
import mc.*;

import java.nio.FloatBuffer;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import net.badlion.client.Wrapper;
import net.badlion.client.mods.misc.EnchantGlint;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;
import org.lwjgl.util.vector.Vector3f;

@aBO
public class R {
   private static OP dS;
   private static final jy dT = new jy("textures/environment/end_sky.png");
   private static final jy dU = new jy("textures/entity/end_portal.png");
   private static final bgo dV = new bgo();

   public static void resizeFramebuffer1(ave var0) {
      net.badlion.a.aid var1 = db.getInstance().getWrapper().getActiveModProfile().getReplay().azo();
      if (var1.isRecording() && sv.No) {
         var0.privateResize(var1.getWidth(), var1.getHeight());
      }
   }

   public static void resizeFramebuffer2(ave var0) {
      net.badlion.a.aid var1 = db.getInstance().getWrapper().getActiveModProfile().getReplay().azo();
      agB var2 = db.getInstance().getWrapper().getActiveModProfile().getReplay().azn();
      if (var1.isRecording() && sv.No) {
         var0.privateResize(var1.aBW(), var1.aBX());
         GL11.glViewport(0, 0, var1.aBW(), var1.aBX());
      }

      if (sv.No) {
         db.minecraft.Vv().LN();
      }

      net.badlion.a.aip.aCt();
      var2.render();
   }

   public static void resizeFramebuffer3(ave var0) {
      if (!sv.No) {
         var0.b().a(true);
      }
   }

   public static void removeEntities(List<pk> var0) {
      if (asw.isOnSkyblock()) {
         ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         if (var1.isEnabled()) {
            if (var1.hidePlayersNearNPCs.isTrue()) {
               Iterator var2 = var0.iterator();

               while (var2.hasNext()) {
                  pk var3 = (pk)var2.next();
                  if (var3 instanceof bex && !asy.Z(var3.getBadlionEntity()) && asy.Y(var3.getBadlionEntity())) {
                     var2.remove();
                  }
               }
            }

            if (var1.ignoreItemFrameClicks.isTrue() && ais.bhn.aGB() && !net.badlion.clientcommon.util.aP.bBE() && asw.getCurrentLocation() == asw.ISLAND) {
               Iterator var5 = var0.iterator();

               while (var5.hasNext()) {
                  pk var7 = (pk)var5.next();
                  if (var7 instanceof uo) {
                     var5.remove();
                  }
               }
            }

            if (var1.easierPresentOpening.isTrue()) {
               Iterator var6 = var0.iterator();

               while (var6.hasNext()) {
                  pk var8 = (pk)var6.next();
                  anS var4 = anS.H(var8.getBadlionEntity());
                  if (var4 != null && (!var4.aQN() || !var4.aQM().equals(var8.aK()))) {
                     var6.remove();
                  }
               }
            }
         }
      }
   }

   public static boolean shouldRenderEntity(biu var0, pk var1, bia var2, double var3, double var5, double var7) {
      if (db.getInstance().getActiveModProfile().getPackTweaks().arv() && var1 instanceof pr && ((pr)var1).ax > 0) {
         return false;
      } else {
         if (var1 instanceof uo) {
            uo var9 = (uo)var1;
            if (Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getDisableMapRendering().isTrue()
               && var9.o() != null
               && var9.o().b() == zy.bd) {
               return false;
            }
         }

         if (asw.isOnSkyblock()) {
            ais var14 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if (var14.isEnabled()) {
               if (!var14.aDq().P(var1.getBadlionEntity())) {
                  return false;
               }

               if (var1 instanceof ur && var14.hideFishingRods.isTrue() && ais.bhK.aOi() && !((ur)var1).isThePlayerAngler()) {
                  return false;
               }

               if ((var14.hideNonCrits.getValue() || var14.formatDamage.getValue()) && var1 instanceof um && var1.l_() && !var14.r(var1.getBadlionEntity())) {
                  return false;
               }

               if (var14.hideBones.isTrue()) {
                  zx var10 = ave.A().h.q(3);
                  if (var10 != null
                     && "SKELETON_HELMET".equals(asp.ad(var10.getBadlionItemStack()))
                     && var1 instanceof uz
                     && var1.m instanceof um
                     && var1.m.ax()) {
                     uz var11 = (uz)var1;
                     if (var11.l().b().equals(zy.aX)) {
                        return false;
                     }
                  }
               }

               if (var14.hidePlayersNearNPCs.isTrue() && var1 instanceof bex && !asy.Z(var1.getBadlionEntity()) && asy.Y(var1.getBadlionEntity())) {
                  return false;
               }

               if (asw.getCurrentLocation() != null && asw.getCurrentLocation().isInHub()) {
                  double var16 = var1.h(ave.A().h);
                  if (var14.hidePlayersInLobby.isTrue()
                     && (var1 instanceof bex || var1 instanceof beb || var1 instanceof uo)
                     && !asy.ab(var1.getBadlionEntity())
                     && !asy.Z(var1.getBadlionEntity())) {
                     double var12 = var14.hiddenPlayerRadius.doubleValue();
                     var12 *= var12;
                     if (var16 > 49.0 || var16 <= var12) {
                        return false;
                     }
                  }
               }

               if (var14.hideOtherPlayersPresents.isTrue() && anS.I(var1.getBadlionEntity())) {
                  return false;
               }

               if (ais.bhK.D(var1.getBadlionEntity())) {
                  return false;
               }

               if (ais.bhZ.x(var1.getBadlionEntity())) {
                  return false;
               }

               if (ais.bir.x(var1.getBadlionEntity())) {
                  return false;
               }

               if (aiP.getSkyblockAddons().zombieShootout.x(var1.getBadlionEntity())) {
                  return false;
               }
            }
         }

         biv var15 = var0.a(var1);
         return var15 != null && var15.a(var1, var2, var3, var5, var7);
      }
   }

   public static jy getPlayerSkin(UUID var0) {
      afn var1 = db.getInstance().getWrapper().getActiveModProfile().getNickHider();
      UUID var2 = db.minecraft.lT().getPlayerUUID();
      if (var1.isEnabled() && var1.hideSkins.isTrue()) {
         UP var3 = db.minecraft.kA().q(var0);
         boolean var4 = var1.hideNpcSkins.getValue();
         boolean var5 = var3 != null && asy.Z(var3);
         if (var0.equals(var2)) {
            if (var1.useRealSkinForSelf.isTrue()) {
               WJ var11 = afn.skinManager.axq();
               if (var11 != null) {
                  return ((aQl)var11).getResourceLocation();
               }
            }

            return bmz.a(var0);
         }

         if (var4 && var5) {
            return bmz.a(var0);
         }

         if (var1.hideOtherSkins.isTrue()) {
            if (var1.usePlayerSkinForAll.isTrue()) {
               WJ var6 = afn.skinManager.axq();
               if (var6 != null) {
                  return ((aQl)var6).getResourceLocation();
               }
            }

            if (!var5) {
               return bmz.a(var0);
            }
         }
      }

      if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getShowHighDefSkins().getValue()) {
         WJ var7 = db.getInstance().fa().G(var0);
         if (var7 != null) {
            aQl var10 = (aQl)var7;
            return var10.getResourceLocation();
         }
      }

      WJ var8 = db.getInstance().fb().blv();
      if (var8 != null && var0.equals(var2)) {
         aQl var9 = (aQl)var8;
         return var9.getResourceLocation();
      } else {
         return null;
      }
   }

   public static jy getPlayerSkin(bdc var0, UUID var1) {
      jy var2 = getPlayerSkin(var1);
      jy var3 = var0 == null ? bmz.a(var1) : var0.g();
      return var2 != null ? var2 : var3;
   }

   public static String getPlayerSkinType(UUID var0) {
      if (db.getInstance().getWrapper().getActiveModProfile().getAnimations().bda().booleanValue()) {
         return "default";
      } else {
         afn var1 = db.getInstance().getWrapper().getActiveModProfile().getNickHider();
         UUID var2 = db.minecraft.lT().getPlayerUUID();
         if (var1.isEnabled() && var1.hideSkins.isTrue()) {
            if (var0.equals(var2)) {
               if (var1.useRealSkinForSelf.isTrue() && afn.skinManager.axq() != null) {
                  return afn.skinManager.axr();
               }
            } else if (var1.hideOtherSkins.isTrue() && var1.usePlayerSkinForAll.isTrue() && afn.skinManager.axq() != null) {
               return afn.skinManager.axr();
            }
         }

         aAn.a var3 = db.getInstance().fb().bpa();
         if (var3 != null && var0.equals(var2)) {
            return var3 == aAn.a.classic ? "default" : "slim";
         } else {
            return null;
         }
      }
   }

   public static String getPlayerSkinType(bdc var0, UUID var1) {
      String var2 = getPlayerSkinType(var1);
      if (var2 != null) {
         return var2;
      } else {
         return var0 == null ? bmz.b(var1) : var0.f();
      }
   }

   public static jy getPlayerLocationCape(UUID var0) {
      afn var1 = db.getInstance().getWrapper().getActiveModProfile().getNickHider();
      if (var1.isEnabled() && var1.hideSkins.isTrue() && var1.useRealSkinForSelf.isTrue() && var0.equals(db.minecraft.lT().getPlayerUUID())) {
         WJ var2 = afn.skinManager.axs();
         if (var2 != null) {
            return ((aQl)var2).getResourceLocation();
         }
      }

      return null;
   }

   public static jy getPlayerLocationCape(bdc var0, UUID var1) {
      jy var2 = getPlayerLocationCape(var1);
      if (var2 != null) {
         return var2;
      } else {
         return var0 == null ? null : var0.h();
      }
   }

   public static float getZoomModFactor() {
      ave var0 = ave.A();
      Yl var1 = Wrapper.getInstance().getActiveModProfile();
      if (var1 != null) {
         abW var2 = var1.getZoom();
         if (var2 != null && var2.isEnabled()) {
            boolean var3 = false;
            if (var0.m == null && var2.isPressed() || var2.asy()) {
               if (!var2.asz()) {
                  var2.eK(var0.t.aG);
               }

               var2.eJ(true);
               var3 = true;
            }

            if (var3) {
               var0.t.aG = var2.asx();
               return var2.asw() + var2.asA();
            }

            if (var2.asz()) {
               var0.t.aG = var2.asB();
               var2.cN(0.0F);
               var2.eJ(false);
               var0.o.o = new nv();
               var0.o.p = new nv();
               db.minecraft.Vk();
            }
         }
      }

      return -1.0F;
   }

   @aBP
   public static void setGlintColor() {
      setGlintColor(null);
   }

   @aBP
   public static void setGlintColor(zx var0) {
      int var1 = Wrapper.getInstance().getActiveModProfile().getEnchantGlint().getGlintColor(var0 == null ? null : var0.b()).brc();
      float var2 = (var1 >> 16 & 0xFF) / 255.0F;
      float var3 = (var1 >> 8 & 0xFF) / 255.0F;
      float var4 = (var1 & 0xFF) / 255.0F;
      bfl.c(var2, var3, var4, 1.0F);
   }

   @aBP
   public static boolean renderMinimalEndPortal(double var0, double var2, double var4) {
      dF var6 = Wrapper.getInstance().getActiveModProfile().getBetterframesConfig();
      if (!var6.getDisablePortalTextures().booleanValue()) {
         return var6.getFpsBoost().getValue() ? renderPortalFast(var0, var2, var4) : false;
      } else {
         WJ var7 = db.jd.dY("textures/entity/end_portal.png");
         db.minecraft.UM().q(var7);
         bfx var8 = bfx.a();
         bfd var9 = var8.c();
         var9.a(7, bms.g);
         var9.b(var0, var2 + 0.75, var4).a(0.0, 0.0).d();
         var9.b(var0, var2 + 0.75, var4 + 1.0).a(0.0, 1.0).d();
         var9.b(var0 + 1.0, var2 + 0.75, var4 + 1.0).a(1.0, 1.0).d();
         var9.b(var0 + 1.0, var2 + 0.75, var4).a(1.0, 0.0).d();
         var8.b();
         return true;
      }
   }

   public static boolean renderArmorGlint(
      pr var0, bbo var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, zx var9, bjl var10
   ) {
      EnchantGlint var11 = (EnchantGlint)Wrapper.getInstance().getActiveModProfile().getEnchantGlint();
      if (!var11.stackHasEnabledCustomSetting(var9.b())) {
         return false;
      } else {
         jy var12 = bjh.b;
         float var13 = var0.W + var4;
         var10.a(var12);
         bfl.l();
         bfl.c(514);
         bfl.a(false);
         float var14 = 0.5F;
         bfl.c(var14, var14, var14, 1.0F);

         for (int var15 = 0; var15 < 2; var15++) {
            bfl.f();
            bfl.b(768, 1);
            setGlintColor(var9);
            bfl.n(5890);
            bfl.D();
            float var16 = 0.33333334F;
            bfl.a(var16, var16, var16);
            bfl.b(30.0F - var15 * 60.0F, 0.0F, 0.0F, 1.0F);
            bfl.b(0.0F, var13 * (0.001F + var15 * 0.003F) * 20.0F, 0.0F);
            bfl.n(5888);
            var1.a(var0, var2, var3, var5, var6, var7, var8);
         }

         bfl.n(5890);
         bfl.D();
         bfl.n(5888);
         bfl.e();
         bfl.a(true);
         bfl.c(515);
         bfl.k();
         return true;
      }
   }

   public static boolean renderEffect(boq var0, bjh var1, zx var2) {
      EnchantGlint var3 = (EnchantGlint)Wrapper.getInstance().getActiveModProfile().getEnchantGlint();
      if (!var3.stackHasEnabledCustomSetting(var2.b())) {
         return false;
      } else {
         Wrapper.getInstance().getActiveModProfile().getEnchantGlint().renderEffect(var0, var1, var2);
         return true;
      }
   }

   public static void fakeSwingItem(bew var0) {
      if (db.getInstance().getWrapper().getActiveModProfile().getAnimations().bcT().isTrue()
         && (!var0.ar || var0.as >= (var0.a(pe.e) ? 6 - (1 + var0.b(pe.e).c()) : (var0.a(pe.f) ? 6 + (1 + var0.b(pe.f).c()) * 2 : 6)) / 2 || var0.as < 0)) {
         var0.as = -1;
         var0.ar = true;
      }
   }

   public static boolean shouldRecolorEntity(pr var0) {
      if (var0 instanceof tk && Wrapper.getInstance().getActiveModProfile().getSkyblockAddons().aDe()) {
         return true;
      } else if ((var0 instanceof vl || var0 instanceof wa || var0 instanceof vw)
         && ais.bhF.aGU().contains(var0.F())
         && Wrapper.getInstance().getActiveModProfile().getSkyblockAddons().aDf()
         && ais.bhF.aGT().containsKey(var0.F())) {
         return true;
      } else if (var0 instanceof wn) {
         net.badlion.clientcommon.mods.render.bC var1 = db.getInstance().getActiveModProfile().getReachDisplay();
         return var1.c(var0.getBadlionEntity());
      } else {
         return false;
      }
   }

   public static void setBufferColor(FloatBuffer var0, net.badlion.clientcommon.util.U var1) {
      var0.put(var1.getRed() / 255.0F);
      var0.put(var1.getGreen() / 255.0F);
      var0.put(var1.getBlue() / 255.0F);
      var0.put(var1.getAlpha() / 255.0F);
   }

   public static void startAutoReconnectTask(axh var0) {
      db.jp.l(new S(var0));
   }

   public static boolean applyBiomeBlockBlending(afh var0, adq var1, cj var2, bfd var3, float var4, float var5, float var6, float[] var7) {
      if (!db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().art()) {
         return true;
      } else {
         int var8 = 0;
         int var9 = 0;
         int var10 = 0;
         int var11 = 0;
         boolean var12 = false;
         if (var0 == afi.c) {
            var8 = aea.a(var1, var2.a(-1, 0, -1));
            var9 = aea.a(var1, var2.a(-1, 0, 1));
            var10 = aea.a(var1, var2.a(1, 0, 1));
            var11 = aea.a(var1, var2.a(1, 0, -1));
            var12 = true;
         }

         if (var0 instanceof ahs) {
            var8 = aea.b(var1, var2.a(-1, 0, -1));
            var9 = aea.b(var1, var2.a(-1, 0, 1));
            var10 = aea.b(var1, var2.a(1, 0, 1));
            var11 = aea.b(var1, var2.a(1, 0, -1));
            var12 = true;
         }

         if (var12) {
            float var13 = (var8 >> 16 & 0xFF) / 255.0F;
            float var14 = (var8 >> 8 & 0xFF) / 255.0F;
            float var15 = (var8 & 0xFF) / 255.0F;
            var13 = (var13 + var4) / 2.0F;
            var14 = (var14 + var5) / 2.0F;
            var15 = (var15 + var6) / 2.0F;
            float var16 = (var9 >> 16 & 0xFF) / 255.0F;
            float var17 = (var9 >> 8 & 0xFF) / 255.0F;
            float var18 = (var9 & 0xFF) / 255.0F;
            var16 = (var16 + var4) / 2.0F;
            var17 = (var17 + var5) / 2.0F;
            var18 = (var18 + var6) / 2.0F;
            float var19 = (var10 >> 16 & 0xFF) / 255.0F;
            float var20 = (var10 >> 8 & 0xFF) / 255.0F;
            float var21 = (var10 & 0xFF) / 255.0F;
            var19 = (var19 + var4) / 2.0F;
            var20 = (var20 + var5) / 2.0F;
            var21 = (var21 + var6) / 2.0F;
            float var22 = (var11 >> 16 & 0xFF) / 255.0F;
            float var23 = (var11 >> 8 & 0xFF) / 255.0F;
            float var24 = (var11 & 0xFF) / 255.0F;
            var22 = (var22 + var4) / 2.0F;
            var23 = (var23 + var5) / 2.0F;
            var24 = (var24 + var6) / 2.0F;
            if (var7 == null) {
               var3.a(var13, var14, var15, 4);
               var3.a(var16, var17, var18, 3);
               var3.a(var19, var20, var21, 2);
               var3.a(var22, var23, var24, 1);
            } else {
               var3.a(var7[0] * var13, var7[0] * var14, var7[0] * var15, 4);
               var3.a(var7[1] * var16, var7[1] * var17, var7[1] * var18, 3);
               var3.a(var7[2] * var19, var7[2] * var20, var7[2] * var21, 2);
               var3.a(var7[3] * var22, var7[3] * var23, var7[3] * var24, 1);
            }

            return false;
         } else {
            return true;
         }
      }
   }

   public static boolean applyBiomeLiquidBlending(
      ahv var0,
      adq var1,
      cj var2,
      bfd var3,
      float var4,
      float var5,
      float var6,
      double var7,
      double var9,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15,
      float var16,
      float var17,
      float var18,
      float var19,
      float var20,
      float var21,
      float var22,
      float var23,
      int var24,
      int var25,
      double var26
   ) {
      if (!db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().art()) {
         return true;
      } else {
         int var28 = 0;
         int var29 = 0;
         int var30 = 0;
         int var31 = 0;
         boolean var32 = false;
         if (var0 == afi.j || var0 == afi.i) {
            var28 = aea.c(var1, var2.a(-1, 0, -1));
            var29 = aea.c(var1, var2.a(-1, 0, 1));
            var30 = aea.c(var1, var2.a(1, 0, 1));
            var31 = aea.c(var1, var2.a(1, 0, -1));
            var32 = true;
         }

         if (var32) {
            float var33 = (var28 >> 16 & 0xFF) / 255.0F;
            float var34 = (var28 >> 8 & 0xFF) / 255.0F;
            float var35 = (var28 & 0xFF) / 255.0F;
            var33 = (var33 + var4) / 2.0F;
            var34 = (var34 + var5) / 2.0F;
            var35 = (var35 + var6) / 2.0F;
            float var36 = (var29 >> 16 & 0xFF) / 255.0F;
            float var37 = (var29 >> 8 & 0xFF) / 255.0F;
            float var38 = (var29 & 0xFF) / 255.0F;
            var36 = (var36 + var4) / 2.0F;
            var37 = (var37 + var5) / 2.0F;
            var38 = (var38 + var6) / 2.0F;
            float var39 = (var30 >> 16 & 0xFF) / 255.0F;
            float var40 = (var30 >> 8 & 0xFF) / 255.0F;
            float var41 = (var30 & 0xFF) / 255.0F;
            var39 = (var39 + var4) / 2.0F;
            var40 = (var40 + var5) / 2.0F;
            var41 = (var41 + var6) / 2.0F;
            float var42 = (var31 >> 16 & 0xFF) / 255.0F;
            float var43 = (var31 >> 8 & 0xFF) / 255.0F;
            float var44 = (var31 & 0xFF) / 255.0F;
            var42 = (var42 + var4) / 2.0F;
            var43 = (var43 + var5) / 2.0F;
            var44 = (var44 + var6) / 2.0F;
            var3.b(var7 + 0.0, var9 + var11, var26 + 0.0).a(var33, var34, var35, var15).a((double)var16, (double)var20).a(var24, var25).d();
            var3.b(var7 + 0.0, var9 + var12, var26 + 1.0).a(var36, var37, var38, var15).a((double)var17, (double)var21).a(var24, var25).d();
            var3.b(var7 + 1.0, var9 + var13, var26 + 1.0).a(var39, var40, var41, var15).a((double)var18, (double)var22).a(var24, var25).d();
            var3.b(var7 + 1.0, var9 + var14, var26 + 0.0).a(var42, var43, var44, var15).a((double)var19, (double)var23).a(var24, var25).d();
            if (var0.g(var1, var2.a())) {
               var3.b(var7 + 0.0, var9 + var11, var26 + 0.0).a(var33, var34, var35, var15).a((double)var16, (double)var20).a(var24, var25).d();
               var3.b(var7 + 1.0, var9 + var14, var26 + 0.0).a(var36, var37, var38, var15).a((double)var19, (double)var23).a(var24, var25).d();
               var3.b(var7 + 1.0, var9 + var13, var26 + 1.0).a(var39, var40, var41, var15).a((double)var18, (double)var22).a(var24, var25).d();
               var3.b(var7 + 0.0, var9 + var12, var26 + 1.0).a(var42, var43, var44, var15).a((double)var17, (double)var21).a(var24, var25).d();
            }

            return false;
         } else {
            return true;
         }
      }
   }

   public static void unloadTextures() {
      ave var0 = ave.A();
      var0.o.k().a();
      bmj var1 = var0.P();
      Iterator var2 = var1.b.entrySet().iterator();

      while (var2.hasNext()) {
         Entry var3 = (Entry)var2.next();
         jy var4 = (jy)var3.getKey();
         String var5 = var4.a();
         if (var5.startsWith("dynamic/map/")) {
            var2.remove();
            bml.a(((bmk)var3.getValue()).b());
         }
      }

      Iterator var6 = var1.d.entrySet().iterator();

      while (var6.hasNext()) {
         Entry var7 = (Entry)var6.next();
         String var8 = (String)var7.getKey();
         if (var8.startsWith("map/")) {
            var6.remove();
         }
      }
   }

   private static boolean renderPortalFast(double var0, double var2, double var4) {
      if (bfd.modifiesChunkRendering()) {
         return false;
      } else {
         OP var6;
         if ((var6 = getShaderProgram()) != null) {
            bhc var7 = bhc.a;
            bmj var8 = var7.e;
            bfl.l();
            bfl.b(770, 771);
            var8.a(dT);
            bfl.g(33986);
            var8.a(dU);
            bfx var9 = bfx.a();
            bfd var10 = var9.c();
            var10.a(7, bms.e);
            var10.b(var0, var2 + 0.75, var4).d();
            var10.b(var0, var2 + 0.75, var4 + 1.0).d();
            var10.b(var0 + 1.0, var2 + 0.75, var4 + 1.0).d();
            var10.b(var0 + 1.0, var2 + 0.75, var4).d();
            var6.enable();
            updateUniforms();
            var9.b();
            var6.disable();
            bfl.k();
            bfl.e();
            bfl.i(0);
            bfl.g(33984);
            return true;
         } else {
            return false;
         }
      }
   }

   private static void updateUniforms() {
      OP var0 = getShaderProgram();
      bhc var1 = bhc.a;
      aui var2 = auz.a();
      GL20.glUniform3f(var0.dq("entityPosition"), (float)var1.j, (float)var1.k, (float)var1.l);
      GL20.glUniform3f(var0.dq("activeRenderInfo"), (float)var2.a, (float)var2.b, (float)var2.c);
      float var3 = (float)(ave.J() % 700000L) / 700000.0F;
      GL20.glUniform1f(var0.dq("time"), var3);
   }

   private static OP getShaderProgram() {
      if (dS == null) {
         String var0 = getVertexShader();
         String var1 = getFragmentShader();
         OP var2 = dS = new OP(var0, var1, false);
         var2.enable();
         var2.dp("time");
         var2.dp("endSkyTexture");
         var2.dp("endPortalTexture");
         var2.dp("entityPosition");
         var2.dp("activeRenderInfo");
         GL20.glUniform1i(var2.dq("endSkyTexture"), 0);
         GL20.glUniform1i(var2.dq("endPortalTexture"), 2);
         var2.disable();
      }

      return dS;
   }

   private static String getVertexShader() {
      return "#version 120\n\n"
         + aNB.bHg()
         + "\n"
         + aNB.bHk()
         + "\nuniform vec3 entityPosition;\nuniform vec3 activeRenderInfo;\nuniform mat4 rotations;\nuniform float time;\nconst float rot[16] = float[](0.0F, 19.999691F, 44.000053F, 72.0011F, 104.00282F, 140.00522F, 179.98732F, -135.99495F, -88.01151F, -36.006405F, 20.02036F, 79.95688F, 143.97101F, -148.04916F, -75.991714F, -0.08046529F);\nuniform sampler2D lightMap;\n\nvarying mat4 texCoords1;\nvarying mat4 texCoords2;\n\nvoid main() {\n    texCoords1 = mat4(0.0);\n    texCoords2 = mat4(0.0);\n    float y = gl_Vertex.y - 0.75;\n    for (int i = 0; i < 16; i++) {\n        float iF = float(i);\n        float f4 = float(16 - i);\n        float f5 = 0.0625;\n        if (i == 0) {\n            f4 = 65.0;\n            f5 = 0.125;\n        }\n    \n        if (i == 1) {\n            f5 = 0.5;\n        }\n    \n        float f7 = -(y + 0.75);\n        float f8 = f7 + activeRenderInfo.y;\n        float f9 = f7 + f4 + activeRenderInfo.y;\n        float f10 = f8 / f9;\n        f10 = y + 0.75 + f10;\n        mat4 eyeLinearMatrix = gl_ModelViewMatrix;\n        "
         + aNB.as("eyeLinearMatrix", "vec3(entityPosition.x, f10, entityPosition.z)")
         + "    \n        mat4 texGenMatrix = mat4(1.0);\n        texGenMatrix = translate(texGenMatrix, 0.0, time, 0.0);\n        "
         + aNB.ar("texGenMatrix", "vec3(f5, f5, f5)")
         + "        texGenMatrix = translate(texGenMatrix, 0.5, 0.5, 0.0);\n        "
         + aNB.l("texGenMatrix", "rot[i]", "vec3(0.0, 0.0, 1.0)")
         + "        texGenMatrix = translate(texGenMatrix, -0.5, -0.5, 0.0);\n        texGenMatrix = translate(texGenMatrix, -entityPosition.x, -entityPosition.z, -entityPosition.y);\n        f8 = f7 + activeRenderInfo.y;\n        texGenMatrix = translate(texGenMatrix, activeRenderInfo.x * f4 / f8, activeRenderInfo.z * f4 / f8, -entityPosition.y);\n    \n        float s = gl_Vertex.x;\n        float t = gl_Vertex.z;\n        vec4 qV = (vec4(0.0, 1.0, 0.0, 0.0) * inverse(eyeLinearMatrix)) * (gl_ModelViewMatrix * gl_Vertex);\n        float q = qV.x + qV.y + qV.z + qV.w;\n        vec4 texCoordsTransformed = texGenMatrix * vec4(s, t, 1.0, q);\n        vec2 texCoords = texCoordsTransformed.xy / texCoordsTransformed.w;\n        int offset = i >= 8 ? i - 8 : i;\n        int column = offset / 2;\n        int remainder = i - (i / 2) * 2;\n        if (remainder == 1) {\n            if (i >= 8) {\n                texCoords2[column].zw = texCoords;\n            } else {\n                texCoords1[column].zw = texCoords;\n            }\n        } else {\n            if (i >= 8) {\n                texCoords2[column].xy = texCoords;\n            } else {\n                texCoords1[column].xy = texCoords;\n            }\n        }\n    }\n    \n    gl_Position = gl_ModelViewProjectionMatrix * gl_Vertex;\n}\n";
   }

   private static String getFragmentShader() {
      return "#version 120\n\nuniform sampler2D endSkyTexture;\nuniform sampler2D endPortalTexture;\n\nconst float reds[16] = float[](0.1F, 0.0063173794F, 0.014739357F, 0.024944939F, 0.03494681F, 0.034537267F, 0.046264093F, 0.053619146F, 0.05897343F, 0.05496822F, 0.076295055F, 0.04083666F, 0.11805946F, 0.029550614F, 0.1364497F, 0.06071605F);\nconst float greens[16] = float[](0.1F, 0.05095978F, 0.05423397F, 0.05886573F, 0.063374594F, 0.047068045F, 0.06108772F, 0.08476583F, 0.07285756F, 0.061980724F, 0.07901611F, 0.14194381F, 0.08573964F, 0.19708616F, 0.26000684F, 0.23611547F);\nconst float blues[16] = float[](0.1F, 0.047539063F, 0.053507045F, 0.06152016F, 0.052332565F, 0.066975F, 0.09075278F, 0.050085224F, 0.10843927F, 0.10531616F, 0.08490379F, 0.13754532F, 0.12881733F, 0.20123142F, 0.2013776F, 0.4961182F);\n\nvarying mat4 texCoords1;\nvarying mat4 texCoords2;\n\nvoid main() {\n    vec4 finalColor = vec4(0.0);\n    for (int i = 0; i < 16; i++) {\n        int offset = i >= 8 ? i - 8 : i;\n        int column = offset / 2;\n        int remainder = i - (i / 2) * 2;\n        vec2 texCoords;\n        if (remainder == 1) {\n            texCoords = i >= 8 ? texCoords2[column].zw : texCoords1[column].zw;\n        } else {\n            texCoords = i >= 8 ? texCoords2[column].xy : texCoords1[column].xy;\n        }\n        vec4 color = i == 0 ? texture2D(endSkyTexture, texCoords) : texture2D(endPortalTexture, texCoords);\n        vec4 colorMod = vec4(reds[i], greens[i], blues[i], 1.0);\n        finalColor += color * colorMod;\n    }\n    gl_FragColor = finalColor;\n}\n";
   }

   public static boq bakeModel(bmi var0) {
      List var1 = Arrays.stream(cq.n)
         .map(
            var1x -> dV.a(
               new Vector3f(0.0F, 0.0F, 0.0F),
               new Vector3f(16.0F, 16.0F, 16.0F),
               new bgi(var1x, -1, "#" + var1x.l(), new bgk(new float[]{0.0F, 0.0F, 16.0F, 16.0F}, 0)),
               var0,
               var1x,
               bor.a,
               null,
               false,
               true
            )
         )
         .map(Collections::singletonList)
         .collect(Collectors.toList());
      return new bow(Collections.emptyList(), var1, true, true, var0, bgr.a);
   }

   public static boolean doItemStitching(bmh var0, bgl var1, List<bgh> var2, Map<String, String> var3) {
      if (!Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getItemStitching().getValue()) {
         return false;
      } else {
         int var4 = -1;
         int var5 = -1;
         int var6 = 0;

         for (int var7 = aBr.crB.length; var6 < var7; var6++) {
            String var8 = aBr.crB[var6];
            if (var1.b(var8)) {
               String var23 = var1.c(var8);
               bmi var25 = var0.a(new jy(var23).toString());
               if (var4 == -1) {
                  var4 = var25.c();
                  var5 = var25.d();
               } else if (var4 != var25.c() || var5 != var25.d()) {
                  return false;
               }
               continue;
            }
            break;
         }

         if (var4 != -1 && var5 != -1) {
            var6 = var4;
            BitSet[][] var19 = new BitSet[aBr.crB.length][];
            int var20 = 0;

            for (int var9 = aBr.crB.length; var20 < var9; var20++) {
               String var10 = aBr.crB[var20];
               if (!var1.b(var10)) {
                  break;
               }

               String var11 = var1.c(var10);
               var3.put(var10, var11);
               bmi var12 = var0.a(new jy(var11).toString());
               var19[var20] = new BitSet[var12.k()];

               for (int var13 = 0; var13 < var12.k(); var13++) {
                  BitSet var14 = new BitSet(var12.c() * var12.d());
                  int var15 = var13;
                  aBr.a var16 = (var3x, var4x) -> (var12.a(var15)[0][var4x * var6 + var3x] & 0xFF000000) == 0;
                  aBr.a(var16, var12.c(), var12.d(), var14);
                  var19[var20][var13] = var14;
               }
            }

            cq[] var21 = cq.n;

            for (aBm var24 : aBr.a(var19, var4, var5)) {
               HashMap var26 = new HashMap();
               Vector3f var27 = new Vector3f(var24.crw.x, var24.crw.y, var24.crw.z);
               Vector3f var28 = new Vector3f(var24.crx.x, var24.crx.y, var24.crx.z);
               bgh var29 = new bgh(var27, var28, var26, null, true);

               for (aBm.a var31 : var24.cry) {
                  cq var17 = var21[var31.aYh.ordinal()];
                  var26.put(var17, new bgi(null, var31.crz, aBr.crB[var31.crz], new bgk(var31.crA, 0)));
               }

               var2.add(var29);
            }

            return true;
         } else {
            return false;
         }
      }
   }
}
