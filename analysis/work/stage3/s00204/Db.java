package net.badlion.a;
import mc.*;

import com.google.common.base.Function;
import java.util.ArrayList;
import java.util.List;

public abstract class Db<T, K extends Db<T, K>> extends Ay<K> {
   protected Ae<?> CF;
   protected Ah<?> aco;
   protected Dv<?> acp;
   protected Av acq;
   private final List<De<T, ?>> abQ = new ArrayList<>();
   private final net.badlion.clientcommon.util.cx<T> Ln;
   protected final Function<T, String> YJ;
   private T acr;
   protected boolean acs = true;
   protected boolean act;
   private Ks.a acu = Ks.a.LEFT;
   private boolean sz;
   private boolean acv = true;
   private final int acw = 5;
   private boolean acx = false;

   public Db(T var1, String var2, net.badlion.clientcommon.util.cx<T> var3) {
      this((T)var1, var2, var3, new Dc());
   }

   public Db(T var1, String var2, net.badlion.clientcommon.util.cx<T> var3, Function<T, String> var4) {
      this((T)var1, var2, var3, var4, false);
   }

   public Db(T var1, String var2, net.badlion.clientcommon.util.cx<T> var3, Function<T, String> var4, boolean var5) {
      this.acr = (T)var1;
      this.Ln = var3;
      this.YJ = var4;
      this.act = var5;
      this.a(new Kc[]{Kc.RENDER, Kc.MOUSE_CLICK, Kc.LOSE_FOCUS, Kc.CURSOR_TYPE});
      this.bT("dropdown");
      if (var1 instanceof Df && !this.act) {
         this.y(this.CF = new Ae<Ae<Ae<Ae<?>>>>(((Df)var1).getTexture()).bT("dropdown-segment-icon").bx(true).a(Ae.a.BOTH));
      }

      this.d(new zu[]{this.aco = new Ah<Ah<Ah<?>>>(var2).bT("dropdown-title").BX(), this.acq = new Av(new Dd(this)).bT("dropdown-icon")});
      this.acp = new Dv<Dv<Dv<Dv<Dv<?>>>>>().bl(false).a(this).bT("dropdown-sub").aH(10);
   }

   public K h(int var1, boolean var2) {
      if (var2) {
         int var3 = var1 - this.Wf;
         this.acp.g(this.acp.getLayer() + var3, true);
      }

      return (K)super.g(var1, var2);
   }

   @Override
   public void init() {
      super.init();
      if (this.acs) {
         this.acp.b(this.nk(), this.nl(), new Kp(Float.MAX_VALUE), new Km(5.0F));
      } else {
         this.acp.a(new Ko(1.0F), new Kp(this.height * Math.min(this.abQ.size(), 5)));
      }

      this.acp.Bi();

      for (De var2 : this.abQ) {
         var2.g(this.acp.getLayer() + 1, true);
         this.acp.y(var2);
         var2.a(this.acp);
      }

      this.acp.k(this.Hv);
      this.acp.init();
      this.acp.ca(true);
   }

   @Override
   protected void nR() {
      super.nR();
      if (this.sz) {
         this.bX(false);
      }
   }

   @Override
   public void no() {
      super.no();
      if (this.sz) {
         this.Dz();
      }
   }

   @Override
   public void w(float var1, float var2) {
      super.w(var1, var2);
      if (this.sz) {
         this.acp.w(var1, var2 + this.Dx());
      }
   }

   @Override
   public void x(float var1, float var2) {
      super.x(var1, var2);
      if (this.sz) {
         this.acp.x(var1, var2);
      }
   }

   @Override
   public void onClick() {
      this.bX(!this.sz);
   }

   @Override
   public void o(int var1, int var2, int var3) {
      if (this.sz && !this.H(var1, var2) && !this.acp.H(var1, var2)) {
         this.bX(false);
      }
   }

   public void a(De<T, ?> var1) {
      this.abQ.add(var1);
   }

   public List<De<T, ?>> Df() {
      return this.abQ;
   }

   public void Dv() {
      this.abQ.clear();
   }

   public boolean isOpen() {
      return this.sz;
   }

   public void bX(boolean var1) {
      if (!var1 || !this.acx) {
         this.sz = var1;
         this.acq.ar(this.sz ? -180.0F : 0.0F);
         if (this.sz && this.Hv != null) {
            gL var2 = this.acp.Bj().Bz();
            if (var2 != null) {
               var2.nF();
            }

            this.Dz();
            this.acp.ca(false);
            db.getInstance().fI().q(this);
         } else {
            this.acp.ca(true);
            db.getInstance().fI().q(null);
         }
      }
   }

   public void h(T var1) {
      this.i((T)var1);
      this.bX(false);
      if (this.Ln != null) {
         this.Ln.update((T)var1);
      }
   }

   public net.badlion.clientcommon.util.cx<T> Dw() {
      return this.Ln;
   }

   public Db<T, K> c(Ks.a var1) {
      this.acu = var1;
      return this;
   }

   public Db<T, K> bY(boolean var1) {
      this.acs = var1;
      return this;
   }

   public T getSelectedValue() {
      return this.acr;
   }

   public void i(T var1) {
      this.acr = (T)var1;
      if (this.CF != null) {
         this.CF.cb(((Df)var1).getTexture());
      }

      if (this.YJ == null) {
         this.setTitle(this.acr.toString());
      } else {
         this.setTitle((String)this.YJ.apply(var1));
      }
   }

   public void aX(int var1) {
      this.i(this.abQ.get(var1).getValue());
   }

   public void setTitle(String var1) {
      this.aco.ca(var1);
   }

   public float Dx() {
      return this.acv ? this.height : -this.Dy();
   }

   public float Dy() {
      float var1 = this.acp.height;
      if (!this.acs) {
         var1 = Math.min(var1, 5.0F * this.height);
      }

      return var1;
   }

   @Override
   public gG.a B(int var1, int var2) {
      return this.H(var1, var2) ? gG.a.HAND : super.B(var1, var2);
   }

   private void Dz() {
      this.acp.moveTo(this.x, this.y + this.height);
      this.acp.bm(true);
      int var1 = db.minecraft.UI();
      if (this.y + this.height + this.Dy() > var1) {
         this.acv = false;
         this.acp.a(zc.TOP);
      } else {
         this.acv = true;
         this.acp.a(zc.BOTTOM);
      }

      this.acp.w(0.0F, this.Dx());
      if (this.acu == Ks.a.RIGHT) {
         this.acp.w(this.width - this.acp.width, 0.0F);
      }
   }

   public Dv<?> DA() {
      return this.acp;
   }

   public Db<T, K> bZ(boolean var1) {
      this.acx = var1;
      this.acq.bj(var1);
      return this;
   }

   public boolean isLocked() {
      return this.acx;
   }
}
