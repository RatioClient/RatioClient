package net.badlion.a;
import mc.*;

import java.util.Iterator;
import java.util.LinkedList;

public class AY extends zu<AY> {
   private final aCN color;
   private int YS;
   private Bb YT;
   private zT<?> YU;
   private boolean sz;
   private boolean YV;
   private net.badlion.clientcommon.util.co<Boolean> YW;
   private net.badlion.clientcommon.util.cx<aCN> YX;
   private net.badlion.clientcommon.util.cx<aCN> Pk;
   private net.badlion.clientcommon.util.cx<aCN> YY;
   private aCN YZ;
   private boolean Za;
   private boolean Zb;
   private boolean Zc;
   private boolean Zd;
   private net.badlion.clientcommon.util.cx<WY> Ze;

   public AY(aCN var1) {
      this(var1, true);
   }

   public AY(aCN var1, boolean var2) {
      this(var1, var2, false, false);
   }

   public AY(aCN var1, boolean var2, boolean var3, boolean var4) {
      this.color = var1;
      if (!var2) {
         this.color.dL(1.0F);
      }

      this.YS = var1.brc();
      this.Zb = var2;
      this.Zc = var3;
      this.Zd = var4;
      this.Ci();
      this.bT("color-picker");
      this.a(new Kc[]{Kc.RENDER, Kc.TICK, Kc.MOUSE_CLICK, Kc.LOSE_FOCUS, Kc.CURSOR_TYPE});
   }

   public AY(WY var1, net.badlion.clientcommon.util.cx<WY> var2) {
      this.color = new aCN(var1.getColor()).dL(1.0F);
      this.Ze = var2;
      this.Cj();
      this.bT("color-picker");
      this.a(new Kc[]{Kc.RENDER, Kc.TICK, Kc.MOUSE_CLICK, Kc.LOSE_FOCUS, Kc.CURSOR_TYPE});
   }

   @Override
   protected void nR() {
      super.nR();
      if (this.sz) {
         this.bI(false);
      }
   }

   public void Ch() {
      if (this.sz) {
         this.bI(true);
      }

      if (this.YT instanceof Bc) {
         this.Cj();
      } else {
         this.Ci();
      }

      if (!this.sz) {
         this.bI(true);
      }
   }

   private void Ci() {
      if (this.YT != null) {
         ((zu)this.YT).rE();
         if (this.YU != null) {
            this.YU.x((zu<?>)this.YT);
         }
      }

      this.YU = new zT<zT<zT<zT<?>>>>().a(this).a(new Ku(this.width + 10.0F), new Ku(-this.height)).bT("color-picker-sb");
      this.YU.y((zu<?>)(this.YT = new AZ(this.color, this.Zb, this.Zc, this.Zd, this)));
   }

   private void Cj() {
      if (this.YT != null) {
         ((zu)this.YT).rE();
         if (this.YU != null) {
            this.YU.x((zu<?>)this.YT);
         }
      }

      this.YU = new zT<zT<zT<zT<?>>>>().a(this).a(new Ku(this.width + 10.0F), new Ku(-this.height)).bT("mc-color-picker-sb");
      this.YT = new Bc(var1 -> {
         if (this.Ze != null) {
            this.Ze.update(var1);
         }

         this.color.setColor(var1.getColor());
         this.color.dL(1.0F);
         this.bI(false);
      });
      this.YU.y((zu<?>)this.YT);
   }

   @Override
   public void init() {
      super.init();
      this.YU.a(new Ku(this.width + 10.0F), new Ku(-this.height));
   }

   @Override
   public void no() {
      super.no();
      this.YU.a(new Ku(this.width + 10.0F), new Ku(-this.height));
   }

   @Override
   public void f(float var1, float var2, float var3, float var4) {
      super.f(var1, var2, var3, var4);
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      gM var2 = this.nv();
      if (this.YV) {
         db.iW.adT();
         db.iW.adZ();
         gI.a(this.x, this.y, this.width, this.height, gP.vo.nz());
      } else {
         Ji var3 = var2.oe();
         float var4 = var3.IB();
         if (this.color.isEnabled() && !this.Za) {
            gI.b(this.x, this.y, this.width, this.height, var4, this.color);
         } else if (this.YZ != null) {
            gI.b(this.x, this.y, this.width, this.height, var4, this.YZ);
         } else {
            aCN var5 = new aCN().K(var2.op().Il());
            var5.Ay().setAlpha(150);
            net.badlion.clientcommon.util.ap.a(
               new float[]{this.x, this.y + var4, this.x + this.width, this.y + this.height - var4}, 1.0F, var5.Ay(), true, false
            );
            net.badlion.clientcommon.util.ap.a(
               new float[]{this.x, this.y + this.height - var4, this.x + this.width, this.y + var4}, 1.0F, var5.Ay(), true, false
            );
         }

         this.a(var2.op(), var3);
      }

      this.YT.bL(this.sz);
      if (this.sz) {
         this.YT.ax(this.y + this.height / 2.0F);
      }
   }

   @Override
   public void tick() {
      super.tick();
      this.color.awq();
      if (this.Pk != null && this.YS != this.color.brc()) {
         this.YS = this.color.brc();
         this.Pk.update(this.color);
      }
   }

   @Override
   public void o(int var1, int var2, int var3) {
      if (this.sz && !this.H(var1, var2) && !this.YU.H(var1, var2)) {
         this.bI(false);
      }

      super.o(var1, var2, var3);
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      if (this.H(var1, var2)) {
         this.bI(false);
         return true;
      } else {
         return super.m(var1, var2, var3);
      }
   }

   public void bI(boolean var1) {
      if (var1 || this.YW == null || this.YW.get()) {
         if (this.sz) {
            this.getChildren().clear();
            this.YU.rE();
            if (!var1 && this.YY != null) {
               this.YY.update(this.color);
            }

            this.Ck();
         } else {
            this.y(this.YU);
            this.YU.k(this.Hv);
            this.YU.bm(true);
            if (!var1) {
               this.YT.Cx();
            }

            if (!var1 && this.YX != null) {
               this.YX.update(this.color);
            }

            this.YT.forceUpdate();
         }

         this.sz = !this.sz;
      }
   }

   public void Ck() {
      if (this.color.isEnabled() && !this.Za) {
         LinkedList var1 = db.getInstance().getWrapper().getActiveModProfile().getRecentModColors();
         Iterator var2 = var1.iterator();

         while (var2.hasNext()) {
            aCN var3 = (aCN)var2.next();
            if (var3.hashCode() == this.color.hashCode()) {
               var2.remove();
            }
         }

         while (var1.size() > 12) {
            var1.removeLast();
         }

         aCN var4 = new aCN().K(this.color);
         var1.addFirst(var4);
      }
   }

   @Override
   public gG.a B(int var1, int var2) {
      return this.H(var1, var2) ? gG.a.HAND : super.B(var1, var2);
   }

   public AY k(net.badlion.clientcommon.util.co<Boolean> var1) {
      this.YW = var1;
      return this;
   }

   public AY g(net.badlion.clientcommon.util.cx<aCN> var1) {
      this.YX = var1;
      return this;
   }

   public AY h(net.badlion.clientcommon.util.cx<aCN> var1) {
      this.Pk = var1;
      return this;
   }

   public AY i(net.badlion.clientcommon.util.cx<aCN> var1) {
      this.YY = var1;
      return this;
   }

   public AY h(aCN var1) {
      this.YZ = var1;
      return this;
   }

   public AY bJ(boolean var1) {
      this.YV = var1;
      return this;
   }

   @Override
   public aCN getColor() {
      return this.color;
   }

   public void forceUpdate() {
      this.YT.forceUpdate();
   }

   public Bb Cl() {
      return this.YT;
   }

   public zT<?> Cm() {
      return this.YU;
   }

   public AY bK(boolean var1) {
      this.Za = var1;
      return this;
   }

   public boolean isOpen() {
      return this.sz;
   }
}
