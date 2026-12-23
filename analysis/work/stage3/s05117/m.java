package net.badlion.clientcommon.hooks;
import mc.*;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.UUID;
import java.util.regex.Pattern;
import javax.imageio.ImageIO;
import net.badlion.a.JM;
import net.badlion.a.Jc;
import net.badlion.a.LH;
import net.badlion.a.Lk;
import net.badlion.a.MT;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.Uu;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.Wf;
import net.badlion.a.Xl;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.aCZ;
import net.badlion.a.aEH;
import net.badlion.a.aEq;
import net.badlion.a.aKC;
import net.badlion.a.afa;
import net.badlion.a.afn;
import net.badlion.a.ahX;
import net.badlion.a.ais;
import net.badlion.a.asD;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.gI;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.F;
import net.badlion.clientcommon.mods.render.I;
import net.badlion.clientcommon.mods.render.aL;
import net.badlion.clientcommon.util.U;
import net.badlion.clientcommon.util.V;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.bK;
import net.badlion.clientcommon.util.cb;
import org.jetbrains.annotations.Nullable;

public class m {
   public static int apc = -1;
   public static boolean apd = false;

   @aBP
   public static boolean GuiIngameRenderGameOverlayPre(float var0) {
      if (db.getInstance().fC().ayv()) {
         if (!db.getInstance().fr().is1_17AndUp()) {
            db.minecraft.Va().adJ();
         }

         return true;
      } else {
         aF.identity(false);
         if (db.getInstance().fr().is1_21_6AndUp()) {
            aF.glTranslatef(0.0F, 0.0F, -11000.0F);
         }

         return false;
      }
   }

   @aBP
   public static void GuiIngameRenderGameOverlayPost(float var0) {
   }

   @aBP
   public static boolean EntityRendererShouldRenderHand() {
      if (!db.getInstance().fC().ayv()) {
         return true;
      } else {
         ahX var0 = db.getInstance().fC().wr().aBL();
         return var0 != null && var0.dP();
      }
   }

   @aBP
   public static boolean EntityRendererEnableLightMapBindTextureHook() {
      aL var0 = db.getInstance().getWrapper().getActiveModProfile().getFullbright();
      if (var0.useFullbright()) {
         db.minecraft.UM().q(var0.getFullbrightLightmapTexture());
         return false;
      } else {
         return true;
      }
   }

   @aBP
   public static boolean ItemRendererRenderItem(Vg var0) {
      return !db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getShowItemCosmetics().isFalse() && var0 != null && !var0.isEmpty()
         ? aEq.as(var0)
         : false;
   }

   @aBP
   public static boolean shouldItemRendererRenderItem(Vg var0) {
      return !db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getShowItemCosmetics().isFalse() && var0 != null && !var0.isEmpty()
         ? aEq.at(var0)
         : false;
   }

   @aBP
   public static boolean shouldRenderMountHealth() {
      return F.shouldRenderMountHealth();
   }

   public static void KX() {
      db.jt.bwb();
      Lk var0 = db.getInstance().eY().bsh();
      var0.LN();
      var0.G(8.0F, 3.0F);
   }

   public static void KY() {
      db.jv.G(8.0F, 3.0F);
   }

   public static BufferedImage g(BufferedImage var0) {
      int var1 = var0.getHeight();
      if (var1 >= 64) {
         var1 /= 2;
      } else {
         var1 = Math.min(32, var1);
      }

      BufferedImage var2 = new BufferedImage(var1, var1, 2);
      Graphics var3 = var2.getGraphics();
      var3.drawImage(var0, 0, 0, var1, var1, null);
      var3.dispose();
      return var2;
   }

   public static Uu d(InputStream var0) {
      try {
         BufferedImage var1 = g(ImageIO.read(var0));
         ByteArrayOutputStream var2 = new ByteArrayOutputStream();
         ImageIO.write(var1, "png", var2);
         ByteArrayInputStream var3 = new ByteArrayInputStream(var2.toByteArray());
         return db.jd.e(var3);
      } catch (IOException var4) {
         var4.printStackTrace();
         return null;
      }
   }

   public static boolean e(Xl var0) {
      return a(null, var0, null, true);
   }

   public static boolean a(UUID var0, Xl var1) {
      return a(var0, var1, null, true);
   }

   public static boolean a(Xl var0, Runnable var1, boolean var2) {
      return a(null, var0, var1, var2, false, true);
   }

   public static boolean a(UUID var0, Xl var1, Runnable var2, boolean var3) {
      return a(var0, var1, var2, var3, false, true);
   }

   public static boolean a(UUID var0, Xl var1, Runnable var2, boolean var3, boolean var4, boolean var5) {
      return a(var0, var0 != null, var1, var2, var3, var4, var5, 15728880);
   }

   public static boolean a(UUID var0, boolean var1, Xl var2, Runnable var3, boolean var4, boolean var5, boolean var6, int var7) {
      afa var8 = db.getInstance().getWrapper().getActiveModProfile().getNameTags();
      if (!var8.isBadlionFont() && !var5) {
         return false;
      } else {
         var2 = afn.nickManager.apply(var2);
         float var9 = 10.0F;
         float var10 = 8.0F * var9;
         boolean var11 = false;
         if (var0 != null && var1) {
            UP var12 = db.minecraft.kA().q(var0);
            var11 = var12 != null && afn.nickManager.apply(var12.YU().ajp()).equals(var2.ajp());
         }

         boolean var26 = var11 && var8.awJ().isEnabled();
         boolean var13 = var8.awH();
         float var14;
         if (var6) {
            var14 = db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, var10, var2) / var9;
         } else {
            var14 = db.minecraft.UO().g(var2);
         }

         int var15 = 0;
         if (var0 != null && var1) {
            var15 = aEH.a(var0, true, var11);
         }

         var14 += var15;
         float var16 = var14 + 2.0F;
         float var17 = var14 / 2.0F;
         float var18 = var16 / 2.0F;
         float var19 = (var16 - (int)var16) / 2.0F;
         db.iW.aes();
         if (var3 != null) {
            var3.run();
         }

         db.iW.s(var19 - var18 - 1.0F, -1.0F, 0.0F);
         db.iW.adW();
         db.iW.dM(false);
         if (var4) {
            db.iW.adX();
         }

         db.iW.adZ();
         db.iW.n(770, 771, 1, 0);
         db.iW.i(516, 0.0F);
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         aCN var20 = var8.Ic();
         if (var8.awQ()) {
            gI.b(0.0F, 0.0F, var16, 9.0F, 1.0F, var20);
         } else if (db.getInstance().fr().is1_16AndUp()) {
            f(0, 0, (int)var16, 9, var20.brc(), var7);
         } else {
            db.iY.a(0, 0, (int)var16, 9, var20);
         }

         db.iW.aes();
         float var21 = var18 - var17;
         db.iW.s(var21 - var19, 0.0F, 0.0F);
         db.iW.r(1.0F / var9, 1.0F / var9, 1.0F);
         int var22 = apc;
         Color var23 = new Color(255, 255, 255, 32);
         if (var26) {
            U var24 = var8.awJ().Ay();
            var22 = var8.awJ().brc();
            var23 = new Color(var24.getRed(), var24.getGreen(), var24.getBlue(), 36);
         }

         if (var6) {
            db.customFontManager.rendering3D = true;
            if (!var26 || db.getInstance().fr().is1_16AndUp() || !a(var2.ajq(), var15 * 8.7F, 0, var13, var22, -1, !var4, true)) {
               boolean var28 = !db.getInstance().fr().is1_16AndUp();
               if (var28) {
                  db.customFontManager
                     .a(MT.OPEN_SANS_SEMIBOLD, var15 * 8.7F, -var9, var10, var2, var23.getRed(), var23.getGreen(), var23.getBlue(), var23.getAlpha(), var13);
               } else {
                  db.customFontManager
                     .a(
                        MT.OPEN_SANS_SEMIBOLD,
                        var15 * 8.7F,
                        -var9,
                        var10,
                        var2,
                        var23.getRed(),
                        var23.getGreen(),
                        var23.getBlue(),
                        var23.getAlpha(),
                        var13,
                        var7
                     );
               }

               db.iW.adY();
               db.iW.dM(true);
               if (var4) {
                  if (var28) {
                     db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, var15 * 8.7F, -var9, var10, var2, new aCN(var22), var13);
                  } else {
                     db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, var15 * 8.7F, -var9, var10, var2, new aCN(var22), var13, var7);
                  }
               }
            }

            db.customFontManager.rendering3D = false;
         } else {
            db.iW.s(var9 / 2.0F, var9 / 2.0F, 0.0F);
            db.iW.r(var9, var9, 1.0F);
            if (db.getInstance().fr().is1_16AndUp()) {
               db.minecraft.UO().a(var2, 0.0F, 0.0F, apc, var8.awH(), var7);
            } else {
               db.minecraft.UO().a(var2, 0, 0, V.ARGB.replaceAlpha(apc, 32), var8.awH());
               db.iW.adY();
               db.iW.dM(true);
               db.minecraft.UO().a(var2, 0, 0, apc, var8.awH());
            }
         }

         db.iW.aet();
         if (LH.g(var0)) {
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            db.iW.s(0.0F, 0.0F, 0.02F);
            if (var4) {
               db.iW.adX();
            }

            db.iW.adZ();
            LH.bC(0.125F);
            LH.a(var0, 0, (int)var16, 0, 9);
            LH.Mo();
            db.iW.adY();
            if (var4) {
               LH.a(var0, 0, (int)var16, 0, 9);
            }

            db.iW.aem();
         }

         db.iW.i(516, 0.1F);
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         db.iW.adV();
         db.iW.aet();
         return true;
      }
   }

   public static String[] cH(String var0) {
      String var1 = afa.getSelfName();
      String[] var2 = var0.split(Pattern.quote(var1));
      if (var2.length != 0 && (var2.length != 1 || var0.contains(var1))) {
         String var3 = var2[0];
         String var4 = WY.getLastColors(var3);
         String var5 = var2.length == 1 ? null : var2[1] + var4;
         String var6 = WY.getTextOnlyWithFormatting(var4) + var1;
         return new String[]{var3, var6, var5};
      } else {
         return null;
      }
   }

   public static boolean a(String var0, float var1, int var2, boolean var3, int var4, int var5, boolean var6, boolean var7) {
      String[] var8 = cH(var0);
      if (var8 == null) {
         return false;
      } else {
         String var9 = var8[0];
         String var10 = var8[1];
         String var11 = var8[2];
         int var12 = 0;
         if (var6) {
            db.iW.adY();
            db.iW.dM(true);
         } else {
            db.iW.adX();
            db.iW.dM(false);
         }

         if (var7) {
            db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, var1, (float)var2, 80.0F, var9, new aCN(var5 & 16777215 | 536870912), var3);
         } else {
            db.minecraft.UO().c(var9, var1, var2, var5 & 16777215 | 536870912, var3);
         }

         if (!var6) {
            db.iW.adY();
            db.iW.dM(true);
            if (var7) {
               db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, var1, (float)var2, 80.0F, var9, new aCN(var5), var3);
            } else {
               db.minecraft.UO().c(var9, var1, var2, var5, var3);
            }
         }

         var12 = (int)(var12 + (var7 ? db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 80.0F, var9) : db.minecraft.UO().cq(var9)));
         if (!var6) {
            db.iW.adX();
            db.iW.dM(false);
         }

         if (var7) {
            db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, var1 + var12, (float)var2, 80.0F, var10, new aCN(var4 & 16777215 | 536870912), var3);
         } else {
            db.minecraft.UO().c(var10, var1 + var12, var2, var4 & 16777215 | 536870912, var3);
         }

         if (!var6) {
            db.iW.adY();
            db.iW.dM(true);
            if (var7) {
               db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, var1 + var12, (float)var2, 80.0F, var10, new aCN(var4), var3);
            } else {
               db.minecraft.UO().c(var10, var1 + var12, var2, var4, var3);
            }
         }

         if (var11 != null) {
            var12 = (int)(var12 + (var7 ? db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 80.0F, var10) : db.minecraft.UO().cq(var10)));
            if (!var6) {
               db.iW.adX();
               db.iW.dM(false);
            }

            if (var7) {
               db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, var1 + var12, (float)var2, 80.0F, var11, new aCN(var5 & 16777215 | 536870912), var3);
            } else {
               db.minecraft.UO().c(var11, var1 + var12, var2, var5 & 16777215 | 536870912, var3);
            }

            if (!var6) {
               db.iW.adY();
               db.iW.dM(true);
               if (var7) {
                  db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, var1 + var12, (float)var2, 80.0F, var11, new aCN(var5), var3);
               } else {
                  db.minecraft.UO().c(var11, var1 + var12, var2, var5, var3);
               }
            }
         }

         return true;
      }
   }

   public static boolean a(String var0, float var1, int var2, boolean var3, int var4, int var5, boolean var6) {
      return a(var0, var1, var2, var3, var4, var5, var6, false);
   }

   public static boolean KZ() {
      ais var0 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      if (!var0.isEnabled() || !asw.isOnSkyblock()) {
         return false;
      } else if (var0.voidgloomBeaconRedScreen.isTrue() && ais.bhF.aGM()) {
         return true;
      } else {
         return var0.firePillarRedScreen.isTrue() && ais.bhF.aGO() ? true : var0.firePitRedScreen.isTrue() && ais.bhF.aGP();
      }
   }

   public static boolean La() {
      return db.getInstance().fC().ayv() && !db.getInstance().fC().wr().aBL().dK();
   }

   public static void a(UI var0) {
      bK var1 = var0.XI();
      if (var1 != null) {
         var0.a(null);
         var1.delete();
      }
   }

   public static void b(UI var0) {
      if (var0 instanceof UP) {
         aCZ var1 = ((UP)var0).Zr();
         if (var1 != null) {
            var1.free();
         }
      }
   }

   private static void f(int var0, int var1, int var2, int var3, int var4, int var5) {
      if (var0 < var2) {
         int var6 = var0;
         var0 = var2;
         var2 = var6;
      }

      if (var1 < var3) {
         int var11 = var1;
         var1 = var3;
         var3 = var11;
      }

      float var12 = (var4 >> 24 & 0xFF) / 255.0F;
      float var7 = (var4 >> 16 & 0xFF) / 255.0F;
      float var8 = (var4 >> 8 & 0xFF) / 255.0F;
      float var9 = (var4 & 0xFF) / 255.0F;
      Wf var10 = db.ja;
      var10.a(7, Wf.a.POSITION_COLOR_LIGHTMAP);
      var10.A(var0, var3, 0.0).B(var7, var8, var9, var12).dk(var5).endVertex();
      var10.A(var2, var3, 0.0).B(var7, var8, var9, var12).dk(var5).endVertex();
      var10.A(var2, var1, 0.0).B(var7, var8, var9, var12).dk(var5).endVertex();
      var10.A(var0, var1, 0.0).B(var7, var8, var9, var12).dk(var5).endVertex();
      var10.RH();
   }

   public static String[] a(String[] var0, String var1) {
      var0 = I.a(var0, var1);
      var0 = afn.nickManager.a(var0, var1);
      return asD.a(var0, var1);
   }

   public static void a(Collection<String> var0, @Nullable String var1) {
      var0.addAll(Arrays.asList(asD.a(var0.toArray(new String[0]), var1)));
   }

   public static boolean Lb() {
      return !aKC.bEy() ? true : db.getInstance().fK().q("ofStars", true);
   }

   public static void a(Jc var0, int var1, int var2, int var3, int var4) {
      aF.matrixMode(5889);
      aF.glPushMatrix();
      aF.identity();
      aF.glOrtho(0.0F, cb.bCU(), cb.bCW(), 0.0F, 1000.0F, 3500.0F);
      JM.ano.a(var0.If());
      JM.ano.bf(var0.Ig());
      JM.ano.bg(4.0F);
      JM.ano.r(var1, var2, var3, var4);
      aF.glPopMatrix();
      aF.matrixMode(5888);
   }
}
