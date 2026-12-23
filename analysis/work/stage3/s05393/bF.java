package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.Ah;
import net.badlion.a.FF;
import net.badlion.a.FH;
import net.badlion.a.Fs;
import net.badlion.a.JC;
import net.badlion.a.Ky;
import net.badlion.a.LC;
import net.badlion.a.MO;
import net.badlion.a.MT;
import net.badlion.a.Vg;
import net.badlion.a.WJ;
import net.badlion.a.Xl;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Yl;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.Zl;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.aiJ;
import net.badlion.a.aue;
import net.badlion.a.dO;
import net.badlion.a.eh;
import net.badlion.a.fC;
import net.badlion.a.gD;
import net.badlion.a.gE;
import net.badlion.a.gb;
import net.badlion.a.gc;
import net.badlion.a.gp;
import net.badlion.a.gr;
import net.badlion.a.gy;
import net.badlion.a.nd;
import net.badlion.a.zV;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public abstract class bF extends Ys implements aiJ {
   private static final Logger LOGGER = LogManager.getLogger(bF.class);
   private static final List<gb> ccJ = Collections.singletonList(gb.GRAPHICS);
   private static final Xl ccK = net.badlion.clientcommon.util.ab.mp("[");
   private static final Xl ccL = net.badlion.clientcommon.util.ab.mp("]");
   @aBP
   @Deprecated
   protected gr centerBox = null;
   @aBP
   @Deprecated
   protected gr topLeftBox = null;
   @aBP
   @Deprecated
   protected gr bottomRightBox = null;
   @aBP
   @Deprecated
   private gD snapping = new gD();
   protected transient boolean ccM = true;
   protected transient boolean ccN = false;
   protected transient int ccO = -1;
   protected transient int ccP = -1;
   protected transient float ccQ = -1.0F;
   protected transient float ccR = -1.0F;
   protected transient float ccS = -1.0F;
   protected transient gb ccT = null;
   private transient List<gb> ccU = ccJ;
   @aBP
   protected gb selectedRenderMode = null;
   @aBP
   protected dO graphicModeSettings = new dO();
   @aBP
   protected aue customModText = new aue();
   @aBP
   protected eh textModeSettings = new eh();
   @aBP
   protected aY horizontalAlignment = null;
   @aBP
   protected dq verticalAlignment = null;
   protected transient net.badlion.a.f ccV = new net.badlion.a.b(net.badlion.a.l.MIDDLE_CENTER, 0.5F, 0.5F, 0.0F, 0.0F, 1920, 1080);
   protected transient boolean ccW = false;
   protected transient boolean ccX = false;
   protected transient boolean ccY = false;
   protected transient boolean ccZ = false;
   protected transient boolean cda = true;
   protected transient boolean cdb = false;
   protected transient Map<MutableInt, Pair<MutableInt, MutableInt>> cdc = new HashMap<>();
   protected transient net.badlion.a.f defaultBox;
   protected transient net.badlion.a.f box;
   private transient String boxId;

   public bF(String var1, String var2, boolean var3, Yv... var4) {
      this(var1, var2, null, var3, var4);
   }

   public bF(String var1, String var2, String var3, boolean var4, Yv... var5) {
      super(var1, var2, var4, var5);
      this.boxId = var3;
   }

   public void h(net.badlion.a.f var1) {
      this.defaultBox = var1;
   }

   protected void bC(int var1, int var2) {
      byte var3 = 2;
      byte var4 = 5;
      int var5 = 9 * var3 * var2 + var4 * var2;
      this.ccV = new net.badlion.a.b(net.badlion.a.l.MIDDLE_CENTER, 0.5F, 0.5F, var1, var5, 1920, 1080);
   }

   @Override
   public net.badlion.a.f aDS() {
      return this.ccT == gb.TEXT ? this.ccV : this.defaultBox;
   }

   public boolean apH() {
      return this.ccM;
   }

   public void bfr() {
      this.ccM = false;
      if (this.box != null) {
         net.badlion.a.db.getInstance().getActiveModProfile().unregisterBox(this.box);
      }
   }

   @Override
   public void init() {
      Yl var1 = net.badlion.a.db.getInstance().getActiveModProfile();
      net.badlion.a.f var2 = var1.getBoxForName(this.getBoxId());
      if (var2 != null) {
         this.box = var2;
      } else if (this.isEnabled() && this.defaultBox != null) {
         this.bdq();
      }

      this.registerEvent(net.badlion.clientcommon.event.a.MOTION_UPDATE);
      this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
      super.init();
      eh var3 = var1.getTextModeSettings();
      dO var4 = var1.getGraphicModeSettings();
      this.textModeSettings.jl().ao(var3.jl());
      this.textModeSettings.jm().ao(var3.jm());
      this.textModeSettings.jn().ao(var3.jn());
      this.textModeSettings.jJ().P(var3.jJ());
      this.textModeSettings.jj().P(var3.jj());
      this.textModeSettings.jK().P(var3.jK());
      this.textModeSettings.jL().P(var3.jL());
      this.textModeSettings.jM().P(var3.jM());
      this.textModeSettings.jN().P(var3.jN());
      this.textModeSettings.jO().a(var3.jO());
      this.textModeSettings.jQ().P(var3.jQ());
      this.graphicModeSettings.jg().P(var4.jg());
      this.graphicModeSettings.jh().P(var4.jh());
      this.graphicModeSettings.ji().P(var4.ji());
      this.graphicModeSettings.jj().P(var4.jj());
      this.graphicModeSettings.jk().ao(var4.jk());
      this.graphicModeSettings.jl().ao(var4.jl());
      this.graphicModeSettings.jm().ao(var4.jm());
      this.graphicModeSettings.jn().ao(var4.jn());
      this.graphicModeSettings.jr().ao(var4.jr());
      this.graphicModeSettings.jo().ao(var4.jo());
      this.aSw();
   }

   @Override
   public void setEnabled(boolean var1) {
      super.setEnabled(var1);
      if (this.box == null) {
         this.bdq();
      }

      if (this.box != null) {
         if (!this.isCurrentlyEnabled()) {
            if (this.box instanceof net.badlion.a.i) {
               gy.a((net.badlion.a.i)this.box);
            }

            net.badlion.a.db.getInstance().getActiveModProfile().unregisterBox(this.box);
         } else if (this.apH() && !(this.box instanceof net.badlion.a.i)) {
            net.badlion.a.db.getInstance().getActiveModProfile().registerBox(this.box);
         }
      }
   }

   public int getX() {
      return this.box != null ? (int)this.box.getX() : 0;
   }

   public int getY() {
      return this.box != null ? (int)this.box.getY() : 0;
   }

   public float du(float var1) {
      return bV.a(var1, this);
   }

   public float dv(float var1) {
      return bV.b(var1, this);
   }

   public void a(aY var1) {
      this.horizontalAlignment = var1;
   }

   public void a(dq var1) {
      this.verticalAlignment = var1;
   }

   public aY bfs() {
      return this.horizontalAlignment;
   }

   public dq bft() {
      return this.verticalAlignment;
   }

   public int getWidth() {
      return this.box != null ? (int)this.box.getWidth() : 1;
   }

   public int getHeight() {
      return this.box != null ? (int)this.box.getHeight() : 1;
   }

   public double getScaleX() {
      return bV.a(this);
   }

   public double getScaleY() {
      return bV.b(this);
   }

   @Deprecated
   public double gW(int var1) {
      return this.topLeftBox.e(var1 / 32.0);
   }

   @Deprecated
   public double gX(int var1) {
      return this.topLeftBox.f(var1 / 32.0);
   }

   @Deprecated
   public double gY(int var1) {
      return this.bottomRightBox.e(var1 / 32.0) - this.topLeftBox.e(var1 / 32.0);
   }

   @Deprecated
   public double gZ(int var1) {
      return this.bottomRightBox.f(var1 / 32.0) - this.topLeftBox.f(var1 / 32.0);
   }

   @Deprecated
   public gr bfu() {
      return this.topLeftBox;
   }

   @Deprecated
   public gr bfv() {
      return this.bottomRightBox;
   }

   @Deprecated
   public gD bfw() {
      return this.snapping;
   }

   @Override
   public void reset() {
      Yl var1 = net.badlion.a.db.getInstance().getActiveModProfile();
      this.textModeSettings = var1.getTextModeSettings().jR();
      this.graphicModeSettings = var1.getGraphicModeSettings().ju();
      this.horizontalAlignment = null;
      this.verticalAlignment = null;
      this.selectedRenderMode = null;
      this.aSw();
      if (this.box != null && this.apH()) {
         if (this.box instanceof net.badlion.a.i && ((net.badlion.a.i)this.box).getParent().isEditable()) {
            gy.a((net.badlion.a.i)this.box);
         }

         var1.unregisterBox(this.box);
         var1.removeBox(this.box);
         this.box = null;
      }

      if (this.defaultBox != null) {
         this.bdq();
         if (this.isEnabled() && this.apH()) {
            var1.registerBox(this.box);
         }
      }

      super.reset();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC) {
         this.textModeSettings.jJ().awq();
         this.textModeSettings.jj().awq();
         this.textModeSettings.jQ().awq();
         this.textModeSettings.jK().awq();
         this.textModeSettings.jN().awq();
         this.textModeSettings.jM().awq();
         this.textModeSettings.jL().awq();
         this.graphicModeSettings.jg().awq();
         this.graphicModeSettings.jh().awq();
         this.graphicModeSettings.ji().awq();
         this.graphicModeSettings.jj().awq();
         if (!this.ccU.isEmpty()) {
            this.aSw();
            this.eF(((fC)var1).lw());
         }
      }

      super.onEvent(var1);
   }

   public void aDY() {
      this.fd(true);
   }

   public void fd(boolean var1) {
      if (this.mz() instanceof net.badlion.a.d) {
         throw new IllegalStateException("ComputedBox must be given a width and height when rendered!");
      } else {
         this.c(this.ayg(), this.ayf(), var1);
      }
   }

   public void bn(int var1, int var2) {
      this.c(var1, var2, true);
   }

   public void c(float var1, float var2, boolean var3) {
      bV.a(var1, var2, var3, this);
   }

   private void h(int var1, int var2, boolean var3) {
      net.badlion.clientcommon.util.aF.glPushMatrix(var3);
      if (this.ccN) {
         net.badlion.clientcommon.util.aF.glTranslatef(this.ccO, this.ccP, 0.0F, var3);
         net.badlion.clientcommon.util.aF.glScaled(2.0, 2.0, 1.0, var3);
      } else {
         float var4 = net.badlion.clientcommon.util.cb.bCT();
         net.badlion.clientcommon.util.aF.glScaled(1.0 / var4, 1.0 / var4, 1.0, var3);
         double var5 = this.getScaleY();
         net.badlion.clientcommon.util.aF.glTranslatef(this.du((int)Math.round(var1 * var5)), this.dv((int)Math.round(var2 * var5)), 0.0F, var3);
         net.badlion.clientcommon.util.aF.glScaled(var5, var5, 1.0, var3);
      }
   }

   public void aDZ() {
      this.fe(true);
   }

   public void fe(boolean var1) {
      net.badlion.clientcommon.util.aF.glPopMatrix(var1);
   }

   @Override
   public net.badlion.a.f mz() {
      if (this.box == null) {
         this.bdq();
      }

      return this.box;
   }

   @Override
   public void g(net.badlion.a.f var1) {
      this.box = var1;
   }

   public int ayg() {
      net.badlion.a.f var1 = this.aDS();
      return var1 != null ? (int)var1.getWidth() : 0;
   }

   public float bfx() {
      net.badlion.a.f var1 = this.aDS();
      return var1 != null ? var1.getWidth() : 0.0F;
   }

   public int ayf() {
      net.badlion.a.f var1 = this.aDS();
      return var1 != null ? (int)var1.getHeight() : 0;
   }

   public float bfy() {
      net.badlion.a.f var1 = this.aDS();
      return var1 != null ? var1.getHeight() : 0.0F;
   }

   protected void a(gb... var1) {
      this.ccU = Arrays.asList(var1);
   }

   protected void eF(boolean var1) {
   }

   protected void a(boolean var1, gp... var2) {
      this.a(var1, true, var2);
   }

   protected void a(boolean var1, boolean var2, gp... var3) {
      boolean var4 = this.textModeSettings.jp().isTrue();
      boolean var5 = this.textModeSettings.iG().isTrue();
      boolean var6 = var5 || var1 || !net.badlion.a.db.jn.Mm();
      if (var6) {
         net.badlion.a.db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      }

      byte var7 = 2;
      byte var8 = 5;
      int var9 = 0;
      int var10 = 0;

      for (gp var14 : var3) {
         float var15 = 2.0F * (float)this.getScaleY();
         int var16 = var5 ? 11 : net.badlion.a.db.minecraft.UO().abU();
         int var17 = this.textModeSettings.jO().getValue().render(var14.getPrefix(), var14.getValue(), this.textModeSettings, new bG(this, var5, var16, var15));
         var9 = var2 ? Math.max(var9, var17 * var7) : var9 + var17 * var7;
         var10 = (var2 ? var10 + var16 * var7 : var16 * var7) + var8;
      }

      this.h(var9, var10, var6);
      net.badlion.clientcommon.util.aF.glScaled(var7, var7, 1.0, var6);
      int var24 = 1 - this.mz().getQuadrant().getXMultiplier();
      boolean var25 = this.textModeSettings.jj().isEnabled();
      if (!var25) {
         net.badlion.clientcommon.util.aF.glTranslatef(var5 ? -3.0F : -1.5F, 0.0F, 0.0F, var6);
      }

      if (this.bfE()) {
         float var26 = var5 ? 2.5F : 5.0F;
         if (!var5 && !var25) {
            var26 /= 2.0F;
         }

         if (this.mz().getQuadrant().isLeftSide()) {
            net.badlion.clientcommon.util.aF.glTranslatef(var26, 0.0F, 0.0F, var6);
         } else if (this.mz().getQuadrant().isRightSide()) {
            net.badlion.clientcommon.util.aF.glTranslatef(-var26, 0.0F, 0.0F, var6);
         }
      }

      net.badlion.clientcommon.util.aj var27 = this.ccT == gb.TEXT ? this.textModeSettings.jQ() : this.graphicModeSettings.jj();
      boolean var28 = false;

      for (gp var18 : var3) {
         MutableInt[] var19 = var18.my();
         int[] var20 = new int[]{0};
         int var21 = this.textModeSettings
            .jO()
            .getValue()
            .render(var18.getPrefix(), var18.getValue(), this.textModeSettings, new bN(this, var5, var24, var4, var6, var19, var20));
         if (this.bfE()) {
            float var22 = !var25 && var5 ? -1.0F : 0.0F;
            if (var5) {
               float var23 = 2.0F * (float)this.getScaleY();
               net.badlion.clientcommon.util.aF.glPushMatrix();
               net.badlion.clientcommon.util.aF.glScalef(1.0F / var23, 1.0F / var23, 1.0F);
               net.badlion.a.db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, (var24 - 3 + var22) * var23, 0.0F, 11.0F * var23, ccK, var27, var4);
               net.badlion.a.db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, (var24 + var21 + 1) * var23, 0.0F, 11.0F * var23, ccL, var27, var4);
               net.badlion.clientcommon.util.aF.glPopMatrix();
            } else if (!var6) {
               Pair var32 = this.b(var19[0]);
               net.badlion.a.db.jn.a((MutableInt)var32.getA(), ccK, (int)(var24 - 4 + var22), 2, var27, var4);
               net.badlion.a.db.jn.a((MutableInt)var32.getB(), ccL, var24 + var21, 2, var27, var4);
            } else {
               net.badlion.a.db.minecraft.UO().a("[", (int)(var24 - 4 + var22), 2, var27, var4, false);
               net.badlion.a.db.minecraft.UO().a("]", var24 + var21, 2, var27, var4, false);
            }
         }

         net.badlion.clientcommon.util.aF.glTranslatef(var2 ? 0.0F : 10 + var21, var2 ? 12.0F : 0.0F, 0.0F, var6);
      }

      this.fe(var6);
      if (var6) {
         net.badlion.a.db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   protected void a(MutableInt var1, int var2, int var3, Xl var4, aCN var5) {
      this.a(var2, var3, this.getWidth(), this.getHeight(), new net.badlion.clientcommon.util.cq(var1, var4, var5));
   }

   protected void a(MutableInt var1, int var2, int var3, Xl var4) {
      this.a(var2, var3, this.getWidth(), this.getHeight(), new net.badlion.clientcommon.util.cq(var1, var4));
   }

   protected void a(MutableInt var1, Xl var2) {
      this.a(new net.badlion.clientcommon.util.cq(var1, var2));
   }

   protected void a(MutableInt var1, Xl var2, aCN var3) {
      this.a(new net.badlion.clientcommon.util.cq(var1, var2, 1.0F, var3));
   }

   protected void l(Object... var1) {
      int var2 = 0;

      for (Object var6 : var1) {
         if (var6 instanceof net.badlion.clientcommon.util.cq) {
            var2++;
         } else if (var6 instanceof Collection) {
            var2 += ((Collection)var6).size();
         } else if (var6 instanceof net.badlion.clientcommon.util.cq[]) {
            var2 += ((net.badlion.clientcommon.util.cq[])var6).length;
         }
      }

      net.badlion.clientcommon.util.cq[] var14 = new net.badlion.clientcommon.util.cq[var2];
      int var15 = 0;

      for (Object var8 : var1) {
         if (var8 instanceof net.badlion.clientcommon.util.cq) {
            var14[var15++] = (net.badlion.clientcommon.util.cq)var8;
         } else if (var8 instanceof Collection) {
            for (net.badlion.clientcommon.util.cq var20 : (Collection)var8) {
               var14[var15++] = var20;
            }
         } else if (var8 instanceof net.badlion.clientcommon.util.cq[]) {
            net.badlion.clientcommon.util.cq[] var9 = (net.badlion.clientcommon.util.cq[])var8;

            for (net.badlion.clientcommon.util.cq var13 : var9) {
               var14[var15++] = var13;
            }
         }
      }

      this.a(var14);
   }

   protected void a(net.badlion.clientcommon.util.cq... var1) {
      this.a(0, var1);
   }

   protected void a(int var1, net.badlion.clientcommon.util.cq... var2) {
      this.a(0, var1, var2);
   }

   protected void a(int var1, int var2, net.badlion.clientcommon.util.cq... var3) {
      this.a(var1, var2, this.getGraphicModeSettings().iG().booleanValue(), var3);
   }

   protected void a(int var1, int var2, boolean var3, net.badlion.clientcommon.util.cq... var4) {
      this.a(var1, var2, this.getWidth(), this.getHeight(), var3, this.getGraphicModeSettings().jp().booleanValue(), var4);
   }

   protected void a(int var1, int var2, boolean var3, boolean var4, net.badlion.clientcommon.util.cq... var5) {
      this.a(var1, var2, this.getWidth(), this.getHeight(), var3, var4, var5);
   }

   protected void a(int var1, int var2, int var3, int var4, net.badlion.clientcommon.util.cq... var5) {
      dO var6 = this.getGraphicModeSettings();
      this.a(var1, var2, var3, var4, var6.iG().booleanValue(), var6.jp().booleanValue(), var5);
   }

   protected void a(int var1, int var2, int var3, int var4, boolean var5, boolean var6, net.badlion.clientcommon.util.cq... var7) {
      boolean var8 = var5 || !net.badlion.a.db.jn.Mm();
      this.gq(var8);
      float var32 = 0.0F;
      float var10 = 0.0F;

      for (net.badlion.clientcommon.util.cq var14 : var7) {
         float var15 = this.getGraphicModeSettings().js().getValue() * 2.0F * (float)this.getScaleY() * var14.getSize();
         float var16;
         if (!var5) {
            var16 = net.badlion.a.db.minecraft.UO().abU();
         } else {
            var16 = var15 * 11.0F;
         }

         var10 += var16;
      }

      if (!var5) {
         var10 += var7.length - 1;
      } else {
         var10 = (float)(var10 + (var7.length - 1) * this.getScaleY());
      }

      float var34 = var10 / 2.0F;
      net.badlion.clientcommon.util.aj var35 = this.ccT == gb.TEXT ? this.textModeSettings.jQ() : this.graphicModeSettings.jj();

      for (net.badlion.clientcommon.util.cq var39 : var7) {
         Xl var17 = var39.bDj();
         Object var18 = var39.getColor();
         if (var18 == null) {
            var18 = this.getGraphicModeSettings().ji();
         }

         if (((aCN)var18).isEnabled()) {
            net.badlion.clientcommon.util.aF.glPushMatrix(var8);
            double var19 = this.getScaleY();
            float var21 = this.getGraphicModeSettings().js().getValue() * 2.0F * (float)var19 * var39.getSize();
            float var22;
            float var23;
            if (!var5) {
               var22 = net.badlion.a.db.minecraft.UO().abU();
               var23 = net.badlion.a.db.minecraft.UO().g(var17);
            } else {
               var22 = var21 * 11.0F;
               var23 = net.badlion.a.db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, var22, var17);
            }

            float var24 = var3 / 2.0F;
            float var25 = var4 / 2.0F;
            float var26 = var23 / 2.0F;
            int var27 = var1;
            if ((this.ccT == gb.TEXT || !this.graphicModeSettings.jg().isEnabled() && !this.graphicModeSettings.jh().isEnabled()) && !this.cdb) {
               net.badlion.clientcommon.util.aF.glTranslatef(0.0F, var25, 0.0F, var8);
               float var28 = var5 ? 1.0F / var21 : 1.0F;
               float var29 = var5 ? 4.0F : 0.0F;
               net.badlion.a.f var31 = this.mz();
               net.badlion.a.l var30;
               if (var31 == null) {
                  var30 = net.badlion.a.l.TOP_LEFT;
               } else {
                  var30 = var31.getQuadrant();
               }

               if (var30.isCenter()) {
                  net.badlion.clientcommon.util.aF.glTranslatef(var24, 0.0F, 0.0F, var8);
               } else if (var30.isLeftSide()) {
                  var27 = (int)(var1 + ((var26 + 5.0F) * var28 + var29));
               } else if (var30.isRightSide()) {
                  var27 = (int)(var1 + ((var3 / (var5 ? 1.0F : var21) - var23 / 2.0F - (var5 ? 0 : 5)) * var28 - var29));
               }

               if (var30.isBottomSide()) {
                  var2 = (int)(var2 + (var5 ? 1.5F : 3.0F));
               } else if (var30.isTopSide()) {
                  var2 = (int)(var2 - (var5 ? 1.5F : 3.0F));
               }
            } else {
               net.badlion.clientcommon.util.aF.glTranslatef(var24, var25, 0.0F, var8);
            }

            if (!var5) {
               net.badlion.clientcommon.util.aF.glTranslatef(var21 / 2.0F, var21 / 2.0F, 0.0F, var8);
               net.badlion.clientcommon.util.aF.glScaled(var21, var21, 1.0, var8);
               net.badlion.clientcommon.util.aF.glTranslatef((int)(-var26), var32 - (int)var34, 0.0F, var8);
               if (net.badlion.a.db.jn.Mm()) {
                  MutableInt var40 = var39.bDi();
                  if (this.bfE() && var40.getValue() != -1 && var35.isEnabled()) {
                     Pair var42 = this.b(var40);
                     net.badlion.a.db.jn.a((MutableInt)var42.getA(), ccK, var27 - 4, var2, var35, var6);
                     net.badlion.a.db.jn.a((MutableInt)var42.getB(), ccL, (int)(var27 + var23), var2, var35, var6);
                  }

                  net.badlion.a.db.jn.a(var40, var17, var27, var2, (aCN)var18, var6);
               } else {
                  if (this.bfE() && var35.isEnabled()) {
                     net.badlion.a.db.minecraft.UO().a("[", var27 - 4, var2, var35, var6, false);
                     net.badlion.a.db.minecraft.UO().a("]", (int)(var27 + var23), var2, var35, var6, false);
                  }

                  net.badlion.a.db.minecraft.UO().a(var17, var27, var2, (aCN)var18, var6);
               }
            } else {
               net.badlion.clientcommon.util.aF.glTranslatef(-var26, var32 - var34, 0.0F);
               boolean var41 = this.bfF();
               float var43 = var22;
               if (var41) {
                  var22 = 240.0F;
                  var23 = net.badlion.a.db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, var22, var17);
                  float var44 = var21 * 11.0F / var22;
                  var21 = var21 / var43 * var22;
                  net.badlion.clientcommon.util.aF.glPushMatrix();
                  net.badlion.clientcommon.util.aF.glScalef(var44, var44, 1.0F);
               }

               if (this.bfE()) {
                  net.badlion.a.db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, (var27 - 4) * var21, var2 * var21 - var21, var22, "[", var35, var6);
                  net.badlion.a.db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, var27 * var21 + var23, var2 * var21 - var21, var22, "]", var35, var6);
               }

               net.badlion.a.db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, var27 * var21, var2 * var21 - var21, var22, var17, (aCN)var18, var6);
               if (var41) {
                  net.badlion.clientcommon.util.aF.glPopMatrix();
               }

               var22 = var43;
            }

            net.badlion.clientcommon.util.aF.glPopMatrix(var8);
            var32 += var22 * var39.getSize();
            if (!var5) {
               var32++;
            } else {
               var32 = (float)(var32 + 1.0 * this.getScaleY());
            }
         }
      }

      this.gr(var8);
   }

   protected void b(int var1, int var2, boolean var3, net.badlion.clientcommon.util.cq... var4) {
      this.a(var1, var2, this.getHeight(), var3, var4);
   }

   protected void a(int var1, int var2, int var3, boolean var4, net.badlion.clientcommon.util.cq... var5) {
      boolean var6 = var4 || !net.badlion.a.db.jn.Mm();
      this.gq(var6);
      boolean var7 = this.getGraphicModeSettings().jp().getValue();
      float var25 = 0.0F;
      float var9 = 0.0F;

      for (net.badlion.clientcommon.util.cq var13 : var5) {
         float var14 = this.getGraphicModeSettings().js().getValue() * 2.0F * (float)this.getScaleY() * var13.getSize();
         float var15;
         if (!var4) {
            var15 = net.badlion.a.db.minecraft.UO().abU();
         } else {
            var15 = var14 * 11.0F;
         }

         var9 += var15;
      }

      if (!var4) {
         var9 += var5.length - 1;
      } else {
         var9 = (float)(var9 + (var5.length - 1) * this.getScaleY());
      }

      float var27 = var9 / 2.0F;
      net.badlion.clientcommon.util.aj var28 = this.ccT == gb.TEXT ? this.textModeSettings.jQ() : this.graphicModeSettings.jj();

      for (net.badlion.clientcommon.util.cq var32 : var5) {
         Xl var16 = var32.bDj();
         Object var17 = var32.getColor();
         if (var17 == null) {
            var17 = this.getGraphicModeSettings().ji();
         }

         net.badlion.clientcommon.util.aF.glPushMatrix(var6);
         float var18 = this.getGraphicModeSettings().js().getValue() * 2.0F * (float)this.getScaleY() * var32.getSize();
         float var19;
         float var20;
         if (!var4) {
            var19 = net.badlion.a.db.minecraft.UO().abU();
            var20 = net.badlion.a.db.minecraft.UO().g(var16);
         } else {
            var19 = var18 * 11.0F;
            var20 = net.badlion.a.db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, var19, var16);
         }

         float var21 = var3 / 2.0F;
         net.badlion.clientcommon.util.aF.glTranslatef(0.0F, var21, 0.0F, var6);
         if (!var4) {
            net.badlion.clientcommon.util.aF.glTranslatef(0.0F, var18 / 2.0F, 0.0F, var6);
            net.badlion.clientcommon.util.aF.glScaled(var18, var18, 1.0, var6);
            net.badlion.clientcommon.util.aF.glTranslatef(0.0F, var25 - (int)var27, 0.0F, var6);
            if (net.badlion.a.db.jn.Mm()) {
               MutableInt var22 = var32.bDi();
               if (this.bfE() && var22.getValue() != -1) {
                  Pair var23 = this.b(var22);
                  net.badlion.a.db.jn.a((MutableInt)var23.getA(), "[", var1 - 4, var2, var28, var7);
                  net.badlion.a.db.jn.a((MutableInt)var23.getB(), "]", (int)(var1 + var20), var2, var28, var7);
               }

               net.badlion.a.db.jn.a(var32.bDi(), var16, var1, var2, (aCN)var17, var7);
            } else {
               net.badlion.a.db.minecraft.UO().a(var16, var1, var2, (aCN)var17, var7);
            }
         } else {
            net.badlion.clientcommon.util.aF.glTranslatef(0.0F, var25 - var27, 0.0F);
            boolean var33 = this.bfF();
            if (var33) {
               float var34 = var19;
               var19 = 240.0F;
               var20 = net.badlion.a.db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, var19, var16);
               float var24 = var18 * 11.0F / var19;
               var18 = var18 / var34 * var19;
               net.badlion.clientcommon.util.aF.glPushMatrix();
               net.badlion.clientcommon.util.aF.glScalef(var24, var24, 1.0F);
            }

            if (this.bfE()) {
               net.badlion.a.db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, (var1 - 4) * var18, var2 * var18 - var18, var19, "[", var28, var7);
               net.badlion.a.db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, var1 * var18 + var20, var2 * var18 - var18, var19, "]", var28, var7);
            }

            net.badlion.a.db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, var1 * var18, var2 * var18 - var18, var19, var16, (aCN)var17, var7);
            if (var33) {
               net.badlion.clientcommon.util.aF.glPopMatrix();
            }
         }

         net.badlion.clientcommon.util.aF.glPopMatrix(var6);
         var25 += var19 * var32.getSize();
         if (!var4) {
            var25++;
         } else {
            var25 = (float)(var25 + 1.0 * this.getScaleY());
         }
      }

      this.gr(var6);
   }

   protected float a(MutableInt var1, String var2, aCN var3) {
      return this.a(var1, 0.0F, 0.0F, var2, var3);
   }

   protected float a(MutableInt var1, float var2, float var3, String var4, aCN var5) {
      return this.a(var1, var2, var3, var4, this.getGraphicModeSettings().iG().booleanValue(), var5);
   }

   protected float a(MutableInt var1, float var2, float var3, String var4, boolean var5, aCN var6) {
      return this.a(var1, var2, var3, var4, var5, this.getGraphicModeSettings().jp().isTrue(), var6);
   }

   protected float a(net.badlion.clientcommon.util.bk.b var1, MutableInt var2, float var3, float var4, String var5, boolean var6, aCN var7) {
      return this.a(var1, var2, var3, var4, var5, var6, this.getGraphicModeSettings().jp().isTrue(), var7);
   }

   protected float a(MutableInt var1, float var2, float var3, String var4, boolean var5, boolean var6, aCN var7) {
      return this.a(net.badlion.clientcommon.util.bk.b.GUI_INGAME, var1, var2, var3, net.badlion.clientcommon.util.ab.mr(var4), var5, var6, var7);
   }

   protected float a(net.badlion.clientcommon.util.bk.b var1, MutableInt var2, float var3, float var4, String var5, boolean var6, boolean var7, aCN var8) {
      return this.a(var1, var2, var3, var4, net.badlion.clientcommon.util.ab.mr(var5), var6, var7, var8);
   }

   protected float b(MutableInt var1, Xl var2, aCN var3) {
      return this.a(var1, 0.0F, 0.0F, var2, var3);
   }

   protected float a(MutableInt var1, float var2, float var3, Xl var4, aCN var5) {
      return this.a(var1, var2, var3, var4, this.getGraphicModeSettings().iG().booleanValue(), var5);
   }

   protected float a(MutableInt var1, float var2, float var3, Xl var4, boolean var5, aCN var6) {
      return this.a(net.badlion.clientcommon.util.bk.b.GUI_INGAME, var1, var2, var3, var4, var5, this.getGraphicModeSettings().jp().isTrue(), var6);
   }

   protected float a(MutableInt var1, float var2, float var3, Xl var4, boolean var5, boolean var6, aCN var7) {
      return this.a(net.badlion.clientcommon.util.bk.b.GUI_INGAME, var1, var2, var3, var4, var5, var6, var7);
   }

   protected float a(net.badlion.clientcommon.util.bk.b var1, MutableInt var2, float var3, float var4, Xl var5, boolean var6, boolean var7, aCN var8) {
      boolean var9 = var6 || !net.badlion.a.db.jn.Mm();
      this.gq(var9);
      float var10 = this.getGraphicModeSettings().js().getValue() * 2.0F * (float)this.getScaleY();
      net.badlion.clientcommon.util.aj var12 = this.ccT == gb.TEXT ? this.textModeSettings.jQ() : this.graphicModeSettings.jj();
      float var11;
      if (!var6) {
         net.badlion.clientcommon.util.aF.glTranslatef(var10 / 2.0F, var10 / 2.0F, 0.0F, var9);
         var11 = net.badlion.a.db.minecraft.UO().g(var5);
         net.badlion.clientcommon.util.aF.glScaled(var10, var10, 1.0, var9);
         if (net.badlion.a.db.jn.Mm()) {
            if (this.bfE() && var2.getValue() != -1) {
               Pair var13 = this.b(var2);
               net.badlion.a.db.jn.a(var1, (MutableInt)var13.getA(), "[", (int)var3 - 4, (int)var4, var12, var7);
               net.badlion.a.db.jn.a(var1, (MutableInt)var13.getB(), "]", (int)(var3 + var11), (int)var4, var12, var7);
            }

            net.badlion.a.db.jn.a(var1, var2, var5, (int)var3, (int)var4, var8, var7);
         } else {
            if (this.bfE()) {
               net.badlion.a.db.minecraft.UO().a("[", (int)var3 - 4, (int)var4, var12, var7, false);
               net.badlion.a.db.minecraft.UO().a("]", (int)(var3 + var11), (int)var4, var12, var7, false);
            }

            net.badlion.a.db.minecraft.UO().a(var5, (int)var3, (int)var4, var8, var7);
         }
      } else {
         float var18 = var10 * 11.0F;
         boolean var14 = this.bfF();
         if (var14) {
            float var15 = var18;
            var18 = 240.0F;
            float var16 = var10 * 11.0F / var18;
            var10 = var10 / var15 * var18;
            net.badlion.clientcommon.util.aF.glPushMatrix();
            net.badlion.clientcommon.util.aF.glScalef(var16, var16, 1.0F);
         }

         if (var18 == Float.POSITIVE_INFINITY || var18 == Float.NEGATIVE_INFINITY) {
            LOGGER.info(
               "Font height is {} scale multiplier {} Scale Y {} textSize {}",
               var18,
               var10,
               (float)this.getScaleY(),
               this.getGraphicModeSettings().js().getValue()
            );
            var18 = 18.0F;
         }

         var11 = net.badlion.a.db.customFontManager
               .a(null, MT.OPEN_SANS_SEMIBOLD, var3 * var10, var4 * var10 - var10, var18, var5, MO.ASCENT, MO.ASCENT, var7, var8)
            / var10;
         if (this.bfE()) {
            net.badlion.a.db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, (var3 - 4.0F) * var10, var4 * var10 - var10, var18, "[", var12, var7);
            net.badlion.a.db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, var3 * var10 + var11, var4 * var10 - var10, var18, "]", var12, var7);
         }

         if (var14) {
            net.badlion.clientcommon.util.aF.glPopMatrix();
         }

         var11 -= var3;
      }

      this.gr(var9);
      return var11;
   }

   private Pair<MutableInt, MutableInt> b(MutableInt var1) {
      Pair var2 = this.cdc.get(var1);
      if (var2 == null) {
         var2 = Pair.of(new MutableInt(-1), new MutableInt(-1));
         this.cdc.put(var1, var2);
      }

      return var2;
   }

   private void gq(boolean var1) {
      net.badlion.clientcommon.util.aF.glPushMatrix(var1);
      if (var1) {
         net.badlion.a.db.iW.aeq();
         net.badlion.a.db.iW.aem();
         net.badlion.a.db.iW.adX();
         net.badlion.a.db.iW.adZ();
      }

      net.badlion.clientcommon.util.aF.glScaled(1.0 / this.getScaleX(), 1.0 / this.getScaleY(), 1.0, var1);
   }

   private void gr(boolean var1) {
      net.badlion.clientcommon.util.aF.glPopMatrix(var1);
   }

   protected void a(@NotNull Vg var1, int var2, int var3) {
      net.badlion.a.db.minecraft.UV().a(var1, var2, var3, false, true);
   }

   protected void e(@NotNull Vg var1, int var2, int var3) {
      net.badlion.a.db.minecraft.UV().a(var1, var2, var3, true, true);
   }

   protected void a(YO var1, float var2, bF... var3) {
      if (this.ccU.size() > 1) {
         StringBuilder var4 = new StringBuilder(LC.b("Render Mode"));

         for (gb var6 : this.aSu()) {
            var4.append(zV.Xn);
            var4.append(var6.getNiceName());
         }

         bO var7 = new bO(this, var3);
         if (net.badlion.a.db.eX()) {
            var1.a(YJ.ADVANCED).a(new Ze<>(LC.b("Render Mode"), this.ccT, gb.values(), var7)).aox();
         } else {
            var1.a(YJ.NONE).b(var4.toString(), new FF(var2, this.aSu(), this.ccT, var7));
         }
      }
   }

   protected void a(YO var1) {
      if (!net.badlion.a.db.eX()) {
         var1.a(YJ.NONE).b(LC.b("Customize Text"), new Fs(this));
      }
   }

   public void a(YO var1, float var2) {
      this.a(var1, var2, true);
   }

   public void a(YO var1, float var2, boolean var3) {
      YQ var4 = var1.a(YJ.GENERAL);
      YQ var5 = var1.a(YJ.COLOR);
      YQ var6 = var1.a(YJ.ADVANCED);
      switch (this.ccT) {
         case TEXT:
            var4.a(new Ze<>(LC.b("Formatting"), this.textModeSettings.jO().getValue(), gc.values(), new bP(this), new bQ(this)));
            var4.a(new Zh(LC.b("Prefix"), this.textModeSettings.jP(), new bR(this)));
            if (this.ccY) {
               var5.a(new Zj(LC.b("Brackets"), this.textModeSettings.jQ()).eA(true));
            }

            if (!net.badlion.a.db.eX()) {
               var4.a(new Zh(LC.b("Text Shadow"), this.textModeSettings.jp(), new bS(this)));
               if (!this.ccX) {
                  var4.a(new Zh(LC.b("Badlion Font"), this.textModeSettings.iG(), new bT(this)));
                  var4.a(new Zh(LC.b("Vanilla Font"), this.textModeSettings.jq(), new bU(this)));
               }
            }

            var5.a(new Zj(LC.b("Prefix"), this.textModeSettings.jJ()));
            var5.a(new Zj(LC.b("Prefix Brackets"), this.textModeSettings.jj()));
            var5.a(new Zj(LC.b("Value"), this.textModeSettings.jK()));
            break;
         case GRAPHICS:
            if (!this.bcl()) {
               var5.a(new Zj(LC.b("Background"), this.graphicModeSettings.jg()).eA(true).aoL());
               var5.a(new Zj(LC.b("Background Border"), this.graphicModeSettings.jh()).eA(true).aoL());
               var4.a(new Zh(LC.b("Rounded Corners"), this.graphicModeSettings.jo()));
               if (this.ccY) {
                  var5.a(new Zj(LC.b("Brackets"), this.graphicModeSettings.jj()).eA(true));
               }

               if (this.cda) {
                  var5.a(new Zj(LC.b("Text"), this.graphicModeSettings.ji()));
               }

               if (this.ccZ) {
                  var4.a(new Zh(LC.b("Colon"), this.graphicModeSettings.jk()));
               }

               if (!net.badlion.a.db.eX()) {
                  var4.a(new Zh(LC.b("Text Shadow"), this.graphicModeSettings.jp(), new bH(this)));
                  if (!this.ccX) {
                     var6.a(new Zh(LC.b("Badlion Font"), this.graphicModeSettings.iG(), new bI(this)));
                     var6.a(new Zh(LC.b("Vanilla Font"), this.graphicModeSettings.jq(), new bJ(this)));
                  }
               }

               var6.a(new Zl(LC.b("Border Width"), new bK(this), this.graphicModeSettings.jt(), 1.0F, 10.0F, 1.0F));
               if (this.ccW) {
                  var6.a(new Zl(LC.b("Text Size"), new bL(this), this.graphicModeSettings.js().getValue(), 0.2F, 1.5F, 0.1F));
               }
            }
      }
   }

   private zu<?> a(zu<?> var1, float var2, String var3, boolean var4) {
      return this.a(null, var1, var2, var3, var4);
   }

   private zu<?> a(MutableBoolean var1, zu<?> var2, float var3, String var4, boolean var5) {
      if (var5) {
         return new FH(var3, var4, var1, var2).ck(true);
      } else {
         JC.b(var2, var3);
         String var6 = "smm";
         if (net.badlion.a.db.getInstance().fu().hl() == nd.CENTER) {
            var6 = "cmm";
         }

         return new zt()
            .c(new String[]{"mod-option-parent", var6 + "-mod-option-parent"})
            .d(new zu[]{new Ah(var4).c(new String[]{"mod-option-text", var6 + "-mod-option-text", net.badlion.a.db.eX() ? "lite-mod-option-text" : ""}), var2});
      }
   }

   protected boolean bcl() {
      return false;
   }

   public void aSx() {
   }

   public void aSw() {
      gb var1 = this.ccT;
      if (this.selectedRenderMode == null) {
         gb var2 = net.badlion.a.db.getInstance().getActiveModProfile().getDefaultModMode();
         if (this.ccU.contains(var2)) {
            this.ccT = var2;
         } else {
            this.ccT = this.ccU.get(0);
         }

         if (var1 != null && var1 != this.ccT) {
            this.bfz();
         }
      } else if (this.ccT != this.selectedRenderMode) {
         this.ccT = this.selectedRenderMode;
         if (var1 != null) {
            this.h(this.getScaleX(), this.getScaleY());
         }
      }

      if (this.ccT == null || !this.ccU.contains(this.ccT)) {
         this.ccT = this.ccU.get(0);
         this.selectedRenderMode = this.ccT;
      }
   }

   public void bfz() {
      this.h(1.0, 1.0);
   }

   public void h(double var1, double var3) {
      if (this.aDS() != null && this.box != null) {
         if (this.box instanceof net.badlion.a.i) {
            gy.a((net.badlion.a.i)this.box);
         }

         if (this.box instanceof net.badlion.a.i) {
            net.badlion.a.h var5 = ((net.badlion.a.i)this.box).getParent();
            net.badlion.a.db.jZ = net.badlion.a.db.jZ
               + String.format(
                  "Reset Box %s was still SubBox after unlocking %s %s\n",
                  this.box.getIdentifier(),
                  this.getName(),
                  var5 == null ? "null parent" : var5.getIdentifier()
               );
         }

         this.box.setSize((int)Math.round(this.aDS().getWidth() * var1), (int)Math.round(this.aDS().getHeight() * var3));
      }
   }

   public void H(int var1, int var2, int var3, int var4) {
      double var5 = (double)this.mz().getWidth() / this.ayg();
      double var7 = (double)this.mz().getHeight() / this.ayf();
      this.bC(var1, var2);
      this.defaultBox.setSize(var3, var4);
      this.h(var5, var7);
   }

   public dO getGraphicModeSettings() {
      return this.graphicModeSettings;
   }

   public aCN Ic() {
      return this.graphicModeSettings.jg();
   }

   public aCN bfA() {
      return this.graphicModeSettings.jh();
   }

   public int jt() {
      return this.graphicModeSettings.jt();
   }

   public gb aSv() {
      return this.ccT;
   }

   public gb bfB() {
      return this.selectedRenderMode;
   }

   public void b(gb var1) {
      this.selectedRenderMode = var1;
   }

   public List<gb> aSu() {
      return this.ccU;
   }

   public eh getTextModeSettings() {
      return this.textModeSettings;
   }

   public aue rT() {
      return this.customModText;
   }

   public void a(gr var1) {
      this.topLeftBox = var1;
   }

   public void b(gr var1) {
      this.centerBox = var1;
   }

   public void c(gr var1) {
      this.bottomRightBox = var1;
   }

   public void a(WJ var1, int var2, int var3, int var4, int var5, double var6) {
      net.badlion.a.db.jl.a(var1);
      net.badlion.a.db.iW.adZ();
      net.badlion.a.db.iW.aW(770, 771);
      int var8 = (int)(var4 * var6);
      int var9 = (int)(var5 * var6);
      net.badlion.a.db.iY.b(var2, var3, var8, var9, var8, var9, var8, var9);
   }

   public void updateBox() {
      net.badlion.a.f var1 = net.badlion.a.db.getInstance().getActiveModProfile().getBoxForMod(this);
      if (var1 != null) {
         this.box = var1;
      }
   }

   public void bfC() {
      if (this.box == null) {
         this.updateBox();
      }

      if (this.box == null) {
         this.bdq();
      }

      Yl var1 = net.badlion.a.db.getInstance().getActiveModProfile();
      if (this.isEnabled() && this.apH() && !var1.isBoxRegistered(this.box)) {
         var1.registerBox(this.box);
      }
   }

   public void bdq() {
      if (this.defaultBox != null) {
         this.box = this.defaultBox.clone();
         if (this.ccT != null && this.ccT == gb.TEXT) {
            this.box.setSize(this.ccV.getWidth(), this.ccV.getHeight());
         }

         this.box.setIdentifier(this.getBoxId());
      }
   }

   @Override
   public String getBoxId() {
      return this.boxId == null ? this.getName() : this.boxId;
   }

   public void bfD() {
      if (this.box != null) {
         this.box.setIdentifier(this.getBoxId());
      }
   }

   public void aqW() {
   }

   public boolean apI() {
      return this.box == null ? true : !(this.box instanceof net.badlion.a.d);
   }

   protected boolean bfE() {
      return !this.ccY
         ? false
         : (this.ccT == gb.GRAPHICS || this.ccT == null) && this.graphicModeSettings.jj().isEnabled()
            || this.ccT == gb.TEXT && this.textModeSettings.jQ().isEnabled();
   }

   protected boolean bfF() {
      boolean var1 = net.badlion.a.db.getInstance().fD().isOpen();
      if (var1) {
         for (gE var3 : net.badlion.a.db.getInstance().fD().mV().sn) {
            if (var3.mz().equals(this.mz()) || this.mz() instanceof net.badlion.a.i && var3.mz().equals(((net.badlion.a.i)this.mz()).getParent())) {
               return true;
            }
         }
      }

      return false;
   }

   @Override
   public boolean Lk() {
      return net.badlion.a.db.getInstance().getActiveModProfile().getBetterframesConfig().getLiteFancyFont().isTrue();
   }

   public void e(Ky var1) {
      this.a(var1, false);
   }

   public void a(Ky var1, boolean var2) {
      bV.a(var1, var2, this);
   }
}
