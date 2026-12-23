package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.badlion.a.FC;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.Vj;
import net.badlion.a.Vu;
import net.badlion.a.WJ;
import net.badlion.a.Wm;
import net.badlion.a.XR;
import net.badlion.a.Xy;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.Zl;
import net.badlion.a.Zs;
import net.badlion.a.aBP;
import net.badlion.a.aBS;
import net.badlion.a.aCN;
import net.badlion.a.auh;
import net.badlion.a.awx;
import net.badlion.a.fC;
import net.badlion.a.gI;
import net.badlion.a.gb;
import net.badlion.a.gp;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;

public class bs extends bF {
   protected static final WJ cco = net.badlion.a.db.jd.dY("textures/gui/container/inventory.png");
   protected static final WJ ccp = net.badlion.a.db.jd.dY("textures/atlas/mob_effects.png");
   protected static final WJ ccq = net.badlion.a.db.jd.dY("textures/atlas/gui.png");
   public static final Map<String, WJ> ccr = new HashMap<>();
   private static final int ccs = 999;
   @aBP
   private bs.a potionStatusType = bs.a.VANILLA;
   @aBP
   private final aCN timeTextColor = new aCN(-5592321);
   @aBP
   private final aCN potionTextColor = new aCN(-1);
   @aBP
   private final MutableBoolean vanillaPotions = new MutableBoolean(true);
   @aBP
   private final MutableBoolean reversedText = new MutableBoolean(false);
   @aBP
   private final MutableBoolean reversedOrder = new MutableBoolean(false);
   @aBP
   private final MutableBoolean blinkingEnabled = new MutableBoolean(false);
   @aBP
   private final MutableDouble startBlinkingAt = new MutableDouble(0.0);
   @aBP
   private final MutableBoolean showIcon = new MutableBoolean(true);
   @aBP
   private final MutableBoolean showTimer = new MutableBoolean(true);
   @aBP
   private final MutableBoolean upperCaseFormatting = new MutableBoolean(false);
   @aBP
   private final MutableBoolean formattedDuration = new MutableBoolean(false);
   @aBP
   private final MutableBoolean renderMinimalCircles = new MutableBoolean(true);
   @aBP
   private final aCN circleRemainingOutline = new aCN(3949666).dL(1.0F);
   @aBP
   private final aCN circleBackgroundColor = new aCN(1879048192);
   @aBP
   private final MutableDouble circleOutlineSize = new MutableDouble(4.0);
   @aBP
   private List<awx> potionEffectSettingsList;
   private final transient auh aUF = new auh(this);
   private final transient Map<Integer, MutableInt[]> cct = new HashMap<>();
   private final transient List<br> ccu = new ArrayList<>();
   private final transient Map<awx, gp> ccv = new HashMap<>();
   private final transient List<Xy> ccw = new ArrayList<>();
   private final transient List<br> ccx = new ArrayList<>();
   private final transient Set<br> ccy = new HashSet<>();

   public bs() {
      super(LC.cW("Potion Status"), LC.cW("Display potion effects on your GUI"), false, Yv.POPULAR, Yv.PVP);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991059-Potion-Status-Mod");
      this.iconDimension = new net.badlion.clientcommon.util.aU(58, 84);
      this.names.addAll(Arrays.asList("Buff", "Timer"));
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_LEFT, 0.0046875F, 0.5388889F, bs.a.VANILLA.x, bs.a.VANILLA.y, 1920, 1080));
      this.a(new gb[]{gb.GRAPHICS, gb.TEXT});
      ccr.put("saturation", net.badlion.a.db.jd.dY("blc/potionstatus/saturation.png"));
      ccr.put("heal", net.badlion.a.db.jd.dY("blc/potionstatus/instant_health.png"));
      ccr.put("harm", net.badlion.a.db.jd.dY("blc/potionstatus/instant_damage.png"));
      this.forceAddMod = true;
   }

   @Override
   public void reset() {
      this.timeTextColor.setColor(-5592321);
      this.potionTextColor.setColor(-1);
      this.vanillaPotions.setValue(true);
      this.reversedText.setValue(false);
      this.getGraphicModeSettings().jp().setValue(true);
      this.getGraphicModeSettings().iG().setValue(false);
      this.blinkingEnabled.setValue(false);
      this.startBlinkingAt.setValue(0.0);
      this.showIcon.setValue(true);
      this.showTimer.setValue(true);
      this.upperCaseFormatting.setValue(false);
      this.formattedDuration.setValue(false);
      this.circleRemainingOutline.setColor(3949666);
      this.circleRemainingOutline.dL(1.0F);
      this.circleRemainingOutline.d(aCN.a.STATIC);
      this.renderMinimalCircles.setValue(true);
      this.circleOutlineSize.setValue(4.0);
      this.circleBackgroundColor.setColor(1879048192);
      if (this.potionEffectSettingsList != null) {
         for (awx var2 : this.potionEffectSettingsList) {
            var2.reset();
         }
      } else {
         this.bfh();
      }

      super.reset();
      this.potionStatusType = bs.a.VANILLA;
      this.selectedRenderMode = gb.GRAPHICS;
      double var5 = this.getScaleX();
      double var3 = this.getScaleY();
      this.h(var5, var3);
      this.refreshSettingsPage();
   }

   @Override
   public void h(double var1, double var3) {
      if (this.ccT == gb.GRAPHICS) {
         int var5 = this.potionStatusType == bs.a.CIRCLE ? 3 : 2;
         super.h(var5, var5);
      } else {
         super.h(var1, var3);
      }
   }

   @Override
   protected boolean bcl() {
      return true;
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      this.a(var3, var2, new bF[0]);
      if (this.ccT == gb.GRAPHICS) {
         var3.a(YJ.GENERAL)
            .a(
               new Ze<>(LC.b("Mode"), this.potionStatusType, bs.a.values(), new bt(this)),
               net.badlion.a.db.eX() ? null : new Zh(LC.b("Text Shadow"), this.textModeSettings.jp(), new bu(this))
            );
      }

      var3.a(YJ.COLOR).a(new Zj(LC.b("Time Text"), this.timeTextColor));
      if (this.potionStatusType == bs.a.VANILLA) {
         var3.a(YJ.COLOR).a(new Zj(LC.b("Potion Name"), this.potionTextColor), new Zj(LC.b("Background Color"), this.graphicModeSettings.jg()).eA(true));
      }

      var3.a(YJ.GENERAL).a(new Zh(LC.b("Formatted Duration"), this.formattedDuration), new Zh(LC.b("Rounded Corners"), this.graphicModeSettings.jo()));
      if (this.potionStatusType == bs.a.CIRCLE) {
         var3.a(YJ.GENERAL).a(new Zh(LC.b("Render Minimal Circles"), this.renderMinimalCircles, new bv(this)));
         if (this.renderMinimalCircles.isTrue()) {
            var3.a(YJ.COLOR)
               .a(
                  new Zj(LC.b("Circle Remaining Outline"), this.circleRemainingOutline).aoK(),
                  new Zs(LC.b("Circle Background"), this.circleBackgroundColor).aoK(),
                  new Zl(LC.b("Circle Outline Size"), this.circleOutlineSize, 1.0F, 7.0F, 1.0F)
               );
         }
      } else {
         var3.a(YJ.GENERAL).a(new Zh(LC.b("Upper-Case Potion Names"), this.upperCaseFormatting));
      }

      if (this.ccT == gb.TEXT) {
         super.a(var3, var2);
      }

      if (this.potionEffectSettingsList != null && !this.potionEffectSettingsList.isEmpty()) {
         var3.fg(LC.b("Potions")).b("", new FC(this, var2, this.potionEffectSettingsList, null, new bw(this)));
      }

      this.ccX = true;
      var3.a(YJ.ADVANCED)
         .a(
            new Zl(LC.b("Start Blinking At"), this.startBlinkingAt, 0.0F, 60.0F, 1.0F),
            new Zh(LC.b("Do Blinking"), this.blinkingEnabled),
            new Zh(LC.b("Timers in Inventory"), this.vanillaPotions)
         );
      if (this.ccT == gb.GRAPHICS && this.potionStatusType == bs.a.VANILLA) {
         var3.a(YJ.ADVANCED).a(new Zh(LC.b("Reversed Text"), this.reversedText));
      }

      var3.a(YJ.ADVANCED).a(new Zh(LC.b("Show Icon"), this.showIcon), new Zh(LC.b("Show Timer"), this.showTimer));
      if (!net.badlion.a.db.eX()) {
         var3.a(YJ.ADVANCED).a(new Zh(LC.b("Badlion Font"), this.ccT == gb.TEXT ? this.textModeSettings.iG() : this.graphicModeSettings.iG(), new bA(this)));
         var3.a(YJ.ADVANCED).a(new Zh(LC.b("Vanilla Font"), this.ccT == gb.TEXT ? this.textModeSettings.jq() : this.graphicModeSettings.jq(), new bB(this)));
      }

      return var3.r(this);
   }

   @Override
   public void init() {
      this.timeTextColor.init();
      this.potionTextColor.init();
      this.circleRemainingOutline.init();
      this.circleBackgroundColor.init();
      this.bC(400, this.ccv.size());
      this.ccW = false;
      this.ccY = true;
      this.ccZ = true;
      this.ccw.add(net.badlion.a.db.jd.K(1, 20, 1));
      this.ccw.add(net.badlion.a.db.jd.K(2, 40, 1));
      this.ccw.add(net.badlion.a.db.jd.K(3, 60, 1));
      this.ccw.add(net.badlion.a.db.jd.K(4, 80, 1));
      this.ccw.add(net.badlion.a.db.jd.K(5, 100, 1));
      this.ccw.add(net.badlion.a.db.jd.K(net.badlion.a.db.minecraft.Ve().aci().getID(), 120, 1));
      this.ccx
         .addAll(
            Arrays.asList(
               new br(net.badlion.a.db.jd.K(1, 200, 1), 200),
               new br(net.badlion.a.db.jd.K(2, 400, 1), 400),
               new br(net.badlion.a.db.jd.K(3, 600, 1), 600),
               new br(net.badlion.a.db.jd.K(4, 800, 1), 800),
               new br(net.badlion.a.db.jd.K(5, 1000, 1), 1000),
               new br(net.badlion.a.db.jd.K(net.badlion.a.db.minecraft.Ve().aci().getID(), 120, 1), 120)
            )
         );
      super.init();
   }

   @Override
   public void bdq() {
      super.bdq();
      this.box.setSize(184.0F, 255.0F);
   }

   @Override
   public net.badlion.a.f aDS() {
      return this.potionStatusType.defaultBox;
   }

   private int u(Collection<Xy> var1) {
      int var2 = 25;
      if (var1.size() > 5) {
         var2 = 132 / (var1.size() - 1);
      }

      return Math.max(20, var2);
   }

   private void a(Wm var1, Collection<Xy> var2, boolean var3) {
      if (!var2.isEmpty()) {
         int var4 = this.u(var2);
         byte var5 = 0;
         int var6 = 0;
         net.badlion.a.db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         net.badlion.a.db.iW.adT();

         for (Xy var8 : this.v(var2)) {
            byte var9 = 3;
            if (!this.blinkingEnabled.booleanValue()
               || var8.ke() / 20.0 > this.startBlinkingAt.doubleValue()
               || var8.ke() / 20.0 <= this.startBlinkingAt.doubleValue() && System.currentTimeMillis() % 2000L > 1000L) {
               Vj var10 = net.badlion.a.db.minecraft.Ve().cV(var8.ajY());
               net.badlion.a.db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
               awx var11 = this.gV(var10.getID());
               if (var11 == null) {
                  var11 = new awx(var10);
                  this.potionEffectSettingsList.add(var11);
               }

               if (!var11.isEnabled()) {
                  continue;
               }

               MutableInt[] var12 = this.cct.get(var8.ajY());
               if (var12 == null) {
                  this.cct.put(var8.ajY(), var12 = new MutableInt[]{new MutableInt(-1), new MutableInt(-1), new MutableInt(-1)});
               }

               if (net.badlion.a.db.getInstance().fr().ordinal() < aBS.v1_14.ordinal()) {
                  boolean var18 = false;
                  WJ var16;
                  if (!var10.abp()) {
                     var18 = true;
                     var16 = ccr.get(var10.getName().split("\\.")[1]);
                     if (var16 == null) {
                        var16 = cco;
                     }
                  } else {
                     var16 = cco;
                  }

                  net.badlion.a.db.minecraft.UM().q(var16);
                  net.badlion.a.db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
                  if (this.showIcon.booleanValue()) {
                     net.badlion.a.db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
                     if (!var18) {
                        int var15 = var10.abq();
                        if (this.reversedText.isFalse()) {
                           var1.k(var5 + 6, var6 + 7, var15 % 8 * 18, 198 + var15 / 8 * 18, 18, 18);
                        } else {
                           var1.k(this.ayg() - 18 - (var5 + 6), var6 + 7, var15 % 8 * 18, 198 + var15 / 8 * 18, 18, 18);
                        }
                     } else if (this.reversedText.isFalse()) {
                        gI.b(var5, var6, 0.0F, 0.0F, 30.0F, 30.0F);
                     } else {
                        gI.b(this.ayg() - 18 - (var5 + 10), var6, 0.0F, 0.0F, 30.0F, 30.0F);
                     }

                     var9 += 25;
                  }
               } else {
                  if (net.badlion.a.db.getInstance().fr().is1_21_6AndUp()) {
                     net.badlion.a.db.minecraft.UM().q(ccq);
                  } else {
                     net.badlion.a.db.minecraft.UM().q(ccp);
                  }

                  net.badlion.a.db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
                  if (var10.abp() && this.showIcon.booleanValue()) {
                     net.badlion.a.db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
                     float[] var13 = var10.abr();
                     if (this.reversedText.isFalse()) {
                        var1.a(var5 + 6, var5 + 24, var6 + 7, var6 + 25, 0, var13[0], var13[1], var13[2], var13[3]);
                     } else {
                        int var14 = this.ayg() - (var5 + 6);
                        var1.a(var14 - 18, var14, var6 + 7, var6 + 25, 0, var13[0], var13[1], var13[2], var13[3]);
                     }

                     var9 += 25;
                  } else if (!var10.abp() && this.showIcon.booleanValue()) {
                     var9 += 25;
                  }
               }

               String var17 = this.a(var8, var10, var11);
               if (this.upperCaseFormatting.isTrue()) {
                  var17 = var17.toUpperCase(Locale.ROOT);
               }

               String var19 = this.b(var8);
               net.badlion.clientcommon.util.aF.glPushMatrix();
               net.badlion.clientcommon.util.aF.glScalef(0.5F, 0.5F, 1.0F);
               if (this.reversedText.isFalse()) {
                  this.a(var12[1], var5 + var9, var6 + 6, var17, var11.bkF().isEnabled() ? var11.bkF() : this.potionTextColor);
                  if (this.showTimer.isTrue()) {
                     this.a(var12[2], var5 + var9, var6 + 6 + 10, var19, var11.bkH().isEnabled() ? var11.bkH() : this.timeTextColor);
                  }
               } else {
                  float var20 = this.getGraphicModeSettings().iG().getValue()
                     ? net.badlion.a.db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 44.0F, var17) / 4.0F - 2.0F
                     : net.badlion.a.db.minecraft.UO().cq(var17);
                  this.a(
                     var12[1],
                     this.defaultBox.getWidth() - var20 - (var5 + 10 + 18),
                     var6 + 6,
                     var17,
                     var11.bkF().isEnabled() ? var11.bkF() : this.potionTextColor
                  );
                  if (this.showTimer.booleanValue()) {
                     var20 = net.badlion.a.db.minecraft.UO().cq(var19);
                     this.a(
                        var12[2],
                        this.defaultBox.getWidth() - var20 - (var5 + 10 + 18),
                        var6 + 6 + 10,
                        var19,
                        var11.bkH().isEnabled() ? var11.bkH() : this.timeTextColor
                     );
                  }
               }

               net.badlion.clientcommon.util.aF.glPopMatrix();
            }

            var6 += var4;
         }
      }
   }

   private awx gV(int var1) {
      for (awx var3 : this.potionEffectSettingsList) {
         if (var3.ZX() == var1) {
            return var3;
         }
      }

      return null;
   }

   private void bfh() {
      if (this.potionEffectSettingsList == null) {
         this.potionEffectSettingsList = new ArrayList<>();
      }

      Vu var1 = net.badlion.a.db.minecraft.Ve();
      int var2 = var1.acg();

      for (int var3 = 1; var3 <= var2; var3++) {
         if (this.gV(var3) == null) {
            Vj var4 = var1.cV(var3);
            if (var4.abo() == null) {
               break;
            }

            awx var5 = new awx(var4);
            this.potionEffectSettingsList.add(var5);
            this.ccv.put(var5, new gp(var4.getName()));
         }
      }
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC && this.isEnabled()) {
         if (this.potionEffectSettingsList == null) {
            this.bfh();
         }

         fC var2 = (fC)var1;
         this.timeTextColor.awq();
         this.potionTextColor.awq();
         if (this.ccT == gb.GRAPHICS) {
            if (this.potionStatusType == bs.a.VANILLA) {
               boolean var14 = net.badlion.a.db.getInstance().fD().isOpen() || var2.lw();
               Object var16 = var14 ? this.ccw : net.badlion.a.db.minecraft.UP().YJ();
               int var18 = this.u((Collection<Xy>)var16);
               int var20 = var16.size() * var18;
               if (!var16.isEmpty()) {
                  this.aUF.c(0.0F, 0.0F, this.ayg(), var20 + (30 - var18), this.graphicModeSettings.jg());
               }

               net.badlion.a.db.iW.q(1.0F, 1.0F, 1.0F);
               this.bn(this.ayg(), var20 + (30 - var18));
               if (var14) {
                  this.a(net.badlion.a.db.minecraft.UT(), this.ccw, var2.lw());
               } else if (!var16.isEmpty()) {
                  this.a(net.badlion.a.db.minecraft.UT(), (Collection<Xy>)var16, var2.lw());
               }

               this.aDZ();
               super.onEvent(var1);
               return;
            }

            this.circleRemainingOutline.awq();
            if (this.circleBackgroundColor.isEnabled()) {
               this.circleBackgroundColor.awq();
            }

            byte var3 = 0;
            byte var4 = 0;
            byte var5 = 0;
            byte var6 = 0;
            this.aDY();
            List var7;
            if (!net.badlion.a.db.getInstance().fD().isOpen() && !var2.lw()) {
               Collection var8 = this.gameInstance.UP().YJ();
               if (var8.isEmpty() && !this.ccu.isEmpty()) {
                  this.ccu.clear();
               }

               for (br var10 : this.ccy) {
                  this.ccu.remove(var10);
               }

               this.ccy.clear();

               for (Xy var29 : var8) {
                  boolean var11 = false;

                  for (br var13 : this.ccu) {
                     if (var13.bfg().ajY() == var29.ajY()) {
                        var11 = true;
                        var13.gU(var29.ke());
                        if (var13.bff() > var13.bfe()) {
                           var13.gT(var29.ke());
                        }
                     }
                  }

                  if (!var11) {
                     this.ccu.add(new br(var29, var29.ke()));
                  }
               }

               Iterator var26 = this.ccu.iterator();

               while (var26.hasNext()) {
                  br var30 = (br)var26.next();
                  boolean var33 = false;

                  for (Xy var36 : var8) {
                     if (var30.bfg().ajY() == var36.ajY()) {
                        var33 = true;
                        break;
                     }
                  }

                  if (!var33) {
                     var26.remove();
                  }
               }

               var7 = this.ccu;
            } else {
               var7 = this.ccx;
            }

            if (var5 - 13 > net.badlion.clientcommon.util.ap.bBl()) {
               var3 = 26;
            }

            for (br var27 : this.aB(var7)) {
               awx var31 = this.gV(var27.bfg().ajY());
               if (var31 == null) {
                  var31 = new awx(net.badlion.a.db.minecraft.Ve().cV(var27.bfg().ajY()));
                  this.potionEffectSettingsList.add(var31);
               }

               if (var31.isEnabled()) {
                  if (!this.blinkingEnabled.booleanValue()
                     || var27.bff() / 20.0 > this.startBlinkingAt.doubleValue()
                     || var27.bff() / 20.0 <= this.startBlinkingAt.doubleValue() && System.currentTimeMillis() % 2000L > 1000L) {
                     var27.go(this.showTimer.booleanValue());
                     var27.gp(this.showIcon.booleanValue());
                     var27.a(
                        net.badlion.a.db.minecraft.UT(),
                        (int)(var5 / this.getScaleX() + var3),
                        (int)(var6 / this.getScaleY() + var4),
                        var31.bkH(),
                        this.getGraphicModeSettings().iG().isTrue()
                     );
                  }

                  var4 += 26;
                  if (var4 > 95) {
                     var4 = 0;
                     if (var5 - 13 > net.badlion.clientcommon.util.ap.bBl()) {
                        var3 -= 26;
                     } else {
                        var3 += 26;
                     }
                  }
               }
            }

            this.aDZ();
         } else {
            Object var15 = net.badlion.a.db.getInstance().fD().isOpen() ? this.ccw : this.gameInstance.UP().YJ();
            if (var15.isEmpty()) {
               return;
            }

            LinkedList var17 = new LinkedList();

            for (Xy var21 : this.v((Collection<Xy>)var15)) {
               awx var22 = this.gV(var21.ajY());
               Vj var24 = this.gameInstance.Ve().cV(var21.ajY());
               String var28 = this.a(var21, var24, var22);
               if (this.upperCaseFormatting.isTrue()) {
                  var28 = var28.toUpperCase(Locale.ROOT);
               }

               if (var22 == null) {
                  return;
               }

               gp var32 = this.ccv.get(var22);
               if (var32 == null) {
                  this.ccv.put(var22, var32 = new gp(var24.getName()));
               }

               if (!var32.getPrefix().equals(var28)) {
                  var32.setPrefix(var28);
               }

               String var34 = this.b(var21);
               var32.setValue(var34);
               var17.add(var32);
            }

            this.a(this.ccN, true, var17.toArray(new gp[0]));
         }
      }

      super.onEvent(var1);
   }

   public String b(Xy var1) {
      String var2;
      if (this.formattedDuration.isTrue()) {
         int var3 = var1.ke() / 20 / 60;
         int var4 = var1.ke() / 20 % 60;
         if (var1.akb() || var3 > 999) {
            return "****";
         }

         StringBuilder var5 = new StringBuilder();
         if (var3 > 0) {
            var5.append(var3).append("m");
         }

         if (var4 > 0) {
            if (var3 > 0) {
               var5.append(" ");
            }

            var5.append(var4).append("s");
         }

         var2 = var5.toString();
      } else {
         var2 = var1.aka();
      }

      return XR.t(var2, var1.ke());
   }

   public List<Xy> v(Collection<Xy> var1) {
      if (var1.size() == 1) {
         return Collections.singletonList((Xy)var1.iterator().next());
      } else {
         List var2 = Arrays.asList(var1.toArray(new Xy[0]));
         var2.sort((var1x, var2x) -> this.a(this.gV(var1x.ajY()), this.gV(var2x.ajY())));
         return var2;
      }
   }

   public List<br> aB(List<br> var1) {
      var1.sort((var1x, var2) -> this.a(this.gV(var1x.bfg().ajY()), this.gV(var2.bfg().ajY())));
      return var1;
   }

   private int a(awx var1, awx var2) {
      return var1 != null && var2 != null && var1.isEnabled() && var2.isEnabled() ? Integer.compare(var1.getOrder(), var2.getOrder()) : 0;
   }

   public boolean bfi() {
      return !this.isEnabled() || this.vanillaPotions.getValue();
   }

   public String a(Xy var1, Vj var2, awx var3) {
      String var4 = var3 != null && !var3.bkE().isEmpty() ? var3.bkE() : net.badlion.a.db.minecraft.d(var2.getName());
      if (var1.ajZ() == 1) {
         var4 = var4 + " " + net.badlion.a.db.minecraft.d("enchantment.level.2");
      } else if (var1.ajZ() == 2) {
         var4 = var4 + " " + net.badlion.a.db.minecraft.d("enchantment.level.3");
      } else if (var1.ajZ() == 3) {
         var4 = var4 + " " + net.badlion.a.db.minecraft.d("enchantment.level.4");
      } else if (var1.ajZ() == 4) {
         var4 = var4 + " " + net.badlion.a.db.minecraft.d("enchantment.level.5");
      } else if (var1.ajZ() == 5) {
         var4 = var4 + " " + net.badlion.a.db.minecraft.d("enchantment.level.6");
      } else if (var1.ajZ() == 6) {
         var4 = var4 + " " + net.badlion.a.db.minecraft.d("enchantment.level.7");
      }

      return var4;
   }

   public aCN bfj() {
      return this.circleRemainingOutline;
   }

   public aCN bfk() {
      return this.circleBackgroundColor;
   }

   public MutableDouble bfl() {
      return this.circleOutlineSize;
   }

   public aCN bfm() {
      return this.timeTextColor;
   }

   public aCN bfn() {
      return this.potionTextColor;
   }

   public MutableBoolean bfo() {
      return this.formattedDuration;
   }

   public Set<br> bfp() {
      return this.ccy;
   }

   public MutableBoolean bfq() {
      return this.renderMinimalCircles;
   }

   private static enum a {
      VANILLA(115, 160, LC.cW("Vanilla")),
      CIRCLE(50, 105, LC.cW("Minimal"));

      private final int x;
      private final int y;
      private final String niceName;
      private final net.badlion.a.f defaultBox;

      private a(int var3, int var4, String var5) {
         this.defaultBox = new net.badlion.a.b(net.badlion.a.l.MIDDLE_LEFT, 0.0F, 0.5F, var3, var4, 1920, 1080);
         this.x = var3;
         this.y = var4;
         this.niceName = var5;
      }

      @Override
      public String toString() {
         return LC.translate(this.niceName);
      }
   }
}
