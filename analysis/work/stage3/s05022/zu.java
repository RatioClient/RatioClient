package net.badlion.a;
import mc.*;

import com.google.common.annotations.VisibleForTesting;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class zu<T extends zu<?>> extends gH<T> implements Kd {
   private static final Logger LOGGER = LogManager.getLogger(zu.class);
   public static boolean VT = true;
   private String VU;
   protected yM Hv;
   protected zu<?> VV;
   protected boolean VW;
   protected boolean VX;
   protected List<zu<?>> children = new ArrayList<>();
   protected Set<Kc> registeredEvents = EnumSet.noneOf(Kc.class);
   protected Set<Kc> VY = EnumSet.noneOf(Kc.class);
   protected boolean hidden;
   protected net.badlion.a.zw VZ;
   protected boolean Wa = false;
   private boolean Wb = true;
   private net.badlion.clientcommon.util.co<Boolean> Wc;
   public Ka Wd;
   protected Ka We;
   private boolean tH;
   public boolean tO;
   protected int Wf = 0;
   protected boolean Wg = true;
   protected final List<yV> Wh = new ArrayList<>();
   protected boolean Wi;
   protected boolean Wj;
   protected boolean Wk = false;
   protected Jc dd = null;

   public void init() {
      this.Br();
      gM var1 = this.nv();
      this.c(var1);
      this.AR();
      if (this.VZ != null) {
         this.VZ.a(this);
         Kj var2 = this.VZ.nk();
         Kj var3 = this.VZ.nl();
         boolean var4 = false;
         if (!(var2 instanceof Ko)) {
            this.VZ.K(1.0F);
            var4 = true;
         }

         if (!(var3 instanceof Ko)) {
            this.VZ.L(1.0F);
            var4 = true;
         }

         if (var4) {
            this.VZ.nx();
         }

         this.VZ.init();
      } else {
         for (zu var6 : this.children) {
            var6.init();
         }
      }
   }

   @Override
   public void no() {
      this.Br();
      this.Wd = null;
      if (this.sW == JZ.UNINITIALIZED) {
         this.init();
      }

      switch (this.sW) {
         case READY:
            this.AP();
            boolean var1 = this.AO();
            if (var1) {
               this.setPositions();
            }
         case PARENT:
         default:
            break;
         case CHILD:
            this.AP();
            this.AO();
            break;
         case DONE:
            if (this.VZ != null && this.VZ.ns() != JZ.DONE) {
               this.VZ.AO();
               this.VZ.setPositions();
            }

            this.AP();
      }
   }

   private boolean AO() {
      return this.VZ != null ? this.VZ.AO() : true;
   }

   private void AP() {
      for (zu var2 : this.getChildren()) {
         var2.AR();
         var2.no();
      }
   }

   @Override
   public void setPositions() {
      this.Br();
      super.setPositions();
      if (this.VZ != null) {
         if (this.sW == JZ.DONE) {
            this.VZ.setPositions();
         }
      } else {
         for (zu var2 : this.children) {
            var2.setPositions();
         }
      }
   }

   @Override
   public void a(JZ var1) {
      if (var1 != JZ.DONE || this.VZ == null || this.VZ.ns() == JZ.DONE) {
         if (var1 == JZ.DONE) {
            for (zu var3 : this.getChildren()) {
               if (var3.ns() == JZ.PARENT) {
                  return;
               }
            }
         }

         if (var1 != JZ.READY || this.nk().isInitialized() && this.nl().isInitialized()) {
            super.a(var1);
            if (this instanceof net.badlion.a.zw && this.sW == JZ.DONE) {
               this.VV.a(var1);
            }
         }
      }
   }

   public boolean AQ() {
      if (this.sW != JZ.DONE) {
         return false;
      } else {
         for (zu var2 : this.getChildren()) {
            if (!var2.AQ()) {
               return false;
            }
         }

         return true;
      }
   }

   public void d(Set<zu<?>> var1) {
      this.Br();
      if (this.sW != JZ.DONE) {
         var1.add(this);
      }

      if (this.VZ != null) {
         this.VZ.d(var1);
      }

      for (zu var3 : this.children) {
         var3.d(var1);
      }
   }

   public void invalidateSizes() {
      this.Br();
      this.nk().invalidate();
      this.nl().invalidate();
      gM var1 = this.nv();
      JX var2 = var1.nm();
      if (var2 != null) {
         var2.invalidateSizes();
      }

      JY var3 = var1.nn();
      if (var3 != null) {
         var3.invalidateSizes();
      }

      if (this.VZ != null) {
         this.VZ.invalidateSizes();
      }

      this.a(JZ.UNINITIALIZED);

      for (zu var5 : this.children) {
         var5.invalidateSizes();
      }
   }

   public void AR() {
      if (this.sW != JZ.DONE && this.sW != JZ.READY) {
         Kj var1 = this.nk();
         if (!var1.isInitialized() && !(var1 instanceof Kk)) {
            if (var1.Kz() == Kl.STANDALONE || var1.Kz() == Kl.CHILDREN) {
               var1.a(this.VV, this.Bg(), this, Kj.a.WIDTH);
            } else if (var1.Kz() == Kl.PARENT) {
               Kj var2 = this.Bg();
               if (var1 instanceof Kq && !((Kq)var1).isHorizontal()) {
                  var2 = this.Bh();
               }

               if (var2 != null && var2.isInitialized()) {
                  var1.a(this.VV, this.Bg(), this, Kj.a.WIDTH);
               }
            }
         }

         if (var1.isInitialized()) {
            this.setWidth(var1.Ky());
         }

         Kj var4 = this.nl();
         if (!var4.isInitialized()) {
            if (var4.Kz() == Kl.STANDALONE || var4.Kz() == Kl.CHILDREN) {
               var4.a(this.VV, this.Bh(), this, Kj.a.HEIGHT);
            } else if (var4.Kz() == Kl.PARENT) {
               Kj var3 = this.Bh();
               if (var4 instanceof Kq && ((Kq)var4).isHorizontal()) {
                  var3 = this.Bg();
               }

               if (var3 != null && var3.isInitialized()) {
                  var4.a(this.VV, this.Bh(), this, Kj.a.HEIGHT);
               }
            }
         }

         if (var4.isInitialized()) {
            this.x(var4.Ky());
         }

         if (var1 instanceof Kk && var4.isInitialized()) {
            var1.a(this.VV, this.Bg(), this, Kj.a.WIDTH);
            if (var1.isInitialized()) {
               this.setWidth(var1.Ky());
            }
         }

         if ((!var1.isInitialized() || !var4.isInitialized()) && !(this instanceof net.badlion.a.zw)) {
            if (var1.Kz() == Kl.CHILDREN || var4.Kz() == Kl.CHILDREN) {
               this.a(JZ.CHILD);
            } else if (var1.Kz() == Kl.FLEX || var4.Kz() == Kl.FLEX) {
               this.a(JZ.PARENT);
            }
         } else {
            this.a(JZ.READY);
         }
      }
   }

   public void AS() {
      this.Br();
      if (this.sW == JZ.DONE || this.sW == JZ.READY) {
         Kj var1 = this.nk();
         Kj var2 = this.nl();
         if (var1.Kz() == Kl.STANDALONE || var2.Kz() == Kl.STANDALONE) {
            this.a(JZ.READY);
         } else if (var1.Kz() == Kl.FLEX || var2.Kz() == Kl.FLEX) {
            this.a(JZ.PARENT);
         } else if (var1.Kz() == Kl.CHILDREN || var2.Kz() == Kl.CHILDREN) {
            this.a(JZ.CHILD);
         } else if (var1.Kz() == Kl.PARENT && var2.Kz() == Kl.PARENT) {
            zu var3 = this.Bd();
            if (var3 instanceof net.badlion.a.zw) {
               var3 = var3.Bd();
            }

            if (var3.ns() != JZ.READY) {
               this.a(JZ.UNINITIALIZED);
            } else {
               this.a(JZ.READY);
            }
         }
      }

      if (this.VZ != null) {
         this.VZ.AS();
      }

      for (zu var5 : this.children) {
         var5.AS();
      }
   }

   public void w(float var1, float var2) {
      this.Br();
      this.x = this.sU + var1;
      this.y = this.sV + var2;
      if (this.VZ != null) {
         this.VZ.w(var1, var2);
      }

      if (!this.tO) {
         List var3 = this.children;

         for (int var4 = 0; var4 < var3.size(); var4++) {
            ((zu)var3.get(var4)).w(var1, var2);
         }
      }
   }

   public void x(float var1, float var2) {
      this.Br();
      this.x += var1;
      this.y += var2;
      if (this.VZ != null) {
         this.VZ.x(var1, var2);
      }

      for (zu var4 : this.children) {
         var4.x(var1, var2);
      }
   }

   public void moveTo(float var1, float var2) {
      this.Br();
      float var3 = var1 - this.x;
      float var4 = var2 - this.y;
      this.x = var1;
      this.y = var2;
      if (this.VZ != null) {
         this.VZ.moveTo(var1, var2);
      }

      for (zu var6 : this.children) {
         var6.x(var3, var4);
      }
   }

   @Override
   public boolean a(Kc var1) {
      if (this.tO) {
         return false;
      } else {
         if (this.Hv != null && this.Hv.zG() != null && this.Hv.zG().Dl() != null) {
            zu var2 = this.Hv.zG().Dl().BP();
            if (var2.equals(this)) {
               return true;
            }

            if (var2.z(this)) {
               return true;
            }
         }

         if (this.AZ() && !this.Wh.isEmpty() && var1 == Kc.RENDER) {
            this.Wj = true;

            for (yV var3 : this.Wh) {
               if (!var3.t(this) && var3.r(this)) {
                  var3.s(this);
               }
            }

            this.Wj = false;
         }

         return !this.hidden;
      }
   }

   @Override
   public void c(IR var1) {
      if (this.Wk) {
         gI.te.JO().cS(false);
         gI.te.JN().cS(false);
      }

      this.b(var1);
      this.We = null;
      if (this.Wd != null) {
         net.badlion.clientcommon.util.cc.V((int)this.Wd.x1, (int)this.Wd.y1, (int)(this.Wd.x2 - this.Wd.x1), (int)(this.Wd.y2 - this.Wd.y1));
         gI.td = this.Wd;
         this.tH = true;
         this.We = this.Wd;
      }

      if (this.dd != null) {
         JM.ano.a(this.dd.If());
         JM.ano.bf(this.dd.Ig());
         JM.ano.bg(this.dd.getRadius());
         JM.ano.r(this.x, this.y, this.width, this.height);
      }
   }

   @Override
   public void a(IR var1) {
      if (this.Wc != null && this.Wc.get()) {
         net.badlion.clientcommon.util.aF.glTranslated(0.0, 0.0, 5.0);
         gI.tc += 5.0F;
         int var2 = 6;
         var2 = Math.round(var2 * db.getInstance().fu().hy().getScaleFactor());
         gI.b(this.x + this.width - var2, this.y - var2, var2 * 2, var2 * 2, var2, new aCN(-65536));
         net.badlion.clientcommon.util.aF.glTranslated(0.0, 0.0, -5.0);
         gI.tc -= 5.0F;
      }
   }

   @Override
   public void nO() {
      if (this.tH) {
         this.tH = false;
         net.badlion.clientcommon.util.cc.bCY();
      }

      this.Wd = null;
      gI.td = null;
      if (this.Wk) {
         gI.te.JO().cS(true);
         gI.te.JN().cS(true);
      }
   }

   @Override
   public void J(boolean var1) {
   }

   @Override
   public void tick() {
   }

   @Override
   public boolean a(int var1, int var2, int var3, Kd.a var4) {
      return false;
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      return false;
   }

   @Override
   public boolean n(int var1, int var2, int var3) {
      return false;
   }

   @Override
   public boolean aj(int var1) {
      return false;
   }

   @Override
   public void G(int var1, int var2) {
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      return false;
   }

   @Override
   public boolean d(char var1, int var2) {
      return false;
   }

   @Override
   public boolean e(char var1, int var2) {
      return false;
   }

   @Override
   public void o(int var1, int var2, int var3) {
   }

   @Override
   public gG.a B(int var1, int var2) {
      return null;
   }

   @Override
   public zu<?> nP() {
      return this;
   }

   @Override
   public boolean H(int var1, int var2) {
      float var3 = this.width;
      if (this.nv().ol()) {
         var3 = this.VV.width;
      }

      boolean var4 = net.badlion.clientcommon.util.ap.b(var1, var2, this.x, this.y, var3, this.height);
      Ka var5 = this.We;
      if (var5 == null && this.VZ != null) {
         var5 = this.VZ.We;
      }

      if (this.Wg) {
         if (this.tO) {
            return false;
         }

         for (zu var6 = this.VV; var5 == null && var6 != null && var6.Wg; var6 = var6.VV) {
            var5 = var6.We;
         }
      }

      if (var5 != null) {
         var4 &= net.badlion.clientcommon.util.ap.b(var1, var2, var5.x1, var5.y1, var5.x2 - var5.x1, var5.y2 - var5.y1);
      }

      return var4;
   }

   public void k(yM var1) {
      this.e(var1, false);
   }

   public void e(yM var1, boolean var2) {
      this.Br();
      if (!this.VW) {
         if (var1 == null) {
            if (!var2 || this.VV.Hv == null) {
               return;
            }

            var1 = this.VV.Hv;
         }

         for (Kc var4 : this.registeredEvents) {
            if (this.VY.isEmpty() || this.VY.contains(var4)) {
               var1.a(this.Wf, var4, this);
            }
         }

         if (this.VZ != null) {
            this.VZ.e(var1, true);
         }

         for (zu var6 : this.children) {
            var6.e(var1, true);
         }

         this.Hv = var1;
         this.VW = true;
         this.VX = var2;
      }
   }

   public void rE() {
      this.an(false);
   }

   public void an(boolean var1) {
      this.Br();
      if (this.VW) {
         for (Kc var3 : this.registeredEvents) {
            if (var1 && var3 == Kc.LOSE_FOCUS) {
               this.o(-1, -1, -1);
            }

            if (this.Hv != null) {
               this.Hv.b(this.Wf, var3, this);
            }
         }

         if (this.VZ != null) {
            this.VZ.an(true);
         }

         for (zu var5 : this.children) {
            var5.an(true);
         }

         this.VW = false;
         this.VX = var1;
      }
   }

   public boolean AT() {
      return this.VX;
   }

   protected final void c(Kc var1) {
      this.registeredEvents.add(var1);
   }

   protected final void a(Kc... var1) {
      for (Kc var5 : var1) {
         this.c(var5);
      }
   }

   public void AU() {
      this.Br();
      if (this.Hv != null) {
         for (Kc var2 : this.registeredEvents) {
            this.Hv.b(this.Wf, var2, this);
         }

         for (Kc var5 : this.registeredEvents) {
            if (this.VY.isEmpty() || this.VY.contains(var5)) {
               this.Hv.a(this.Wf, var5, this);
            }
         }

         if (this.VZ != null) {
            this.VZ.AU();
         }

         for (zu var6 : this.children) {
            var6.AU();
         }
      }
   }

   public T b(Kc... var1) {
      this.Br();
      this.VY.addAll(Arrays.asList(var1));
      if (this.VZ != null) {
         this.VZ.b(var1);
      }

      for (zu var3 : this.children) {
         var3.b(var1);
      }

      return (T)this;
   }

   public T AV() {
      this.Br();
      this.VY.clear();
      if (this.VZ != null) {
         this.VZ.AV();
      }

      for (zu var2 : this.children) {
         var2.AV();
      }

      return (T)this;
   }

   public final Set<Kc> AW() {
      return this.registeredEvents;
   }

   public boolean isHidden() {
      return this.hidden;
   }

   public T bj(boolean var1) {
      return this.f(var1, true);
   }

   public T f(boolean var1, boolean var2) {
      this.Br();
      if (this.hidden == var1) {
         return (T)this;
      } else {
         this.hidden = var1;
         if (this.Hv != null && !this.Hv.isClosed()) {
            this.J(!var1);
         }

         if (var2) {
            if (this.VZ != null) {
               this.VZ.bj(var1);
            }

            for (zu var4 : this.children) {
               if (var4.Bo()) {
                  var4.bj(var1);
               }
            }
         }

         return (T)this;
      }
   }

   public boolean AX() {
      return this.tO;
   }

   public T c(yV var1) {
      this.Wh.add(var1);
      return (T)this;
   }

   public T AY() {
      for (yV var2 : this.Wh) {
         var2.start();
      }

      return (T)this;
   }

   public T bk(boolean var1) {
      this.Wi = var1;
      return (T)this;
   }

   public boolean AZ() {
      dE var1 = db.getInstance().fu();
      return !this.Wi && var1.hK().isTrue();
   }

   public T a(net.badlion.a.zw.c var1, net.badlion.a.zw.d var2, net.badlion.a.zw.d var3) {
      return this.a(net.badlion.a.zw.b.ROW, var1, var2, var3);
   }

   public T a(net.badlion.a.zw.b var1, net.badlion.a.zw.c var2, net.badlion.a.zw.d var3, net.badlion.a.zw.d var4) {
      this.a(new JV(var1, var2, var3, var4));
      this.sZ = true;
      this.Bb();
      this.sZ = true;
      return (T)this;
   }

   public T bT(String var1) {
      super.an(var1);
      this.Bb();
      this.sZ = true;
      return (T)this;
   }

   public T c(String... var1) {
      super.b(var1);
      this.Bb();
      this.sZ = true;
      return (T)this;
   }

   public T bU(String var1) {
      super.ao(var1);
      this.Bb();
      this.sZ = true;
      return (T)this;
   }

   public T Ba() {
      super.nw();
      this.Bb();
      this.sZ = true;
      return (T)this;
   }

   public T Bb() {
      this.Br();
      gM var1 = this.nv();
      JV var2 = var1.nT();
      if (var2 != null) {
         if (this.VZ == null) {
            this.VZ = new net.badlion.a.zw(var2).a(this).bj(this.hidden).o(1.0F, 1.0F);
            this.VZ.w(this);
         } else {
            this.VZ.b(var2);
         }

         if (this.children.size() != 0) {
            this.VZ.l(this.children);
            this.children.clear();
         }
      } else if (!this.Wa && this.VZ != null) {
         if (this.VZ.getChildren().size() > 0) {
            this.l(new ArrayList<>(this.VZ.getChildren()));
         }

         this.VZ = null;
      }

      return (T)this;
   }

   public T c(Kj var1, Kj var2, Kj var3, Kj var4) {
      super.a(var1, var2, var3, var4);
      this.Bb();
      return (T)this;
   }

   @Override
   protected void b(IR var1) {
      super.b(var1);
      this.c(this.nv());
   }

   public T Bc() {
      return this.bl(true);
   }

   public T bl(boolean var1) {
      this.Wb = var1;
      return (T)this;
   }

   public zu<?> Bd() {
      return this.VV;
   }

   public void w(zu<?> var1) {
      this.VV = var1;
      if (this.Wb) {
         this.a(this.VV);
      }

      if (var1.tO && !this.tO) {
         this.nR();
      }
   }

   public float Be() {
      return this.VV == null ? 0.0F : this.VV.getWidth();
   }

   public float Bf() {
      return this.VV == null ? 0.0F : this.VV.getHeight();
   }

   @VisibleForTesting
   public Kj Bg() {
      if (this.VV == null) {
         return null;
      } else {
         return this.VV instanceof net.badlion.a.zw ? this.VV.Bg() : this.VV.nk();
      }
   }

   @VisibleForTesting
   public Kj Bh() {
      if (this.VV == null) {
         return null;
      } else {
         return this.VV instanceof net.badlion.a.zw ? this.VV.Bh() : this.VV.nl();
      }
   }

   public T x(zu<?> var1) {
      this.Br();
      if (this.VZ != null) {
         this.VZ.x(var1);
      } else {
         this.children.remove(var1);
      }

      return (T)this;
   }

   public T Bi() {
      this.Br();
      this.getChildren().clear();
      return (T)this;
   }

   public T y(zu<?> var1) {
      this.Br();
      if (var1 != null) {
         if (var1.getLayer() == 0) {
            var1.aH(this.Wf);
         }

         if (this.VZ != null) {
            this.VZ.y(var1);
         } else {
            var1.w(this);
            this.children.add(var1);
         }
      }

      return (T)this;
   }

   public T a(int var1, zu<?> var2) {
      this.Br();
      if (var2 != null) {
         if (var2.getLayer() == 0) {
            var2.aH(this.Wf);
         }

         if (this.VZ != null) {
            this.VZ.a(var1, var2);
         } else {
            var2.w(this);
            this.children.add(var1, var2);
         }
      }

      return (T)this;
   }

   public T d(zu<?>... var1) {
      if (var1 == null) {
         return (T)this;
      } else {
         for (zu var5 : var1) {
            this.y(var5);
         }

         return (T)this;
      }
   }

   public T l(Collection<? extends zu<?>> var1) {
      for (zu var3 : var1) {
         this.y(var3);
      }

      return (T)this;
   }

   public List<zu<?>> getChildren() {
      this.Br();
      return this.VZ != null ? this.VZ.getChildren() : this.children;
   }

   public void f(float var1, float var2, float var3, float var4) {
      this.Br();
      if (this.VV == null || !this.VV.tO) {
         boolean var5 = this.tO;
         this.tO = false;
         if (this.Hv == null || this.Hv.zG() == null || this.Hv.zG().Dl() == null || !this.Hv.zG().Dl().BP().equals(this)) {
            float var6 = Math.round(this.x);
            float var7 = Math.round(this.y);
            float var8 = Math.round(this.x + this.width);
            float var9 = Math.round(this.y + this.height);
            if ((var1 >= var8 || var3 <= var6 || var2 >= var9 || var4 <= var7) && !this.Bk()) {
               this.tO = this.Bo();
               if (!var5) {
                  this.nR();
               }
            } else {
               if (var1 > var6 || var3 < var8 || var2 > var7 || var4 < var9) {
                  this.Wd = new Ka(var1, var2, var3, var4);
               }

               float var10;
               float var11;
               float var12;
               float var13;
               if (this.Wd != null) {
                  var10 = this.Wd.x1;
                  var11 = this.Wd.y1;
                  var12 = this.Wd.x2;
                  var13 = this.Wd.y2;
               } else {
                  var10 = var6;
                  var11 = var7;
                  var12 = var8;
                  var13 = var9;
               }

               if (this.VZ != null) {
                  this.VZ.f(var10, var11, var12, var13);
               }

               if (var5) {
                  float var14 = this.x - this.sU;
                  float var15 = this.y - this.sV;

                  for (zu var17 : this.children) {
                     var17.w(var14, var15);
                  }
               }

               for (zu var19 : this.children) {
                  var19.f(var10, var11, var12, var13);
               }
            }
         }
      }
   }

   protected void nR() {
      this.tO = this.Bo();
      if (this.VZ != null) {
         this.VZ.nR();
      } else {
         for (zu var2 : this.children) {
            var2.nR();
         }
      }
   }

   public void nL() {
      this.Br();
      this.tO = false;
      this.Wd = null;
      if (this.VZ != null) {
         this.VZ.nL();
      }

      for (zu var2 : this.children) {
         var2.nL();
      }
   }

   public net.badlion.a.zw Bj() {
      return this.VZ;
   }

   public T aH(int var1) {
      return this.g(var1, false);
   }

   public T g(int var1, boolean var2) {
      this.Br();
      if (this.Wf == var1) {
         return (T)this;
      } else {
         yM var3 = this.Hv;
         if (var3 != null) {
            this.rE();
         }

         int var4 = var1 - this.Wf;
         this.Wf = var1;

         for (zu var6 : this.children) {
            if (var6.getLayer() == 0) {
               var6.g(var1, var2);
            } else if (var2) {
               var6.g(var6.getLayer() + var4, true);
            }
         }

         if (this.VZ != null) {
            this.VZ.g(var1, var2);
         }

         if (var3 != null) {
            this.k(var3);
         }

         return (T)this;
      }
   }

   public int getLayer() {
      return this.Wf;
   }

   public boolean isRegistered() {
      return this.VW;
   }

   public boolean Bk() {
      boolean var1 = false;

      for (yV var3 : this.Wh) {
         if (!var3.Ap()) {
            var1 = true;
         }
      }

      return var1;
   }

   public void Bl() {
      this.bm(false);
   }

   public void bm(boolean var1) {
      this.Br();
      if (!(this.nk() instanceof Kg) && !(this.nl() instanceof Kg)) {
         this.AS();
         this.init();
         zu var10 = this;
         if (!var1) {
            while (var10.Bd() != null) {
               var10 = var10.Bd();
            }
         }

         int var3 = 0;

         while (!var10.AQ()) {
            var10.no();
            if (++var3 == 20) {
               db.jp
                  .b(
                     () -> {
                        if (db.minecraft.kA() == null) {
                           db.getInstance().fI().l(yc.class);
                        } else {
                           db.getInstance().fI().zW();
                        }

                        db.getInstance()
                           .fI()
                           .a(
                              new qk(
                                 LC.b("Something is broken!"), LC.b("A developer made a mistake and this menu isn't openable!"), LC.b("Confirm"), null, null
                              ),
                              true
                           );
                     },
                     100L
                  );
               LOGGER.catching(new RuntimeException("Menu Failed To Load"));
               HashSet var4 = new HashSet();
               var10.d(var4);

               for (zu var6 : var4) {
                  StringBuilder var7 = new StringBuilder();

                  for (String var9 : var6.getClasses()) {
                     var7.append(var9).append(" ");
                  }

                  LOGGER.error("Element: " + var6.getClass().getSimpleName() + " is stuck in state: " + var6.ns().name() + " with classes: " + var7);
               }

               return;
            }
         }

         var10.setPositions();
         this.nL();
      } else {
         zu var2 = this.Bd();
         if (var2 instanceof net.badlion.a.zw) {
            var2 = var2.Bd();
         }

         var2.bm(var1);
      }
   }

   protected int Bm() {
      return yQ.aD(db.minecraft.kY());
   }

   protected int Bn() {
      return yQ.aE(db.minecraft.UG() - db.minecraft.kZ());
   }

   protected void c(gM<?> var1) {
      if (this.nk() != null && this.nl() != null) {
         if (var1.nm() != null) {
            var1.nm().o(this.VV);
         }

         if (var1.nn() != null) {
            var1.nn().b(this.Bg(), this.Bh());
         }

         if (var1.nV() != null && var1.nV().nm() != null) {
            var1.nV().nm().o(this.VV);
         }
      } else {
         throw new RuntimeException("Invalid object (" + this + ") being created missing width: " + var1.nk() + " or height " + var1.nl());
      }
   }

   public void zJ() {
      this.Br();

      for (zu var2 : this.children) {
         var2.zJ();
      }

      this.nx();
   }

   public boolean z(zu<?> var1) {
      if (this.getChildren().contains(var1)) {
         return true;
      } else {
         for (zu var3 : this.getChildren()) {
            if (var3.z(var1)) {
               return true;
            }
         }

         return false;
      }
   }

   @Override
   public void nQ() {
      this.Br();
      if (this.VZ != null) {
         this.VZ.nQ();
      } else {
         for (zu var2 : this.children) {
            var2.nQ();
         }
      }
   }

   public void a(Jg var1, Ji var2) {
      if (!this.registeredEvents.contains(Kc.RENDER)) {
         throw new RuntimeException("An element is trying to render an outline but doesn't have render registered");
      } else {
         if (var1 != null && var1.Iu()) {
            if (var2 != null && var2.IA()) {
               var1.q(var2.IC() ? var2.IG() : 0.0F, var2.ID() ? var2.IH() : 0.0F, var2.IF() ? var2.IJ() : 0.0F, var2.IE() ? var2.II() : 0.0F);
            }

            float var3 = this.width;
            if (this.VV != null && this.nv().ol()) {
               var3 = this.VV.width;
            }

            if (var1.It()) {
               gI.a(this.x, this.y, var3, this.height, var1);
            } else {
               float var4 = var1.Ij();
               gI.a(this.x - var4, this.y - var4, var3 + var4 * 2.0F, this.height + var4 * 2.0F, var1);
            }
         }
      }
   }

   public boolean Bo() {
      return this.Wg;
   }

   public T bn(boolean var1) {
      this.Wg = var1;
      return (T)this;
   }

   public T c(net.badlion.clientcommon.util.co<Boolean> var1) {
      this.Wc = var1;
      return (T)this;
   }

   public T bo(boolean var1) {
      this.Wk = var1;
      return (T)this;
   }

   public String Bp() {
      return this.VU;
   }

   public T bV(String var1) {
      this.VU = var1;
      return (T)this;
   }

   public Jc Bq() {
      return this.dd;
   }

   public T a(Jc var1) {
      if (var1 == null) {
         return (T)this;
      } else if (this.VU != null && !db.getInstance().fu().R(this.VU) && var1.Ii()) {
         return (T)this;
      } else {
         if (this.dd == null) {
            this.aH(this.Wf + 1);
         }

         this.dd = var1;
         return (T)this;
      }
   }

   protected void Br() {
      if (!db.minecraft.isMainThread() && VT) {
         RuntimeException var1 = new RuntimeException("You cannot change the menu like this asynchronous!");
         LOGGER.catching(var1);
         throw var1;
      }
   }
}
