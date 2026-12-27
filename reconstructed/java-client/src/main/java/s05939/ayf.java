package mc;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import org.lwjgl.input.Mouse;

public class ayf extends axu implements ayg {
   protected axu a;
   protected String f = "Select world";
   private ayf.b g;
   private ayf.c h;
   private ayf.a i;
   private ayf.d r;
   private nb s;
   private awi t;
   private boolean u = true;

   static nb b(ayf var0) {
      return var0.s;
   }
   private avw searchField;

   public ayf(axu var1, nb var2) {
      this.a = var1;
      this.s = var2;
   }

   @Override
   public void b() {
      this.f = bnq.a("gui.stats", new Object[0]);
      this.u = true;
      this.j.u().a(new ig(ig.a.b));
      this.searchField = new avw(5, this.q, this.l / 2 - 40, 19, 80, 12);
   }

   @Override
   public void k() {
      super.k();
      if (this.t != null) {
         this.t.p();
      }
   }

   @Override
   protected void a(int var1, int var2, int var3) {
      this.searchField.a(var1, var2, var3);
      super.a(var1, var2, var3);
   }

   @Override
   protected void a(char var1, int var2) {
      if (this.searchField.a(var1, var2)) {
         this.t.searchList(this.searchField.b());
      }

      super.a(var1, var2);
   }

   public void f() {
      this.g = new ayf.b(this.j);
      this.g.d(1, 1);
      this.h = new ayf.c(this.j);
      this.h.d(1, 1);
      this.i = new ayf.a(this.j);
      this.i.d(1, 1);
      this.r = new ayf.d(this.j);
      this.r.d(1, 1);
   }

   public void g() {
      this.n.add(new avs(0, this.l / 2 + 4, this.m - 28, 150, 20, bnq.a("gui.done", new Object[0])));
      this.n.add(new avs(1, this.l / 2 - 160, this.m - 52, 80, 20, bnq.a("stat.generalButton", new Object[0])));
      avs var1;
      this.n.add(var1 = new avs(2, this.l / 2 - 80, this.m - 52, 80, 20, bnq.a("stat.blocksButton", new Object[0])));
      avs var2;
      this.n.add(var2 = new avs(3, this.l / 2, this.m - 52, 80, 20, bnq.a("stat.itemsButton", new Object[0])));
      avs var3;
      this.n.add(var3 = new avs(4, this.l / 2 + 80, this.m - 52, 80, 20, bnq.a("stat.mobsButton", new Object[0])));
      if (this.i.b() == 0) {
         var1.l = false;
      }

      if (this.h.b() == 0) {
         var2.l = false;
      }

      if (this.r.b() == 0) {
         var3.l = false;
      }
   }

   @Override
   protected void a(avs var1) {
      if (var1.l) {
         if (var1.k == 0) {
            this.j.a(this.a);
         } else if (var1.k == 1) {
            this.t = this.g;
         } else if (var1.k == 3) {
            this.t = this.h;
         } else if (var1.k == 2) {
            this.t = this.i;
         } else if (var1.k == 4) {
            this.t = this.r;
         } else {
            this.t.a(var1);
         }

         if (var1.k >= 1 && var1.k <= 4) {
            this.t.searchList(this.searchField.b());
         }
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      if (this.u) {
         this.c();
         this.a(this.q, bnq.a("multiplayer.downloadingStats", new Object[0]), this.l / 2, this.m / 2, 16777215);
         this.a(this.q, c_[(int)(ave.J() / 150L % c_.length)], this.l / 2, this.m / 2 + this.q.a * 2, 16777215);
      } else {
         this.t.a(var1, var2, var3);
         this.a(this.q, this.f, this.l / 2, 9, 16777215);
         this.searchField.g();
         super.a(var1, var2, var3);
      }
   }

   public void a() {
      if (this.u) {
         this.f();
         this.g();
         this.t = this.g;
         this.u = false;
      }
   }

   @Override
   public boolean d() {
      return !this.u;
   }

   private void a(int var1, int var2, zw var3) {
      this.b(var1 + 1, var2 + 1);
      bfl.B();
      avc.c();
      this.k.a(new zx(var3, 1, 0), var1 + 2, var2 + 2);
      avc.a();
      bfl.C();
   }

   private void b(int var1, int var2) {
      this.c(var1, var2, 0, 0);
   }

   private void c(int var1, int var2, int var3, int var4) {
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.j.P().a(c);
      float var5 = 0.0078125F;
      float var6 = 0.0078125F;
      byte var7 = 18;
      byte var8 = 18;
      bfx var9 = bfx.a();
      bfd var10 = var9.c();
      var10.a(7, bms.g);
      var10.b((double)(var1 + 0), (double)(var2 + 18), (double)this.e).a((double)((var3 + 0) * 0.0078125F), (double)((var4 + 18) * 0.0078125F)).d();
      var10.b((double)(var1 + 18), (double)(var2 + 18), (double)this.e).a((double)((var3 + 18) * 0.0078125F), (double)((var4 + 18) * 0.0078125F)).d();
      var10.b((double)(var1 + 18), (double)(var2 + 0), (double)this.e).a((double)((var3 + 18) * 0.0078125F), (double)((var4 + 0) * 0.0078125F)).d();
      var10.b((double)(var1 + 0), (double)(var2 + 0), (double)this.e).a((double)((var3 + 0) * 0.0078125F), (double)((var4 + 0) * 0.0078125F)).d();
      var9.b();
   }

   class a extends ayf.e {
      public a(ave var2) {
         super(var2);
         this.w = Lists.newArrayList();
         this.x = new ayf$a$1(this, ayf.this);
         this.searchList("");
      }

      @Override
      public void searchList(String var1) {
         this.w.clear();

         for (mu var3 : na.e) {
            String var4 = ("" + bnq.a(new zx(var3.a()).a() + ".name", new Object[0])).trim();
            if (var4.toLowerCase(Locale.ROOT).contains(var1.toLowerCase(Locale.ROOT))) {
               boolean var5 = false;
               int var6 = zw.b(var3.a());
               if (ayf.this.s.a(var3) > 0) {
                  var5 = true;
               } else if (na.ad[var6] != null && ayf.this.s.a(na.ad[var6]) > 0) {
                  var5 = true;
               } else if (na.ac[var6] != null && ayf.this.s.a(na.ac[var6]) > 0) {
                  var5 = true;
               }

               if (var5) {
                  this.w.add(var3);
               }
            }
         }
      }

      @Override
      protected void a(int var1, int var2, bfx var3) {
         super.a(var1, var2, var3);
         if (this.v == 0) {
            ayf.this.c(var1 + 115 - 18 + 1, var2 + 1 + 1, 18, 18);
         } else {
            ayf.this.c(var1 + 115 - 18, var2 + 1, 18, 18);
         }

         if (this.v == 1) {
            ayf.this.c(var1 + 165 - 18 + 1, var2 + 1 + 1, 36, 18);
         } else {
            ayf.this.c(var1 + 165 - 18, var2 + 1, 36, 18);
         }

         if (this.v == 2) {
            ayf.this.c(var1 + 215 - 18 + 1, var2 + 1 + 1, 54, 18);
         } else {
            ayf.this.c(var1 + 215 - 18, var2 + 1, 54, 18);
         }
      }

      @Override
      protected void a(int var1, int var2, int var3, int var4, int var5, int var6) {
         mu var7 = this.c(var1);
         zw var8 = var7.a();
         ayf.this.a(var2 + 40, var3, var8);
         int var9 = zw.b(var8);
         this.a(na.ac[var9], var2 + 115, var3, var1 % 2 == 0);
         this.a(na.ad[var9], var2 + 165, var3, var1 % 2 == 0);
         this.a(var7, var2 + 215, var3, var1 % 2 == 0);
      }

      @Override
      protected String b(int var1) {
         return var1 == 0 ? "stat.crafted" : (var1 == 1 ? "stat.used" : "stat.mined");
      }
   }

   class b extends awi {
      private final List<mw> stats = new ArrayList<>();

      public b(ave var2) {
         super(var2, ayf.this.l, ayf.this.m, 32, ayf.this.m - 64, 10);
         this.b(false);
         this.searchList("");
      }

      @Override
      public void searchList(String var1) {
         this.stats.clear();

         for (mw var3 : na.c) {
            if (var3.e().c().toLowerCase(Locale.ROOT).contains(var1.toLowerCase(Locale.ROOT))) {
               this.stats.add(var3);
            }
         }
      }

      @Override
      protected int b() {
         return this.stats.size();
      }

      @Override
      protected void a(int var1, boolean var2, int var3, int var4) {
      }

      @Override
      protected boolean a(int var1) {
         return false;
      }

      @Override
      protected int k() {
         return this.b() * 10;
      }

      @Override
      protected void a() {
         ayf.this.c();
      }

      @Override
      protected void a(int var1, int var2, int var3, int var4, int var5, int var6) {
         mw var7 = this.stats.get(var1);
         ayf.this.c(ayf.this.q, var7.e().c(), var2 + 2, var3 + 1, var1 % 2 == 0 ? 16777215 : 9474192);
         String var8 = var7.a(ayf.this.s.a(var7));
         ayf.this.c(ayf.this.q, var8, var2 + 2 + 213 - ayf.this.q.a(var8), var3 + 1, var1 % 2 == 0 ? 16777215 : 9474192);
      }
   }

   class c extends ayf.e {
      public c(ave var2) {
         super(var2);
         this.w = Lists.newArrayList();
         this.searchList("");
         this.x = new ayf$c$1(this, ayf.this);
      }

      @Override
      public void searchList(String var1) {
         this.w.clear();

         for (mu var3 : na.d) {
            String var4 = ("" + bnq.a(new zx(var3.a()).a() + ".name", new Object[0])).trim();
            if (var4.toLowerCase(Locale.ROOT).contains(var1.toLowerCase(Locale.ROOT))) {
               boolean var5 = false;
               int var6 = zw.b(var3.a());
               if (ayf.this.s.a(var3) > 0) {
                  var5 = true;
               } else if (na.ae[var6] != null && ayf.this.s.a(na.ae[var6]) > 0) {
                  var5 = true;
               } else if (na.ac[var6] != null && ayf.this.s.a(na.ac[var6]) > 0) {
                  var5 = true;
               }

               if (var5) {
                  this.w.add(var3);
               }
            }
         }
      }

      @Override
      protected void a(int var1, int var2, bfx var3) {
         super.a(var1, var2, var3);
         if (this.v == 0) {
            ayf.this.c(var1 + 115 - 18 + 1, var2 + 1 + 1, 72, 18);
         } else {
            ayf.this.c(var1 + 115 - 18, var2 + 1, 72, 18);
         }

         if (this.v == 1) {
            ayf.this.c(var1 + 165 - 18 + 1, var2 + 1 + 1, 18, 18);
         } else {
            ayf.this.c(var1 + 165 - 18, var2 + 1, 18, 18);
         }

         if (this.v == 2) {
            ayf.this.c(var1 + 215 - 18 + 1, var2 + 1 + 1, 36, 18);
         } else {
            ayf.this.c(var1 + 215 - 18, var2 + 1, 36, 18);
         }
      }

      @Override
      protected void a(int var1, int var2, int var3, int var4, int var5, int var6) {
         mu var7 = this.c(var1);
         zw var8 = var7.a();
         ayf.this.a(var2 + 40, var3, var8);
         int var9 = zw.b(var8);
         this.a(na.ae[var9], var2 + 115, var3, var1 % 2 == 0);
         this.a(na.ac[var9], var2 + 165, var3, var1 % 2 == 0);
         this.a(var7, var2 + 215, var3, var1 % 2 == 0);
      }

      @Override
      protected String b(int var1) {
         return var1 == 1 ? "stat.crafted" : (var1 == 2 ? "stat.used" : "stat.depleted");
      }
   }

   class d extends awi {
      private final List<pm.a> v = Lists.newArrayList();

      public d(ave var2) {
         super(var2, ayf.this.l, ayf.this.m, 32, ayf.this.m - 64, ayf.this.q.a * 4);
         this.b(false);
         this.searchList("");
      }

      @Override
      protected int b() {
         return this.v.size();
      }

      @Override
      protected void a(int var1, boolean var2, int var3, int var4) {
      }

      @Override
      protected boolean a(int var1) {
         return false;
      }

      @Override
      protected int k() {
         return this.b() * ayf.this.q.a * 4;
      }

      @Override
      protected void a() {
         ayf.this.c();
      }

      @Override
      protected void a(int var1, int var2, int var3, int var4, int var5, int var6) {
         pm.a var7 = this.v.get(var1);
         String var8 = bnq.a("entity." + pm.b(var7.a) + ".name", new Object[0]);
         int var9 = ayf.this.s.a(var7.d);
         int var10 = ayf.this.s.a(var7.e);
         String var11 = bnq.a("stat.entityKills", new Object[]{var9, var8});
         String var12 = bnq.a("stat.entityKilledBy", new Object[]{var8, var10});
         if (var9 == 0) {
            var11 = bnq.a("stat.entityKills.none", new Object[]{var8});
         }

         if (var10 == 0) {
            var12 = bnq.a("stat.entityKilledBy.none", new Object[]{var8});
         }

         ayf.this.c(ayf.this.q, var8, var2 + 2 - 10, var3 + 1, 16777215);
         ayf.this.c(ayf.this.q, var11, var2 + 2, var3 + 1 + ayf.this.q.a, var9 == 0 ? 6316128 : 9474192);
         ayf.this.c(ayf.this.q, var12, var2 + 2, var3 + 1 + ayf.this.q.a * 2, var10 == 0 ? 6316128 : 9474192);
      }

      @Override
      public void searchList(String var1) {
         this.v.clear();

         for (pm.a var3 : pm.a.values()) {
            String var4 = bnq.a("entity." + pm.b(var3.a) + ".name", new Object[0]);
            if (var4.toLowerCase(Locale.ROOT).contains(var1.toLowerCase(Locale.ROOT)) && (ayf.this.s.a(var3.d) > 0 || ayf.this.s.a(var3.e) > 0)) {
               this.v.add(var3);
            }
         }
      }
   }

   abstract class e extends awi {
      protected int v = -1;
      protected List<mu> w;
      protected Comparator<mu> x;
      protected int y = -1;
      protected int z;

      protected e(ave var2) {
         super(var2, ayf.this.l, ayf.this.m, 32, ayf.this.m - 64, 20);
         this.b(false);
         this.a(true, 20);
      }

      @Override
      protected void a(int var1, boolean var2, int var3, int var4) {
      }

      @Override
      protected boolean a(int var1) {
         return false;
      }

      @Override
      protected void a() {
         ayf.this.c();
      }

      @Override
      protected void a(int var1, int var2, bfx var3) {
         if (!Mouse.isButtonDown(0)) {
            this.v = -1;
         }

         if (this.v == 0) {
            ayf.this.c(var1 + 115 - 18, var2 + 1, 0, 0);
         } else {
            ayf.this.c(var1 + 115 - 18, var2 + 1, 0, 18);
         }

         if (this.v == 1) {
            ayf.this.c(var1 + 165 - 18, var2 + 1, 0, 0);
         } else {
            ayf.this.c(var1 + 165 - 18, var2 + 1, 0, 18);
         }

         if (this.v == 2) {
            ayf.this.c(var1 + 215 - 18, var2 + 1, 0, 0);
         } else {
            ayf.this.c(var1 + 215 - 18, var2 + 1, 0, 18);
         }

         if (this.y != -1) {
            short var4 = 79;
            byte var5 = 18;
            if (this.y == 1) {
               var4 = 129;
            } else if (this.y == 2) {
               var4 = 179;
            }

            if (this.z == 1) {
               var5 = 36;
            }

            ayf.this.c(var1 + var4, var2 + 1, var5, 0);
         }
      }

      @Override
      protected void a(int var1, int var2) {
         this.v = -1;
         if (var1 >= 79 && var1 < 115) {
            this.v = 0;
         } else if (var1 >= 129 && var1 < 165) {
            this.v = 1;
         } else if (var1 >= 179 && var1 < 215) {
            this.v = 2;
         }

         if (this.v >= 0) {
            this.d(this.v);
            this.a.W().a(bpf.a(new jy("gui.button.press"), 1.0F));
         }
      }

      @Override
      protected final int b() {
         return this.w.size();
      }

      protected final mu c(int var1) {
         return this.w.get(var1);
      }

      protected abstract String b(int var1);

      protected void a(mw var1, int var2, int var3, boolean var4) {
         if (var1 != null) {
            String var5 = var1.a(ayf.this.s.a(var1));
            ayf.this.c(ayf.this.q, var5, var2 - ayf.this.q.a(var5), var3 + 5, var4 ? 16777215 : 9474192);
         } else {
            String var6 = "-";
            ayf.this.c(ayf.this.q, var6, var2 - ayf.this.q.a(var6), var3 + 5, var4 ? 16777215 : 9474192);
         }
      }

      @Override
      protected void b(int var1, int var2) {
         if (var2 >= this.d && var2 <= this.e) {
            int var3 = this.c(var1, var2);
            int var4 = this.b / 2 - 92 - 16;
            if (var3 >= 0) {
               if (var1 < var4 + 40 || var1 > var4 + 40 + 20) {
                  return;
               }

               mu var11 = this.c(var3);
               this.a(var11, var1, var2);
            } else {
               String var5 = "";
               if (var1 >= var4 + 115 - 18 && var1 <= var4 + 115) {
                  var5 = this.b(0);
               } else if (var1 >= var4 + 165 - 18 && var1 <= var4 + 165) {
                  var5 = this.b(1);
               } else {
                  if (var1 < var4 + 215 - 18 || var1 > var4 + 215) {
                     return;
                  }

                  var5 = this.b(2);
               }

               var5 = ("" + bnq.a(var5, new Object[0])).trim();
               if (var5.length() > 0) {
                  int var6 = var1 + 12;
                  int var7 = var2 - 12;
                  int var8 = ayf.this.q.a(var5);
                  ayf.this.a(var6 - 3, var7 - 3, var6 + var8 + 3, var7 + 8 + 3, -1073741824, -1073741824);
                  ayf.this.q.a(var5, (float)var6, (float)var7, -1);
               }
            }
         }
      }

      protected void a(mu var1, int var2, int var3) {
         if (var1 != null) {
            zw var4 = var1.a();
            zx var5 = new zx(var4);
            String var6 = var5.a();
            String var7 = ("" + bnq.a(var6 + ".name", new Object[0])).trim();
            if (var7.length() > 0) {
               int var8 = var2 + 12;
               int var9 = var3 - 12;
               int var10 = ayf.this.q.a(var7);
               ayf.this.a(var8 - 3, var9 - 3, var8 + var10 + 3, var9 + 8 + 3, -1073741824, -1073741824);
               ayf.this.q.a(var7, (float)var8, (float)var9, -1);
            }
         }
      }

      protected void d(int var1) {
         if (var1 != this.y) {
            this.y = var1;
            this.z = -1;
         } else if (this.z == -1) {
            this.z = 1;
         } else {
            this.y = -1;
            this.z = 0;
         }

         Collections.sort(this.w, this.x);
      }
   }
}
