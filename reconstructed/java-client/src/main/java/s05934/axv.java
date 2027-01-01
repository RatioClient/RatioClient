package mc;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import net.badlion.a.No;
import net.badlion.a.Ns;
import net.badlion.a.db;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class axv extends axu implements awx {
   private static final Logger g = LogManager.getLogger();
   private final DateFormat h = new SimpleDateFormat();
   protected axu a;
   protected String f = "Select world";
   private boolean i;
   private int r;
   private List<ats> s;
   private axv.a t;
   private String u;
   private String v;
   private String[] w = new String[4];
   private boolean x;
   private avs y;
   private avs z;
   private avs A;
   private avs B;

   public axv(axu var1) {
      this.a = var1;
   }

   @Override
   public void b() {
      this.f = bnq.a("selectWorld.title", new Object[0]);

      try {
         this.f();
      } catch (atq var2) {
         g.error("Couldn't load level list", var2);
         this.j.a(new axj("Unable to load worlds", var2.getMessage()));
         return;
      }

      this.u = bnq.a("selectWorld.world", new Object[0]);
      this.v = bnq.a("selectWorld.conversion", new Object[0]);
      this.w[adp.a.b.a()] = bnq.a("gameMode.survival", new Object[0]);
      this.w[adp.a.c.a()] = bnq.a("gameMode.creative", new Object[0]);
      this.w[adp.a.d.a()] = bnq.a("gameMode.adventure", new Object[0]);
      this.w[adp.a.e.a()] = bnq.a("gameMode.spectator", new Object[0]);
      this.t = new axv.a(this.j);
      this.t.d(4, 5);
      this.a();
   }

   @Override
   public void l() {
      super.l();
   }

   @Override
   public void k() {
      super.k();
      this.t.p();
   }

   private void f() throws atq {
      atr var1 = this.j.f();
      this.s = var1.b();
      Collections.sort(this.s);
      this.r = -1;
   }

   protected String b(int var1) {
      return this.s.get(var1).a();
   }

   protected String h(int var1) {
      String var2 = this.s.get(var1).b();
      if (StringUtils.isEmpty(var2)) {
         var2 = bnq.a("selectWorld.world", new Object[0]) + " " + (var1 + 1);
      }

      return var2;
   }

   public void a() {
      this.n.add(this.z = new avs(1, this.l / 2 - 154, this.m - 52, 150, 20, bnq.a("selectWorld.select", new Object[0])));
      this.n.add(new avs(3, this.l / 2 + 4, this.m - 52, 150, 20, bnq.a("selectWorld.create", new Object[0])));
      this.n.add(this.A = new avs(6, this.l / 2 - 154, this.m - 28, 72, 20, bnq.a("selectWorld.rename", new Object[0])));
      this.n.add(this.y = new avs(2, this.l / 2 - 76, this.m - 28, 72, 20, bnq.a("selectWorld.delete", new Object[0])));
      this.n.add(this.B = new avs(7, this.l / 2 + 4, this.m - 28, 72, 20, bnq.a("selectWorld.recreate", new Object[0])));
      this.n.add(new avs(0, this.l / 2 + 82, this.m - 28, 72, 20, bnq.a("gui.cancel", new Object[0])));
      this.z.l = false;
      this.y.l = false;
      this.A.l = false;
      this.B.l = false;
   }

   @Override
   protected void a(avs var1) {
      if (var1.l) {
         if (var1.k == 2) {
            String var2 = this.h(this.r);
            if (var2 != null) {
               this.x = true;
               awy var3 = a(this, var2, this.r);
               this.j.a(var3);
            }
         } else if (var1.k == 1) {
            this.i(this.r);
         } else if (var1.k == 3) {
            db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Create New World").Qr());
            this.j.a(new axb(this));
         } else if (var1.k == 6) {
            this.j.a(new axt(this, this.b(this.r)));
         } else if (var1.k == 0) {
            this.j.a(this.a);
         } else if (var1.k == 7) {
            axb var5 = new axb(this);
            atp var6 = this.j.f().a(this.b(this.r), false);
            ato var4 = var6.d();
            var6.a();
            var5.a(var4);
            this.j.a(var5);
         } else {
            this.t.a(var1);
         }
      }
   }

   public void i(int var1) {
      this.j.a((axu)null);
      if (!this.i) {
         this.i = true;
         String var2 = this.b(var1);
         if (var2 == null) {
            var2 = "World" + var1;
         }

         String var3 = this.h(var1);
         if (var3 == null) {
            var3 = "World" + var1;
         }

         if (this.j.f().f(var2)) {
            this.j.a(var2, var3, (adp)null);
         }
      }
   }

   @Override
   public void a(boolean var1, int var2) {
      if (this.x) {
         this.x = false;
         if (var1) {
            atr var3 = this.j.f();
            var3.d();
            var3.e(this.b(var2));

            try {
               this.f();
            } catch (atq var5) {
               g.error("Couldn't load level list", var5);
            }
         }

         this.j.a(this);
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.t.a(var1, var2, var3);
      this.a(this.q, this.f, this.l / 2, 20, 16777215);
      super.a(var1, var2, var3);
   }

   public static awy a(awx var0, String var1, int var2) {
      String var3 = bnq.a("selectWorld.deleteQuestion", new Object[0]);
      String var4 = "'" + var1 + "' " + bnq.a("selectWorld.deleteWarning", new Object[0]);
      String var5 = bnq.a("selectWorld.deleteButton", new Object[0]);
      String var6 = bnq.a("gui.cancel", new Object[0]);
      return new awy(var0, var3, var4, var5, var6, var2);
   }

   class a extends awi {
      public a(ave var2) {
         super(var2, axv.this.l, axv.this.m, 32, axv.this.m - 64, 36);
      }

      @Override
      protected int b() {
         return axv.this.s.size();
      }

      @Override
      protected void a(int var1, boolean var2, int var3, int var4) {
         axv.this.r = var1;
         boolean var5 = axv.this.r >= 0 && axv.this.r < this.b();
         axv.this.z.l = var5;
         axv.this.y.l = var5;
         axv.this.A.l = var5;
         axv.this.B.l = var5;
         if (var2 && var5) {
            axv.this.i(var1);
         }
      }

      @Override
      protected boolean a(int var1) {
         return var1 == axv.this.r;
      }

      @Override
      protected int k() {
         return axv.this.s.size() * 36;
      }

      @Override
      protected void a() {
         axv.this.c();
      }

      @Override
      protected void a(int var1, int var2, int var3, int var4, int var5, int var6) {
         ats var7 = axv.this.s.get(var1);
         String var8 = var7.b();
         if (StringUtils.isEmpty(var8)) {
            var8 = axv.this.u + " " + (var1 + 1);
         }

         String var9 = var7.a();
         var9 = var9 + " (" + axv.this.h.format(new Date(var7.e()));
         var9 = var9 + ")";
         String var10 = "";
         if (var7.d()) {
            var10 = axv.this.v + " " + var10;
         } else {
            var10 = axv.this.w[var7.f().a()];
            if (var7.g()) {
               var10 = a.e + bnq.a("gameMode.hardcore", new Object[0]) + a.v;
            }

            if (var7.h()) {
               var10 = var10 + ", " + bnq.a("selectWorld.cheats", new Object[0]);
            }
         }

         axv.this.c(axv.this.q, var8, var2 + 2, var3 + 1, 16777215);
         axv.this.c(axv.this.q, var9, var2 + 2, var3 + 12, 8421504);
         axv.this.c(axv.this.q, var10, var2 + 2, var3 + 12 + 10, 8421504);
      }
   }
}
