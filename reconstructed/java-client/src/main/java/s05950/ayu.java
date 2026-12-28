package mc;
import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.badlion.a.aaW;
import net.badlion.a.db;
import net.badlion.a.nz;
import net.badlion.clientcommon.util.cz;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class ayu extends ayw {
   private static final jy u = new jy("textures/gui/container/creative_inventory/tabs.png");
   private static oq v = new oq("tmp", true, 45);
   private static int w = yz.b.a();
   private float x;
   private boolean y;
   private boolean z;
   private avw A;
   private List<yg> B;
   private yg C;
   private boolean D;
   private ayt E;

   public ayu(wn var1) {
      super(new ayu.a(var1));
      var1.bk = this.h;
      this.p = true;
      this.g = 136;
      this.f = 195;
   }

   @Override
   public void e() {
      if (!this.j.c.h()) {
         this.j.a(new azc(this.j.h));
      }

      this.a();
   }

   @Override
   protected void a(yg var1, int var2, int var3, int var4) {
      this.D = true;
      boolean var5 = var4 == 1;
      var4 = var2 == -999 && var4 == 0 ? 4 : var4;
      if (var1 == null && w != yz.m.a() && var4 != 5) {
         wm var15 = this.j.h.bi;
         if (var15.p() != null) {
            if (var3 == 0) {
               this.j.h.a(var15.p(), true);
               this.j.c.a(var15.p());
               var15.b((zx)null);
            }

            if (var3 == 1) {
               zx var17 = var15.p().a(1);
               this.j.h.a(var17, true);
               this.j.c.a(var17);
               if (var15.p().b == 0) {
                  var15.b((zx)null);
               }
            }
         }
      } else if (var1 == this.C && var5) {
         for (int var14 = 0; var14 < this.j.h.bj.a().size(); var14++) {
            this.j.c.a((zx)null, var14);
         }
      } else if (w == yz.m.a()) {
         if (var1 == this.C) {
            this.j.h.bi.b((zx)null);
         } else if (var4 == 4 && var1 != null && var1.e()) {
            zx var6 = var1.a(var3 == 0 ? 1 : var1.d().c());
            this.j.h.a(var6, true);
            this.j.c.a(var6);
         } else if (var4 == 4 && this.j.h.bi.p() != null) {
            this.j.h.a(this.j.h.bi.p(), true);
            this.j.c.a(this.j.h.bi.p());
            this.j.h.bi.b((zx)null);
         } else {
            this.j.h.bj.a(var1 == null ? var2 : ((ayu.b)var1).b.e, var3, var4, this.j.h);
            this.j.h.bj.b();
         }
      } else if (var4 != 5 && var1.d == v) {
         wm var13 = this.j.h.bi;
         zx var7 = var13.p();
         zx var8 = var1.d();
         if (var4 == 2) {
            if (var8 != null && var3 >= 0 && var3 < 9) {
               zx var19 = var8.k();
               var19.b = var19.c();
               this.j.h.bi.a(var3, var19);
               this.j.h.bj.b();
            }

            return;
         }

         if (var4 == 3) {
            if (var13.p() == null && var1.e()) {
               zx var18 = var1.d().k();
               var18.b = var18.c();
               var13.b(var18);
            }

            return;
         }

         if (var4 == 4) {
            if (var8 != null) {
               zx var9 = var8.k();
               var9.b = var3 == 0 ? 1 : var9.c();
               this.j.h.a(var9, true);
               this.j.c.a(var9);
            }

            return;
         }

         if (var7 != null && var8 != null && var7.a(var8)) {
            if (var3 == 0) {
               if (var5) {
                  var7.b = var7.c();
               } else if (var7.b < var7.c()) {
                  var7.b++;
               }
            } else if (var7.b <= 1) {
               var13.b((zx)null);
            } else {
               var7.b--;
            }
         } else if (var8 != null && var7 == null) {
            var13.b(zx.b(var8));
            var7 = var13.p();
            if (var5) {
               var7.b = var7.c();
            }
         } else {
            var13.b((zx)null);
         }
      } else {
         this.h.a(var1 == null ? var2 : var1.e, var3, var4, this.j.h);
         if (xi.c(var3) == 2) {
            for (int var11 = 0; var11 < 9; var11++) {
               this.j.c.a(this.h.a(45 + var11).d(), 36 + var11);
            }
         } else if (var1 != null) {
            zx var12 = this.h.a(var1.e).d();
            this.j.c.a(var12, var1.e - this.h.c.size() + 9 + 36);
         }
      }
   }

   @Override
   protected void a() {
      int var1 = this.i;
      super.a();
      if (this.A != null && this.i != var1) {
         this.A.a = this.i + 82;
      }
   }

   @Override
   public void b() {
      if (this.j.c.h()) {
         super.b();
         this.n.clear();
         Keyboard.enableRepeatEvents(true);
         this.A = new avw(0, this.q, this.i + 82, this.r + 6, 89, this.q.a);
         this.A.f(15);
         this.A.a(false);
         this.A.e(false);
         this.A.g(16777215);
         int var1 = w;
         w = -1;
         this.b(yz.a[var1]);
         this.E = new ayt(this.j);
         this.j.h.bj.a(this.E);
      } else {
         this.j.a(new azc(this.j.h));
      }
   }

   @Override
   public void m() {
      super.m();
      if (this.j.h != null && this.j.h.bi != null) {
         this.j.h.bj.b(this.E);
      }

      Keyboard.enableRepeatEvents(false);
   }

   @Override
   protected void a(char var1, int var2) {
      nz var3 = db.getInstance().fI().r(nz.class);
      if (var3 == null || !var3.rr()) {
         if (w != yz.g.a()) {
            if (avh.a(this.j.t.ak)) {
               this.b(yz.g);
            } else {
               super.a(var1, var2);
            }
         } else {
            if (this.D) {
               this.D = false;
               this.A.a("");
            }

            if (!this.b(var2)) {
               if (this.A.a(var1, var2)) {
                  this.h();
               } else {
                  super.a(var1, var2);
               }
            }
         }
      }
   }

   private void h() {
      ayu.a var1 = (ayu.a)this.h;
      var1.a.clear();

      for (zw var3 : zw.e) {
         if (var3 != null && var3.c() != null) {
            var3.a(var3, (yz)null, var1.a);
         }
      }

      for (aci var5 : aci.b) {
         if (var5 != null && var5.C != null) {
            zy.cd.a(var5, var1.a);
         }
      }

      Iterator var9 = var1.a.iterator();
      String var11 = this.A.b().toLowerCase();

      while (var9.hasNext()) {
         zx var12 = (zx)var9.next();
         boolean var13 = false;

         for (String var7 : var12.a(this.j.h, this.j.t.y)) {
            if (ANames.sa(var7).toLowerCase().contains(var11)) {
               var13 = true;
               break;
            }
         }

         if (!var13) {
            var9.remove();
         }
      }

      this.x = 0.0F;
      var1.a(0.0F);
   }

   @Override
   protected void b(int var1, int var2) {
      yz var3 = yz.a[w];
      if (var3.h()) {
         bfl.k();
         this.q.a(bnq.a(var3.c(), new Object[0]), 8, 6, 4210752);
      }
   }

   @Override
   protected void a(int var1, int var2, int var3) {
      if (var3 == 0) {
         int var4 = var1 - this.i;
         int var5 = var2 - this.r;

         for (yz var9 : yz.a) {
            if (this.a(var9, var4, var5)) {
               return;
            }
         }
      }

      super.a(var1, var2, var3);
   }

   @Override
   protected void b(int var1, int var2, int var3) {
      if (var3 == 0) {
         int var4 = var1 - this.i;
         int var5 = var2 - this.r;

         for (yz var9 : yz.a) {
            if (this.a(var9, var4, var5)) {
               this.b(var9);
               return;
            }
         }
      }

      super.b(var1, var2, var3);
   }

   private boolean i() {
      return w != yz.m.a() && yz.a[w].j() && ((ayu.a)this.h).e();
   }

   private void b(yz var1) {
      int var2 = w;
      w = var1.a();
      ayu.a var3 = (ayu.a)this.h;
      this.s.clear();
      var3.a.clear();
      var1.a(var3.a);
      if (var1 == yz.m) {
         xi var4 = this.j.h.bj;
         if (this.B == null) {
            this.B = var3.c;
         }

         var3.c = Lists.newArrayList();

         for (int var5 = 0; var5 < var4.c.size(); var5++) {
            ayu.b var6 = new ayu.b(var4.c.get(var5), var5);
            var3.c.add(var6);
            if (var5 >= 5 && var5 < 9) {
               int var10 = var5 - 5;
               int var11 = var10 / 2;
               int var12 = var10 % 2;
               var6.f = 9 + var11 * 54;
               var6.g = 6 + var12 * 27;
            } else if (var5 >= 0 && var5 < 5) {
               var6.g = -2000;
               var6.f = -2000;
            } else if (var5 < var4.c.size()) {
               int var7 = var5 - 9;
               int var8 = var7 % 9;
               int var9 = var7 / 9;
               var6.f = 9 + var8 * 18;
               if (var5 >= 36) {
                  var6.g = 112;
               } else {
                  var6.g = 54 + var9 * 18;
               }
            }
         }

         this.C = new yg(v, 0, 173, 112);
         var3.c.add(this.C);
      } else if (var2 == yz.m.a()) {
         var3.c = this.B;
         this.B = null;
      }

      if (this.A != null) {
         if (var1 == yz.g) {
            this.A.e(true);
            this.A.d(false);
            this.A.b(true);
            this.A.a("");
            this.h();
         } else {
            this.A.e(false);
            this.A.d(true);
            this.A.b(false);
         }
      }

      this.x = 0.0F;
      var3.a(0.0F);
   }

   @Override
   public void k() {
      super.k();
      int var1 = Mouse.getEventDWheel();
      nz var2 = db.getInstance().fI().r(nz.class);
      boolean var3 = var2 != null && var2.rs();
      if (var1 != 0 && this.i() && !var3) {
         int var4 = ((ayu.a)this.h).a.size() / 9 - 5;
         if (var1 > 0) {
            var1 = 1;
         }

         if (var1 < 0) {
            var1 = -1;
         }

         this.x = (float)(this.x - (double)var1 / var4);
         this.x = ns.a(this.x, 0.0F, 1.0F);
         ((ayu.a)this.h).a(this.x);
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      boolean var4 = aaW.a(aaW.c.INVENTORY);
      if (var4) {
         var1 = Mouse.getX() * this.l / this.j.d;
         var2 = this.m - Mouse.getY() * this.m / this.j.e - 1;
      }

      boolean var5 = Mouse.isButtonDown(0);
      int var6 = this.i;
      int var7 = this.r;
      int var8 = var6 + 175;
      int var9 = var7 + 18;
      int var10 = var8 + 14;
      int var11 = var9 + 112;
      if (!this.z && var5 && var1 >= var8 && var2 >= var9 && var1 < var10 && var2 < var11) {
         this.y = this.i();
      }

      if (!var5) {
         this.y = false;
      }

      this.z = var5;
      if (this.y) {
         this.x = (var2 - var9 - 7.5F) / (var11 - var9 - 15.0F);
         this.x = ns.a(this.x, 0.0F, 1.0F);
         ((ayu.a)this.h).a(this.x);
      }

      super.a(var1, var2, var3);

      for (yz var15 : yz.a) {
         if (this.b(var15, var1, var2)) {
            break;
         }
      }

      if (this.C != null && w == yz.m.a() && this.c(this.C.f, this.C.g, 16, 16, var1, var2)) {
         this.a(bnq.a("inventory.binSlot", new Object[0]), var1, var2);
      }

      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.f();
      aaW.eG(var4);
   }

   @Override
   protected void a(zx var1, int var2, int var3) {
      if (w == yz.g.a()) {
         List var4 = var1.a(this.j.h, this.j.t.y);
         yz var5 = var1.b().c();
         if (var5 == null && var1.b() == zy.cd) {
            Map var6 = ack.a(var1);
            if (var6.size() == 1) {
               aci var7 = aci.c((Integer)var6.keySet().iterator().next());

               for (yz var11 : yz.a) {
                  if (var11.a(var7.C)) {
                     var5 = var11;
                     break;
                  }
               }
            }
         }

         if (var5 != null) {
            var4.add(1, "" + ANames.rEnum() + ANames.jEnum() + bnq.a(var5.c(), new Object[0]));
         }

         for (int var12 = 0; var12 < var4.size(); var12++) {
            if (var12 == 0) {
               var4.set(var12, var1.u().e + (String)var4.get(var12));
            } else {
               var4.set(var12, ANames.hEnum() + (String)var4.get(var12));
            }
         }

         this.a(var4, var2, var3);
      } else {
         super.a(var1, var2, var3);
      }
   }

   @Override
   protected void a(float var1, int var2, int var3) {
      bfl.j();
      bfl.m(256);
      db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arj();
      yz var4 = yz.a[w];
      this.j.P().a(new jy("textures/gui/container/creative_inventory/tab_" + var4.g()));
      db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arj();
      this.b(this.i, this.r, 0, 0, this.f, this.g);
      this.A.g();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      int var5 = this.i + 175;
      int var6 = this.r + 18;
      int var7 = var6 + 112;
      this.j.P().a(u);
      if (var4.j()) {
         this.b(var5, var6 + (int)((var7 - var6 - 17) * this.x), 232 + (this.i() ? 0 : 12), 0, 12, 15);
      }

      avc.c();

      for (yz var11 : yz.a) {
         this.j.P().a(u);
         if (var11.a() != w) {
            db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arj();
            this.a(var11);
         }
      }

      this.j.P().a(u);
      db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arj();
      this.a(var4);
      if (var4 == yz.m) {
         azc.a(this.i + 43, this.r + 45, 20, this.i + 43 - var2, this.r + 45 - 30 - var3, this.j.h);
      }

      cz.m(this.i, this.r - 25, this.f, this.g + 50, this.l, this.m);
   }

   protected boolean a(yz var1, int var2, int var3) {
      int var4 = var1.l();
      int var5 = 28 * var4;
      int var6 = 0;
      if (var4 == 5) {
         var5 = this.f - 28 + 2;
      } else if (var4 > 0) {
         var5 += var4;
      }

      if (var1.m()) {
         var6 -= 32;
      } else {
         var6 += this.g;
      }

      return var2 >= var5 && var2 <= var5 + 28 && var3 >= var6 && var3 <= var6 + 32;
   }

   protected boolean b(yz var1, int var2, int var3) {
      int var4 = var1.l();
      int var5 = 28 * var4;
      int var6 = 0;
      if (var4 == 5) {
         var5 = this.f - 28 + 2;
      } else if (var4 > 0) {
         var5 += var4;
      }

      if (var1.m()) {
         var6 -= 32;
      } else {
         var6 += this.g;
      }

      if (this.c(var5 + 3, var6 + 3, 23, 27, var2, var3)) {
         this.a(bnq.a(var1.c(), new Object[0]), var2, var3);
         return true;
      } else {
         return false;
      }
   }

   protected void a(yz var1) {
      boolean var2 = var1.a() == w;
      boolean var3 = var1.m();
      int var4 = var1.l();
      int var5 = var4 * 28;
      byte var6 = 0;
      int var7 = this.i + 28 * var4;
      int var8 = this.r;
      byte var9 = 32;
      if (var2) {
         var6 += 32;
      }

      if (var4 == 5) {
         var7 = this.i + this.f - 28;
      } else if (var4 > 0) {
         var7 += var4;
      }

      if (var3) {
         var8 -= 28;
      } else {
         var6 += 64;
         var8 += this.g - 4;
      }

      bfl.f();
      bfl.j();
      bfl.d();
      bfl.c(513);
      this.b(var7, var8, var5, var6, 28, var9);
      bfl.c(515);
      bfl.c();
      bfl.i();
      this.e = 100.0F;
      this.k.a = 100.0F;
      var7 += 6;
      var8 = var8 + 8 + (var3 ? 1 : -1);
      bfl.e();
      bfl.B();
      zx var10 = var1.d();
      this.k.b(var10, var7, var8);
      this.k.a(this.q, var10, var7, var8);
      bfl.f();
      this.k.a = 0.0F;
      this.e = 0.0F;
   }

   @Override
   protected void a(avs var1) {
      if (var1.k == 0) {
         this.j.a(new aye(this, this.j.h.x()));
      }

      if (var1.k == 1) {
         this.j.a(new ayf(this, this.j.h.x()));
      }
   }

   public int f() {
      return w;
   }

   public static class a extends xi {
      public List<zx> a = Lists.newArrayList();
      private float previousScroll;

      public a(wn var1) {
         wm var2 = var1.bi;

         for (int var3 = 0; var3 < 5; var3++) {
            for (int var4 = 0; var4 < 9; var4++) {
               this.a(new yg(ayu.v, var3 * 9 + var4, 9 + var4 * 18, 18 + var3 * 18));
            }
         }

         for (int var5 = 0; var5 < 9; var5++) {
            this.a(new yg(var2, var5, 9 + var5 * 18, 112));
         }

         this.a(0.0F);
      }

      @Override
      public boolean a(wn var1) {
         return true;
      }

      public void a(float var1) {
         int var2 = (this.a.size() + 9 - 1) / 9 - 5;
         int var3 = (int)(var1 * var2 + 0.5);
         if (var3 < 0) {
            var3 = 0;
         }

         for (int var4 = 0; var4 < 5; var4++) {
            for (int var5 = 0; var5 < 9; var5++) {
               int var6 = var5 + (var4 + var3) * 9;
               if (var6 >= 0 && var6 < this.a.size()) {
                  ayu.v.a(var5 + var4 * 9, this.a.get(var6));
               } else {
                  ayu.v.a(var5 + var4 * 9, (zx)null);
               }
            }
         }

         if (var1 != this.previousScroll) {
            this.previousScroll = var1;
            db.jK.bz(0);
         }
      }

      public boolean e() {
         return this.a.size() > 45;
      }

      @Override
      protected void a(int var1, int var2, boolean var3, wn var4) {
      }

      @Override
      public zx b(wn var1, int var2) {
         if (var2 >= this.c.size() - 9 && var2 < this.c.size()) {
            yg var3 = this.c.get(var2);
            if (var3 != null && var3.e()) {
               var3.d((zx)null);
            }
         }

         return null;
      }

      @Override
      public boolean a(zx var1, yg var2) {
         return var2.g > 90;
      }

      @Override
      public boolean b(yg var1) {
         return var1.d instanceof wm || var1.g > 90 && var1.f <= 162;
      }
   }

   class b extends yg {
      private final yg b;

      public b(yg var2, int var3) {
         super(var2.d, var3, 0, 0);
         this.b = var2;
      }

      @Override
      public void a(wn var1, zx var2) {
         this.b.a(var1, var2);
      }

      @Override
      public boolean a(zx var1) {
         return this.b.a(var1);
      }

      @Override
      public zx d() {
         return this.b.d();
      }

      @Override
      public boolean e() {
         return this.b.e();
      }

      @Override
      public void d(zx var1) {
         this.b.d(var1);
      }

      @Override
      public void f() {
         this.b.f();
      }

      @Override
      public int a() {
         return this.b.a();
      }

      @Override
      public int b(zx var1) {
         return this.b.b(var1);
      }

      @Override
      public String c() {
         return this.b.c();
      }

      @Override
      public zx a(int var1) {
         return this.b.a(var1);
      }

      @Override
      public boolean a(og var1, int var2) {
         return this.b.a(var1, var2);
      }
   }
}
