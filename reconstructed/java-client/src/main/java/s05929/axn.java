package mc;
import net.badlion.a.No;
import net.badlion.a.Ns;
import net.badlion.a.aPT;
import net.badlion.a.db;
import net.badlion.a.gQ;
import net.badlion.a.yQ;

public class axn extends axu implements awx {
   private static final avh.a[] f = new avh.a[]{avh.a.c};
   private final axu g;
   private final avh h;
   private avs i;
   private awc r;
   protected String a = "Options";

   public axn(axu var1, avh var2) {
      this.g = var1;
      this.h = var2;
   }

   @Override
   public void b() {
      int var1 = 0;
      this.a = bnq.a("options.title", new Object[0]);

      for (avh.a var5 : f) {
         if (var5.a()) {
            this.n.add(new awj(var5.c(), this.l / 2 - 155 + var1 % 2 * 160, this.m / 6 - 12 + 24 * (var1 >> 1), var5));
         } else {
            awe var6 = new awe(var5.c(), this.l / 2 - 155 + var1 % 2 * 160, this.m / 6 - 12 + 24 * (var1 >> 1), var5, this.h.c(var5));
            this.n.add(var6);
         }

         var1++;
      }

      if (this.j.f != null) {
         oj var7 = this.j.f.aa();
         this.i = new avs(108, this.l / 2 - 155 + var1 % 2 * 160, this.m / 6 - 12 + 24 * (var1 >> 1), 150, 20, this.a(var7));
         this.n.add(this.i);
         if (this.j.F() && !this.j.f.P().t()) {
            this.i.a(this.i.b() - 20);
            this.r = new awc(109, this.i.h + this.i.b(), this.i.i);
            this.n.add(this.r);
            this.r.b(this.j.f.P().z());
            this.r.l = !this.r.c();
            this.i.l = !this.r.c();
         } else {
            this.i.l = false;
         }
      } else {
         awe var8 = new awe(avh.a.S.c(), this.l / 2 - 155 + var1 % 2 * 160, this.m / 6 - 12 + 24 * (var1 >> 1), avh.a.S, this.h.c(avh.a.S));
         this.n.add(var8);
      }

      this.n.add(new avs(110, this.l / 2 - 155, this.m / 6 + 48 - 6, 150, 20, bnq.a("options.skinCustomisation", new Object[0])));
      this.n.add(new axn$1(this, 8675309, this.l / 2 + 5, this.m / 6 + 48 - 6, 150, 20, "Super Secret Settings..."));
      this.n.add(new avs(106, this.l / 2 - 155, this.m / 6 + 72 - 6, 150, 20, bnq.a("options.sounds", new Object[0])));
      this.n.add(new avs(107, this.l / 2 + 5, this.m / 6 + 72 - 6, 150, 20, bnq.a("options.stream", new Object[0])));
      this.n.add(new avs(101, this.l / 2 - 155, this.m / 6 + 96 - 6, 150, 20, bnq.a("options.video", new Object[0])));
      this.n.add(new avs(100, this.l / 2 + 5, this.m / 6 + 96 - 6, 150, 20, bnq.a("options.controls", new Object[0])));
      this.n.add(new avs(102, this.l / 2 - 155, this.m / 6 + 120 - 6, 150, 20, bnq.a("options.language", new Object[0])));
      this.n.add(new avs(103, this.l / 2 + 5, this.m / 6 + 120 - 6, 150, 20, bnq.a("options.chat.title", new Object[0])));
      this.n.add(new avs(105, this.l / 2 - 155, this.m / 6 + 144 - 6, 150, 20, bnq.a("options.resourcepack", new Object[0])));
      this.n.add(new avs(104, this.l / 2 + 5, this.m / 6 + 144 - 6, 150, 20, bnq.a("options.snooper.view", new Object[0])));
      this.n.add(new avs(200, this.l / 2 - 100, this.m / 6 + 168, bnq.a("gui.done", new Object[0])));
   }

   public String a(oj var1) {
      fa var2 = new fa("");
      var2.a(new fb("options.difficulty"));
      var2.a(": ");
      var2.a(new fb(var1.b()));
      return var2.d();
   }

   @Override
   public void a(boolean var1, int var2) {
      this.j.a(this);
      if (var2 == 109 && var1 && this.j.f != null) {
         this.j.f.P().e(true);
         this.r.b(true);
         this.r.l = false;
         this.i.l = false;
      }
   }

   @Override
   protected void a(avs var1) {
      if (var1.l) {
         if (var1.k < 100 && var1 instanceof awe) {
            avh.a var2 = ((awe)var1).c();
            this.h.a(var2, 1);
            var1.j = this.h.c(avh.a.a(var1.k));
         }

         if (var1.k == 108) {
            this.j.f.P().a(oj.a(this.j.f.aa().a() + 1));
            this.i.j = this.a(this.j.f.aa());
         }

         if (var1.k == 109) {
            this.j.a(new awy(this, new fb("difficulty.lock.title").d(), new fb("difficulty.lock.question", new fb(this.j.f.P().y().b())).d(), 109));
         }

         if (var1.k == 110) {
            this.j.t.b();
            this.j.a(new axx(this));
         }

         if (var1.k == 8675309) {
            this.j.o.d();
         }

         if (var1.k == 101) {
            this.j.t.b();
            this.j.a(new ayb(this, this.h));
         }

         if (var1.k == 100) {
            this.j.t.b();
            if (db.eX()) {
               this.j.t.b();
               this.j.a(new ayj(this, this.h));
            } else {
               this.j.a(new aPT());
               db.getInstance().fI().d(new gQ(this.j.f == null ? yQ.Aj() : yQ.Am()));
            }
         }

         if (var1.k == 102) {
            this.j.t.b();
            this.j.a(new axl(this, this.h, this.j.S()));
         }

         if (var1.k == 103) {
            this.j.t.b();
            this.j.a(new awu(this, this.h));
         }

         if (var1.k == 104) {
            this.j.t.b();
            this.j.a(new axy(this, this.h));
         }

         if (var1.k == 200) {
            this.j.t.b();
            this.j.a(this.g);
         }

         if (var1.k == 105) {
            this.j.t.b();
            db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Resourcepacks").Qr());
            this.j.a(new aPT());
            db.getInstance().fI().j(yQ.Ak());
         }

         if (var1.k == 106) {
            this.j.t.b();
            this.j.a(new axz(this, this.h));
         }

         if (var1.k == 107) {
            this.j.t.b();
            bqm var3 = this.j.Y();
            if (var3.i() && var3.A()) {
               this.j.a(new azz(this, this.h));
            } else {
               baa.a(this);
            }
         }
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c();
      this.a(this.q, this.a, this.l / 2, 15, 16777215);
      super.a(var1, var2, var3);
   }
}
