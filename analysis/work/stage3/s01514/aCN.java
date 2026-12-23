package net.badlion.a;
import mc.*;

import java.util.Locale;
import java.util.Objects;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public class aCN implements Cloneable {
   public static final aCN csq = new aCN(net.badlion.clientcommon.util.U.cEe);
   public static final aCN afV = new aCN(net.badlion.clientcommon.util.U.cEf);
   public static final aCN bDf = new aCN(-65536);
   public static final aCN bAK = new aCN(-16711936);
   public static final aCN afU = new aCN(-16776961);
   private static final net.badlion.clientcommon.util.U csr = new net.badlion.clientcommon.util.U(0, 0, 0, 0);
   @aBP
   protected boolean enabled = true;
   @aBP
   private net.badlion.clientcommon.util.U color;
   @aBP
   private int breathingSpeed = 1;
   @aBP
   private net.badlion.clientcommon.util.U breathingColorStart;
   @aBP
   private net.badlion.clientcommon.util.U breathingColorEnd;
   @aBP
   private float colorModeSpeed = 0.5F;
   @aBP
   private aCN.a mode = aCN.a.STATIC;
   @aBP
   private boolean up = true;
   @aBP
   private net.badlion.clientcommon.util.U secondaryColor = null;
   @aBP
   private aCN.c gradientDirection = null;
   @aBP
   private MutableBoolean gradientFlip = null;
   private transient MutableInt css;
   private transient boolean cst = false;
   private transient net.badlion.clientcommon.util.cx<Boolean> agD = null;
   private transient long tL;
   private transient int lastTick;
   private transient int csu;

   public aCN.a bqU() {
      return this.mode;
   }

   public boolean bqV() {
      return this.bqU() != aCN.a.CHROMA && this.bqU() != aCN.a.GRADIENT ? this.csu > 0 : true;
   }

   public net.badlion.clientcommon.util.U Ay() {
      return !this.enabled ? csr : this.color;
   }

   public net.badlion.clientcommon.util.U bqW() {
      if (!this.enabled) {
         return csr;
      } else {
         if (this.secondaryColor == null) {
            this.secondaryColor = new net.badlion.clientcommon.util.U(0, 0, 0, 255);
         }

         return this.secondaryColor;
      }
   }

   public void a(aCN.c var1) {
      this.gradientDirection = var1;
   }

   public aCN.c bqX() {
      if (this.gradientDirection == null) {
         this.gradientDirection = aCN.c.HORIZONTAL;
      }

      return this.gradientDirection;
   }

   public MutableBoolean bqY() {
      if (this.gradientFlip == null) {
         this.gradientFlip = new MutableBoolean(false);
      }

      return this.gradientFlip;
   }

   public int Y(float var1, float var2) {
      if (!this.isEnabled()) {
         return 0;
      } else if (this.brd() != 0.0F) {
         return this.a(aCN.b.TOP_LEFT, var1 * var2, 0.0F, 0.0F, 0.0F);
      } else {
         return var2 == 0.0F ? this.dJ(var2) : this.dJ(var1 / var2);
      }
   }

   public int a(aCN.b var1, float var2, float var3, float var4, float var5) {
      if (!this.isEnabled()) {
         return 0;
      } else {
         aCN.c var6 = this.bqX();
         if (this.bqY().isTrue()) {
            if (var6.horizontal != 0.0F) {
               switch (var1) {
                  case TOP_LEFT:
                     var1 = aCN.b.TOP_RIGHT;
                     break;
                  case BOTTOM_LEFT:
                     var1 = aCN.b.BOTTOM_RIGHT;
                     break;
                  case BOTTOM_RIGHT:
                     var1 = aCN.b.BOTTOM_LEFT;
                     break;
                  case TOP_RIGHT:
                     var1 = aCN.b.TOP_LEFT;
               }
            }

            if (var6.vertical != 0.0F) {
               switch (var1) {
                  case TOP_LEFT:
                     var1 = aCN.b.BOTTOM_LEFT;
                     break;
                  case BOTTOM_LEFT:
                     var1 = aCN.b.TOP_LEFT;
                     break;
                  case BOTTOM_RIGHT:
                     var1 = aCN.b.TOP_RIGHT;
                     break;
                  case TOP_RIGHT:
                     var1 = aCN.b.BOTTOM_RIGHT;
               }
            }
         }

         float var7 = this.brd();
         float var8;
         if (var7 == 0.0F && var6 != aCN.c.QUAD) {
            var8 = var1.horizontal * var6.horizontal + var1.vertical * var6.vertical;
         } else {
            var2 += var4 * var1.horizontal * var6.horizontal;
            var3 += var5 * var1.vertical * var6.vertical;
            var8 = (float)((db.getInstance().eW().bAq() * (Math.round(10.0F * var7) / 5.0) - var2 * 10.0F - var3 * 10.0F) % 2000.0) / 1000.0F;
            if (var8 > 1.0F) {
               var8--;
               var8 = 1.0F - var8;
            }
         }

         return this.dJ(var8);
      }
   }

   private int dJ(float var1) {
      float var2 = this.bqZ();
      float var3 = this.bra();
      float var4 = this.brb();
      float var5 = this.bqW().getRed() / 255.0F;
      float var6 = this.bqW().getGreen() / 255.0F;
      float var7 = this.bqW().getBlue() / 255.0F;
      float var8 = XG.e(var1, var2, var5);
      float var9 = XG.e(var1, var3, var6);
      float var10 = XG.e(var1, var4, var7);
      return net.badlion.clientcommon.util.W.S((int)(this.getAlpha() * 255.0F), (int)(var8 * 255.0F), (int)(var9 * 255.0F), (int)(var10 * 255.0F));
   }

   public float bqZ() {
      return this.color.getRed() / 255.0F;
   }

   public float bra() {
      return this.color.getGreen() / 255.0F;
   }

   public float brb() {
      return this.color.getBlue() / 255.0F;
   }

   public float getAlpha() {
      return this.color.getAlpha() / 255.0F;
   }

   public aCN() {
      this(-1);
   }

   public aCN(int var1) {
      this.color = new net.badlion.clientcommon.util.U(
         net.badlion.clientcommon.util.W.getRed(var1),
         net.badlion.clientcommon.util.W.getGreen(var1),
         net.badlion.clientcommon.util.W.getBlue(var1),
         net.badlion.clientcommon.util.W.getAlpha(var1)
      );
      this.css = new MutableInt(var1);
   }

   public aCN(int var1, boolean var2) {
      this(var1);
      this.enabled = var2;
   }

   public aCN(boolean var1) {
      this();
      this.enabled = var1;
   }

   public aCN(net.badlion.clientcommon.util.U var1) {
      this.color = new net.badlion.clientcommon.util.U(var1);
   }

   public aCN(float var1, float var2, float var3, float var4) {
      this.color = new net.badlion.clientcommon.util.U((int)(var1 * 255.0F), (int)(var2 * 255.0F), (int)(var3 * 255.0F), (int)(var4 * 255.0F));
   }

   public void init() {
      this.hN(net.badlion.clientcommon.util.W.c(this.color));
   }

   public aCN(net.badlion.clientcommon.util.U var1, net.badlion.clientcommon.util.U var2) {
      this.mode = aCN.a.BREATHING;
      this.breathingColorStart = new net.badlion.clientcommon.util.U(var1);
      this.breathingColorEnd = new net.badlion.clientcommon.util.U(var2);
      this.color = new net.badlion.clientcommon.util.U(var1);
   }

   public aCN(aCN.a var1) {
      this.mode = var1;
   }

   public void awq() {
      if (this.mode == null) {
         this.mode = aCN.a.STATIC;
      }

      this.tL = System.currentTimeMillis();
      switch (this.mode) {
         case RAINBOW:
         case CHROMA:
            this.brf();
            break;
         case BREATHING:
            this.bre();
      }

      if (this.csu > 0) {
         this.csu--;
      }
   }

   @Deprecated
   public int brc() {
      if (!this.enabled) {
         return net.badlion.clientcommon.util.W.c(this.Ay());
      } else {
         MutableInt var1 = this.css;
         int var2;
         if (var1 != null && (var2 = var1.intValue()) != -1) {
            return var2;
         } else {
            var2 = net.badlion.clientcommon.util.W.c(this.color);
            this.hN(var2);
            return var2;
         }
      }
   }

   public int Z(float var1, float var2) {
      if (!this.enabled) {
         return net.badlion.clientcommon.util.W.c(csr);
      } else {
         return this.mode == aCN.a.CHROMA
            ? net.badlion.clientcommon.util.W.o(net.badlion.clientcommon.util.W.a(this.colorModeSpeed, var1, var2), this.getAlpha())
            : this.brc();
      }
   }

   public void setColor(int var1) {
      this.color = new net.badlion.clientcommon.util.U(
         net.badlion.clientcommon.util.W.getRed(var1),
         net.badlion.clientcommon.util.W.getGreen(var1),
         net.badlion.clientcommon.util.W.getBlue(var1),
         net.badlion.clientcommon.util.W.getAlpha(var1)
      );
      this.hN(var1);
   }

   public void set(float var1, float var2, float var3, float var4) {
      this.color.set((int)(var1 * 255.0F), (int)var2 * 255, (int)var3 * 255, (int)var4 * 255);
      this.hN(net.badlion.clientcommon.util.W.c(this.color));
   }

   public void hL(int var1) {
      this.secondaryColor = new net.badlion.clientcommon.util.U(
         net.badlion.clientcommon.util.W.getRed(var1),
         net.badlion.clientcommon.util.W.getGreen(var1),
         net.badlion.clientcommon.util.W.getBlue(var1),
         net.badlion.clientcommon.util.W.getAlpha(var1)
      );
   }

   public void b(net.badlion.clientcommon.util.U var1) {
      var1.setAlpha(this.color.getAlpha());
      this.color = var1;
      this.hN(net.badlion.clientcommon.util.W.c(this.color));
   }

   public void dK(float var1) {
      this.colorModeSpeed = var1;
   }

   public float brd() {
      return this.colorModeSpeed;
   }

   public void d(aCN.a var1) {
      this.mode = var1;
      this.csu = 20;
   }

   private void bre() {
      float var1 = 0.1F + db.getInstance().eW().eb(this.colorModeSpeed) * 0.9F;
      this.color.setAlpha((int)(255.0F * var1));
      this.hN(net.badlion.clientcommon.util.W.c(this.color));
   }

   private void brf() {
      int var1 = this.color.getAlpha();
      this.color.fromHSB(db.getInstance().eW().ea(this.colorModeSpeed), 0.95F, 0.95F);
      this.color.setAlpha(var1);
      this.hN(net.badlion.clientcommon.util.W.c(this.color));
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(boolean var1) {
      this.enabled = var1;
      if (this.agD != null) {
         this.agD.update(var1);
      }
   }

   public aCN K(aCN var1) {
      this.enabled = var1.enabled;
      this.color.b(var1.Ay());
      this.hN(var1.brc());
      this.mode = var1.bqU();
      if (var1.secondaryColor != null) {
         if (this.secondaryColor == null) {
            this.secondaryColor = new net.badlion.clientcommon.util.U();
         }

         this.secondaryColor.b(var1.secondaryColor);
      } else {
         this.secondaryColor = null;
      }

      if (var1.breathingColorStart != null) {
         if (this.breathingColorStart == null) {
            this.breathingColorStart = new net.badlion.clientcommon.util.U();
         }

         this.breathingColorStart.b(var1.breathingColorStart);
      } else {
         this.breathingColorStart = null;
      }

      if (var1.breathingColorEnd != null) {
         if (this.breathingColorEnd == null) {
            this.breathingColorEnd = new net.badlion.clientcommon.util.U();
         }

         this.breathingColorEnd.b(var1.breathingColorEnd);
      } else {
         this.breathingColorEnd = null;
      }

      this.breathingSpeed = var1.breathingSpeed;
      this.colorModeSpeed = var1.colorModeSpeed;
      this.gradientDirection = var1.gradientDirection;
      this.gradientFlip = var1.gradientFlip == null ? null : new MutableBoolean(var1.gradientFlip.getValue());
      this.up = var1.up;
      return this;
   }

   public aCN c(aCN var1, float var2) {
      float var3 = this.bqZ();
      float var4 = this.bra();
      float var5 = this.brb();
      float var6 = this.getAlpha();
      float var7 = var1.bqZ();
      float var8 = var1.bra();
      float var9 = var1.brb();
      float var10 = var1.getAlpha();
      float var11 = XG.e(var2, var3, var7);
      float var12 = XG.e(var2, var4, var8);
      float var13 = XG.e(var2, var5, var9);
      float var14 = XG.e(var2, var6, var10);
      aCN var15 = new aCN(var11, var12, var13, var14);
      var15.d(var2 < 0.5 ? this.mode : var1.mode);
      var15.dK(var2 < 0.5 ? this.colorModeSpeed : var1.colorModeSpeed);
      return var15;
   }

   public aCN dL(float var1) {
      this.color.setAlpha((int)(var1 * 255.0F));
      this.hN(net.badlion.clientcommon.util.W.c(this.color));
      return this;
   }

   public aCN e(aCN.a var1) {
      if (var1 != null) {
         this.cst = true;
         if (this.mode != var1) {
            this.mode = var1;
         }
      } else {
         this.cst = false;
      }

      return this;
   }

   public boolean brg() {
      return this.cst;
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof aCN)) {
         return false;
      } else {
         aCN var2 = (aCN)var1;
         if (this.mode != var2.mode) {
            return false;
         } else {
            return this.mode != aCN.a.STATIC && this.mode != aCN.a.BREATHING ? true : this.Ay().equals(var2.Ay());
         }
      }
   }

   @Override
   public int hashCode() {
      if (this.mode == aCN.a.STATIC) {
         return Objects.hash(this.color);
      } else {
         return this.mode == aCN.a.BREATHING ? Objects.hash(this.breathingColorStart, this.breathingColorEnd) : Objects.hash(this.mode);
      }
   }

   public void Q(net.badlion.clientcommon.util.cx<Boolean> var1) {
      this.agD = var1;
   }

   public String brh() {
      return Integer.toHexString(this.color.getRed()).toUpperCase(Locale.ROOT)
         + Integer.toHexString(this.color.getGreen()).toUpperCase(Locale.ROOT)
         + Integer.toHexString(this.color.getBlue()).toUpperCase(Locale.ROOT)
         + " Opacity: "
         + Math.round(this.color.getAlpha() / 255.0 * 100.0)
         + "%";
   }

   public boolean zM() {
      return this.color.getAlpha() == 0;
   }

   public long bri() {
      return this.tL;
   }

   public boolean brj() {
      return this.bqU() == aCN.a.CHROMA;
   }

   public aCN brk() {
      aCN var1 = new aCN();
      var1.K(this);
      return var1;
   }

   public boolean hM(int var1) {
      if (this.lastTick != var1) {
         this.lastTick = var1;
         return true;
      } else {
         return false;
      }
   }

   public void bind() {
      this.bO(0, 0);
   }

   public void bO(int var1, int var2) {
      if (this.brj()) {
         this.color.set(net.badlion.clientcommon.util.W.getChromaColor(this.brd(), var1, var2));
      }

      net.badlion.clientcommon.util.U var3 = this.Ay();
      db.iW.color(var3.getRed() / 255.0F, var3.getGreen() / 255.0F, var3.getBlue() / 255.0F, var3.getAlpha() / 255.0F);
   }

   private void hN(int var1) {
      MutableInt var2 = this.css;
      if (var2 == null) {
         this.css = new MutableInt(var1);
      } else {
         var2.setValue(var1);
      }
   }

   public aCN brl() {
      return new aCN(this.color.bAW());
   }

   public static enum a {
      BREATHING(LC.cW("Breathing")),
      RAINBOW(LC.cW("Rainbow")),
      STATIC(LC.cW("Static")),
      CHROMA(LC.cW("Chroma")),
      GRADIENT(LC.cW("Gradient"));

      private static final aCN.a[] VALUES = values();
      private static final aCN.a[] NO_OPACITY_NO_GRADIENT = new aCN.a[]{RAINBOW, STATIC, CHROMA};
      private static final aCN.a[] OPACITY_NO_GRADIENT = new aCN.a[]{BREATHING, RAINBOW, STATIC, CHROMA};
      private static final aCN.a[] NO_OPACITY_GRADIENT = new aCN.a[]{RAINBOW, STATIC, CHROMA, GRADIENT};
      private final String label;

      private a(String var3) {
         this.label = var3;
      }

      public static aCN.a[] getAvailableOptions(boolean var0, boolean var1) {
         if (!var0 && !var1) {
            return NO_OPACITY_NO_GRADIENT;
         } else if (var0 && !var1) {
            return OPACITY_NO_GRADIENT;
         } else {
            return !var0 && var1 ? NO_OPACITY_GRADIENT : VALUES;
         }
      }

      @Override
      public String toString() {
         return LC.translate(this.label);
      }
   }

   public static enum b {
      TOP_LEFT(0.0F, 0.0F),
      BOTTOM_LEFT(0.0F, 1.0F),
      BOTTOM_RIGHT(1.0F, 1.0F),
      TOP_RIGHT(1.0F, 0.0F);

      public final float horizontal;
      public final float vertical;

      private b(float var3, float var4) {
         this.horizontal = var3;
         this.vertical = var4;
      }

      public boolean isLeft() {
         return this == TOP_LEFT || this == BOTTOM_LEFT;
      }

      public boolean isTop() {
         return this == TOP_LEFT || this == TOP_RIGHT;
      }
   }

   public static enum c {
      HORIZONTAL(LC.cW("Horizontal"), 1.0F, 0.0F),
      VERTICAL(LC.cW("Vertical"), 0.0F, 1.0F),
      QUAD(LC.cW("4-Way"), 1.0F, 1.0F);

      private final String label;
      public final float horizontal;
      public final float vertical;

      private c(String var3, float var4, float var5) {
         this.label = var3;
         this.horizontal = var4;
         this.vertical = var5;
      }

      @Override
      public String toString() {
         return LC.translate(this.label);
      }
   }
}
