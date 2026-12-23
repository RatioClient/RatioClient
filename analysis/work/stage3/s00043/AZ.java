package net.badlion.a;
import mc.*;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class AZ extends Ab<AZ> implements Bb {
   private final zt Zf;
   private final zt Zg;
   private final aCN color;
   private final boolean Zb;
   private final boolean Zc;
   private float Zh;
   private float saturation;
   private float Zi;
   private float alpha;
   private final Be Zj;
   private final Bg Zk;
   private final Bg Zl;
   private final Ah<?> Zm;
   private final Ah<?> Zn;
   private final Ah<?> Zo;
   private final Ah<?> Zp;
   private final EC Zq;
   private AO<?> Zr;
   private AO<?> Zs;
   private boolean Zt = false;
   private float Zu = 0.0F;
   private List<Bd> Zv = new ArrayList<>();
   private AZ.a Zw = AZ.a.PRIMARY;
   private int Zx = this.Ct();
   private final AY Zy;

   public AZ(aCN var1, boolean var2, boolean var3, boolean var4, AY var5) {
      this.color = var1;
      this.Zy = var5;
      this.Zb = var2;
      this.Zc = var3;
      var4 &= var3;
      this.a(new Kc[]{Kc.RENDER, Kc.TICK, Kc.MOUSE_CLICK, Kc.MOUSE_HOVER});
      this.bT("color-picker-popup");
      this.a(var1.Ay(), var1.getAlpha());
      this.d(
         new zu[]{
            this.Zg = new zt().bT("color-picker-popup-color-gradient-buttons").d(new zu[]{this.Zr = new AO<AO<AO<?>>>(LC.b("Primary")).f(() -> {
               if (this.Zr != null && this.Zs != null) {
                  this.Zr.bT("color-picker-gradient-button-active");
                  this.Zs.bU("color-picker-gradient-button-active");
               }

               this.Zw = AZ.a.PRIMARY;
               this.forceUpdate();
            }).c(new String[]{"color-picker-gradient-button", "color-picker-gradient-button-active"}), this.Zs = new AO<AO<AO<?>>>(LC.b("Secondary")).f(() -> {
               if (this.Zr != null && this.Zs != null) {
                  this.Zs.bT("color-picker-gradient-button-active");
                  this.Zr.bU("color-picker-gradient-button-active");
               }

               this.Zw = AZ.a.SECONDARY;
               this.forceUpdate();
            }).bT("color-picker-gradient-button")}),
            this.Zj = new Be(this).bT("color-picker-popup-color-square"),
            this.Zk = new Bh(this).bT("color-picker-popup-color-slider"),
            this.Zl = new Bi(this).bT("color-picker-popup-color-slider"),
            new zt()
               .bT("color-picker-popup-color-presets")
               .d(
                  new zu[]{
                     new Ah("S").bT("color-picker-popup-presets-text"),
                     new CX().bT("color-picker-popup-presets-divider"),
                     this.i(new aCN(-65536)),
                     this.i(new aCN(-16454869)),
                     this.i(new aCN(-15650305)),
                     this.i(new aCN(-329216)),
                     this.i(new aCN(-438268)),
                     this.i(new aCN(-4980481)),
                     this.i(new aCN(-3815995)),
                     new Ah("R").bT("color-picker-popup-presets-text"),
                     new CX().bT("color-picker-popup-presets-divider")
                  }
               )
               .l(this.Cn()),
            new zt()
               .bT("color-picker-popup-effect")
               .d(
                  new zu[]{
                     new Ah(LC.b("Effect:")).bT("color-picker-popup-effect-title"),
                     new Dz<>(this.color.bqU(), aCN.a.getAvailableOptions(var2, var3), var1x -> {
                        if (!this.color.brg()) {
                           this.color.d(var1x);
                           this.Cp();
                           this.Zy.Ch();
                        }
                     }, var1x -> var1x.toString() + (this.color.brg() ? LC.b(" (Forced)") : "")).bZ(this.color.brg()).bT("color-picker-popup-effect-dropdown"),
                     new Ah(LC.b("Hex:")).bT("color-picker-popup-effect-title"),
                     ((Ab)new Ab().bT("color-picker-popup-effect-input-container"))
                        .d(new zu[]{this.Zq = new EC.a().w(new Ba(this)).cj("FFFFFF").b(ES.aff).bg(6).DX().bT("color-picker-popup-effect-input")})
                  }
               ),
            new zt()
               .bT("color-picker-popup-info")
               .d(
                  new zu[]{
                     this.Zm = new Ah<Ah<?>>("R: " + this.color.Ay().getRed()).bT("color-picker-popup-info-text"),
                     this.Zn = new Ah<Ah<?>>("G: " + this.color.Ay().getGreen()).bT("color-picker-popup-info-text"),
                     this.Zo = new Ah<Ah<?>>("B: " + this.color.Ay().getBlue()).bT("color-picker-popup-info-text"),
                     this.Zp = new Ah<Ah<?>>("A: " + (int)(this.color.Ay().getAlpha() / 255.0 * 100.0) + "%").bT("color-picker-popup-info-text")
                  }
               ),
            this.Zf = new zt()
               .bT("color-picker-popup-slider-anchor")
               .d(
                  new zu[]{
                     ((Ah)new Ah("Speed:").bT("color-picker-popup-effect-title")).bT("color-picker-popup-effect-title-speed"),
                     new zt()
                        .bT("color-picker-popup-slider-container")
                        .y(new Ir((Iq.a)((var1x, var2x) -> this.color.dK(var2x))).bT("color-picker-popup-slider").D(0.0F, 1.0F).aR(0.1F).aQ(this.color.brd()))
                  }
               ),
            !var4 ? null : new Ah(LC.b("Order:")).bT("color-picker-popup-effect-title"),
            !var4 ? null : new IB(this.color.bqX(), aCN.c.values(), this.color::a).bT("color-picker-popup-effect-swipe"),
            !var4
               ? null
               : new zt()
                  .bT("color-picker-popup-flip-anchor")
                  .d(new zu[]{new Ar(this.color.bqY()).bT("color-picker-popup-checkbox"), new Ah(LC.b("Flip")).bT("color-picker-popup-effect-flip")})
         }
      );
      aCN.a var6 = this.color.bqU();
      this.Zf.bj(var6 == aCN.a.STATIC);
      zT var7 = this.Zy.Cm();
      if (var6 != aCN.a.GRADIENT) {
         this.Zr.bj(true);
         this.Zs.bj(true);
         this.Zg.bj(true);
         this.Zg.x(this.Zr);
         this.Zg.x(this.Zs);
         this.x(this.Zg);
         var7.bU("color-picker-sb");
         var7.bU("color-picker-sb-extra");
         var7.bU("color-picker-sb-gradient");
         var7.bU("color-picker-sb-gradient-extra");
         if (this.Zf.isHidden()) {
            var7.bT("color-picker-sb");
         } else {
            var7.bT("color-picker-sb-extra");
         }
      } else {
         if (!this.Zg.getChildren().contains(this.Zr)) {
            this.Zg.y(this.Zr);
         }

         if (!this.Zg.getChildren().contains(this.Zs)) {
            this.Zg.y(this.Zs);
         }

         if (!this.getChildren().contains(this.Zg)) {
            this.y(this.Zg);
         }

         this.Zr.bj(false);
         this.Zs.bj(false);
         this.Zg.bj(false);
         var7.bU("color-picker-sb");
         var7.bU("color-picker-sb-extra");
         var7.bU("color-picker-sb-gradient");
         var7.bU("color-picker-sb-gradient-extra");
         if (var4) {
            var7.bT("color-picker-sb-gradient-extra");
         } else {
            var7.bT("color-picker-sb-gradient");
         }
      }

      if (!var2) {
         this.Zl.bj(true);
         this.Zp.bj(true);
      }

      this.Wg = false;
      this.g(10, true);
   }

   @Override
   public void init() {
      super.init();
      this.Cr();
      this.Cs();
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      return this.H(var1, var2);
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      return !var3 && this.H(var1, var2);
   }

   @Override
   public void a(IR var1) {
      int var2 = this.Ct();
      if (var2 != this.Zx) {
         this.Co();
      }

      this.Zx = var2;
      super.a(var1);
      if (this.Zt) {
         float var3 = this.Zu;
         gM var4 = this.nv();
         db.iW.adZ();
         db.iW.aW(770, 771);
         db.iW.aen();
         net.badlion.clientcommon.util.W.a(var4.op().Io().Ay());
         db.ja.a(4, Wf.a.POSITION);
         db.ja.A(this.x, var3 - 10.0F, 0.0).endVertex();
         db.ja.A(this.x - 10.0F, var3, 0.0).endVertex();
         db.ja.A(this.x, var3 + 10.0F, 0.0).endVertex();
         db.ja.RH();
         net.badlion.clientcommon.util.W.a(var4.getColor().Ay());
         db.ja.a(4, Wf.a.POSITION);
         db.ja.A(this.x, var3 - 8.0F, 0.0).endVertex();
         db.ja.A(this.x - 8.0F, var3, 0.0).endVertex();
         db.ja.A(this.x, var3 + 8.0F, 0.0).endVertex();
         db.ja.RH();
         db.iW.aei();
         db.iW.aem();
         db.iW.aea();
         db.iW.dg(7424);
      }
   }

   @Override
   public void f(float var1, float var2, float var3, float var4) {
      if (this.Wj) {
         super.f(var1, var2, var3, var4);
      }
   }

   public List<Bd> Cn() {
      this.Zv = new ArrayList<>();

      for (int var1 = 0; var1 < 7; var1++) {
         this.Zv.add(this.i(this.aL(var1)));
      }

      return this.Zv;
   }

   private void Co() {
      for (int var1 = 0; var1 < this.Zv.size(); var1++) {
         this.Zv.get(var1).a(this.aL(var1));
      }
   }

   private Bd i(aCN var1) {
      return new Bd(var1, var1x -> {
         this.a(var1x.Ay(), var1x.getAlpha());
         this.Cp();
         this.a(var1x.bqU());
         this.Cr();
         this.Zy.Ch();
      }).bT("color-picker-popup-presets-color");
   }

   public void a(aCN.a var1) {
      this.color.d(var1);
   }

   @Override
   public void forceUpdate() {
      this.alpha = this.color.getAlpha();
      this.a(this.Cq(), this.alpha);
      this.Cr();
      this.Cs();
      this.Cd();
   }

   public void Cp() {
      Color var1 = net.badlion.clientcommon.util.W.J(this.Zh, this.saturation, this.Zi);
      int var2 = (int)Long.parseLong(
         String.format(Locale.ROOT, "%02x%02x%02x%02x", (int)(this.alpha * 255.0F), var1.getRed(), var1.getGreen(), var1.getBlue()), 16
      );
      if (this.color.bqU() == aCN.a.GRADIENT && this.Zw == AZ.a.SECONDARY) {
         this.color.hL(var2);
      } else {
         this.color.setColor(var2);
      }

      this.color.Ay().setAlpha((int)(this.alpha * 255.0F));
      this.color.setColor(net.badlion.clientcommon.util.W.c(this.color.Ay()));
      this.color.bqW().setAlpha((int)(this.alpha * 255.0F));
      this.Cd();
      this.Cs();
   }

   public void a(net.badlion.clientcommon.util.U var1, float var2) {
      int var3 = var1.getRed();
      int var4 = var1.getGreen();
      int var5 = var1.getBlue();
      this.alpha = var2;
      float[] var6 = Color.RGBtoHSB(var3, var4, var5, null);
      this.Zh = var6[0];
      this.saturation = var6[1];
      this.Zi = var6[2];
   }

   private void Cd() {
      net.badlion.clientcommon.util.U var1 = this.Cq();
      this.Zm.ca("R: " + var1.getRed());
      this.Zn.ca("G: " + var1.getGreen());
      this.Zo.ca("B: " + var1.getBlue());
      int var2 = (int)(this.alpha * 100.0);
      this.Zp.ca("A: " + var2 + "%");
   }

   private net.badlion.clientcommon.util.U Cq() {
      return this.color.bqU() == aCN.a.GRADIENT && (this.color.bqU() != aCN.a.GRADIENT || this.Zw != AZ.a.PRIMARY) ? this.color.bqW() : this.color.Ay();
   }

   private aCN aL(int var1) {
      return db.getInstance()
         .getWrapper()
         .getActiveModProfile()
         .getRecentModColors()
         .stream()
         .filter(var1x -> var1x.getAlpha() == 1.0F || this.Zb)
         .filter(var1x -> var1x.bqU() != aCN.a.GRADIENT || this.Zc)
         .skip(var1)
         .findFirst()
         .orElse(null);
   }

   private void Cr() {
      this.Zj.A(this.saturation, this.Zi);
      this.Zk.h(this.Zh);
      this.Zl.h(1.0F - this.alpha);
   }

   private void Cs() {
      net.badlion.clientcommon.util.U var1 = this.Cq();
      String var2 = String.format(Locale.ROOT, "%02x%02x%02x", var1.getRed(), var1.getGreen(), var1.getBlue()).toUpperCase(Locale.US);
      if (!this.Zq.DU().equals(var2)) {
         this.Zq.cf(var2);
      }
   }

   private int Ct() {
      return db.getInstance().getWrapper().getActiveModProfile().getRecentModColors().hashCode();
   }

   @Override
   public void tick() {
      for (aCN var2 : db.getInstance().getWrapper().getActiveModProfile().getRecentModColors()) {
         var2.awq();
      }
   }

   public void au(float var1) {
      this.Zh = var1;
      this.Cp();
   }

   public void av(float var1) {
      this.saturation = var1;
      this.Cp();
   }

   public void aw(float var1) {
      this.Zi = var1;
      this.Cp();
   }

   public void setAlpha(float var1) {
      this.alpha = var1;
      this.Cp();
   }

   @Override
   public aCN getColor() {
      return this.color;
   }

   public float Cu() {
      return this.Zh;
   }

   public float Cv() {
      return this.saturation;
   }

   public float Cw() {
      return this.Zi;
   }

   public float getAlpha() {
      return this.alpha;
   }

   @Override
   public void bL(boolean var1) {
      this.Zt = var1;
   }

   @Override
   public void ax(float var1) {
      this.Zu = var1;
   }

   @Override
   public void Cx() {
      this.c(new yX(zc.RIGHT, 100L, 12));
      this.AY();
   }

   private static enum a {
      PRIMARY,
      SECONDARY;
   }
}
