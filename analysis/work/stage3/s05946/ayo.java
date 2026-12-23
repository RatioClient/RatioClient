package mc;
import com.google.common.collect.Lists;
import com.google.gson.JsonParseException;
import mc.io.netty.buffer.Unpooled;
import java.util.List;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.aQu;
import net.badlion.a.aaW;
import net.badlion.a.afn;
import net.badlion.a.db;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class ayo extends axu {
   private static final Logger a = LogManager.getLogger();
   private static final jy f = new jy("textures/gui/book.png");
   private final wn g;
   private final zx h;
   private final boolean i;
   private boolean r;
   private boolean s;
   private int t;
   private int u = 192;
   private int v = 192;
   private int w = 1;
   public int x;
   public du y;
   private String z = "";
   private List<eu> A;
   private int B = -1;
   private ayo.a C;
   private ayo.a D;
   private avs E;
   private avs F;
   private avs G;
   private avs H;

   public ayo(wn var1, zx var2, boolean var3) {
      this.g = var1;
      this.h = var2;
      this.i = var3;
      if (var2.n()) {
         dn var4 = var2.o();
         this.y = var4.c("pages", 8);
         if (this.y != null) {
            this.y = (du)this.y.b();
            this.w = this.y.c();
            if (this.w < 1) {
               this.w = 1;
            }
         }
      }

      if (this.y == null && var3) {
         this.y = new du();
         this.y.a(new ea(""));
         this.w = 1;
      }
   }

   @Override
   public void e() {
      super.e();
      this.t++;
   }

   @Override
   public void b() {
      this.n.clear();
      Keyboard.enableRepeatEvents(true);
      if (this.i) {
         this.n.add(this.F = new avs(3, this.l / 2 - 100, 4 + this.v, 98, 20, bnq.a("book.signButton", new Object[0])));
         this.n.add(this.E = new avs(0, this.l / 2 + 2, 4 + this.v, 98, 20, bnq.a("gui.done", new Object[0])));
         this.n.add(this.G = new avs(5, this.l / 2 - 100, 4 + this.v, 98, 20, bnq.a("book.finalizeButton", new Object[0])));
         this.n.add(this.H = new avs(4, this.l / 2 + 2, 4 + this.v, 98, 20, bnq.a("gui.cancel", new Object[0])));
      } else {
         this.n.add(this.E = new avs(0, this.l / 2 - 100, 4 + this.v, 200, 20, bnq.a("gui.done", new Object[0])));
      }

      int var1 = (this.l - this.u) / 2;
      byte var2 = 2;
      this.n.add(this.C = new ayo.a(1, var1 + 120, var2 + 154, true));
      this.n.add(this.D = new ayo.a(2, var1 + 38, var2 + 154, false));
      this.f();
   }

   @Override
   public void m() {
      Keyboard.enableRepeatEvents(false);
   }

   private void f() {
      this.C.m = !this.s && (this.x < this.w - 1 || this.i);
      this.D.m = !this.s && this.x > 0;
      this.E.m = !this.i || !this.s;
      if (this.i) {
         this.F.m = !this.s;
         this.H.m = this.s;
         this.G.m = this.s;
         this.G.l = this.z.trim().length() > 0;
      }
   }

   private void a(boolean var1) {
      if (this.i && this.r && this.y != null) {
         while (this.y.c() > 1) {
            String var2 = this.y.f(this.y.c() - 1);
            if (var2.length() != 0) {
               break;
            }

            this.y.a(this.y.c() - 1);
         }

         if (this.h.n()) {
            dn var6 = this.h.o();
            var6.a("pages", this.y);
         } else {
            this.h.a("pages", this.y);
         }

         String var7 = "MC|BEdit";
         if (var1) {
            var7 = "MC|BSign";
            this.h.a("author", new ea(this.g.e_()));
            this.h.a("title", new ea(this.z.trim()));

            for (int var3 = 0; var3 < this.y.c(); var3++) {
               String var4 = this.y.f(var3);
               fa var5 = new fa(var4);
               var4 = eu.a.a(var5);
               this.y.a(var3, new ea(var4));
            }

            this.h.a(zy.bN);
         }

         em var8 = new em(Unpooled.buffer());
         var8.a(this.h);
         this.j.u().a(new im(var7, var8));
      }
   }

   @Override
   protected void a(avs var1) {
      if (var1.l) {
         if (var1.k == 0) {
            this.j.a((axu)null);
            this.a(false);
         } else if (var1.k == 3 && this.i) {
            this.s = true;
         } else if (var1.k == 1) {
            if (this.x < this.w - 1) {
               this.x++;
            } else if (this.i) {
               this.g();
               if (this.x < this.w - 1) {
                  this.x++;
               }
            }
         } else if (var1.k == 2) {
            if (this.x > 0) {
               this.x--;
            }
         } else if (var1.k == 5 && this.s) {
            this.a(true);
            this.j.a((axu)null);
         } else if (var1.k == 4 && this.s) {
            this.s = false;
         }

         this.f();
      }
   }

   private void g() {
      if (this.y != null && this.y.c() < 50) {
         this.y.a(new ea(""));
         this.w++;
         this.r = true;
      }
   }

   @Override
   protected void a(char var1, int var2) {
      super.a(var1, var2);
      if (this.i) {
         if (this.s) {
            this.c(var1, var2);
         } else {
            this.b(var1, var2);
         }
      }
   }

   private void b(char var1, int var2) {
      if (axu.e(var2)) {
         this.b(axu.o());
      } else {
         switch (var2) {
            case 14:
               String var3 = this.h();
               if (var3.length() > 0) {
                  this.a(var3.substring(0, var3.length() - 1));
               }

               return;
            case 28:
            case 156:
               this.b("\n");
               return;
            default:
               if (f.a(var1)) {
                  this.b(Character.toString(var1));
               }
         }
      }
   }

   private void c(char var1, int var2) {
      switch (var2) {
         case 14:
            if (!this.z.isEmpty()) {
               this.z = this.z.substring(0, this.z.length() - 1);
               this.f();
            }

            return;
         case 28:
         case 156:
            if (!this.z.isEmpty()) {
               this.a(true);
               this.j.a((axu)null);
            }

            return;
         default:
            if (this.z.length() < 16 && f.a(var1)) {
               this.z = this.z + Character.toString(var1);
               this.f();
               this.r = true;
            }
      }
   }

   private String h() {
      return this.y != null && this.x >= 0 && this.x < this.y.c() ? this.y.f(this.x) : "";
   }

   private void a(String var1) {
      if (this.y != null && this.x >= 0 && this.x < this.y.c()) {
         this.y.a(this.x, new ea(var1));
         this.r = true;
      }
   }

   private void b(String var1) {
      String var2 = this.h();
      String var3 = var2 + var1;
      int var4 = this.q.b(var3 + "" + WY.BLACK + "_", 118);
      if (var4 <= 128 && var3.length() < 256) {
         this.a(var3);
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      boolean var4 = aaW.a(aaW.c.MISC_INVENTORY);
      if (var4) {
         var1 = Mouse.getX() * this.l / this.j.d;
         var2 = this.m - Mouse.getY() * this.m / this.j.e - 1;
      }

      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.j.P().a(f);
      int var5 = (this.l - this.u) / 2;
      byte var6 = 2;
      this.b(var5, var6, 0, 0, this.u, this.v);
      if (this.s) {
         String var7 = this.z;
         if (this.i) {
            if (this.t / 6 % 2 == 0) {
               var7 = var7 + "" + WY.BLACK + "_";
            } else {
               var7 = var7 + "" + WY.GRAY + "_";
            }
         }

         String var8 = bnq.a("book.editTitle", new Object[0]);
         int var9 = this.q.a(var8);
         this.q.a(var8, var5 + 36 + (116 - var9) / 2, var6 + 16 + 16, 0);
         int var10 = this.q.a(var7);
         this.q.a(var7, var5 + 36 + (116 - var10) / 2, var6 + 48, 0);
         Object var11 = bnq.a("book.byAuthor", new Object[]{this.g.e_()});
         int var12 = this.q.a((String)var11);
         this.q.a(WY.DARK_GRAY + var11, var5 + 36 + (116 - var12) / 2, var6 + 48 + 10, 0);
         String var13 = bnq.a("book.finalizeWarning", new Object[0]);
         this.q.a(var13, var5 + 36, var6 + 80, 116, 0);
      } else {
         String var17 = bnq.a("book.pageIndicator", new Object[]{this.x + 1, this.w});
         String var18 = "";
         if (this.y != null && this.x >= 0 && this.x < this.y.c()) {
            var18 = this.y.f(this.x);
         }

         if (this.i) {
            if (this.q.b()) {
               var18 = var18 + "_";
            } else if (this.t / 6 % 2 == 0) {
               var18 = var18 + "" + WY.BLACK + "_";
            } else {
               var18 = var18 + "" + WY.GRAY + "_";
            }
         } else if (this.B != this.x) {
            if (abd.b(this.h.o())) {
               try {
                  eu var19 = eu.a.a(var18);
                  afn var22 = db.getInstance().getWrapper().getActiveModProfile().getNickHider();
                  if (var22.isEnabled()) {
                     aQu var24 = new aQu(var19);
                     Pair var27 = var22.x(var24);
                     if (var27 != null) {
                        String var29 = (String)var27.getA();
                        eu var14 = (eu)((Xl)var27.getB()).ajt();
                        fa var15 = (fa)var14;
                        var15.b = var15.b.replace(var29, "HIDDEN");
                        var15.b().a(null);
                     }
                  }

                  this.A = var19 != null ? avu.a(var19, 116, this.q, true, true) : null;
               } catch (JsonParseException var16) {
                  this.A = null;
               }
            } else {
               fa var20 = new fa(WY.DARK_RED.toString() + "* Invalid book tag *");
               this.A = Lists.newArrayList(var20);
            }

            this.B = this.x;
         }

         int var21 = this.q.a(var17);
         this.q.a(var17, var5 - var21 + this.u - 44, var6 + 16, 0);
         if (this.A == null) {
            this.q.a(var18, var5 + 36, var6 + 16 + 16, 116, 0);
         } else {
            int var23 = Math.min(128 / this.q.a, this.A.size());

            for (int var25 = 0; var25 < var23; var25++) {
               eu var28 = this.A.get(var25);
               this.q.a(var28.c(), var5 + 36, var6 + 16 + 16 + var25 * this.q.a, 0);
            }

            eu var26 = this.b(var1, var2);
            if (var26 != null) {
               this.a(var26, var1, var2);
            }
         }
      }

      super.a(var1, var2, var3);
      aaW.eG(var4);
   }

   @Override
   protected void a(int var1, int var2, int var3) {
      if (var3 == 0) {
         eu var4 = this.b(var1, var2);
         if (this.a(var4)) {
            return;
         }
      }

      super.a(var1, var2, var3);
   }

   @Override
   protected boolean a(eu var1) {
      et var2 = var1 == null ? null : var1.b().h();
      if (var2 == null) {
         return false;
      } else if (var2.a() == et.a.f) {
         String var6 = var2.b();

         try {
            int var4 = Integer.parseInt(var6) - 1;
            if (var4 >= 0 && var4 < this.w && var4 != this.x) {
               this.x = var4;
               this.f();
               return true;
            }
         } catch (Throwable var5) {
         }

         return false;
      } else {
         boolean var3 = super.a(var1);
         if (var3 && var2.a() == et.a.c) {
            this.j.a((axu)null);
         }

         return var3;
      }
   }

   public eu b(int var1, int var2) {
      if (this.A == null) {
         return null;
      } else {
         int var3 = var1 - (this.l - this.u) / 2 - 36;
         int var4 = var2 - 2 - 16 - 16;
         if (var3 >= 0 && var4 >= 0) {
            int var5 = Math.min(128 / this.q.a, this.A.size());
            if (var3 <= 116 && var4 < this.j.k.a * var5 + var5) {
               int var6 = var4 / this.j.k.a;
               if (var6 >= 0 && var6 < this.A.size()) {
                  eu var7 = this.A.get(var6);
                  int var8 = 0;

                  for (eu var10 : var7) {
                     if (var10 instanceof fa) {
                        var8 += this.j.k.a(((fa)var10).g());
                        if (var8 > var3) {
                           return var10;
                        }
                     }
                  }
               }

               return null;
            } else {
               return null;
            }
         } else {
            return null;
         }
      }
   }

   static class a extends avs {
      private final boolean o;

      public a(int var1, int var2, int var3, boolean var4) {
         super(var1, var2, var3, 23, 13, "");
         this.o = var4;
      }

      @Override
      public void a(ave var1, int var2, int var3) {
         if (this.m) {
            boolean var4 = var2 >= this.h && var3 >= this.i && var2 < this.h + this.f && var3 < this.i + this.g;
            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
            var1.P().a(ayo.f);
            byte var5 = 0;
            short var6 = 192;
            if (var4) {
               var5 += 23;
            }

            if (!this.o) {
               var6 += 13;
            }

            this.b(this.h, this.i, var5, var6, 23, 13);
         }
      }
   }
}
