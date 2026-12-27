package mc;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import net.badlion.a.KN;
import net.badlion.a.db;
import net.badlion.a.yQ;

public class avw extends avp {
   private final int g;
   private final avn h;
   public int a;
   public int f;
   public int i;
   public int j;
   public String k = "";
   public int l = 32;
   public int m;
   private boolean n = true;
   private boolean o = true;
   private boolean p;
   private boolean q = true;
   public int r;
   public int s;
   public int t;
   private int u = 14737632;
   private int v = 7368816;
   private boolean w = true;
   private awg.b x;
   private Predicate<String> y = Predicates.alwaysTrue();

   public avw(int var1, avn var2, int var3, int var4, int var5, int var6) {
      this.g = var1;
      this.h = var2;
      this.a = var3;
      this.f = var4;
      this.i = var5;
      this.j = var6;
   }

   public void a(awg.b var1) {
      this.x = var1;
   }

   public void a() {
      this.m++;
   }

   public void a(String var1) {
      if (this.y.apply(var1)) {
         if (var1.length() > this.l) {
            this.k = var1.substring(0, this.l);
         } else {
            this.k = var1;
         }

         this.f();
      }
   }

   public String b() {
      return this.k;
   }

   public String c() {
      int var1 = this.s < this.t ? this.s : this.t;
      int var2 = this.s < this.t ? this.t : this.s;
      return this.k.substring(var1, var2);
   }

   public void a(Predicate<String> var1) {
      this.y = var1;
   }

   public void b(String var1) {
      String var2 = "";
      String var3 = fHelper.fa(var1);
      int var4 = this.s < this.t ? this.s : this.t;
      int var5 = this.s < this.t ? this.t : this.s;
      int var6 = this.l - this.k.length() - (var4 - var5);
      int var7 = 0;
      if (this.k.length() > 0) {
         var2 = var2 + this.k.substring(0, var4);
      }

      if (var6 < var3.length()) {
         var2 = var2 + var3.substring(0, var6);
         var7 = var6;
      } else {
         var2 = var2 + var3;
         var7 = var3.length();
      }

      if (this.k.length() > 0 && var5 < this.k.length()) {
         var2 = var2 + this.k.substring(var5);
      }

      if (this.y.apply(var2)) {
         this.k = var2;
         this.d(var4 - this.t + var7);
         if (this.x != null) {
            this.x.a(this.g, this.k);
         }
      }
   }

   public void a(int var1) {
      if (this.k.length() != 0) {
         if (this.t != this.s) {
            this.b("");
         } else {
            this.b(this.c(var1) - this.s);
         }
      }
   }

   public void b(int var1) {
      if (this.k.length() != 0) {
         if (this.t != this.s) {
            this.b("");
         } else {
            boolean var2 = var1 < 0;
            int var3 = var2 ? this.s + var1 : this.s;
            int var4 = var2 ? this.s : this.s + var1;
            String var5 = "";
            if (var3 >= 0) {
               var5 = this.k.substring(0, var3);
            }

            if (var4 < this.k.length()) {
               var5 = var5 + this.k.substring(var4);
            }

            if (this.y.apply(var5)) {
               this.k = var5;
               if (var2) {
                  this.d(var1);
               }

               if (this.x != null) {
                  this.x.a(this.g, this.k);
               }
            }
         }
      }
   }

   public int d() {
      return this.g;
   }

   public int c(int var1) {
      return this.a(var1, this.i());
   }

   public int a(int var1, int var2) {
      return this.a(var1, var2, true);
   }

   public int a(int var1, int var2, boolean var3) {
      int var4 = var2;
      boolean var5 = var1 < 0;
      int var6 = Math.abs(var1);

      for (int var7 = 0; var7 < var6; var7++) {
         if (!var5) {
            int var8 = this.k.length();
            var4 = this.k.indexOf(32, var4);
            if (var4 == -1) {
               var4 = var8;
            } else {
               while (var3 && var4 < var8 && this.k.charAt(var4) == ' ') {
                  var4++;
               }
            }
         } else {
            while (var3 && var4 > 0 && this.k.charAt(var4 - 1) == ' ') {
               var4--;
            }

            while (var4 > 0 && this.k.charAt(var4 - 1) != ' ') {
               var4--;
            }
         }
      }

      return var4;
   }

   public void d(int var1) {
      this.e(this.t + var1);
   }

   public void e(int var1) {
      this.s = var1;
      int var2 = this.k.length();
      this.s = ns.a(this.s, 0, var2);
      this.i(this.s);
   }

   public void e() {
      this.e(0);
   }

   public void f() {
      this.e(this.k.length());
   }

   public boolean a(char var1, int var2) {
      if (!this.p) {
         return false;
      } else if (axu.g(var2)) {
         this.f();
         this.i(0);
         return true;
      } else if (axu.f(var2)) {
         axu.e(this.c());
         return true;
      } else if (axu.e(var2)) {
         if (this.q) {
            this.b(axu.o());
         }

         return true;
      } else if (axu.d(var2)) {
         axu.e(this.c());
         if (this.q) {
            this.b("");
         }

         return true;
      } else {
         switch (var2) {
            case 14:
               if (axu.q()) {
                  if (this.q) {
                     this.a(-1);
                  }
               } else if (this.q) {
                  this.b(-1);
               }

               return true;
            case 199:
               if (axu.r()) {
                  this.i(0);
               } else {
                  this.e();
               }

               return true;
            case 203:
               if (axu.r()) {
                  if (axu.q()) {
                     this.i(this.a(-1, this.o()));
                  } else {
                     this.i(this.o() - 1);
                  }
               } else if (axu.q()) {
                  this.e(this.c(-1));
               } else {
                  this.d(-1);
               }

               return true;
            case 205:
               if (axu.r()) {
                  if (axu.q()) {
                     this.i(this.a(1, this.o()));
                  } else {
                     this.i(this.o() + 1);
                  }
               } else if (axu.q()) {
                  this.e(this.c(1));
               } else {
                  this.d(1);
               }

               return true;
            case 207:
               if (axu.r()) {
                  this.i(this.k.length());
               } else {
                  this.f();
               }

               return true;
            case 211:
               if (axu.q()) {
                  if (this.q) {
                     this.a(1);
                  }
               } else if (this.q) {
                  this.b(1);
               }

               return true;
            default:
               if (fHelper.fa(var1)) {
                  if (this.q) {
                     this.b(Character.toString(var1));
                  }

                  return true;
               } else {
                  return false;
               }
         }
      }
   }

   public void a(int var1, int var2, int var3) {
      boolean var4 = var1 >= this.a && var1 < this.a + this.i && var2 >= this.f && var2 < this.f + this.j;
      boolean var5 = this.p;
      if (this.o) {
         this.b(var4);
      }

      if (this.p && var4 && var3 == 0) {
         int var6 = var1 - this.a;
         if (this.n) {
            var6 -= 4;
         }

         String var7 = this.h.a(this.k.substring(this.r), this.p());
         this.e(this.h.a(var7, var6).length() + this.r);
      }
   }

   public void g() {
      if (this.r()) {
         if (this.j()) {
            a(this.a - 1, this.f - 1, this.a + this.i + 1, this.f + this.j + 1, -6250336);
            a(this.a, this.f, this.a + this.i, this.f + this.j, -16777216);
         }

         int var1 = this.q ? this.u : this.v;
         int var2 = this.s - this.r;
         int var3 = this.t - this.r;
         String var4 = this.h.a(this.k.substring(this.r), this.p());
         boolean var5 = var2 >= 0 && var2 <= var4.length();
         boolean var6 = this.p && this.m / 6 % 2 == 0 && var5;
         int var7 = this.n ? this.a + 4 : this.a;
         int var8 = this.n ? this.f + (this.j - 8) / 2 : this.f;
         if (var3 > var4.length()) {
            var3 = var4.length();
         }

         KN var9 = db.customFontManager;
         if (var9.isEnabled()) {
            float var10 = var7;
            if (var4.length() > 0) {
               String var11 = var5 ? var4.substring(0, var2) : var4;
               var10 = var9.a(var10, var8, var11, var1);
            }

            boolean var16 = this.s < this.k.length() || this.k.length() >= this.h();
            float var12 = var10;
            if (!var5) {
               var12 = var2 > 0 ? var7 + this.i : var7;
            } else if (var16) {
               var10++;
            }

            if (var4.length() > 0 && var5 && var2 < var4.length()) {
               var9.a(var10, var8, var4.substring(var2), var1);
            }

            if (var6) {
               if (var16) {
                  avp.a((int)var12, var8 - 1, (int)var12 + 1, var8 + 1 + this.h.a, -3092272);
               } else {
                  var9.a(var12, var8, "_", var1);
               }
            }

            if (var3 != var2) {
               int var13 = var7 + var9.getMCStringWidth(var4.substring(0, var3));
               this.c((int)var12, var8 - 1, var13 - 1, var8 + 1 + this.h.a);
            }
         } else {
            int var14 = var7;
            if (var4.length() > 0) {
               String var17 = var5 ? var4.substring(0, var2) : var4;
               var14 = this.h.a(var17, (float)var7, (float)var8, var1);
            }

            boolean var18 = this.s < this.k.length() || this.k.length() >= this.h();
            int var19 = var14;
            if (!var5) {
               var19 = var2 > 0 ? var7 + this.i : var7;
            } else if (var18) {
               var19 = var14 - 1;
               var14--;
            }

            if (var4.length() > 0 && var5 && var2 < var4.length()) {
               var14 = this.h.a(var4.substring(var2), (float)var14, (float)var8, var1);
            }

            if (var6) {
               if (var18) {
                  avp.a(var19, var8 - 1, var19 + 1, var8 + 1 + this.h.a, -3092272);
               } else {
                  this.h.a("_", (float)var19, (float)var8, var1);
               }
            }

            if (var3 != var2) {
               int var20 = var7 + this.h.a(var4.substring(0, var3));
               this.c(var19, var8 - 1, var20 - 1, var8 + 1 + this.h.a);
            }
         }
      }
   }

   private void c(int var1, int var2, int var3, int var4) {
      if (var1 < var3) {
         int var5 = var1;
         var1 = var3;
         var3 = var5;
      }

      if (var2 < var4) {
         int var7 = var2;
         var2 = var4;
         var4 = var7;
      }

      if (var3 > this.a + this.i) {
         var3 = this.a + this.i;
      }

      if (var1 > this.a + this.i) {
         var1 = this.a + this.i;
      }

      bfx var8 = bfx.a();
      bfd var6 = var8.c();
      bfl.c(0.0F, 0.0F, 255.0F, 255.0F);
      bfl.x();
      bfl.u();
      bfl.f(5387);
      var6.a(7, bms.e);
      var6.b((double)var1, (double)var4, 0.0).d();
      var6.b((double)var3, (double)var4, 0.0).d();
      var6.b((double)var3, (double)var2, 0.0).d();
      var6.b((double)var1, (double)var2, 0.0).d();
      var8.b();
      bfl.v();
      bfl.w();
   }

   public void f(int var1) {
      this.l = var1;
      if (this.k.length() > var1) {
         this.k = this.k.substring(0, var1);
      }
   }

   public int h() {
      return this.l;
   }

   public int i() {
      return this.s;
   }

   public boolean j() {
      return this.n;
   }

   public void a(boolean var1) {
      this.n = var1;
   }

   public void g(int var1) {
      this.u = var1;
   }

   public void h(int var1) {
      this.v = var1;
   }

   public void b(boolean var1) {
      if (var1 && !this.p) {
         this.m = 0;
      }

      boolean var2 = this.p;
      this.p = var1;
      if (this.p) {
         yQ.bc(true);
      } else if (var2) {
         yQ.bc(false);
      }
   }

   public boolean m() {
      return this.p;
   }

   public void c(boolean var1) {
      this.q = var1;
   }

   public int o() {
      return this.t;
   }

   public int p() {
      return this.j() ? this.i - 8 : this.i;
   }

   public void i(int var1) {
      int var2 = this.k.length();
      if (var1 > var2) {
         var1 = var2;
      }

      if (var1 < 0) {
         var1 = 0;
      }

      this.t = var1;
      if (this.h != null) {
         if (this.r > var2) {
            this.r = var2;
         }

         int var3 = this.p();
         String var4 = this.h.a(this.k.substring(this.r), var3);
         int var5 = var4.length() + this.r;
         if (var1 == this.r) {
            this.r = this.r - this.h.a(this.k, var3, true).length();
         }

         if (var1 > var5) {
            this.r += var1 - var5;
         } else if (var1 <= this.r) {
            this.r = this.r - (this.r - var1);
         }

         this.r = ns.a(this.r, 0, var2);
      }
   }

   public void d(boolean var1) {
      this.o = var1;
   }

   public boolean r() {
      return this.w;
   }

   public void e(boolean var1) {
      this.w = var1;
   }
}
