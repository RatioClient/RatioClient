package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Queue;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.keystrokes.animations.KeystrokesAnimationConfig;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public class avo extends net.badlion.clientcommon.mods.render.bF implements aHf {
   private static final Wj ciA = new Wj().c(false, false, false, false);
   private static final Wj ciB = new Wj().dQ(true).dl(519);
   @aBP
   private int keyBindCode;
   @aBP
   private int id;
   @aBP
   private net.badlion.a.avo.a keyType;
   @aBP
   private net.badlion.a.ava.a cpsMode;
   @aBP
   private net.badlion.clientcommon.util.az showDecimal = new net.badlion.clientcommon.util.az(false);
   @aBP
   private String keyName;
   @aBP
   protected dO localKeyGraphicModeSettings = new dO();
   @aBP
   private MutableBoolean overrideTextScale = new MutableBoolean(false);
   @aBP
   private MutableBoolean ignoreCancelledClicks = new MutableBoolean(true);
   private transient long ciC = -1L;
   private transient List<Long> cgI = new ArrayList<>();
   private transient double cgJ = 0.0;
   private transient Queue<Double> cgK = new LinkedList<>();
   private transient double cgL = 0.0;
   private transient auh aUF;
   private transient boolean subMenuOpen = false;
   private transient boolean confirmingDeletion = false;
   private transient int ciD;
   private transient MutableInt renderStringId = new MutableInt(-1);
   private transient MutableInt ciE = new MutableInt(-1);
   private transient MutableInt ciF = new MutableInt(-1);
   private transient MutableInt ciG = new MutableInt(-1);
   private final transient List<net.badlion.clientcommon.mods.render.keystrokes.animations.d> Wh = new LinkedList<>();
   private transient net.badlion.clientcommon.mods.render.keystrokes.animations.e ciH;
   private transient avL ciI;
   private final transient aKm ciJ = new aKm();

   public avo() {
      this(-10000, net.badlion.a.avo.a.REGULAR);
   }

   public avo(int var1, net.badlion.a.avo.a var2) {
      super(LC.cW("KeystrokeKey"), LC.cW("Display your key presses on screen"), false);
      this.setShowInModslist(false);
      this.aUF = new auh(this);
      if (var1 != -10000) {
         this.keyBindCode = this.hr(var1);
         this.ciD = var1;
         this.keyName = getKeyName(var1);
         this.keyType = var2;
         this.cpsMode = this.bjj().biY();
         net.badlion.a.ava var10001 = db.getInstance().getWrapper().getActiveModProfile().getKeyStroke();
         int var3 = var10001.childCounter;
         var10001.childCounter += 1;
         this.id = var3;
      }
   }

   @Override
   public void init() {
      this.name = "KeystrokeKey-" + this.keyName + "-" + this.id;
      if (this.bjj().bjb()) {
         this.keyBindCode = XC.dR(this.keyBindCode);
      }

      this.ciD = this.hq(this.keyBindCode);
      this.registerEvent(net.badlion.clientcommon.event.a.CLICK_MOUSE);
      this.registerEvent(net.badlion.clientcommon.event.a.CANCELLED_CLICK_MOUSE);
      this.registerEvent(net.badlion.clientcommon.event.a.KEY_PRESS);
      super.init();
      this.graphicModeSettings = this.bjj().graphicModeSettings;
      this.ccY = this.keyType != net.badlion.a.avo.a.SPACEBAR;
   }

   @Override
   public String getName() {
      return "KeystrokeKey-" + this.keyName + "-" + this.id;
   }

   @Override
   public void reset() {
      super.reset();
      this.graphicModeSettings = this.bjj().graphicModeSettings;
      this.localKeyGraphicModeSettings = new dO();
      this.overrideTextScale.setValue(false);
      this.ignoreCancelledClicks.setValue(true);
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled()) {
         if (var1 instanceof fC) {
            this.render();
         }

         if (var1 instanceof fq) {
            long var2 = System.currentTimeMillis();
            ListIterator var4 = this.cgI.listIterator();

            while (var4.hasNext()) {
               long var5 = (Long)var4.next();
               if (var2 - var5 > 1000L) {
                  var4.remove();
               }
            }

            if (this.showDecimal.booleanValue() && this.cgI.isEmpty() && this.cgJ > 0.0) {
               this.bhF();
               double var16 = this.cgL - this.cgJ;
               this.cgJ = Math.max(0.0, this.cgJ - var16 / 4.0 - 0.1);
            }
         }

         if (var1 instanceof net.badlion.a.fp) {
            net.badlion.a.fp var9 = (net.badlion.a.fp)var1;
            int var3 = var9.kO();
            KeystrokesAnimationConfig var12 = this.bjj().bjc();
            if (var12.animate.getValue() && var3 == this.hq(this.keyBindCode)) {
               if (var12.animationType != net.badlion.clientcommon.mods.render.keystrokes.animations.b.SYNCED) {
                  if (var9.isPressed()) {
                     net.badlion.clientcommon.mods.render.keystrokes.animations.f var17 = var12.timerType.create(var12.duration.getValue());
                     this.Wh.add(new net.badlion.clientcommon.mods.render.keystrokes.animations.d(var17, var12.animation.create(), var12.timingFunction));
                  }
               } else {
                  if (this.ciI == null || this.ciI.isDone()) {
                     this.ciI = new avL(var12.duration.getValue());
                     this.ciH = var12.animation.create();
                  }

                  if (var9.isPressed()) {
                     this.ciI.bju();
                  } else {
                     this.ciI.bjv();
                  }
               }
            }
         }

         if (var1 instanceof eS && this.keyType == net.badlion.a.avo.a.MOUSE && (this.ignoreCancelledClicks.isFalse() || !(var1 instanceof eN))) {
            eS var10 = (eS)var1;
            if (var10.kI() == this.keyBindCode + 100) {
               this.cgI.add(System.currentTimeMillis());
               if (this.showDecimal.booleanValue()) {
                  int var11 = this.cgI.size();
                  if (var11 > 1) {
                     long var13 = this.cgI.get(var11 - 1) - this.cgI.get(0);
                     if (var13 < 1L) {
                        var13 = 1L;
                     }

                     double var6 = 1000.0 / var13 * var11 - 1.0;
                     this.cgK.add(var6);
                  } else if (var11 == 1) {
                     this.cgJ = 1.0;
                  }

                  if (this.cgK.size() > 3) {
                     this.cgK.poll();
                  }

                  double var14 = 0.0;

                  for (double var7 : this.cgK) {
                     var14 += var7;
                  }

                  var14 /= this.cgK.size();
                  this.cgJ = this.cgJ + (var14 - this.cgJ) * 0.25;
                  if (Double.isNaN(this.cgJ) || Double.isInfinite(this.cgJ)) {
                     this.cgJ = 0.0;
                  }

                  this.cgL = this.cgJ;
               }
            }
         }
      }

      super.onEvent(var1);
   }

   @Override
   public boolean apH() {
      return !(this.box instanceof i);
   }

   private void bhF() {
      this.cgK.clear();

      for (int var1 = 0; var1 < 3; var1++) {
         this.cgK.add(1.0);
      }
   }

   public double bhG() {
      if (db.getInstance().fD().isOpen()) {
         return 99.0;
      } else {
         return this.showDecimal.booleanValue() ? Math.floor(this.cgJ * 10.0) / 10.0 : this.cgI.size();
      }
   }

   public String bje() {
      double var1 = this.bhG();
      return this.showDecimal.booleanValue() ? String.valueOf(var1) : String.valueOf((int)var1);
   }

   public void render() {
      if (this.mz() != null) {
         if (db.getInstance().fD().isOpen() && this.ciI != null) {
            this.ciI.bjv();
         }

         KeystrokesAnimationConfig var1 = this.bjj().bjc();
         this.bjf();
         long var2 = System.currentTimeMillis();
         if (db.minecraft.isKeyDown(this.ciD) && db.minecraft.US() == null) {
            this.ciC = var2;
         }

         aCN var5 = null;
         double var6 = this.bjj().biS().doubleValue();
         aCN var8 = this.bjj().biT();
         aCN var9 = this.bjj().biU();
         aCN var4;
         if (this.ciC == -1L || !(var2 - this.ciC <= var6) || var1.animate.getValue()) {
            var4 = this.bjj().biV();
            var5 = var8.isEnabled() ? var8 : null;
         } else if (var6 != 0.0) {
            double var10 = (var2 - this.ciC) / var6;
            if (this.bjj().biW().bqU() == aCN.a.STATIC) {
               var4 = new aCN(net.badlion.clientcommon.util.W.a(this.bjj().biV().Ay(), this.bjj().biW().Ay(), var10));
            } else {
               var4 = this.bjj().biW();
            }

            if (var9.isEnabled()) {
               var5 = new aCN(net.badlion.clientcommon.util.W.c(net.badlion.clientcommon.util.W.a(var8.Ay(), var9.Ay(), var10)));
               if (var5.brc() - var8.brc() != 0) {
                  var5.d(var9.bqU());
               }
            }
         } else {
            var4 = this.bjj().biW();
            var5 = var9.isEnabled() ? var9 : null;
         }

         boolean var23 = !db.jn.Mm()
            || this.bjj().graphicModeSettings.iG().getValue()
            || this.bjk() && this.bjj().biX() == net.badlion.a.ava.b.ARROW_KEYS
            || this.keyType == net.badlion.a.avo.a.SPACEBAR;
         this.fd(var23);
         byte var11 = 0;
         int var12 = this.ayg();
         byte var13 = 0;
         int var14 = this.ayf();
         int var15 = var11 + var12 / 2;
         int var16 = var13 + var14 / 2;
         if (var5 != null && !this.bjj().graphicModeSettings.jj().isEnabled()) {
            this.aUF.c(var11, var13, var12, var14, var5);
         }

         net.badlion.clientcommon.util.aj var17 = this.ccT == gb.TEXT ? this.textModeSettings.jQ() : this.graphicModeSettings.jj();
         String var18 = this.keyName;
         float var19 = this.overrideTextScale.isTrue() ? this.localKeyGraphicModeSettings.js().getValue() : this.graphicModeSettings.js().getValue();
         float var20 = this.graphicModeSettings.js().getValue();
         this.graphicModeSettings.js().setValue(var19);
         if (this.keyType == net.badlion.a.avo.a.SPACEBAR) {
            byte var21 = 42;
            int var22 = this.bjj().biZ().intValue();
            if (this.bjj().graphicModeSettings.jj().isEnabled()) {
               net.badlion.clientcommon.util.aF.glPushMatrix();
               net.badlion.clientcommon.util.aF.glTranslatef(0.0F, -3.0F, 0.0F);
               var21 += 10;
               net.badlion.clientcommon.util.aF.glPushMatrix();
               net.badlion.clientcommon.util.aF.glScalef(1.0F / var19, 1.0F / var19, 1.0F);
               this.a(this.ciF, var21 / 2.0F - 10.0F, 1.0F, "[", var17);
               this.a(this.ciG, var21 - 7, 1.0F, "]", var17);
               net.badlion.clientcommon.util.aF.glPopMatrix();
               if (this.graphicModeSettings.jp().isTrue()) {
                  net.badlion.clientcommon.util.aF.glTranslatef(1.0F, 0.0F, 0.0F);
               }
            }

            if (this.graphicModeSettings.jp().isTrue()) {
               db.iY.a(var15 - var21 / 2 + var22, var16 - var22 / 2 + var22, var15 + var21 / 2 + var22, var16 - var22 / 2 + var22 * 2, var4);
               db.iY.a(var15 - var21 / 2 + var22, var16 - var22 / 2 + var22, var15 + var21 / 2 + var22, var16 - var22 / 2 + var22 * 2, new aCN(-1157627904));
            }

            db.iY.a(var15 - var21 / 2, var16 - var22 / 2, var15 + var21 / 2, var16 - var22 / 2 + var22, var4);
            if (this.bjj().graphicModeSettings.jj().isEnabled()) {
               net.badlion.clientcommon.util.aF.glPopMatrix();
            }
         } else if (this.keyType == net.badlion.a.avo.a.REGULAR) {
            if (this.graphicModeSettings.jj().isEnabled()) {
               int var24 = db.minecraft.getGameSettings().agG().getKeyCode();
               net.badlion.clientcommon.util.aF.glPushMatrix();
               net.badlion.clientcommon.util.aF.glScaled(1.5, 1.5, 1.0);
               net.badlion.clientcommon.util.aF.glTranslatef(-7.0F, -5.0F, 0.0F);
               if (this.ciD == var24) {
                  net.badlion.clientcommon.util.aF.glTranslatef(0.0F, 5.0F, 0.0F);
               }
            }

            if (this.bjk() && this.bjj().biX() == net.badlion.a.ava.b.ARROW_KEYS) {
               this.a(var4, var11, var13, var19);
            } else {
               this.a(this.renderStringId, net.badlion.clientcommon.util.ab.mp(var18), var4);
            }

            if (this.graphicModeSettings.jj().isEnabled()) {
               net.badlion.clientcommon.util.aF.glPopMatrix();
            }
         } else if (this.keyType == net.badlion.a.avo.a.MOUSE) {
            if (this.bjj().graphicModeSettings.jj().isEnabled()) {
               net.badlion.clientcommon.util.aF.glPushMatrix();
               net.badlion.clientcommon.util.aF.glScaled(1.2, 1.2, 1.0);
               net.badlion.clientcommon.util.aF.glTranslatef(-5.0F, 0.0F, 0.0F);
            }

            this.b(this.ccN, var4);
            if (this.bjj().graphicModeSettings.jj().isEnabled()) {
               net.badlion.clientcommon.util.aF.glPopMatrix();
            }
         } else {
            this.a(this.renderStringId, net.badlion.clientcommon.util.ab.mp(var18), var4);
         }

         this.graphicModeSettings.js().setValue(var20);
         this.fe(var23);
      }
   }

   private void bjf() {
      KeystrokesAnimationConfig var1 = this.bjj().bjc();
      Wj.aLJ.setup();
      net.badlion.clientcommon.util.aF.glPushMatrix();
      this.fd(true);
      net.badlion.clientcommon.util.aF.glScalef((float)(1.0 / this.getScaleX()), (float)(1.0 / this.getScaleY()), 1.0F);
      if (this.graphicModeSettings.jo().getValue()) {
         ciA.setup();
         net.badlion.clientcommon.util.aF.glPushMatrix();
         net.badlion.clientcommon.util.aF.glTranslatef(0.0F, 0.0F, 1.0F);
         gI.a(0.0F, 0.0F, this.box.getWidth(), this.box.getHeight(), aCN.afV);
         net.badlion.clientcommon.util.aF.glPopMatrix();
         ciB.setup();
         float var2 = Math.min(8.0F, Math.min(this.box.getWidth(), this.box.getHeight()) * 0.4F);
         if (db.getInstance().fr().is1_17AndUp()) {
            var2 *= 1.4F;
         }

         gI.b(0.0F, 0.0F, this.box.getWidth(), this.box.getHeight(), var2, aCN.afV);
         ciB.clear();
         ciA.clear();
      }

      Iterator var4 = this.Wh.iterator();

      while (var4.hasNext()) {
         net.badlion.clientcommon.mods.render.keystrokes.animations.d var3 = (net.badlion.clientcommon.mods.render.keystrokes.animations.d)var4.next();
         if (var3.bjr().isDone()) {
            var4.remove();
         } else {
            var3.a(this, this.dy(var3.bjr().bjt()));
         }
      }

      if (var1.animationType == net.badlion.clientcommon.mods.render.keystrokes.animations.b.SYNCED && this.ciI != null && this.ciH != null) {
         float var5 = XG.v(this.ciI.bjs(), 0.0F, 1.0F);
         if (var5 != 0.0F) {
            this.ciH.a(this, var5, this.dy(this.ciI.bjt()));
         }
      }

      this.fe(true);
      net.badlion.clientcommon.util.aF.glPopMatrix();
      Wj.aLJ.clear();
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
   }

   private void a(String var1, int var2, int var3, aCN var4, double var5, int var7) {
      double var8 = this.ayf();
      double var10 = this.ayg();
      double var12 = 0.8;
      var2 = (int)(var2 / var5);
      var3 = (int)(var3 / var5);
      if (this.bjj().graphicModeSettings.iG().getValue()) {
         double var14 = db.badlionFontRenderer.a(var1, 12.0F, net.badlion.clientcommon.util.h.a.TITLE, true);
         double var16 = Math.min(1.0, 1.0 * var10 * var12 / var14);
         float var18 = (float)(var8 / var5 - 12.0 * var16) / 2.0F;
         float var19 = (float)(var10 / var5 - var14 * var16) / 2.0F;
         db.iW.aes();
         db.iW.y(var5, var5, var5);
         db.iW.s(var19, var18, 0.0F);
         db.iW.y(var16, var16, 1.0);
         db.badlionFontRenderer.a((int)(var2 / var16), (int)(var3 / var16), var1, 12.0F, net.badlion.clientcommon.util.h.a.TITLE, var4);
         db.iW.aet();
      } else {
         boolean var25 = this.bjj().graphicModeSettings.jp().getValue();
         double var15 = db.minecraft.UO().cq(var1);
         var15 -= var15 / var1.length() * 0.23;
         float var17 = (float)Math.min(1.0, 1.0 * var10 * var12 / var15);
         float var27 = (float)(var8 / var5 - var8 / 2.0 * var17) / 2.0F;
         float var28 = (float)(var10 / var5 - var15 * var17) / 2.0F;
         boolean var20 = db.jn.Mm();
         net.badlion.clientcommon.util.aF.glPushMatrix(!var20);
         net.badlion.clientcommon.util.aF.glScaled(var5, var5, var5, !var20);
         net.badlion.clientcommon.util.aF.glTranslatef(var28, var27, 0.0F, !var20);
         net.badlion.clientcommon.util.aF.glScaled(var17, var17, 1.0, !var20);
         if (var20) {
            String var21 = this.keyName + "_" + var7;
            MutableInt var22 = this.bjj().bja().get(var21);
            if (var22 == null) {
               this.bjj().bja().put(var21, var22 = new MutableInt(-1));
            }

            db.jn.a(var22, var1, (int)(var2 / var17), (int)(var3 / var17), var4, var25);
         } else {
            db.minecraft.UO().a(var1, (int)(var2 / var17), (int)(var3 / var17), var4, var25, false);
         }

         net.badlion.clientcommon.util.aF.glPopMatrix(!var20);
      }
   }

   private void b(boolean var1, aCN var2) {
      String var3 = this.keyName;
      String var4 = this.bje() + " CPS";
      if (this.cpsMode == net.badlion.a.ava.a.SMALL) {
         this.a(
            2,
            new net.badlion.clientcommon.util.cq[]{
               new net.badlion.clientcommon.util.cq(this.renderStringId, net.badlion.clientcommon.util.ab.mp(var3), 1.0F, var2),
               new net.badlion.clientcommon.util.cq(this.ciE, net.badlion.clientcommon.util.ab.mp(var4), 0.625F, var2)
            }
         );
      } else {
         var3 = this.cpsMode == net.badlion.a.ava.a.LARGE && this.bjh() ? var4 : var3;
         this.a(this.renderStringId, net.badlion.clientcommon.util.ab.mp(var3), var2);
      }
   }

   private void a(aCN var1, int var2, int var3, float var4) {
      int var5 = db.minecraft.getGameSettings().agG().getKeyCode();
      int var6 = db.minecraft.getGameSettings().agH().getKeyCode();
      int var7 = db.minecraft.getGameSettings().agI().getKeyCode();
      int var8 = db.minecraft.getGameSettings().agJ().getKeyCode();
      int var9 = var1.brc();
      int var10 = (int)(8.0F * var4);
      int var11 = (int)((this.ayg() - var10) / 2.0F);
      db.iW
         .color(
            net.badlion.clientcommon.util.W.getRed(var9) / 255.0F,
            net.badlion.clientcommon.util.W.getGreen(var9) / 255.0F,
            net.badlion.clientcommon.util.W.getBlue(var9) / 255.0F,
            net.badlion.clientcommon.util.W.getAlpha(var9) / 255.0F
         );
      db.iW.aen();
      db.ja.a(4, Wf.a.POSITION);
      if (this.ciD == var5) {
         db.ja.A(var2 + var11, var3 + var11 + var10, 0.0).endVertex();
         db.ja.A(var2 + var11 + var10, var3 + var11 + var10, 0.0).endVertex();
         db.ja.A(var2 + (int)(this.ayg() / 2.0F), var3 + var11, 0.0).endVertex();
      } else if (this.ciD == var6) {
         db.ja.A(var2 + var11, var3 + (int)(this.ayg() / 2.0F), 0.0).endVertex();
         db.ja.A(var2 + var11 + var10, var3 + var11 + var10, 0.0).endVertex();
         db.ja.A(var2 + var11 + var10, var3 + var11, 0.0).endVertex();
      } else if (this.ciD == var7) {
         db.ja.A(var2 + var11, var3 + var11, 0.0).endVertex();
         db.ja.A(var2 + (int)(this.ayg() / 2.0F), var3 + var11 + var10, 0.0).endVertex();
         db.ja.A(var2 + var11 + var10, var3 + var11, 0.0).endVertex();
      } else if (this.ciD == var8) {
         db.ja.A(var2 + var11, var3 + var11, 0.0).endVertex();
         db.ja.A(var2 + var11, var3 + var11 + var10, 0.0).endVertex();
         db.ja.A(var2 + var11 + var10, var3 + (int)(this.ayg() / 2.0F), 0.0).endVertex();
      }

      db.ja.RH();
      db.iW.aem();
   }

   public void bjg() {
      Yl var1 = this.getActiveModProfile();
      var1.forceRemove(this);
      var1.unregisterBox(this.box);
      var1.removeBox(this.box);
   }

   private boolean bjh() {
      return this.showDecimal.booleanValue() ? this.cgJ > 0.0 : this.cgI.size() > 0;
   }

   private double bji() {
      if (this.keyType != net.badlion.a.avo.a.MOUSE) {
         return 1.0;
      } else {
         return this.cpsMode == net.badlion.a.ava.a.SMALL ? 0.85 : (this.cpsMode == net.badlion.a.ava.a.LARGE && this.bjh() ? 0.65 : 1.0);
      }
   }

   public static String getKeyName(int var0) {
      int var2 = 70;
      if (db.getInstance().fr().is1_14AndUp()) {
         var2 = XC.dR(var2);
      }

      String var1;
      if (var0 == db.minecraft.getGameSettings().agL().getKeyCode()) {
         var1 = "SNEAK";
      } else if (var0 == 283) {
         var1 = "PRT SC";
      } else if (var0 == var2) {
         var1 = "SCR LK";
      } else if (var0 < 0) {
         switch (var0) {
            case -100:
               var1 = "LMB";
               break;
            case -99:
               var1 = "RMB";
               break;
            case -98:
               var1 = "MMB";
               break;
            default:
               var1 = "MB" + (var0 - -101);
         }
      } else {
         var1 = db.minecraft.getKeyName(var0).toUpperCase(Locale.ROOT);
      }

      return var1;
   }

   private net.badlion.a.ava bjj() {
      return db.getInstance().getWrapper().getActiveModProfile().getKeyStroke();
   }

   @Override
   public String getDisplayName() {
      return this.keyName;
   }

   @Override
   public void setName(String var1) {
      this.keyName = var1;
      this.bfD();
   }

   @Override
   public boolean aqJ() {
      return this.subMenuOpen;
   }

   @Override
   public void eH(boolean var1) {
      this.subMenuOpen = var1;
   }

   @Override
   public boolean aqK() {
      return this.confirmingDeletion;
   }

   @Override
   public void eI(boolean var1) {
      this.confirmingDeletion = var1;
   }

   @Override
   public boolean isEnabled() {
      return super.isEnabled() && db.getInstance().getWrapper().getActiveModProfile().getKeyStroke().isEnabled();
   }

   @Override
   public String apv() {
      return this.keyName;
   }

   @Override
   public String aqI() {
      return this.keyName;
   }

   private boolean bjk() {
      int var1 = db.minecraft.getGameSettings().agG().getKeyCode();
      int var2 = db.minecraft.getGameSettings().agH().getKeyCode();
      int var3 = db.minecraft.getGameSettings().agI().getKeyCode();
      int var4 = db.minecraft.getGameSettings().agJ().getKeyCode();
      return (this.hp(this.ciD) || this.ciD == var1 || this.ciD == var2 || this.ciD == var3 || this.ciD == var4) && this.keyType == net.badlion.a.avo.a.REGULAR;
   }

   private boolean hp(int var1) {
      return var1 == db.jG.j(Xv.a.KEY_UP) || var1 == db.jG.j(Xv.a.KEY_LEFT) || var1 == db.jG.j(Xv.a.KEY_DOWN) || var1 == db.jG.j(Xv.a.KEY_RIGHT);
   }

   public int bjl() {
      return this.keyBindCode;
   }

   public net.badlion.a.avo.a bjm() {
      return this.keyType;
   }

   public void a(net.badlion.a.avo.a var1) {
      this.keyType = var1;
   }

   public net.badlion.a.ava.a bjn() {
      return this.cpsMode;
   }

   public void b(net.badlion.a.ava.a var1) {
      this.cpsMode = var1;
   }

   public net.badlion.clientcommon.util.az bgb() {
      return this.showDecimal;
   }

   public MutableBoolean bjo() {
      return this.overrideTextScale;
   }

   public MutableBoolean bjp() {
      return this.ignoreCancelledClicks;
   }

   @Override
   public f aDS() {
      if (this.keyType == null) {
         this.keyType = net.badlion.a.ava.ho(this.bjl());
      }

      return this.keyType.defaultBox;
   }

   public int bjq() {
      return this.ciD;
   }

   public int hq(int var1) {
      return db.getInstance().fr().is1_14AndUp() ? var1 : XC.dS(var1);
   }

   public int hr(int var1) {
      return db.getInstance().fr().is1_14AndUp() ? var1 : XC.dR(var1);
   }

   @Override
   public Ys getParentMod() {
      return db.getInstance().getWrapper().getActiveModProfile().getKeyStroke();
   }

   private aCN dy(float var1) {
      KeystrokesAnimationConfig var2 = this.bjj().bjc();
      if (var2.animateColor.getValue()) {
         return var1 < 1.0F
            ? this.ciJ.a(var2.startColor, var2.centerColor, XG.v(var1, 0.0F, 1.0F))
            : this.ciJ.a(var2.centerColor, var2.endColor, XG.v(var1 - 1.0F, 0.0F, 1.0F));
      } else {
         return var2.color;
      }
   }

   public static enum a {
      REGULAR(40, 40),
      MOUSE(62, 40),
      SPACEBAR(130, 30),
      SHIFT(130, 30),
      CTRL(130, 30),
      THREE(60, 40),
      FOUR(70, 40),
      FIVE(80, 40),
      SIX(90, 40),
      SPECIAL(130, 30);

      public f defaultBox;
      public int sizeX;
      public int sizeY;

      private a(int var3, int var4) {
         this.defaultBox = new net.badlion.a.b(l.MIDDLE_CENTER, 0.5F, 0.5F, var3, var4, 1920, 1080);
         this.sizeX = var3;
         this.sizeY = var4;
      }
   }
}
