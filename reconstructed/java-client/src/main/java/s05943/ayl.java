package mc;
import static mc.a.o;
import com.google.common.collect.Sets;
import java.util.Set;
import net.badlion.a.Ni;
import net.badlion.a.Vg;
import net.badlion.a.aCN;
import net.badlion.a.aOE;
import net.badlion.a.aPH;
import net.badlion.a.aaW;
import net.badlion.a.ais;
import net.badlion.a.aqI;
import net.badlion.a.arp;
import net.badlion.a.asE;
import net.badlion.a.aso;
import net.badlion.a.asv;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fd;
import net.badlion.a.fe;
import net.badlion.a.ff;
import net.badlion.a.gI;
import net.badlion.a.nW;
import net.badlion.a.nX;
import net.badlion.a.nz;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.r;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.v;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.bk;
import net.badlion.clientcommon.util.ck;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public abstract class ayl extends axu {
   protected static final jy a = new jy("textures/gui/container/inventory.png");
   protected int f = 176;
   protected int g = 166;
   public xi h;
   public int i;
   public int r;
   public yg u;
   private yg v;
   private boolean w;
   private zx x;
   private int y;
   private int z;
   private yg A;
   private long B;
   private zx C;
   private yg D;
   private long E;
   protected final Set<yg> s = Sets.newHashSet();
   protected boolean t;
   private int F;
   private int G;
   private boolean H;
   private int I;
   private long J;
   private yg K;
   private int L;
   private boolean M;
   private zx N;
   private float oldMouseX;
   private float oldMouseY;
   private avw searchBox;

   public ayl(xi var1) {
      this.h = var1;
      this.H = true;
   }

   @Override
   public void b() {
      super.b();
      this.j.h.bk = this.h;
      this.i = (this.l - this.f) / 2;
      this.r = (this.m - this.g) / 2;
      fd var1 = new fd();
      Wrapper.getInstance().getActiveModProfile().passEvent(var1);
      this.searchBox = new avw(42069, this.q, this.l / 2 - 60, this.m - 20, 120, 12);
      this.searchBox.a(asv.baP());
      this.searchBox.e(asv.baR());
   }

   @Override
   public void a(int var1, int var2, float var3) {
      if (!db.getInstance().fI().p(nX.class) || !asw.isOnSkyblock()) {
         aaW.c var4 = null;
         boolean var5 = false;
         if (this instanceof ayn || this instanceof ayp || this instanceof ayz || this instanceof ayv || this instanceof aza) {
            var4 = aaW.c.MISC_INVENTORY;
         } else if (this instanceof ays) {
            var4 = aaW.c.CRAFTING_TABLE;
         }

         if (var4 != null) {
            var5 = aaW.a(var4);
            if (var5) {
               var1 = Mouse.getX() * this.l / this.j.d;
               var2 = this.m - Mouse.getY() * this.m / this.j.e - 1;
            }
         }

         this.c();
         int var6 = this.i;
         int var7 = this.r;
         this.a(var3, var1, var2);
         bfl.C();
         avc.a();
         bfl.f();
         bfl.i();
         super.a(var1, var2, var3);
         aF.glPushMatrix();
         aF.glTranslatef(var6, var7, 0.0F);
         avc.c();
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         bfl.B();
         this.u = null;
         short var8 = 240;
         short var9 = 240;
         ais.bhk.fn(-1);
         if (!ais.bhk.aEZ()) {
            ais.bhk.a((net.badlion.a.Vk)null);
         }

         ais var10 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         boolean var11 = var10.partyFinderInfo.booleanValue();
         boolean var12 = var10.partyShowPlayers.booleanValue();
         bqs.a(bqs.r, var8 / 1.0F, var9 / 1.0F);
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);

         for (int var13 = 0; var13 < this.h.c.size(); var13++) {
            yg var14 = this.h.c.get(var13);
            asE.b(var14.f, var14.g, var14.d() != null ? var14.d().getBadlionItemStack() : null);
            aso.a(var14.f, var14.g, var14.d() != null ? var14.getBadlionSlot() : null);
            ais.bhk.b(var13, var10);
            net.badlion.clientcommon.mods.misc.skyblockaddons.mods.v.a(var14.f, var14.g, var14.d() != null ? var14.d().getBadlionItemStack() : null);
            ais.bii.a(var13, var14.f, var14.g, var14.d() != null ? var14.d().getBadlionItemStack() : null);
            asv.a(this.searchBox.b(), var14.d() != null ? var14.d().getBadlionItemStack() : null, var14.f, var14.g);
            aqI.a var15 = ais.bhP.gE(var13);
            if (var15 != null) {
               if (var11) {
                  if (var15.aXg()) {
                     gI.a((float)var14.f, (float)var14.g, 16.0F, 16.0F, new aCN(1610678016));
                  } else {
                     gI.a((float)var14.f, (float)var14.g, 16.0F, 16.0F, new aCN(1627324416));
                  }
               }

               if (var12 && var14.e()) {
                  var14.d().b = var15.aXh();
                  aPH.cVK = true;
               }
            }

            if (var14.d() == null || !var10.aCM().gL(var14.a) || !var14.d().getBadlionItemStack().aaY()) {
               this.a(var14);
            }

            aPH.cVK = false;
            ais.bhp.b(var14.d.f_().c(), var14.a, var14.f, var14.g, var14.e());
            xi var16 = this.j.h.bk;
            ais var17 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if (var17.aCD() && asw.isOnSkyblock()) {
               int var18 = var14.e + var16.getBadlionContainer().ZU();
               if (var17.aDA().contains(var18) && (var18 >= 9 || var16 instanceof xy && var18 >= 5)) {
                  bfl.f();
                  bfl.i();
                  bfl.c(1.0F, 1.0F, 1.0F, 0.5F);
                  bfl.l();
                  db.minecraft.UM().q(net.badlion.clientcommon.mods.misc.skyblockaddons.manager.r.blm);
                  db.iY.c(var14.f, var14.g, 0.0F, 0.0F, 16, 16, 16.0F, 16.0F);
                  bfl.e();
                  bfl.j();
               }
            }

            if (this.a(var14, var1, var2) && var14.b()) {
               this.u = var14;
               bfl.f();
               bfl.i();
               int var37 = var14.f;
               int var19 = var14.g;
               bfl.a(true, true, true, false);
               int var20 = this.u.e + var16.getBadlionContainer().ZU();
               ais.bhk.fn(var20);
               ais.bhk.a(var14.getBadlionSlot());
               boolean var21 = var17.aCD() && var17.aDA().contains(var20);
               boolean var22 = ais.bhk.aEZ() && var17.aCF();
               if (this.u != null && (var21 || var22) && asw.isOnSkyblock() && (var20 >= 9 || var16 instanceof xy && var20 >= 5)) {
                  int var23 = 2147439957;
                  if (!var21) {
                     boolean var24 = ais.bhk.aFa() != -1;
                     boolean var25 = ais.bhk.a(var20, var17) != null;
                     var23 = var24 && !var25 && this.u.e() && ais.bhk.aFa() != var20 ? 884861781 : (var25 ? 2147439957 : -2130706433);
                  }

                  this.a(var37, var19, var37 + 16, var19 + 16, var23, var23);
               } else {
                  this.a(var37, var19, var37 + 16, var19 + 16, -2130706433, -2130706433);
               }

               db.jK.bA(this.u.e);
               bfl.a(true, true, true, true);
               bfl.e();
               bfl.j();
               net.badlion.a.fn var40 = new net.badlion.a.fn(var14.e, var1, var2, var14.d() == null ? aOE.cUp : var14.d().getBadlionItemStack());
               Wrapper.getInstance().getActiveModProfile().passEvent(var40);
            }

            this.oldMouseX = var1;
            this.oldMouseY = var2;
         }

         avc.a();
         this.b(var1, var2);
         avc.c();
         wm var26 = this.j.h.bi;
         zx var27 = this.x == null ? var26.p() : this.x;
         if (var27 != null) {
            byte var28 = 8;
            int var31 = this.x == null ? 8 : 16;
            String var34 = null;
            if (this.x != null && this.w) {
               var27 = var27.k();
               var27.b = ns.f(var27.b / 2.0F);
            } else if (this.t && this.s.size() > 1) {
               var27 = var27.k();
               var27.b = this.I;
               if (var27.b == 0) {
                  var34 = "" + o + "0";
               }
            }

            this.a(var27, var1 - var6 - var28, var2 - var7 - var31, var34);
         }

         if (this.C != null) {
            float var29 = (float)(ave.J() - this.B) / 100.0F;
            if (var29 >= 1.0F) {
               var29 = 1.0F;
               this.C = null;
            }

            int var32 = this.A.f - this.y;
            int var35 = this.A.g - this.z;
            int var38 = this.y + (int)(var32 * var29);
            int var39 = this.z + (int)(var35 * var29);
            this.a(this.C, var38, var39, (String)null);
         }

         Wrapper.getInstance().getActiveModProfile().passEvent(new ff());
         aF.glPopMatrix();
         Wrapper.getInstance().getActiveModProfile().passEvent(new fe());
         boolean var30 = aaW.aUy != null && aaW.e(aaW.aUy);
         aaW.c var33 = aaW.aUy;
         if (var30) {
            aaW.eG(true);
         }

         avc.a();
         db.jo.a(Ni.b.CONTAINER);
         db.jn.b(bk.b.CONTAINER);
         if (var30) {
            aaW.a(var33);
         }

         this.searchBox.g();
         db.iW.adZ();
         if (var26.p() == null && this.u != null && this.u.e()) {
            zx var36 = this.u.d();
            this.a(var36, var1, var2);
         }

         bfl.e();
         bfl.j();
         avc.b();
         ais.bhc.aEl();
         aaW.eG(var5);
      }
   }

   private void a(zx var1, int var2, int var3, String var4) {
      bfl.b(0.0F, 0.0F, 32.0F);
      this.e = 200.0F;
      this.k.a = 200.0F;
      this.k.b(var1, var2, var3);
      this.k.a(this.q, var1, var2, var3 - (this.x == null ? 0 : 8), var4);
      this.e = 0.0F;
      this.k.a = 0.0F;
   }

   protected void b(int var1, int var2) {
   }

   protected abstract void a(float var1, int var2, int var3);

   private void a(yg var1) {
      int var2 = var1.f;
      int var3 = var1.g;
      zx var4 = var1.d();
      boolean var5 = false;
      boolean var6 = var1 == this.v && this.x != null && !this.w;
      zx var7 = this.j.h.bi.p();
      String var8 = null;
      if (var1 == this.v && this.x != null && this.w && var4 != null) {
         var4 = var4.k();
         var4.b /= 2;
      } else if (this.t && this.s.contains(var1) && var7 != null) {
         if (this.s.size() == 1) {
            return;
         }

         if (xi.a(var1, var7, true) && this.h.b(var1)) {
            var4 = var7.k();
            var5 = true;
            xi.a(this.s, this.F, var4, var1.d() == null ? 0 : var1.d().b);
            if (var4.b > var4.c()) {
               var8 = o + "" + var4.c();
               var4.b = var4.c();
            }

            if (var4.b > var1.b(var4)) {
               var8 = o + "" + var1.b(var4);
               var4.b = var1.b(var4);
            }
         } else {
            this.s.remove(var1);
            this.a();
         }
      }

      this.e = 100.0F;
      this.k.a = 100.0F;
      if (var4 == null) {
         String var9 = var1.c();
         if (var9 != null) {
            bmi var10 = this.j.T().a(var9);
            bfl.f();
            this.j.P().a(bmh.g);
            this.a(var2, var3, var10, 16, 16);
            bfl.e();
            var6 = true;
         }
      }

      if (!var6) {
         if (var5) {
            a(var2, var3, var2 + 16, var3 + 16, -2130706433);
         }

         bfl.j();
         this.k.b(var4, var2, var3);
         ais.bhj.a(var1.d.f_().c(), var2, var3, var1.e, var4 == null ? null : var4.getBadlionItemStack());
         this.k.a(this.q, var4, var2, var3, var8);
      }

      this.k.a = 0.0F;
      this.e = 0.0F;
   }

   private void a() {
      zx var1 = this.j.h.bi.p();
      if (var1 != null && this.t) {
         this.I = var1.b;

         for (yg var3 : this.s) {
            zx var4 = var1.k();
            int var5 = var3.d() == null ? 0 : var3.d().b;
            xi.a(this.s, this.F, var4, var5);
            if (var4.b > var4.c()) {
               var4.b = var4.c();
            }

            if (var4.b > var3.b(var4)) {
               var4.b = var3.b(var4);
            }

            this.I = this.I - (var4.b - var5);
         }
      }
   }

   public yg c(int var1, int var2) {
      for (int var3 = 0; var3 < this.h.c.size(); var3++) {
         yg var4 = this.h.c.get(var3);
         if (this.a(var4, var1, var2)) {
            return var4;
         }
      }

      return null;
   }

   @Override
   protected void a(int var1, int var2, int var3) {
      super.a(var1, var2, var3);
      if (!db.getInstance().fI().p(nX.class) || !asw.isOnSkyblock()) {
         boolean var4 = var3 == this.j.t.aj.i() + 100;
         yg var5 = this.c(var1, var2);
         long var6 = ave.J();
         this.M = this.K == var5 && var6 - this.J < 250L && this.L == var3;
         this.H = false;
         if (var3 == 0 || var3 == 1 || var4) {
            int var8 = this.i;
            int var9 = this.r;
            boolean var10 = var1 < var8 || var2 < var9 || var1 >= var8 + this.f || var2 >= var9 + this.g;
            int var11 = -1;
            if (var5 != null) {
               var11 = var5.e;
            }

            if (var10) {
               var11 = -999;
            }

            if (this.j.t.A && var10 && this.j.h.bi.p() == null) {
               this.j.a((axu)null);
               return;
            }

            if (var11 != -1) {
               if (this.j.t.A) {
                  if (var5 != null && var5.e()) {
                     this.v = var5;
                     this.x = null;
                     this.w = var3 == 1;
                  } else {
                     this.v = null;
                  }
               } else if (!this.t) {
                  if (this.j.h.bi.p() == null) {
                     if (var3 == this.j.t.aj.i() + 100) {
                        this.a(var5, var11, var3, 3);
                     } else {
                        boolean var12 = var11 != -999 && (Keyboard.isKeyDown(42) || Keyboard.isKeyDown(54));
                        byte var13 = 0;
                        if (var12) {
                           this.N = var5 != null && var5.e() ? var5.d() : null;
                           var13 = 1;
                        } else if (var11 == -999) {
                           var13 = 4;
                        }

                        if (var13 == 0 && var3 == 0 && arp.c(var5.getBadlionSlot())) {
                           this.a(var5, var11, var3, 3);
                        } else {
                           this.a(var5, var11, var3, var13);
                        }
                     }

                     this.H = true;
                  } else {
                     this.t = true;
                     this.G = var3;
                     this.s.clear();
                     if (var3 == 0) {
                        this.F = 0;
                     } else if (var3 == 1) {
                        this.F = 1;
                     } else if (var3 == this.j.t.aj.i() + 100) {
                        this.F = 2;
                     }
                  }
               }
            }
         }

         this.K = var5;
         this.J = var6;
         this.L = var3;
         this.b(var3 - 100);
         this.searchBox.a(var1, var2, var3);
         if (this.searchBox.r()) {
            Keyboard.enableRepeatEvents(this.searchBox.m());
         }
      }
   }

   @Override
   protected void a(int var1, int var2, int var3, long var4) {
      yg var6 = this.c(var1, var2);
      zx var7 = this.j.h.bi.p();
      if (this.v != null && this.j.t.A) {
         if (var3 == 0 || var3 == 1) {
            if (this.x == null) {
               if (var6 != this.v && this.v.d() != null) {
                  this.x = this.v.d().k();
               }
            } else if (this.x.b > 1 && var6 != null && xi.a(var6, this.x, false)) {
               long var8 = ave.J();
               if (this.D == var6) {
                  if (var8 - this.E > 500L) {
                     this.a(this.v, this.v.e, 0, 0);
                     this.a(var6, var6.e, 1, 0);
                     this.a(this.v, this.v.e, 0, 0);
                     this.E = var8 + 750L;
                     this.x.b--;
                  }
               } else {
                  this.D = var6;
                  this.E = var8;
               }
            }
         }
      } else if (this.t && var6 != null && var7 != null && var7.b > this.s.size() && xi.a(var6, var7, true) && var6.a(var7) && this.h.b(var6)) {
         this.s.add(var6);
         this.a();
      }
   }

   @Override
   protected void b(int var1, int var2, int var3) {
      yg var4 = this.c(var1, var2);
      int var5 = this.i;
      int var6 = this.r;
      boolean var7 = var1 < var5 || var2 < var6 || var1 >= var5 + this.f || var2 >= var6 + this.g;
      int var8 = -1;
      if (var4 != null) {
         var8 = var4.e;
      }

      if (var7) {
         var8 = -999;
      }

      if (this.M && var4 != null && var3 == 0 && this.h.a((zx)null, var4)) {
         if (r()) {
            if (var4 != null && var4.d != null && this.N != null) {
               for (yg var14 : this.h.c) {
                  if (var14 != null && var14.a(this.j.h) && var14.e() && var14.d == var4.d && xi.a(var14, this.N, true)) {
                     this.a(var14, var14.e, var3, 1);
                  }
               }
            }
         } else {
            this.a(var4, var8, var3, 6);
         }

         this.M = false;
         this.J = 0L;
      } else {
         if (this.t && this.G != var3) {
            this.t = false;
            this.s.clear();
            this.H = true;
            return;
         }

         if (this.H) {
            this.H = false;
            return;
         }

         if (this.v != null && this.j.t.A) {
            if (var3 == 0 || var3 == 1) {
               if (this.x == null && var4 != this.v) {
                  this.x = this.v.d();
               }

               boolean var12 = xi.a(var4, this.x, false);
               if (var8 != -1 && this.x != null && var12) {
                  this.a(this.v, this.v.e, var3, 0);
                  this.a(var4, var8, 0, 0);
                  if (this.j.h.bi.p() != null) {
                     this.a(this.v, this.v.e, var3, 0);
                     this.y = var1 - var5;
                     this.z = var2 - var6;
                     this.A = this.v;
                     this.C = this.x;
                     this.B = ave.J();
                  } else {
                     this.C = null;
                  }
               } else if (this.x != null) {
                  this.y = var1 - var5;
                  this.z = var2 - var6;
                  this.A = this.v;
                  this.C = this.x;
                  this.B = ave.J();
               }

               this.x = null;
               this.v = null;
            }
         } else if (this.t && !this.s.isEmpty()) {
            this.a((yg)null, -999, xi.d(0, this.F), 5);

            for (yg var10 : this.s) {
               this.a(var10, var10.e, xi.d(1, this.F), 5);
            }

            this.a((yg)null, -999, xi.d(2, this.F), 5);
         } else if (this.j.h.bi.p() != null) {
            if (var3 == this.j.t.aj.i() + 100) {
               this.a(var4, var8, var3, 3);
            } else {
               boolean var9 = var8 != -999 && (Keyboard.isKeyDown(42) || Keyboard.isKeyDown(54));
               if (var9) {
                  this.N = var4 != null && var4.e() ? var4.d() : null;
               }

               this.a(var4, var8, var3, var9 ? 1 : 0);
            }
         }
      }

      if (this.j.h.bi.p() == null) {
         this.J = 0L;
      }

      this.t = false;
   }

   private boolean a(yg var1, int var2, int var3) {
      return this.c(var1.f, var1.g, 16, 16, var2, var3);
   }

   protected boolean c(int var1, int var2, int var3, int var4, int var5, int var6) {
      int var7 = this.i;
      int var8 = this.r;
      var5 -= var7;
      var6 -= var8;
      return var5 >= var1 - 1 && var5 < var1 + var3 + 1 && var6 >= var2 - 1 && var6 < var2 + var4 + 1;
   }

   protected void a(yg var1, int var2, int var3, int var4) {
      zx var5 = this.j.h.bi.p();
      if (!ais.bhi.a(var5 == null ? null : var5.getBadlionItemStack(), this.i, this.r, this.oldMouseX, this.oldMouseY, this.f, this.g)) {
         if (var1 != null) {
            var2 = var1.e;
            r var6 = ais.bhk;
            ais var7 = db.getInstance().getActiveModProfile().getSkyblockAddons();
            if (var6.aEZ() && var7.aCF()) {
               var6.a(var7);
               return;
            }
         }

         this.j.c.a(this.h.d, var2, var3, var4, this.j.h);
      }
   }

   @Override
   protected void a(char var1, int var2) {
      if (!db.getInstance().fI().p(nX.class) || !asw.isOnSkyblock()) {
         nW var3 = db.getInstance().fI().r(nW.class);
         nz var4 = db.getInstance().fI().r(nz.class);
         if (var4 == null || !var4.rr()) {
            if (var3 == null || !var3.rr()) {
               if (!this.searchBox.a(var1, var2)) {
                  if (var2 != 1 && var2 != this.j.t.af.i()) {
                     if (asw.isOnSkyblock()) {
                        ais var5 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
                        if (var5.isEnabled()) {
                           ais.biu.gv(var2);
                        }

                        if (var5.aCD() && var2 != 1 && var2 != this.j.t.ae.i()) {
                           int var6 = ais.bhk.aFb();
                           if (this.j.h.bi.p() == null && this.u != null) {
                              for (int var7 = 0; var7 < 9; var7++) {
                                 if (var2 == this.j.t.aw[var7].i()) {
                                    var6 = var7 + 36;
                                 }
                              }
                           }

                           if (var6 >= 9 || this.j.h.bk instanceof xy && var6 >= 5) {
                              boolean var9 = var5.aCG().aa(var2);
                              if (var5.aDA().contains(var6)) {
                                 if (!var9) {
                                    db.minecraft.a(ck.BASS, 0.5F);
                                    return;
                                 }

                                 db.minecraft.a(ck.XP_ORB, 1.0F);
                                 var5.aDA().remove(var6);
                                 db.getInstance().getWrapper().getModProfileManager().aoe();
                              } else if (var9) {
                                 db.minecraft.a(ck.XP_ORB, 0.1F);
                                 var5.aDA().add(var6);
                                 db.getInstance().getWrapper().getModProfileManager().aoe();
                              }
                           }
                        }

                        if (this.j.t.ah.i() == var2 && var5.aCC()) {
                           Vg var8 = aOE.cUp;
                           if (this.u != null && this.u.e()) {
                              var8 = this.u.d().getBadlionItemStack();
                           }

                           if (ais.bhi.F(var8)) {
                              return;
                           }
                        }
                     }

                     this.b(var2);
                     if (this.u != null && this.u.e()) {
                        if (var2 == this.j.t.aj.i()) {
                           this.a(this.u, this.u.e, 0, 3);
                        } else if (var2 == this.j.t.ah.i()) {
                           this.a(this.u, this.u.e, q() ? 1 : 0, 4);
                        }
                     }
                  } else {
                     this.j.h.n();
                  }
               }
            }
         }
      }
   }

   protected boolean b(int var1) {
      if (!ais.bia.aVP()) {
         return false;
      } else {
         if (this.j.h.bi.p() == null && this.u != null) {
            for (int var2 = 0; var2 < 9; var2++) {
               if (var1 == this.j.t.aw[var2].i()) {
                  if (asw.isOnSkyblock() && !(this instanceof ayu)) {
                     ais var3 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
                     if (var3.aCD() && var3.aDA().contains(var2 + 36)) {
                        db.minecraft.a(ck.BASS, 0.5F);
                        return false;
                     }
                  }

                  this.a(this.u, this.u.e, var2, 2);
                  db.jK.bz(0);
                  return true;
               }
            }
         }

         return false;
      }
   }

   @Override
   public void m() {
      if (this.j.h != null) {
         this.h.b(this.j.h);
      }

      net.badlion.a.fb var1 = new net.badlion.a.fb();
      Wrapper.getInstance().getActiveModProfile().passEvent(var1);
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public void e() {
      super.e();
      if (!this.j.h.ai() || this.j.h.I) {
         this.j.h.n();
      }
   }

   @Override
   public void setHoveredSlot(int var1) {
      this.u = this.h.a(var1);
   }
}
