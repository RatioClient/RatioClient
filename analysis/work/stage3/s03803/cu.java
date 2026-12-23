package net.badlion.a;
import mc.*;

import org.lwjgl.input.Mouse;

public abstract class cu {
   protected final ave mc;
   protected int width;
   protected int height;
   protected int top;
   protected int bottom;
   protected int right;
   protected int left;
   protected final int hk;
   private int hl;
   private int hm;
   protected int hn;
   protected int ho;
   protected boolean hp = true;
   protected int hq = -2;
   protected float hr;
   protected float hs;
   protected int ht = -1;
   protected long hu;
   protected boolean hv = true;
   protected boolean hw = true;
   protected boolean hx;
   private boolean hy;
   protected int hz = 11;
   protected int hA;
   private boolean enabled = true;
   private static final aQl hB = new aQl("blc/textures/menu/serverlist/server-list-header.svg_large.png");
   private static final aQl hC = new aQl("blc/textures/menu/serverlist/vertical-scroller.svg_large.png");
   private static final aQl hD = new aQl("blc/textures/menu/serverlist/back-button.svg_large.png");
   private axu hE;

   public cu(ave var1, int var2, int var3, int var4, int var5, int var6, axu var7) {
      this.mc = var1;
      this.width = var2;
      this.height = var3;
      this.top = var4;
      this.bottom = var5;
      this.hk = var6;
      this.left = 0;
      this.right = var2;
      this.hE = var7;
   }

   public void e(int var1, int var2, int var3, int var4) {
      this.width = var1;
      this.height = var2;
      this.top = var3;
      this.bottom = var4;
      this.left = 0;
      this.right = var1;
   }

   public void n(boolean var1) {
      this.hw = var1;
   }

   protected void c(boolean var1, int var2) {
      this.hx = var1;
      this.hA = var2;
      if (!var1) {
         this.hA = 0;
      }
   }

   protected abstract int er();

   protected abstract void b(int var1, boolean var2, int var3, int var4);

   protected abstract boolean I(int var1);

   protected int es() {
      return this.er() * (this.hk + this.hA + this.hz);
   }

   protected abstract void et();

   protected void i(int var1, int var2, int var3) {
   }

   protected abstract void d(int var1, int var2, int var3, int var4, int var5, int var6);

   protected void b(int var1, int var2, bfx var3) {
   }

   protected void l(int var1, int var2) {
   }

   protected void m(int var1, int var2) {
   }

   public int n(int var1, int var2) {
      int var3 = this.left + this.width / 2 - this.ez() / 2;
      int var4 = this.left + this.width / 2 + this.ez() / 2;
      int var5 = var2 - this.top - this.hA + (int)this.hs - 4;
      int var6 = var5 / (this.hk + this.hz);
      return var1 < this.eA() && var1 >= var3 && var1 <= var4 && var6 >= 0 && var5 >= 0 && var6 < this.er() ? var6 : -1;
   }

   public void o(int var1, int var2) {
      this.hl = var1;
      this.hm = var2;
   }

   protected void eu() {
      this.hs = ns.a(this.hs, 0.0F, this.ev());
   }

   public int ev() {
      return Math.max(0, this.es() - (this.bottom - this.top - 4));
   }

   public int ew() {
      return (int)this.hs;
   }

   public boolean J(int var1) {
      return var1 >= this.top && var1 <= this.bottom && this.hn >= this.left && this.hn <= this.right;
   }

   public void K(int var1) {
      this.hs += var1;
      this.eu();
      this.hq = -2;
   }

   public void b(avs var1) {
      if (var1.l) {
         if (var1.k == this.hl) {
            this.hs = this.hs - this.hk * 2 / 3;
            this.hq = -2;
            this.eu();
         } else if (var1.k == this.hm) {
            this.hs = this.hs + this.hk * 2 / 3;
            this.hq = -2;
            this.eu();
         }
      }
   }

   public void b(int var1, int var2, float var3) {
      if (this.hv) {
         this.hn = var1;
         this.ho = var2;
         int var4 = this.eA();
         int var5 = var4 + 6;
         this.eu();
         bfl.f();
         bfl.n();
         bfx var6 = bfx.a();
         bfd var7 = var6.c();
         int var8 = this.width / 2 - this.ez() / 2 - 10;
         int var9 = this.width / 2 + this.ez() / 2 + 10;
         avp.a(var8, 0, var9, this.height, -685233615);
         int var10 = this.left + this.width / 2 - this.ez() / 2 + 2;
         int var11 = this.top + 4 - (int)this.hs;
         if (this.hx) {
            this.b(var10, var11, var6);
         }

         this.f(var10, var11, var1, var2);
         avp.a(var8, this.top, var9, this.top - 24, -12170409);
         boolean var12 = false;
         if (this.ho > 40 && this.ho < 56 && this.hn > var8 + 4 && this.hn < var8 + 16 + 4) {
            var12 = true;
            if (Mouse.isButtonDown(0)) {
               if (this.hE != null) {
                  this.mc.a(this.hE);
               } else {
                  this.mc.a(new aPT(yQ.Aj()));
               }

               this.mc.W().a(bpf.a(new aQl("gui.button.press").getResourceLocation(), 1.0F));
            }
         }

         db.minecraft.UM().q(hD);
         if (var12) {
            bfl.c(0.5F, 0.5F, 0.5F, 1.0F);
         } else {
            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         }

         avp.a(var8 + 4, 40, 0.0F, 0.0F, 16, 16, 16.0F, 16.0F);
         byte var13 = 36;
         bfl.i();
         byte var14 = 4;
         bfl.l();
         bfl.a(770, 771, 0, 1);
         bfl.c();
         bfl.j(7425);
         bfl.x();
         var7.a(7, bms.i);
         var7.b((double)var8, (double)(var13 + var14), 0.0).a(0.0, 1.0).b(0, 0, 0, 0).d();
         var7.b((double)var9, (double)(var13 + var14), 0.0).a(1.0, 1.0).b(0, 0, 0, 0).d();
         var7.b((double)var9, (double)var13, 0.0).a(1.0, 0.0).b(0, 0, 0, 255).d();
         var7.b((double)var8, (double)var13, 0.0).a(0.0, 0.0).b(0, 0, 0, 255).d();
         var6.b();
         int var15 = this.ev();
         if (var15 > 0) {
            int var16 = (this.bottom - this.top) * (this.bottom - this.top) / this.es();
            var16 = ns.a(var16, 32, this.bottom - this.top - 8);
            int var17 = (int)this.hs * (this.bottom - this.top - var16) / var15 + this.top;
            if (var17 < this.top) {
               var17 = this.top;
            }

            bfl.w();
            db.minecraft.UM().q(hC);
            bfl.c(1.0F, 1.0F, 1.0F);
            avp.a(var4 + 2, var17, 0.0F, 0.0F, 3, var16, 3.0F, var16);
            bfl.x();
         }

         this.m(var1, var2);
         bfl.w();
         bfl.j(7424);
         bfl.d();
         bfl.k();
         db.jl.a(hB);
         bfl.c(1.0F, 1.0F, 1.0F);
         avp.a(var8, 0, 0.0F, 0.0F, var9 - var8, 36, var9 - var8, 36.0F);
         avp.a(var8, this.bottom, var9, this.height, -14144975);
         avp.a(var8, this.bottom + 1, var9, this.bottom, -683259049);
         bfl.c(1.0F, 1.0F, 1.0F);
      }
   }

   public void a(int var1, int var2, int var3, int var4, boolean var5, String var6) {
      int var7 = var4 * 5;
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      if (var5) {
         this.mc.P().a(avs.newButtonHover);
      } else {
         this.mc.P().a(avs.backToGameButton);
      }

      bfl.l();
      bqs.c(770, 771, 1, 0);
      bfl.b(770, 771);
      avp.a(var1, var2, 0.0F, 0.0F, 5, var4, var7, var4);
      avp.a(var1 + 5, var2, 5.0F, 0.0F, var3 - 10, var4, var7, var4);
      avp.a(var1 + var3 - 5, var2, var7 - 5, 0.0F, 5, var4, var7, var4);
      bfl.k();
      net.badlion.clientcommon.util.W.bindHexColorRGBA(-15274);
      db.badlionFontRenderer.a(var1 + 12, var2 - 1, var6, 12.0F, net.badlion.clientcommon.util.h.a.TITLE);
   }

   public void ex() {
      if (this.J(this.ho)) {
         if (Mouse.getEventButton() == 0 && Mouse.getEventButtonState() && this.ho >= this.top && this.ho <= this.bottom) {
            int var1 = (this.width - this.ez()) / 2;
            int var2 = (this.width + this.ez()) / 2;
            int var3 = this.ho - this.top - this.hA + (int)this.hs - 4;
            int var4 = var3 / this.hk;
            if (var4 < this.er() && this.hn >= var1 && this.hn <= var2 && var4 >= 0 && var3 >= 0) {
               this.b(var4, false, this.hn, this.ho);
               this.ht = var4;
            } else if (this.hn >= var1 && this.hn <= var2 && var3 < 0) {
               this.l(this.hn - var1, this.ho - this.top + (int)this.hs - 4);
            }
         }

         if (!Mouse.isButtonDown(0) || !this.ey()) {
            this.hq = -1;
         } else if (this.hq == -1) {
            boolean var10 = true;
            if (this.ho >= this.top && this.ho <= this.bottom) {
               int var12 = (this.width - this.ez()) / 2;
               int var13 = (this.width + this.ez()) / 2;
               int var14 = this.ho - this.top - this.hA + (int)this.hs - 4;
               int var5 = var14 / this.hk;
               if (var5 < this.er() && this.hn >= var12 && this.hn <= var13 && var5 >= 0 && var14 >= 0) {
                  boolean var6 = var5 == this.ht && ave.J() - this.hu < 250L;
                  this.b(var5, var6, this.hn, this.ho);
                  this.ht = var5;
                  this.hu = ave.J();
               } else if (this.hn >= var12 && this.hn <= var13 && var14 < 0) {
                  this.l(this.hn - var12, this.ho - this.top + (int)this.hs - 4);
                  var10 = false;
               }

               int var15 = this.eA();
               int var7 = var15 + 6;
               if (this.hn >= var15 && this.hn <= var7) {
                  this.hr = -1.0F;
                  int var8 = this.ev();
                  if (var8 < 1) {
                     var8 = 1;
                  }

                  int var9 = (int)((float)((this.bottom - this.top) * (this.bottom - this.top)) / this.es());
                  var9 = ns.a(var9, 32, this.bottom - this.top - 8);
                  this.hr = this.hr / ((float)(this.bottom - this.top - var9) / var8);
               } else {
                  this.hr = 1.0F;
               }

               if (var10) {
                  this.hq = this.ho;
               } else {
                  this.hq = -2;
               }
            } else {
               this.hq = -2;
            }
         } else if (this.hq >= 0) {
            this.hs = this.hs - (this.ho - this.hq) * this.hr;
            this.hq = this.ho;
         }

         int var11 = Mouse.getEventDWheel();
         if (var11 != 0) {
            if (var11 > 0) {
               var11 = -1;
            } else if (var11 < 0) {
               var11 = 1;
            }

            this.hs = this.hs + var11 * this.hk / 2;
         }
      }
   }

   public void setEnabled(boolean var1) {
      this.enabled = var1;
   }

   public boolean ey() {
      return this.enabled;
   }

   public int ez() {
      return 220;
   }

   protected void f(int var1, int var2, int var3, int var4) {
      int var5 = this.er();
      bfx var6 = bfx.a();
      bfd var7 = var6.c();

      for (int var8 = 0; var8 < var5; var8++) {
         int var9 = var2 + var8 * (this.hk + this.hz) + this.hA;
         int var10 = this.hk - 4;
         if (var9 > this.bottom || var9 + var10 < this.top) {
            this.i(var8, var1, var9);
         }

         if (this.hw && this.I(var8)) {
            int var11 = this.left + (this.width / 2 - this.ez() / 2);
            int var12 = this.left + this.width / 2 + this.ez() / 2;
            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
            bfl.x();
            var7.a(7, bms.i);
            var7.b((double)var11, (double)(var9 + var10 + 2), 0.0).a(0.0, 1.0).b(128, 128, 128, 255).d();
            var7.b((double)var12, (double)(var9 + var10 + 2), 0.0).a(1.0, 1.0).b(128, 128, 128, 255).d();
            var7.b((double)var12, (double)(var9 - 2), 0.0).a(1.0, 0.0).b(128, 128, 128, 255).d();
            var7.b((double)var11, (double)(var9 - 2), 0.0).a(0.0, 0.0).b(128, 128, 128, 255).d();
            var7.b((double)(var11 + 1), (double)(var9 + var10 + 1), 0.0).a(0.0, 1.0).b(0, 0, 0, 255).d();
            var7.b((double)(var12 - 1), (double)(var9 + var10 + 1), 0.0).a(1.0, 1.0).b(0, 0, 0, 255).d();
            var7.b((double)(var12 - 1), (double)(var9 - 1), 0.0).a(1.0, 0.0).b(0, 0, 0, 255).d();
            var7.b((double)(var11 + 1), (double)(var9 - 1), 0.0).a(0.0, 0.0).b(0, 0, 0, 255).d();
            var6.b();
            bfl.w();
         }

         this.d(var8, var1, var9, var10, var3, var4);
      }
   }

   public void connect(String var1, int var2) {
      if (this.mc.f != null) {
         this.mc.f.H();
         this.mc.a(null);
         this.mc.a(null);
      }

      this.mc.a(new awz(this.mc.m, this.mc, var1, var2));
   }

   protected int eA() {
      return this.width / 2 + 124;
   }

   protected void g(int var1, int var2, int var3, int var4) {
      bfx var5 = bfx.a();
      bfd var6 = var5.c();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      float var7 = 32.0F;
      var6.a(7, bms.i);
      var6.b((double)this.left, (double)var2, 0.0).a(0.0, (double)(var2 / 32.0F)).b(64, 64, 64, var4).d();
      var6.b((double)(this.left + this.width), (double)var2, 0.0).a((double)(this.width / 32.0F), (double)(var2 / 32.0F)).b(64, 64, 64, var4).d();
      var6.b((double)(this.left + this.width), (double)var1, 0.0).a((double)(this.width / 32.0F), (double)(var1 / 32.0F)).b(64, 64, 64, var3).d();
      var6.b((double)this.left, (double)var1, 0.0).a(0.0, (double)(var1 / 32.0F)).b(64, 64, 64, var3).d();
      var5.b();
   }

   public void L(int var1) {
      this.left = var1;
      this.right = var1 + this.width;
   }

   public int eB() {
      return this.hk;
   }

   public int eC() {
      return this.hz;
   }
}
