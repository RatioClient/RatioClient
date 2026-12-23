package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;

public class NB {
   private static final boolean aBw = db.getInstance().fr().is1_14AndUp();
   private static final Logger LOGGER = LogManager.getLogger(NB.class);
   private static final Xg<NB> aBx = QH();
   private static final Xg<NB> aBy = QI();
   static final boolean aBz = !db.getInstance().ft();
   private Xl qE;
   private float azy;
   private float azz;
   private boolean shadow;
   private float[] amn;
   private int avL = 0;
   private int azL = 0;
   private int aBA;
   private int aBB;
   private int aAg;
   private List<NB.c> aBq;
   private final List<NB.b> aBr;
   protected Nw aBC;
   private boolean azN;
   private static final Random aBD = new Random();
   protected final NF aBE;
   private int aBF;
   public aNM aBG;
   public aCU aBH;
   public net.badlion.clientcommon.util.j.a hL;
   private int aBI = 0;
   private aCL borderStyle;
   private int aBJ;
   private boolean aBK;
   private float aBL = 0.0F;
   protected int aBM;
   int aBN = -1;
   private boolean aBO;
   private int aBP;
   boolean aBQ;
   float aBR;
   boolean aBS;
   float aBT;
   float aBU;
   float aBV;
   float aBW;
   boolean aBX;
   float aBY;
   int aBZ;
   int aCa;
   int aCb;

   public NB(
      Xl var1,
      int var2,
      int var3,
      int var4,
      int var5,
      boolean var6,
      boolean var7,
      double var8,
      double var10,
      double var12,
      int var14,
      aCL var15,
      int var16,
      boolean var17,
      aCU var18,
      int var19,
      boolean var20
   ) {
      this.aBE = new NF(var8, var10, var12);
      this.aBF = var4;
      this.aBH = var18;
      if (var18 != null) {
         this.aBG = db.getInstance().eY().a(var18.brK());
         if (this.aBG != null && this.aBG.bHH() != null) {
            this.aBC = new Nw(this.aBH, this, var4, var3);
            this.aBH = null;
            this.aBG = null;
            var18 = null;
         }
      }

      this.aBr = new ArrayList<>();
      this.azN = false;
      if (var15 != null) {
         this.borderStyle = new aCL(var15);
      }

      this.aBO = var20;
      float var21 = this.getScale();
      var2 = (int)(var2 * var21);
      var3 = (int)(var3 * var21);
      this.a(var1, var2, var3, var4, var5, true, var6, var7, var8, var10, var12, var14, var15, var16, var17, var18, this.aBM, var20);
   }

   protected int NC() {
      int var1 = this.azL + 1;
      var1 += this.Qy();
      if (this.aBH != null && this.hL != null) {
         var1++;
      }

      return var1;
   }

   private int Qy() {
      if (this.borderStyle == null) {
         return 0;
      } else {
         return this.borderStyle.bqO() == aCL.a.MOD_COLOR ? 8 : this.borderStyle.bqS() + 4;
      }
   }

   public boolean a(
      Xl var1,
      int var2,
      int var3,
      int var4,
      int var5,
      boolean var6,
      boolean var7,
      boolean var8,
      double var9,
      double var11,
      double var13,
      int var15,
      aCL var16,
      int var17,
      boolean var18,
      aCU var19,
      int var20,
      boolean var21
   ) {
      this.aBE.r(var9, var11, var13);
      boolean var22 = false;
      if (this.aBC != null && var19 == this.aBC.CH()) {
         var19 = null;
      }

      if (this.aBH != var19) {
         var22 = true;
         if (var19 != null && db.getInstance().eY().M(var19).bHH() != null) {
            this.aBC = new Nw(var19, this, var4, var3);
            this.aBH = null;
         } else {
            this.aBH = var19;
            this.hL = null;
            this.aBG = null;
         }
      }

      if (this.aBM != var20) {
         this.aBM = var20;
      }

      if (var22 && this.aBH != null) {
         this.aBG = db.getInstance().eY().a(var19.brK());
      }

      if (this.hL == null && this.aBH != null) {
         this.hL = db.kG.Qx().J(this.aBH);
         var22 = true;
      }

      if (this.aBO != var21) {
         var22 = true;
         this.aBO = var21;
      }

      if (this.aBO) {
         int var23 = db.getInstance().getWrapper().getActiveModProfile().getNameTags().awJ().brc();
         if (this.aBP != var23) {
            var22 = true;
            this.aBP = var23;
         }
      }

      int var31 = this.getIconWidth();
      this.aBF = var4;
      if (db.getInstance().fr().is1_19_4AndUp() && this.QE()) {
         this.aBF += var31 + 7;
      }

      var2 -= var4 / 2;
      if (db.getInstance().fr().is1_19_4AndUp() && this.QE()) {
         var2 += var31 + 1;
      } else {
         var2 += var31 * 2;
      }

      if (var16 != null) {
         if (!var16.equals(this.borderStyle)) {
            this.borderStyle = new aCL(var16);
            var22 = true;
         }

         int var24 = this.aBF / 2;
         int var25 = -var24 - 1;
         int var26 = var24 + 1;
         byte var27 = -1;
         byte var28 = 8;
         this.borderStyle.hK((var26 - var25) * 2 + (var28 - var27) * 2 + 4);
      } else if (this.borderStyle != null) {
         this.borderStyle = null;
         var22 = true;
      }

      if (aBw) {
         var5 = net.badlion.clientcommon.util.W.ik(var5);
      }

      if (var4 % 2.0 != 0.0 && !db.getInstance().fr().is1_12AndUp()) {
         var2 = (int)(var2 - 0.5);
      }

      boolean var32 = var6
         || var22
         || !Objects.equals(this.qE, var1)
         || this.azy != var2
         || this.azz != var3
         || this.aAg != var5
         || this.shadow != var7
         || var8
         || this.azN && var15 != this.aBI
         || this.borderStyle != null && this.borderStyle.bqT();
      if (!var32 && this.aBJ == var17 && !var18) {
         return false;
      } else {
         this.aBI = var15;
         this.aAg = var5;
         this.shadow = var7;
         if (this.aBq != null) {
            this.aBq.clear();
         }

         if (!this.aBr.isEmpty()) {
            this.aBr.clear();
         }

         this.aBA = var5;
         this.aBB = var5;
         this.qE = var1;
         this.shadow = var7;
         this.aBJ = var17;
         this.aBK = var18;
         this.azL = 0;
         this.aBY = db.minecraft.UO().aca();
         var1.a(aBx, this);
         this.amn = new float[28 * this.NC()];
         this.avL = 0;
         this.azy = var2;
         this.azz = var3;
         this.aBX = var8;
         if (var19 != null && this.hL != null) {
            this.QA();
         }

         this.Qz();
         var1.a(aBy, this);
         return true;
      }
   }

   private void a(double var1, double var3, int var5, boolean var6) {
      if (var1 != var3) {
         int var7 = this.aBA | 0xFF000000;
         this.aBr.add(new NB.b(NB.a.UNDERLINE, var1, var3, var5, var7, var6));
      }
   }

   private void b(double var1, double var3, int var5, boolean var6) {
      if (var1 != var3) {
         int var7 = this.aBA | 0xFF000000;
         this.aBr.add(new NB.b(NB.a.STRIKE_THROUGH, var1, var3, var5, var7, var6));
      }
   }

   private float a(String var1, int var2, float var3, int var4, boolean var5, Xu var6) {
      float var7;
      if (db.getInstance().fr().is1_16AndUp()) {
         var7 = (byte)db.minecraft.UO().a((char)var2, var6);
      } else {
         var7 = db.minecraft.UO().abX()[(char)var2];
      }

      if (var7 == 0.0F) {
         return 0.0F;
      } else {
         if (this.aBq == null) {
            this.aBq = new ArrayList<>();
         }

         NB.c var8 = new NB.c(var1, var3, var4, this.aBB, var5, var6);
         this.aBq.add(var8);
         if (db.getInstance().fr().is1_14AndUp()) {
            return var7;
         } else {
            int var9 = (byte)var7 & 255;
            int var10 = var9 >>> 4;
            int var11 = var9 & 15;
            var11++;
            return Math.round((var11 - var10) / 2.0F + 1.0F);
         }
      }
   }

   private void Qz() {
      int var1 = this.aBF / 2;
      float var2 = this.getScale();
      this.v((-var1 - 1) * var2, (this.azz - 1.0F) * var2, (var1 + 1) * var2, (this.azz + 8.0F) * var2);
      if (this.borderStyle != null) {
         try {
            float var3 = -var1 - 1;
            float var4 = var1 + 1;
            float var5 = this.azz - 1.0F;
            float var6 = this.azz + 8.0F;
            LH.a(this.amn, this.avL, var3, var4, var5, var6, var2, this.borderStyle);
            this.avL = this.avL + this.Qy();
         } catch (Exception var7) {
            LOGGER.error("An error occurred while trying to render a nametag border!", var7);
         }
      }
   }

   private void QA() {
      int var1 = this.aBF / 2;
      float var2 = this.getScale();
      float var3 = (-var1 - 0.25F) * var2;
      float var4 = (this.azz - 0.75F) * var2;
      float var5 = (-var1 + 8.25F) * var2;
      float var6 = (this.azz + 8.0F) * var2;
      float var7 = this.hL.getWidth() / 256.0F;
      float var8 = this.hL.getHeight() / 256.0F;
      int var9 = 0;
      var9 = this.a(var9, var3, var4, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, 1.0F);
      var9 = this.a(var9, var3, var6, 0.0F, var8, 1.0F, 1.0F, 1.0F, 1.0F);
      var9 = this.a(var9, var5, var6, var7, var8, 1.0F, 1.0F, 1.0F, 1.0F);
      this.a(var9, var5, var4, var7, 0.0F, 1.0F, 1.0F, 1.0F, 1.0F);
      this.avL++;
   }

   public int QB() {
      if (this.aBH == null) {
         return -1;
      } else {
         aCN var1 = this.aBH.getModColor();
         long var2 = var1.bri();
         boolean var4 = var1.zM() && var1.bqU() != aCN.a.BREATHING;
         if (var2 + 50L < System.currentTimeMillis() && var1.isEnabled() && !var4 && this.aBH.brq()) {
            this.aBH.awq();
         }

         return this.aBH.bru() == 1 ? var1.brc() : -1;
      }
   }

   public boolean QC() {
      return this.aBH == null ? false : this.aBH.getModColor().brj();
   }

   private void v(float var1, float var2, float var3, float var4) {
      if (this.aBK) {
         this.w(var1, var2, var3, var4);
      } else {
         float var5 = (this.aBJ >> 24 & 0xFF) / 255.0F;
         float var6 = (this.aBJ >> 16 & 0xFF) / 255.0F;
         float var7 = (this.aBJ >> 8 & 0xFF) / 255.0F;
         float var8 = (this.aBJ & 0xFF) / 255.0F;
         this.c(var1, var2, var3, var4, var6, var7, var8, var5);
      }
   }

   private void w(float var1, float var2, float var3, float var4) {
      aCN var5 = db.getInstance().getWrapper().getActiveModProfile().getNameTags().Ic();
      float var6 = this.getScale();
      int var7 = (int)(var1 / var6);
      int var8 = (int)(var2 / var6);
      int var9 = (int)(var3 / var6);
      int var10 = (int)(var4 / var6);
      int var11 = net.badlion.clientcommon.util.W.getChromaColor(var5.brd(), var7, var8);
      int var12 = net.badlion.clientcommon.util.W.getChromaColor(var5.brd(), var9, var8);
      int var13 = net.badlion.clientcommon.util.W.getChromaColor(var5.brd(), var9, var10);
      int var14 = net.badlion.clientcommon.util.W.getChromaColor(var5.brd(), var7, var10);
      float var15 = (var11 >> 24 & 0xFF) / 255.0F * var5.getAlpha();
      float var16 = (var11 >> 16 & 0xFF) / 255.0F;
      float var17 = (var11 >> 8 & 0xFF) / 255.0F;
      float var18 = (var11 & 0xFF) / 255.0F;
      float var19 = (var12 >> 24 & 0xFF) / 255.0F * var5.getAlpha();
      float var20 = (var12 >> 16 & 0xFF) / 255.0F;
      float var21 = (var12 >> 8 & 0xFF) / 255.0F;
      float var22 = (var12 & 0xFF) / 255.0F;
      float var23 = (var13 >> 24 & 0xFF) / 255.0F * var5.getAlpha();
      float var24 = (var13 >> 16 & 0xFF) / 255.0F;
      float var25 = (var13 >> 8 & 0xFF) / 255.0F;
      float var26 = (var13 & 0xFF) / 255.0F;
      float var27 = (var14 >> 24 & 0xFF) / 255.0F * var5.getAlpha();
      float var28 = (var14 >> 16 & 0xFF) / 255.0F;
      float var29 = (var14 >> 8 & 0xFF) / 255.0F;
      float var30 = (var14 & 0xFF) / 255.0F;
      int var31 = 0;
      var31 = this.a(var31, var1, var2, -1.0F, -1.0F, var16, var17, var18, var15);
      var31 = this.a(var31, var1, var4, -1.0F, -1.0F, var28, var29, var30, var27);
      var31 = this.a(var31, var3, var4, -1.0F, -1.0F, var24, var25, var26, var23);
      this.a(var31, var3, var2, -1.0F, -1.0F, var20, var21, var22, var19);
      this.avL++;
   }

   private void c(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      int var9 = 0;
      var9 = this.a(var9, var1, var2, -1.0F, -1.0F, var5, var6, var7, var8);
      var9 = this.a(var9, var1, var4, -1.0F, -1.0F, var5, var6, var7, var8);
      var9 = this.a(var9, var3, var4, -1.0F, -1.0F, var5, var6, var7, var8);
      this.a(var9, var3, var2, -1.0F, -1.0F, var5, var6, var7, var8);
      this.avL++;
   }

   private int a(int var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      try {
         this.amn[var1++ + this.avL * 28] = var2;
         this.amn[var1++ + this.avL * 28] = var3;
         this.amn[var1++ + this.avL * 28] = this.aBL;
         this.amn[var1++ + this.avL * 28] = 0.0F;
         this.amn[var1++ + this.avL * 28] = var4;
         this.amn[var1++ + this.avL * 28] = var5;
         int var10 = (int)(var6 * 255.0F);
         int var11 = (int)(var7 * 255.0F);
         int var12 = (int)(var8 * 255.0F);
         int var13 = (int)(var9 * 255.0F);
         int var14 = var13 << 24 | var12 << 16 | var11 << 8 | var10;
         this.amn[var1++ + this.avL * 28] = Float.intBitsToFloat(var14);
      } catch (Exception var15) {
         LOGGER.error("Nametag border index out of bounds: " + (var1++ + this.avL * 28) + "/" + this.amn.length);
      }

      return var1;
   }

   private float a(int var1, boolean var2, float var3, boolean var4) {
      float var5 = var1 % 16 * 8;
      float var6 = var1 / 16 * 8;
      float var7 = var2 ? 1.0F : 0.0F;
      boolean var8 = net.badlion.clientcommon.util.h.cCx;
      net.badlion.clientcommon.util.h.cCx = true;
      float var9 = db.badlionFontRenderer.x(var1);
      net.badlion.clientcommon.util.h.cCx = var8;
      float var10;
      if (db.getInstance().ft()) {
         var10 = 7.99F;
      } else {
         var10 = var9 - 0.01F;
      }

      int var11 = this.aBA;
      if (var4) {
         int var12 = (int)(var3 + this.azy);
         int var13 = (int)this.azz;
         var11 = net.badlion.clientcommon.util.W.getChromaColor(var12, var13);
      }

      float var22 = this.getScale();
      float var23 = net.badlion.clientcommon.util.W.getRed(var11) / 255.0F;
      float var14 = net.badlion.clientcommon.util.W.getGreen(var11) / 255.0F;
      float var15 = net.badlion.clientcommon.util.W.getBlue(var11) / 255.0F;
      float var16 = net.badlion.clientcommon.util.W.getAlpha(var11) / 255.0F;
      float var17 = var5 / 128.0F;
      float var18 = var6 / 128.0F;
      float var19 = (var5 + var10 - 1.0F) / 128.0F;
      float var20 = (var6 + 7.99F) / 128.0F;
      int var21 = 0;
      var21 = this.a(var21, (var3 + this.azy + var7) * var22, this.azz * var22, var17, var18, var23, var14, var15, var16);
      var21 = this.a(var21, (var3 + this.azy - var7) * var22, (this.azz + 7.99F) * var22, var17, var20, var23, var14, var15, var16);
      var21 = this.a(var21, (var3 + this.azy + var10 - 1.0F - var7) * var22, (this.azz + 7.99F) * var22, var19, var20, var23, var14, var15, var16);
      this.a(var21, (var3 + this.azy + var10 - 1.0F + var7) * var22, this.azz * var22, var19, var18, var23, var14, var15, var16);
      this.avL++;
      return var9;
   }

   protected float[] getData(int var1) {
      float[] var2 = this.amn;

      for (int var3 = 0; var3 < var2.length / 28; var3++) {
         int var4 = var3 * 28;
         int var5 = this.aBG != null && var3 == 0 ? 1 : 0;
         int var6 = (this.QC() ? 1 : 0) << 1;
         int var7 = this.aBH == null ? 0 : db.kG.aBa.I(this.aBH);
         int var8 = (this.aBM >> 16) / 16;
         int var9 = (this.aBM & 65535) / 16;
         int var10 = (var9 << 4 | var8) << 8 & 0xFF00;
         float var11 = Float.intBitsToFloat(var1 << 16 | var10 | (var7 & 63) << 2 | var6 | var5);
         var2[var4 + 3] = var11;
         var2[var4 + 3 + 7] = var11;
         var2[var4 + 3 + 14] = var11;
         var2[var4 + 3 + 21] = var11;
      }

      return var2;
   }

   public NF QD() {
      return this.aBE;
   }

   public float getScale() {
      return db.getInstance().fr().is1_12AndUp() ? -0.025F : -0.02666667F;
   }

   public boolean QE() {
      return this.aBC != null || this.aBH != null;
   }

   public int getIconWidth() {
      if (this.aBC != null) {
         return this.aBC.getWidth();
      } else {
         return this.aBG != null ? this.aBG.bHC().getIconWidth() : 0;
      }
   }

   public List<NB.c> QF() {
      return this.aBq;
   }

   public List<NB.b> QG() {
      return this.aBr;
   }

   private static Xg<NB> QH() {
      return net.badlion.clientcommon.util.ab.b(new NC());
   }

   private static Xg<NB> QI() {
      return net.badlion.clientcommon.util.ab.b(new ND());
   }

   private static enum a {
      STRIKE_THROUGH,
      UNDERLINE;
   }

   public class b {
      private final NB.a aCd;
      private final double aCe;
      private final double aCf;
      private final double y;
      private final int color;
      private final boolean shadow;

      b(NB.a var2, double var3, double var5, double var7, int var9, boolean var10) {
         this.aCd = var2;
         this.aCe = var3;
         this.aCf = var5;
         this.y = var7;
         this.color = var9;
         this.shadow = var10;
      }

      private void a(Wf var1, int var2, int var3) {
         switch (this.aCd) {
            case STRIKE_THROUGH:
               int var4 = var2 / 2;
               double var21 = this.aCe + NB.this.azy;
               double var22 = this.y + var4 - 1.0;
               double var23 = this.aCf + NB.this.azy;
               double var24 = this.y + var4;
               net.badlion.clientcommon.util.W.bindHexColorRGBA(var3 << 24 | this.color & 16777215);
               this.a(var21, var24, var23, var22, var1);
               break;
            case UNDERLINE:
               double var5 = this.aCe + NB.this.azy - 1.0;
               double var7 = this.y + var2 - 1.0;
               double var9 = this.aCf + NB.this.azy - 1.0;
               double var11 = this.y + var2;
               if (this.shadow) {
                  double var13 = this.aCe + NB.this.azy;
                  double var15 = this.y + var2;
                  double var17 = this.aCf + NB.this.azy;
                  double var19 = this.y + var2 + 1.0;
                  net.badlion.clientcommon.util.W.bindHexColorRGBA((this.color & 16579836) >> 2 | this.color & 0xFF000000);
                  this.a(var13, var19, var17, var15, var1);
               }

               net.badlion.clientcommon.util.W.bindHexColorRGBA(var3 << 24 | this.color & 16777215);
               this.a(var5, var11, var9, var7, var1);
         }

         net.badlion.clientcommon.util.W.aeq();
      }

      private void a(double var1, double var3, double var5, double var7, Wf var9) {
         if (db.getInstance().fr().is1_15AndUp()) {
            float var10 = NB.this.aBM & 65535;
            float var11 = NB.this.aBM >> 16;
            var10 /= 256.0F;
            var11 /= 256.0F;
            var10 = XG.v(var10, 0.03125F, 0.96875F);
            var11 = XG.v(var11, 0.03125F, 0.96875F);
            var9.a(7, Wf.a.POSITION_TEX);
            var9.A(var1, var3, 0.0).b(var10, var11).endVertex();
            var9.A(var5, var3, 0.0).b(var10, var11).endVertex();
            var9.A(var5, var7, 0.0).b(var10, var11).endVertex();
            var9.A(var1, var7, 0.0).b(var10, var11).endVertex();
            var9.RH();
         } else {
            var9.a(7, Wf.a.POSITION);
            var9.A(var1, var3, 0.0).endVertex();
            var9.A(var5, var3, 0.0).endVertex();
            var9.A(var5, var7, 0.0).endVertex();
            var9.A(var1, var7, 0.0).endVertex();
            var9.RH();
         }
      }

      public void render() {
         int var1 = db.minecraft.UO().abU();
         db.iW.aeq();
         Wf var2 = db.ja;
         db.iW.aen();
         Vw var3 = db.minecraft.getRenderManager();
         float var4 = -NB.this.getScale();
         db.iW.aes();
         db.iW.z(NB.this.aBE.getX() - var3.acs(), NB.this.aBE.getY() - var3.act(), NB.this.aBE.lg() - var3.acu());
         if (!db.getInstance().fr().is1_15AndUp()) {
            GL11.glNormal3f(0.0F, 1.0F, 0.0F);
         }

         if (db.getInstance().fr().is1_21AndUp()) {
            db.iW.A(180.0F - db.minecraft.getRenderManager().acy(), 0.0F, 1.0F, 0.0F);
            db.iW.A(-db.minecraft.getRenderManager().acx(), 1.0F, 0.0F, 0.0F);
            db.iW.r(var4, -var4, var4);
         } else {
            db.iW.A(-db.minecraft.getRenderManager().acy(), 0.0F, 1.0F, 0.0F);
            db.iW.A(db.minecraft.getRenderManager().acx(), 1.0F, 0.0F, 0.0F);
            db.iW.r(-var4, -var4, var4);
         }

         db.iW.dM(false);
         db.iW.adX();
         db.iW.adZ();
         db.iW.n(770, 771, 1, 0);
         net.badlion.clientcommon.mods.render.aL var5 = db.getInstance().getWrapper().getActiveModProfile().getFullbright();
         if (!db.getInstance().fr().is1_15AndUp()) {
            if (!var5.useFullbright()) {
               GL13.glMultiTexCoord2f(33985, NB.this.aBM & 65535, NB.this.aBM >> 16);
            }
         } else if (!var5.useFullbright()) {
            db.iW.cw(net.badlion.clientcommon.util.aF.cGc);
            db.iW.aem();
         }

         this.a(var2, var1, 32);
         db.iW.adY();
         db.iW.dM(true);
         this.a(var2, var1, 255);
         db.iW.aea();
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         db.iW.aet();
         db.iW.aem();
      }
   }

   class c {
      private final String string;
      private final float xOffset;
      private final int y;
      private final int color;
      private final boolean shadow;
      private final Xl qE;

      c(String var2, float var3, int var4, int var5, boolean var6, Xu var7) {
         this.string = var2;
         this.xOffset = var3;
         this.y = var4;
         this.color = var5;
         this.shadow = var6;
         if (var7 != null) {
            this.qE = db.jd.dU(var2);
            this.qE.c(var7);
         } else {
            this.qE = null;
         }
      }

      public void render() {
         Vw var1 = db.minecraft.getRenderManager();
         float var2 = -NB.this.getScale();
         db.iW.aes();
         db.iW.z(NB.this.aBE.getX() - var1.acs(), NB.this.aBE.getY() - var1.act(), NB.this.aBE.lg() - var1.acu());
         if (!db.getInstance().fr().is1_15AndUp()) {
            GL11.glNormal3f(0.0F, 1.0F, 0.0F);
            net.badlion.clientcommon.mods.render.aL var3 = db.getInstance().getWrapper().getActiveModProfile().getFullbright();
            if (!var3.useFullbright()) {
               GL13.glMultiTexCoord2f(33985, NB.this.aBM & 65535, NB.this.aBM >> 16);
            }
         }

         if (db.getInstance().fr().is1_21AndUp()) {
            db.iW.A(180.0F - db.minecraft.getRenderManager().acy(), 0.0F, 1.0F, 0.0F);
            db.iW.A(-db.minecraft.getRenderManager().acx(), 1.0F, 0.0F, 0.0F);
            db.iW.r(var2, -var2, var2);
         } else {
            db.iW.A(-db.minecraft.getRenderManager().acy(), 0.0F, 1.0F, 0.0F);
            db.iW.A(db.minecraft.getRenderManager().acx(), 1.0F, 0.0F, 0.0F);
            db.iW.r(-var2, -var2, var2);
         }

         db.iW.dM(false);
         db.iW.adX();
         db.iW.adZ();
         db.iW.n(770, 771, 1, 0);
         this.dp(true);
         db.iW.adY();
         db.iW.dM(true);
         this.dp(false);
         db.iW.aea();
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         db.iW.aet();
      }

      private void dp(boolean var1) {
         int var2 = var1 ? net.badlion.clientcommon.util.W.bW(this.color, 32) : this.color;
         if (this.qE != null) {
            db.minecraft.UO().a(this.qE, this.xOffset, (float)this.y, var2, this.shadow, NB.this.aBM, var1);
         } else {
            db.minecraft.UO().a(this.string, this.xOffset, (float)this.y, var2, this.shadow, NB.this.aBM, var1);
         }
      }
   }
}
