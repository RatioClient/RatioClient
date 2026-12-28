package mc;

import mc.cj.a;
import com.google.common.base.Predicate;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import net.badlion.a.UP;
import net.badlion.a.UQ;
import net.badlion.a.Yc;
import net.badlion.a.aQG;
import net.badlion.a.aQt;
import net.badlion.a.abS;
import net.badlion.a.ana;
import net.badlion.a.cX;
import net.badlion.a.cz;
import net.badlion.a.db;
import net.badlion.a.fo;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.hooks.d;
import net.badlion.clientcommon.hooks.m;
import net.badlion.clientcommon.util.ch;
import net.minecraft.server.MinecraftServer;

public abstract class adm implements adq {
   private int a = 63;
   protected boolean e;
   public final List<pk> f = Lists.newArrayList();
   protected final Set<pk> unloadedEntityList = Sets.newIdentityHashSet();
   public final List<akw> h = Lists.newArrayList();
   public final List<akw> i = Lists.newArrayList();
   private final List<akw> b = Lists.newArrayList();
   private final List<akw> c = Lists.newArrayList();
   public final List<wn> j = Lists.newArrayList();
   public final List<pk> k = Lists.newArrayList();
   protected final nm<pk> l = new nm();
   private long d = 16777215L;
   private int I;
   protected int m = new Random().nextInt();
   protected final int n = 1013904223;
   protected float o;
   protected float p;
   protected float q;
   protected float r;
   private int J;
   public final Random s = new Random();
   public final anm t;
   protected List<ado> u = Lists.newArrayList();
   protected amv v;
   protected final atp w;
   protected ato x;
   protected boolean y;
   protected aua z;
   protected th A;
   public final nt B;
   private final Calendar K = Calendar.getInstance();
   protected auo C = new auo();
   public final boolean D;
   protected Set<adg> E = Sets.newHashSet();
   private int L;
   protected boolean F;
   protected boolean G;
   private boolean M;
   private final ams N;
   int[] H;
   private Yc badlionWorld;
   public final cz lightingExecutor = new cz();
   private final Map<UUID, wn> playersById = new HashMap<>();
   private final a mutablePos = new a();
   private final aui materialAccelerationVec = new aui(0.0, 0.0, 0.0);
   private final aui skyColorVec = new aui(0.0, 0.0, 0.0);
   private final ch sizeTrackingList = new ch();
   private final aug mutableBox = new aug(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);

   protected adm(atp var1, ato var2, anm var3, nt var4, boolean var5) {
      this.L = this.s.nextInt(12000);
      this.F = true;
      this.G = true;
      this.H = new int[32768];
      this.w = var1;
      this.B = var4;
      this.x = var2;
      this.t = var3;
      this.D = var5;
      this.N = var3.r();
   }

   public adm b() {
      return this;
   }

   public ady b(cj var1) {
      if (this.e(var1)) {
         amy var2 = this.f(var1);

         try {
            return var2.a(var1, this.t.m());
         } catch (Throwable var6) {
            b var4 = McNames.profStart(var6, "Getting biome");
            c var5 = var4.a("Coordinates of biome request");
            var5.a("Location", new adm$1(this, var1));
            throw new e(var4);
         }
      } else {
         return this.t.m().a(var1, ady.q);
      }
   }

   public aec v() {
      return this.t.m();
   }

   protected abstract amv k();

   public void a(adp var1) {
      this.x.d(true);
   }

   public void g() {
      this.B(new cj(8, 64, 8));
   }

   public afh c(cj var1) {
      cj var2 = new cj(var1.n(), this.F(), var1.p());

      while (!this.d(var2.a())) {
         var2 = var2.a();
      }

      return this.p(var2).c();
   }

   private boolean a(cj var1) {
      return isValid(var1.n(), var1.o(), var1.p());
   }

   private static boolean isValid(int var0, int var1, int var2) {
      return var0 >= -30000000 && var2 >= -30000000 && var0 < 30000000 && var2 < 30000000 && var1 >= 0 && var1 < 256;
   }

   public boolean d(cj var1) {
      return this.p(var1).c().t() == arm.a;
   }

   public boolean isBlockLoaded(int var1, int var2, int var3) {
      return this.isBlockLoaded(var1, var2, var3, true);
   }

   public boolean e(cj var1) {
      return this.a(var1, true);
   }

   public boolean isBlockLoaded(int var1, int var2, int var3, boolean var4) {
      return isValid(var1, var2, var3) && this.a(var1 >> 4, var3 >> 4, var4);
   }

   public boolean a(cj var1, boolean var2) {
      return this.isBlockLoaded(var1.n(), var1.o(), var1.p(), var2);
   }

   public boolean a(cj var1, int var2) {
      return this.a(var1, var2, true);
   }

   public boolean a(cj var1, int var2, boolean var3) {
      return this.a(var1.n() - var2, var1.o() - var2, var1.p() - var2, var1.n() + var2, var1.o() + var2, var1.p() + var2, var3);
   }

   public boolean a(cj var1, cj var2) {
      return this.a(var1, var2, true);
   }

   public boolean a(cj var1, cj var2, boolean var3) {
      return this.a(var1.n(), var1.o(), var1.p(), var2.n(), var2.o(), var2.p(), var3);
   }

   public boolean a(aqe var1) {
      return this.b(var1, true);
   }

   public boolean b(aqe var1, boolean var2) {
      return this.a(var1.a, var1.b, var1.c, var1.d, var1.e, var1.f, var2);
   }

   public boolean a(int var1, int var2, int var3, int var4, int var5, int var6, boolean var7) {
      if (var5 >= 0 && var2 < 256) {
         var1 >>= 4;
         var3 >>= 4;
         var4 >>= 4;
         var6 >>= 4;

         for (int var8 = var1; var8 <= var4; var8++) {
            for (int var9 = var3; var9 <= var6; var9++) {
               if (!this.a(var8, var9, var7)) {
                  return false;
               }
            }
         }

         return true;
      } else {
         return false;
      }
   }

   protected boolean a(int var1, int var2, boolean var3) {
      return this.v.a(var1, var2) && (var3 || !this.v.d(var1, var2).f());
   }

   public amy f(cj var1) {
      return this.a(var1.n() >> 4, var1.p() >> 4);
   }

   public amy a(int var1, int var2) {
      return this.v.d(var1, var2);
   }

   public boolean a(cj var1, alz var2, int var3) {
      if (!this.a(var1)) {
         return false;
      } else if (!this.D && this.x.u() == adr.g) {
         return false;
      } else {
         amy var4 = this.f(var1);
         afh var5 = var2.c();
         alz var6 = var4.a(var1, var2);
         if (var6 == null) {
            return false;
         } else {
            afh var7 = var6.c();
            if (var5.p() != var7.p() || var5.r() != var7.r()) {
               this.B.a("checkLight");
               this.x(var1);
               this.B.b();
            }

            if ((var3 & 2) != 0 && (!this.D || (var3 & 4) == 0) && var4.i()) {
               this.h(var1);
            }

            if (!this.D && (var3 & 1) != 0) {
               this.b(var1, var6.c());
               if (var5.O()) {
                  this.e(var1, var5);
               }
            }

            return true;
         }
      }
   }

   public boolean g(cj var1) {
      return this.a(var1, afi.a.Q(), 3);
   }

   public boolean b(cj var1, boolean var2) {
      alz var3 = this.p(var1);
      afh var4 = var3.c();
      if (var4.t() == arm.a) {
         return false;
      } else {
         this.b(2001, var1, afh.f(var3));
         if (var2) {
            var4.b(this, var1, var3, 0);
         }

         return this.a(var1, afi.a.Q(), 3);
      }
   }

   public boolean a(cj var1, alz var2) {
      return this.a(var1, var2, 3);
   }

   public void h(cj var1) {
      net.badlion.clientcommon.hooks.d.aoA = true;

      for (int var2 = 0; var2 < this.u.size(); var2++) {
         this.u.get(var2).a(var1);
      }
   }

   public void b(cj var1, afh var2) {
      if (this.x.u() != adr.g) {
         this.c(var1, var2);
      }
   }

   public void a(int var1, int var2, int var3, int var4) {
      if (var3 > var4) {
         int var5 = var4;
         var4 = var3;
         var3 = var5;
      }

      if (!this.t.o()) {
         a var7 = this.mutablePos;

         for (int var6 = var3; var6 <= var4; var6++) {
            this.c(ads.a, var7.c(var1, var6, var2));
         }
      }

      this.b(var1, var3, var2, var1, var4, var2);
   }

   public void b(cj var1, cj var2) {
      this.b(var1.n(), var1.o(), var1.p(), var2.n(), var2.o(), var2.p());
   }

   public void b(int var1, int var2, int var3, int var4, int var5, int var6) {
      for (int var7 = 0; var7 < this.u.size(); var7++) {
         this.u.get(var7).a(var1, var2, var3, var4, var5, var6);
      }
   }

   public void c(cj var1, afh var2) {
      this.d(var1.e(), var2);
      this.d(var1.f(), var2);
      this.d(var1.b(), var2);
      this.d(var1.a(), var2);
      this.d(var1.c(), var2);
      this.d(var1.d(), var2);
   }

   public void a(cj var1, afh var2, cq var3) {
      if (var3 != cq.e) {
         this.d(var1.e(), var2);
      }

      if (var3 != cq.f) {
         this.d(var1.f(), var2);
      }

      if (var3 != cq.a) {
         this.d(var1.b(), var2);
      }

      if (var3 != cq.b) {
         this.d(var1.a(), var2);
      }

      if (var3 != cq.c) {
         this.d(var1.c(), var2);
      }

      if (var3 != cq.d) {
         this.d(var1.d(), var2);
      }
   }

   public void d(cj var1, afh var2) {
      if (!this.D) {
         alz var3 = this.p(var1);

         try {
            var3.c().a(this, var1, var3, var2);
         } catch (Throwable var7) {
            b var5 = McNames.profStart(var7, "Exception while updating neighbours");
            c var6 = var5.a("Block being updated");
            var6.a("Source block type", new adm$2(this, var2));
            McNames.pos3(var6, var1, var3);
            throw new e(var5);
         }
      }
   }

   public boolean a(cj var1, afh var2) {
      return false;
   }

   public boolean canSeeSky(int var1, int var2, int var3) {
      return this.a(var1 >> 4, var3 >> 4).canSeeSky(var1, var2, var3);
   }

   public boolean i(cj var1) {
      return this.f(var1).d(var1);
   }

   public boolean j(cj var1) {
      if (var1.o() >= this.F()) {
         return this.i(var1);
      } else {
         cj var2 = new cj(var1.n(), this.F(), var1.p());
         if (!this.i(var2)) {
            return false;
         } else {
            for (cj var4 = var2.b(); var4.o() > var1.o(); var4 = var4.b()) {
               afh var3 = this.p(var4).c();
               if (var3.p() > 0 && !var3.t().d()) {
                  return false;
               }
            }

            return true;
         }
      }
   }

   public int getLight(int var1, int var2, int var3) {
      if (var2 < 0) {
         return 0;
      } else {
         var2 = Math.min(var2, 255);
         return this.a(var1 >> 4, var3 >> 4).getLightSubtracted(var1, var2, var3, 0);
      }
   }

   public int k(cj var1) {
      return this.getLight(var1.n(), var1.o(), var1.p());
   }

   public int getLightFromNeighbors(int var1, int var2, int var3) {
      return this.getLight(var1, var2, var3, true);
   }

   public int l(cj var1) {
      return this.c(var1, true);
   }

   public int getLight(int var1, int var2, int var3, boolean var4) {
      if (var1 < -30000000 || var3 < -30000000 || var1 >= 30000000 || var3 >= 30000000) {
         return 15;
      } else if (var4 && this.getBlockState(var1, var2, var3).c().s()) {
         int var11 = this.getLight(var1, var2 + 1, var3, false);
         int var6 = this.getLight(var1 + 1, var2, var3, false);
         int var7 = this.getLight(var1 - 1, var2, var3, false);
         int var8 = this.getLight(var1, var2, var3 + 1, false);
         int var9 = this.getLight(var1, var2, var3 - 1, false);
         var11 = Math.max(var11, var6);
         var11 = Math.max(var11, var7);
         var11 = Math.max(var11, var8);
         return Math.max(var11, var9);
      } else if (var2 < 0) {
         return 0;
      } else {
         var2 = Math.min(var2, 255);
         amy var5 = this.a(var1 >> 4, var3 >> 4);
         return var5.getLightSubtracted(var1, var2, var3, this.I);
      }
   }

   public int c(cj var1, boolean var2) {
      return this.getLight(var1.n(), var1.o(), var1.p(), var2);
   }

   public cj m(cj var1) {
      int var2;
      if (var1.n() >= -30000000 && var1.p() >= -30000000 && var1.n() < 30000000 && var1.p() < 30000000) {
         if (this.a(var1.n() >> 4, var1.p() >> 4, true)) {
            var2 = this.a(var1.n() >> 4, var1.p() >> 4).b(var1.n() & 15, var1.p() & 15);
         } else {
            var2 = 0;
         }
      } else {
         var2 = this.F() + 1;
      }

      return new cj(var1.n(), var2, var1.p());
   }

   public int b(int var1, int var2) {
      if (var1 >= -30000000 && var2 >= -30000000 && var1 < 30000000 && var2 < 30000000) {
         if (!this.a(var1 >> 4, var2 >> 4, true)) {
            return 0;
         } else {
            amy var3 = this.a(var1 >> 4, var2 >> 4);
            return var3.v();
         }
      } else {
         return this.F() + 1;
      }
   }

   public int getLightFromNeighborsFor(ads var1, int var2, int var3, int var4) {
      if (this.t.o() && var1 == ads.a) {
         return 0;
      } else {
         var3 = Math.max(var3, 0);
         if (!isValid(var2, var3, var4)) {
            return var1.c;
         } else if (!this.isBlockLoaded(var2, var3, var4)) {
            return var1.c;
         } else if (this.getBlockState(var2, var3, var4).c().s()) {
            int var11 = this.getLightFor(var1, var2, var3 + 1, var4);
            int var6 = this.getLightFor(var1, var2 + 1, var3, var4);
            int var7 = this.getLightFor(var1, var2 - 1, var3, var4);
            int var8 = this.getLightFor(var1, var2, var3, var4 + 1);
            int var9 = this.getLightFor(var1, var2, var3, var4 - 1);
            var11 = Math.max(var11, var6);
            var11 = Math.max(var11, var7);
            var11 = Math.max(var11, var8);
            return Math.max(var11, var9);
         } else {
            amy var5 = this.a(var2 >> 4, var4 >> 4);
            return var5.getLightFor(var1, var2, var3, var4);
         }
      }
   }

   public int a(ads var1, cj var2) {
      return this.getLightFromNeighborsFor(var1, var2.n(), var2.o(), var2.p());
   }

   public int getLightFor(ads var1, int var2, int var3, int var4) {
      var3 = Math.max(var3, 0);
      if (!isValid(var2, var3, var4)) {
         return var1.c;
      } else {
         amy var5 = this.a(var2 >> 4, var4 >> 4);
         return var5.f() ? var1.c : var5.getLightFor(var1, var2, var3, var4);
      }
   }

   public int b(ads var1, cj var2) {
      return this.getLightFor(var1, var2.n(), var2.o(), var2.p());
   }

   public void setLightFor(ads var1, int var2, int var3, int var4, int var5) {
      if (isValid(var2, var3, var4)) {
         amy var6 = this.a(var2 >> 4, var4 >> 4);
         if (!var6.f()) {
            var6.setLightFor(var1, var2, var3, var4, var5);
            this.n(new cj(var2, var3, var4));
         }
      }
   }

   public void a(ads var1, cj var2, int var3) {
      if (this.a(var2) && this.e(var2)) {
         amy var4 = this.f(var2);
         var4.a(var1, var2, var3);
         this.n(var2);
      }
   }

   public void n(cj var1) {
      for (int var2 = 0; var2 < this.u.size(); var2++) {
         this.u.get(var2).b(var1);
      }
   }

   public int getCombinedLight(int var1, int var2, int var3, int var4) {
      int var5 = this.getLightFromNeighborsFor(ads.a, var1, var2, var3);
      int var6 = this.getLightFromNeighborsFor(ads.b, var1, var2, var3);
      if (var6 < var4) {
         var6 = var4;
      }

      return var5 << 20 | var6 << 4;
   }

   public int b(cj var1, int var2) {
      return this.getCombinedLight(var1.n(), var1.o(), var1.p(), var2);
   }

   public float getLightBrightness(int var1, int var2, int var3) {
      return this.t.p()[this.getLightFromNeighbors(var1, var2, var3)];
   }

   public float o(cj var1) {
      return this.getLightBrightness(var1.n(), var1.o(), var1.p());
   }

   public alz getBlockState(int var1, int var2, int var3) {
      if (!isValid(var1, var2, var3)) {
         return afi.a.Q();
      } else {
         amy var4 = this.a(var1 >> 4, var3 >> 4);
         return var4.getBlockState(var1, var2, var3);
      }
   }

   public alz p(cj var1) {
      return this.getBlockState(var1.n(), var1.o(), var1.p());
   }

   public boolean w() {
      return this.I < 4;
   }

   public auh a(aui var1, aui var2) {
      return this.a(var1, var2, false, false, false);
   }

   public auh a(aui var1, aui var2, boolean var3) {
      return this.a(var1, var2, var3, false, false);
   }

   public auh a(aui var1, aui var2, boolean var3, boolean var4, boolean var5) {
      return this.rayTraceBlocks(var1, var2, var3, var4, var5, 200);
   }

   public auh rayTraceBlocks(aui var1, aui var2, boolean var3, boolean var4, boolean var5, int var6) {
      if (Double.isNaN(var1.a) || Double.isNaN(var1.b) || Double.isNaN(var1.c)) {
         return null;
      } else if (!Double.isNaN(var2.a) && !Double.isNaN(var2.b) && !Double.isNaN(var2.c)) {
         int var7 = ns.c(var2.a);
         int var8 = ns.c(var2.b);
         int var9 = ns.c(var2.c);
         int var10 = ns.c(var1.a);
         int var11 = ns.c(var1.b);
         int var12 = ns.c(var1.c);
         a var13 = this.mutablePos.c(var10, var11, var12);
         alz var14 = this.p(var13);
         afh var15 = var14.c();
         if ((!var4 || var15.a(this, var13, var14) != null) && var15.a(var14, var3)) {
            auh var16 = var15.a(this, new cj(var13), var1, var2);
            if (var16 != null) {
               return var16;
            }
         }

         auh var44 = null;
         int var17 = var6;

         while (var17-- >= 0) {
            if (Double.isNaN(var1.a) || Double.isNaN(var1.b) || Double.isNaN(var1.c)) {
               return null;
            }

            if (var10 == var7 && var11 == var8 && var12 == var9) {
               return var5 ? var44 : null;
            }

            boolean var18 = true;
            boolean var19 = true;
            boolean var20 = true;
            double var21 = 999.0;
            double var23 = 999.0;
            double var25 = 999.0;
            if (var7 > var10) {
               var21 = var10 + 1.0;
            } else if (var7 < var10) {
               var21 = var10 + 0.0;
            } else {
               var18 = false;
            }

            if (var8 > var11) {
               var23 = var11 + 1.0;
            } else if (var8 < var11) {
               var23 = var11 + 0.0;
            } else {
               var19 = false;
            }

            if (var9 > var12) {
               var25 = var12 + 1.0;
            } else if (var9 < var12) {
               var25 = var12 + 0.0;
            } else {
               var20 = false;
            }

            double var27 = 999.0;
            double var29 = 999.0;
            double var31 = 999.0;
            double var33 = var2.a - var1.a;
            double var35 = var2.b - var1.b;
            double var37 = var2.c - var1.c;
            if (var18) {
               var27 = (var21 - var1.a) / var33;
            }

            if (var19) {
               var29 = (var23 - var1.b) / var35;
            }

            if (var20) {
               var31 = (var25 - var1.c) / var37;
            }

            if (var27 == -0.0) {
               var27 = -1.0E-4;
            }

            if (var29 == -0.0) {
               var29 = -1.0E-4;
            }

            if (var31 == -0.0) {
               var31 = -1.0E-4;
            }

            cq var39;
            if (var27 < var29 && var27 < var31) {
               var39 = var7 > var10 ? cq.e : cq.f;
               var1 = new aui(var21, var1.b + var35 * var27, var1.c + var37 * var27);
            } else if (var29 < var31) {
               var39 = var8 > var11 ? cq.a : cq.b;
               var1 = new aui(var1.a + var33 * var29, var23, var1.c + var37 * var29);
            } else {
               var39 = var9 > var12 ? cq.c : cq.d;
               var1 = new aui(var1.a + var33 * var31, var1.b + var35 * var31, var25);
            }

            var10 = ns.c(var1.a) - (var39 == cq.f ? 1 : 0);
            var11 = ns.c(var1.b) - (var39 == cq.b ? 1 : 0);
            var12 = ns.c(var1.c) - (var39 == cq.d ? 1 : 0);
            cj var43 = new cj(var10, var11, var12);
            alz var40 = this.p(var43);
            afh var41 = var40.c();
            if (!var4 || var41.a(this, var43, var40) != null) {
               if (var41.a(var40, var3)) {
                  auh var42 = var41.a(this, var43, var1, var2);
                  if (var42 != null) {
                     return var42;
                  }
               } else {
                  var44 = new auh(AuhNames.ra(), var1, var39, var43);
               }
            }
         }

         return var5 ? var44 : null;
      } else {
         return null;
      }
   }

   public void a(pk var1, String var2, float var3, float var4) {
      for (int var5 = 0; var5 < this.u.size(); var5++) {
         this.u.get(var5).a(var2, var1.s, var1.t, var1.u, var3, var4);
      }
   }

   public void a(wn var1, String var2, float var3, float var4) {
      for (int var5 = 0; var5 < this.u.size(); var5++) {
         this.u.get(var5).a(var1, var2, var1.s, var1.t, var1.u, var3, var4);
      }
   }

   public void a(double var1, double var3, double var5, String var7, float var8, float var9) {
      for (int var10 = 0; var10 < this.u.size(); var10++) {
         this.u.get(var10).a(var7, var1, var3, var5, var8, var9);
      }
   }

   public void a(double var1, double var3, double var5, String var7, float var8, float var9, boolean var10) {
   }

   public void a(cj var1, String var2) {
      for (int var3 = 0; var3 < this.u.size(); var3++) {
         this.u.get(var3).a(var2, var1);
      }
   }

   public void a(cy var1, double var2, double var4, double var6, double var8, double var10, double var12, int... var14) {
      this.a(var1.c(), var1.e(), var2, var4, var6, var8, var10, var12, var14);
   }

   public void a(cy var1, boolean var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
      this.a(var1.c(), var1.e() | var2, var3, var5, var7, var9, var11, var13, var15);
   }

   private void a(int var1, boolean var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
      for (int var16 = 0; var16 < this.u.size(); var16++) {
         this.u.get(var16).a(var1, var2, var3, var5, var7, var9, var11, var13, var15);
      }
   }

   public boolean c(pk var1) {
      this.k.add(var1);
      return true;
   }

   public boolean d(pk var1) {
      int var2 = ns.c(var1.s / 16.0);
      int var3 = ns.c(var1.u / 16.0);
      boolean var4 = var1.n;
      if (var1 instanceof wn) {
         var4 = true;
      }

      if (!var4 && !this.a(var2, var3, true)) {
         return false;
      } else {
         if (var1 instanceof wn) {
            wn var5 = (wn)var1;
            this.j.add(var5);
            UUID var6 = var5.aK();
            Map var7 = this.playersById;
            if (!var7.containsKey(var6)) {
               var7.put(var6, var5);
            }

            this.d();
         }

         Wrapper.getInstance().getActiveModProfile().passEvent(new fo(new aQG(this), var1.getBadlionEntity()));
         this.a(var2, var3).a(var1);
         this.f.add(var1);
         this.a(var1);
         return true;
      }
   }

   protected void a(pk var1) {
      if (var1 instanceof bex) {
         db.getInstance().getPlayerVisManager().addPlayer(var1.aK());
      }

      for (int var2 = 0; var2 < this.u.size(); var2++) {
         this.u.get(var2).a(var1);
      }
   }

   protected void b(pk var1) {
      if (var1 instanceof bex) {
         db.getInstance().getPlayerVisManager().removePlayer(var1.aK());
      }

      for (int var2 = 0; var2 < this.u.size(); var2++) {
         this.u.get(var2).b(var1);
      }

      if (var1 instanceof xc && this.D) {
         Wrapper.getInstance().getActiveModProfile().getPvpInfo().a((UQ)var1.getBadlionEntity());
      }

      net.badlion.clientcommon.hooks.m.b(var1.getBadlionEntity());
   }

   public void e(pk var1) {
      if (var1.l != null) {
         var1.l.a((pk)null);
      }

      if (var1.m != null) {
         var1.a((pk)null);
      }

      var1.J();
      if (var1 instanceof wn) {
         this.j.remove(var1);
         UUID var2 = var1.aK();
         Map var3 = this.playersById;
         if (var3.get(var2) == var1) {
            var3.remove(var2);
         }

         this.d();
         this.b(var1);
      }
   }

   public void f(pk var1) {
      var1.J();
      if (var1 instanceof wn) {
         this.j.remove(var1);
         UUID var2 = var1.aK();
         Map var3 = this.playersById;
         if (var3.get(var2) == var1) {
            var3.remove(var2);
         }

         this.d();
      }

      int var4 = var1.ae;
      int var5 = var1.ag;
      if (var1.ad && this.a(var4, var5, true)) {
         this.a(var4, var5).b(var1);
      }

      this.f.remove(var1);
      this.b(var1);
   }

   public void a(ado var1) {
      this.u.add(var1);
   }

   public void b(ado var1) {
      this.u.remove(var1);
   }

   public List<aug> a(pk var1, aug var2) {
      ArrayList var3 = Lists.newArrayList();
      int var4 = ns.c(var2.a);
      int var5 = ns.c(var2.d + 1.0);
      int var6 = ns.c(var2.b);
      int var7 = ns.c(var2.e + 1.0);
      int var8 = ns.c(var2.c);
      int var9 = ns.c(var2.f + 1.0);
      ams var10 = this.af();
      boolean var11 = var1.aT();
      boolean var12 = this.a(var10, var1);
      alz var13 = afi.b.Q();
      a var14 = this.mutablePos;

      for (int var15 = var4; var15 < var5; var15++) {
         for (int var16 = var8; var16 < var9; var16++) {
            if (this.e(var14.c(var15, 64, var16))) {
               for (int var17 = var6 - 1; var17 < var7; var17++) {
                  var14.c(var15, var17, var16);
                  if (var11 && var12) {
                     var1.h(false);
                  } else if (!var11 && !var12) {
                     var1.h(true);
                  }

                  alz var18 = var13;
                  if (var10.a(var14) || !var12) {
                     var18 = this.p(var14);
                  }

                  var18.c().a(this, var14, var18, var2, var3, var1);
               }
            }
         }
      }

      double var21 = 0.25;
      aug var22 = this.mutableBox;
      var22.copyFrom(var2).expandThis(var21, var21, var21);
      List var23 = this.b(var1, var22);

      for (int var19 = 0; var19 < var23.size(); var19++) {
         if (var1.l != var23 && var1.m != var23) {
            aug var20 = ((pk)var23.get(var19)).S();
            if (var20 != null && var20.b(var2)) {
               var3.add(var20);
            }

            var20 = var1.j((pk)var23.get(var19));
            if (var20 != null && var20.b(var2)) {
               var3.add(var20);
            }
         }
      }

      return var3;
   }

   public boolean a(ams var1, pk var2) {
      double var3 = var1.b();
      double var5 = var1.c();
      double var7 = var1.d();
      double var9 = var1.e();
      if (var2.aT()) {
         var3++;
         var5++;
         var7--;
         var9--;
      } else {
         var3--;
         var5--;
         var7++;
         var9++;
      }

      return var2.s > var3 && var2.s < var7 && var2.u > var5 && var2.u < var9;
   }

   public List<aug> a(aug var1) {
      ArrayList var2 = Lists.newArrayList();
      int var3 = ns.c(var1.a);
      int var4 = ns.c(var1.d + 1.0);
      int var5 = ns.c(var1.b);
      int var6 = ns.c(var1.e + 1.0);
      int var7 = ns.c(var1.c);
      int var8 = ns.c(var1.f + 1.0);
      a var9 = this.mutablePos;

      for (int var10 = var3; var10 < var4; var10++) {
         for (int var11 = var7; var11 < var8; var11++) {
            if (this.e(var9.c(var10, 64, var11))) {
               for (int var12 = var5 - 1; var12 < var6; var12++) {
                  var9.c(var10, var12, var11);
                  alz var13;
                  if (var10 >= -30000000 && var10 < 30000000 && var11 >= -30000000 && var11 < 30000000) {
                     var13 = this.p(var9);
                  } else {
                     var13 = afi.h.Q();
                  }

                  var13.c().a(this, var9, var13, var1, var2, (pk)null);
               }
            }
         }
      }

      return var2;
   }

   public int a(float var1) {
      float var2 = this.c(var1);
      float var3 = 1.0F - (ns.b(var2 * (float) Math.PI * 2.0F) * 2.0F + 0.5F);
      var3 = ns.a(var3, 0.0F, 1.0F);
      var3 = 1.0F - var3;
      var3 = (float)(var3 * (1.0 - this.j(var1) * 5.0F / 16.0));
      var3 = (float)(var3 * (1.0 - this.h(var1) * 5.0F / 16.0));
      var3 = 1.0F - var3;
      return (int)(var3 * 11.0F);
   }

   public float b(float var1) {
      float var2 = this.c(var1);
      float var3 = 1.0F - (ns.b(var2 * (float) Math.PI * 2.0F) * 2.0F + 0.2F);
      var3 = ns.a(var3, 0.0F, 1.0F);
      var3 = 1.0F - var3;
      var3 = (float)(var3 * (1.0 - this.j(var1) * 5.0F / 16.0));
      var3 = (float)(var3 * (1.0 - this.h(var1) * 5.0F / 16.0));
      return var3 * 0.8F + 0.2F;
   }

   public aui a(pk var1, float var2) {
      float var3 = this.c(var2);
      float var4 = ns.b(var3 * (float) Math.PI * 2.0F) * 2.0F + 0.5F;
      var4 = ns.a(var4, 0.0F, 1.0F);
      int var5 = ns.c(var1.s);
      int var6 = ns.c(var1.t);
      int var7 = ns.c(var1.u);
      a var8 = this.mutablePos.c(var5, var6, var7);
      ady var9 = this.b(var8);
      float var10 = var9.a(var8);
      int var11 = var9.a(var10);
      float var12 = (var11 >> 16 & 0xFF) / 255.0F;
      float var13 = (var11 >> 8 & 0xFF) / 255.0F;
      float var14 = (var11 & 0xFF) / 255.0F;
      var12 *= var4;
      var13 *= var4;
      var14 *= var4;
      float var15 = this.j(var2);
      if (var15 > 0.0F) {
         float var16 = (var12 * 0.3F + var13 * 0.59F + var14 * 0.11F) * 0.6F;
         float var17 = 1.0F - var15 * 0.75F;
         var12 = var12 * var17 + var16 * (1.0F - var17);
         var13 = var13 * var17 + var16 * (1.0F - var17);
         var14 = var14 * var17 + var16 * (1.0F - var17);
      }

      float var23 = this.h(var2);
      if (var23 > 0.0F) {
         float var24 = (var12 * 0.3F + var13 * 0.59F + var14 * 0.11F) * 0.2F;
         float var18 = 1.0F - var23 * 0.75F;
         var12 = var12 * var18 + var24 * (1.0F - var18);
         var13 = var13 * var18 + var24 * (1.0F - var18);
         var14 = var14 * var18 + var24 * (1.0F - var18);
      }

      if (this.J > 0) {
         float var25 = this.J - var2;
         if (var25 > 1.0F) {
            var25 = 1.0F;
         }

         var25 *= 0.45F;
         var12 = var12 * (1.0F - var25) + 0.8F * var25;
         var13 = var13 * (1.0F - var25) + 0.8F * var25;
         var14 = var14 * (1.0F - var25) + 1.0F * var25;
      }

      return this.skyColorVec.set(var12, var13, var14);
   }

   public float c(float var1) {
      return this.t.a(this.x.g(), var1);
   }

   public int x() {
      return this.t.a(this.x.g());
   }

   public float y() {
      return anm.a[this.t.a(this.x.g())];
   }

   public float d(float var1) {
      float var2 = this.c(var1);
      return var2 * (float) Math.PI * 2.0F;
   }

   public aui e(float var1) {
      float var2 = this.c(var1);
      float var3 = ns.b(var2 * (float) Math.PI * 2.0F) * 2.0F + 0.5F;
      var3 = ns.a(var3, 0.0F, 1.0F);
      float var4 = (float)(this.d >> 16 & 255L) / 255.0F;
      float var5 = (float)(this.d >> 8 & 255L) / 255.0F;
      float var6 = (float)(this.d & 255L) / 255.0F;
      float var7 = this.j(var1);
      if (var7 > 0.0F) {
         float var8 = (var4 * 0.3F + var5 * 0.59F + var6 * 0.11F) * 0.6F;
         float var9 = 1.0F - var7 * 0.95F;
         var4 = var4 * var9 + var8 * (1.0F - var9);
         var5 = var5 * var9 + var8 * (1.0F - var9);
         var6 = var6 * var9 + var8 * (1.0F - var9);
      }

      var4 *= var3 * 0.9F + 0.1F;
      var5 *= var3 * 0.9F + 0.1F;
      var6 *= var3 * 0.85F + 0.15F;
      float var15 = this.h(var1);
      if (var15 > 0.0F) {
         float var16 = (var4 * 0.3F + var5 * 0.59F + var6 * 0.11F) * 0.2F;
         float var10 = 1.0F - var15 * 0.95F;
         var4 = var4 * var10 + var16 * (1.0F - var10);
         var5 = var5 * var10 + var16 * (1.0F - var10);
         var6 = var6 * var10 + var16 * (1.0F - var10);
      }

      return new aui(var4, var5, var6);
   }

   public aui f(float var1) {
      float var2 = this.c(var1);
      return this.t.b(var2, var1);
   }

   public int getPrecipitationHeight(int var1, int var2) {
      return this.a(var1 >> 4, var2 >> 4).getPrecipitationHeight(var1, var2);
   }

   public cj q(cj var1) {
      return this.f(var1).h(var1);
   }

   public cj r(cj var1) {
      amy var2 = this.f(var1);
      cj var3 = new cj(var1.n(), var2.g() + 16, var1.p());

      while (var3.o() >= 0) {
         cj var4 = var3.b();
         arm var5 = var2.a(var4).t();
         if (var5.c() && var5 != arm.j) {
            break;
         }

         var3 = var4;
      }

      return var3;
   }

   public float g(float var1) {
      float var2 = this.c(var1);
      float var3 = 1.0F - (ns.b(var2 * (float) Math.PI * 2.0F) * 2.0F + 0.25F);
      var3 = ns.a(var3, 0.0F, 1.0F);
      return var3 * var3 * 0.5F;
   }

   public void a(cj var1, afh var2, int var3) {
   }

   public void a(cj var1, afh var2, int var3, int var4) {
   }

   public void b(cj var1, afh var2, int var3, int var4) {
   }

   public void i() {
      this.B.a("entities");
      this.B.a("global");

      for (int var1 = 0; var1 < this.k.size(); var1++) {
         pk var2 = this.k.get(var1);

         try {
            var2.W++;
            var2.t_();
         } catch (Throwable var9) {
            b var4 = McNames.profStart(var9, "Ticking entity");
            c var5 = var4.a("Entity being ticked");
            if (var2 == null) {
               var5.a("Entity", "~~NULL~~");
            } else {
               var2.a(var5);
            }

            throw new e(var4);
         }

         if (var2.I) {
            this.k.remove(var1--);
         }
      }

      this.B.c("remove");
      if (!this.unloadedEntityList.isEmpty()) {
         this.f.removeAll(this.unloadedEntityList);

         for (pk var13 : this.unloadedEntityList) {
            int var3 = var13.ae;
            int var22 = var13.ag;
            if (var13.ad && this.a(var3, var22, true)) {
               this.a(var3, var22).b(var13);
               if (db.getInstance().fC().ayv()) {
                  var13.ad = false;
               }
            }

            this.b(var13);
         }

         this.unloadedEntityList.clear();
      }

      this.B.c("regular");

      for (int var11 = 0; var11 < this.f.size(); var11++) {
         pk var14 = this.f.get(var11);
         if (var14.m != null) {
            if (!var14.m.I && var14.m.l == var14) {
               continue;
            }

            var14.m.l = null;
            var14.m = null;
         }

         if (!var14.I) {
            this.B.a("tick");

            try {
               this.g(var14);
            } catch (Throwable var8) {
               b var23 = McNames.profStart(var8, "Ticking entity");
               c var26 = var23.a("Entity being ticked");
               var14.a(var26);
               throw new e(var23);
            }

            this.B.b();
         }

         this.B.a("remove");
         if (var14.I) {
            int var18 = var14.ae;
            int var24 = var14.ag;
            if (var14.ad && this.a(var18, var24, true)) {
               this.a(var18, var24).b(var14);
            }

            this.f.remove(var11--);
            this.b(var14);
         }

         this.B.b();
      }

      this.B.c("blockEntities");
      this.M = true;
      Iterator var12 = this.i.iterator();

      while (var12.hasNext()) {
         akw var15 = (akw)var12.next();
         if (!var15.x() && var15.t()) {
            cj var19 = var15.v();
            if (this.e(var19) && this.N.a(var19)) {
               try {
                  ((km)var15).c();
               } catch (Throwable var7) {
                  b var27 = McNames.profStart(var7, "Ticking block entity");
                  c var6 = var27.a("Block entity being ticked");
                  var15.a(var6);
                  throw new e(var27);
               }
            }
         }

         if (var15.x()) {
            var12.remove();
            this.h.remove(var15);
            if (this.e(var15.v())) {
               this.f(var15.v()).e(var15.v());
            }
         }
      }

      this.M = false;
      if (!this.c.isEmpty()) {
         int var16 = this.c.size();
         int var20 = this.i.size();
         int var25 = this.h.size();
         int var28 = var16 * var20 + var16 * var25;
         if (var28 > 500000) {
            cX.a(this.c, this.i, this.h);
         } else {
            this.i.removeAll(this.c);
            this.h.removeAll(this.c);
            this.c.clear();
         }
      }

      this.B.c("pendingBlockEntities");
      if (!this.b.isEmpty()) {
         for (int var17 = 0; var17 < this.b.size(); var17++) {
            akw var21 = this.b.get(var17);
            if (!var21.x()) {
               if (!this.h.contains(var21)) {
                  this.a(var21);
               }

               if (this.e(var21.v())) {
                  this.f(var21.v()).a(var21.v(), var21);
               }

               this.h(var21.v());
            }
         }

         this.b.clear();
      }

      this.B.b();
      this.B.b();
   }

   public boolean a(akw var1) {
      boolean var2 = this.h.add(var1);
      if (var2 && var1 instanceof km) {
         this.i.add(var1);
      }

      return var2;
   }

   public void a(Collection<akw> var1) {
      if (this.M) {
         this.b.addAll(var1);
      } else {
         for (akw var3 : var1) {
            this.h.add(var3);
            if (var3 instanceof km) {
               this.i.add(var3);
            }
         }
      }
   }

   public void g(pk var1) {
      this.a(var1, true);
   }

   public void a(pk var1, boolean var2) {
      int var3 = ns.c(var1.s);
      int var4 = ns.c(var1.u);
      byte var5 = 32;
      if (!var2 || this.a(var3 - var5, 0, var4 - var5, var3 + var5, 0, var4 + var5, true)) {
         var1.P = var1.s;
         var1.Q = var1.t;
         var1.R = var1.u;
         var1.A = var1.y;
         var1.B = var1.z;
         if (var2 && var1.ad) {
            var1.W++;
            if (var1.m != null) {
               var1.ak();
            } else {
               var1.t_();
            }
         }

         this.B.a("chunkCheck");
         if (Double.isNaN(var1.s) || Double.isInfinite(var1.s)) {
            var1.s = var1.P;
         }

         if (Double.isNaN(var1.t) || Double.isInfinite(var1.t)) {
            var1.t = var1.Q;
         }

         if (Double.isNaN(var1.u) || Double.isInfinite(var1.u)) {
            var1.u = var1.R;
         }

         if (Double.isNaN(var1.z) || Double.isInfinite(var1.z)) {
            var1.z = var1.B;
         }

         if (Double.isNaN(var1.y) || Double.isInfinite(var1.y)) {
            var1.y = var1.A;
         }

         int var6 = ns.c(var1.s / 16.0);
         int var7 = ns.c(var1.t / 16.0);
         int var8 = ns.c(var1.u / 16.0);
         if (!var1.ad || var1.ae != var6 || var1.af != var7 || var1.ag != var8) {
            if (var1.ad && this.a(var1.ae, var1.ag, true)) {
               this.a(var1.ae, var1.ag).a(var1, var1.af);
            }

            if (this.a(var6, var8, true)) {
               var1.ad = true;
               this.a(var6, var8).a(var1);
            } else {
               var1.ad = false;
            }
         }

         this.B.b();
         if (var2 && var1.ad && var1.l != null) {
            if (!var1.l.I && var1.l.m == var1) {
               this.g(var1.l);
            } else {
               var1.l.m = null;
               var1.l = null;
            }
         }
      }
   }

   public boolean b(aug var1) {
      return this.a(var1, (pk)null);
   }

   public boolean a(aug var1, pk var2) {
      List var3 = this.b((pk)null, var1);

      for (int var4 = 0; var4 < var3.size(); var4++) {
         pk var5 = (pk)var3.get(var4);
         if (!var5.I && var5.k && var5 != var2 && (var2 == null || var2.m != var5 && var2.l != var5)) {
            return false;
         }
      }

      return true;
   }

   public boolean c(aug var1) {
      int var2 = ns.c(var1.a);
      int var3 = ns.c(var1.d);
      int var4 = ns.c(var1.b);
      int var5 = ns.c(var1.e);
      int var6 = ns.c(var1.c);
      int var7 = ns.c(var1.f);

      for (int var8 = var2; var8 <= var3; var8++) {
         for (int var9 = var4; var9 <= var5; var9++) {
            for (int var10 = var6; var10 <= var7; var10++) {
               afh var11 = this.getBlockState(var8, var9, var10).c();
               if (var11.t() != arm.a) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public boolean d(aug var1) {
      int var2 = ns.c(var1.a);
      int var3 = ns.c(var1.d);
      int var4 = ns.c(var1.b);
      int var5 = ns.c(var1.e);
      int var6 = ns.c(var1.c);
      int var7 = ns.c(var1.f);
      a var8 = new a();

      for (int var9 = var2; var9 <= var3; var9++) {
         for (int var10 = var4; var10 <= var5; var10++) {
            for (int var11 = var6; var11 <= var7; var11++) {
               afh var12 = this.p(var8.c(var9, var10, var11)).c();
               if (var12.t().d()) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public boolean e(aug var1) {
      int var2 = ns.c(var1.a);
      int var3 = ns.c(var1.d + 1.0);
      int var4 = ns.c(var1.b);
      int var5 = ns.c(var1.e + 1.0);
      int var6 = ns.c(var1.c);
      int var7 = ns.c(var1.f + 1.0);
      if (this.a(var2, var4, var6, var3, var5, var7, true)) {
         for (int var8 = var2; var8 < var3; var8++) {
            for (int var9 = var4; var9 < var5; var9++) {
               for (int var10 = var6; var10 < var7; var10++) {
                  afh var11 = this.getBlockState(var8, var9, var10).c();
                  if (var11 == afi.ab || var11 == afi.k || var11 == afi.l) {
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   public boolean a(aug var1, arm var2, pk var3) {
      int var4 = ns.c(var1.a);
      int var5 = ns.c(var1.d + 1.0);
      int var6 = ns.c(var1.b);
      int var7 = ns.c(var1.e + 1.0);
      int var8 = ns.c(var1.c);
      int var9 = ns.c(var1.f + 1.0);
      if (!this.a(var4, var6, var8, var5, var7, var9, true)) {
         return false;
      } else {
         boolean var10 = false;
         aui var11 = this.materialAccelerationVec;
         var11.a = 0.0;
         var11.b = 0.0;
         var11.c = 0.0;
         a var12 = this.mutablePos;

         for (int var13 = var4; var13 < var5; var13++) {
            for (int var14 = var6; var14 < var7; var14++) {
               for (int var15 = var8; var15 < var9; var15++) {
                  var12.c(var13, var14, var15);
                  alz var16 = this.p(var12);
                  afh var17 = var16.c();
                  if (var17.t() == var2) {
                     double var18 = var14 + 1 - ahv.b((Integer)var16.b(ahv.b));
                     if (var7 >= var18) {
                        var10 = true;
                        var11 = var17.a(this, var12, var3, var11);
                     }
                  }
               }
            }
         }

         double var23;
         if (var3.aL() && (var23 = var11.b()) > 0.0) {
            double var24 = var11.a / var23;
            double var25 = var11.b / var23;
            double var19 = var11.c / var23;
            double var21 = 0.014;
            var3.v += var24 * var21;
            var3.w += var25 * var21;
            var3.x += var19 * var21;
         }

         return var10;
      }
   }

   public boolean a(aug var1, arm var2) {
      int var3 = ns.c(var1.a);
      int var4 = ns.c(var1.d + 1.0);
      int var5 = ns.c(var1.b);
      int var6 = ns.c(var1.e + 1.0);
      int var7 = ns.c(var1.c);
      int var8 = ns.c(var1.f + 1.0);

      for (int var9 = var3; var9 < var4; var9++) {
         for (int var10 = var5; var10 < var6; var10++) {
            for (int var11 = var7; var11 < var8; var11++) {
               if (this.getBlockState(var9, var10, var11).c().t() == var2) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public boolean b(aug var1, arm var2) {
      int var3 = ns.c(var1.a);
      int var4 = ns.c(var1.d + 1.0);
      int var5 = ns.c(var1.b);
      int var6 = ns.c(var1.e + 1.0);
      int var7 = ns.c(var1.c);
      int var8 = ns.c(var1.f + 1.0);

      for (int var9 = var3; var9 < var4; var9++) {
         for (int var10 = var5; var10 < var6; var10++) {
            for (int var11 = var7; var11 < var8; var11++) {
               alz var12 = this.getBlockState(var9, var10, var11);
               afh var13 = var12.c();
               if (var13.t() == var2) {
                  int var14 = (Integer)var12.b(ahv.b);
                  double var15 = var10 + 1;
                  if (var14 < 8) {
                     var15 = var10 + 1 - var14 / 8.0;
                  }

                  if (var15 >= var1.b) {
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   public adi a(pk var1, double var2, double var4, double var6, float var8, boolean var9) {
      return this.a(var1, var2, var4, var6, var8, false, var9);
   }

   public adi a(pk var1, double var2, double var4, double var6, float var8, boolean var9, boolean var10) {
      adi var11 = new adi(this, var1, var2, var4, var6, var8, var9, var10);
      var11.a();
      var11.a(true);
      return var11;
   }

   public float a(aui var1, aug var2) {
      double var3 = 1.0 / ((var2.d - var2.a) * 2.0 + 1.0);
      double var5 = 1.0 / ((var2.e - var2.b) * 2.0 + 1.0);
      double var7 = 1.0 / ((var2.f - var2.c) * 2.0 + 1.0);
      double var9 = (1.0 - Math.floor(1.0 / var3) * var3) / 2.0;
      double var11 = (1.0 - Math.floor(1.0 / var7) * var7) / 2.0;
      if (var3 >= 0.0 && var5 >= 0.0 && var7 >= 0.0) {
         int var13 = 0;
         int var14 = 0;

         for (float var15 = 0.0F; var15 <= 1.0F; var15 = (float)(var15 + var3)) {
            for (float var16 = 0.0F; var16 <= 1.0F; var16 = (float)(var16 + var5)) {
               for (float var17 = 0.0F; var17 <= 1.0F; var17 = (float)(var17 + var7)) {
                  double var18 = var2.a + (var2.d - var2.a) * var15;
                  double var20 = var2.b + (var2.e - var2.b) * var16;
                  double var22 = var2.c + (var2.f - var2.c) * var17;
                  if (this.a(new aui(var18 + var9, var20, var22 + var11), var1) == null) {
                     var13++;
                  }

                  var14++;
               }
            }
         }

         return (float)var13 / var14;
      } else {
         return 0.0F;
      }
   }

   public boolean a(wn var1, cj var2, cq var3) {
      var2 = var2.a(var3);
      if (this.p(var2).c() == afi.ab) {
         this.a(var1, 1004, var2, 0);
         this.g(var2);
         return true;
      } else {
         return false;
      }
   }

   public String z() {
      return "All: " + this.f.size();
   }

   public String A() {
      return this.v.f();
   }

   public akw s(cj var1) {
      if (!this.a(var1)) {
         return null;
      } else {
         akw var2 = null;
         if (this.M) {
            for (int var3 = 0; var3 < this.b.size(); var3++) {
               akw var4 = this.b.get(var3);
               if (!var4.x() && var4.v().equals(var1)) {
                  var2 = var4;
                  break;
               }
            }
         }

         if (var2 == null) {
            var2 = this.f(var1).a(var1, AmyNames.ra());
         }

         if (var2 == null) {
            for (int var5 = 0; var5 < this.b.size(); var5++) {
               akw var6 = this.b.get(var5);
               if (!var6.x() && var6.v().equals(var1)) {
                  var2 = var6;
                  break;
               }
            }
         }

         return var2;
      }
   }

   public void a(cj var1, akw var2) {
      if (var2 != null && !var2.x()) {
         if (this.M) {
            var2.a(var1);
            Iterator var3 = this.b.iterator();

            while (var3.hasNext()) {
               akw var4 = (akw)var3.next();
               if (var4.v().equals(var1)) {
                  var4.y();
                  var3.remove();
               }
            }

            this.b.add(var2);
         } else {
            this.a(var2);
            this.f(var1).a(var1, var2);
         }
      }
   }

   public void t(cj var1) {
      akw var2 = this.s(var1);
      if (var2 != null && this.M) {
         var2.y();
         this.b.remove(var2);
      } else {
         if (var2 != null) {
            this.b.remove(var2);
            this.h.remove(var2);
            this.i.remove(var2);
         }

         this.f(var1).e(var1);
      }
   }

   public void b(akw var1) {
      this.c.add(var1);
   }

   public boolean u(cj var1) {
      alz var2 = this.p(var1);
      aug var3 = var2.c().a(this, var1, var2);
      return var3 != null && var3.a() >= 1.0;
   }

   public static boolean doesBlockHaveSolidTopSurface(adm var0, int var1, int var2, int var3) {
      alz var4 = var0.getBlockState(var1, var2, var3);
      afh var5 = var4.c();
      return var5.t().k() && var5.d()
         ? true
         : (
            var5 instanceof aju
               ? var4.b(aju.b) == AjuNames.ra()
               : (var5 instanceof ahh ? var4.b(ahh.a) == AhhNames.ra() : (var5 instanceof ahn ? true : (var5 instanceof ajp ? (Integer)var4.b(ajp.a) == 7 : false)))
         );
   }

   public static boolean a(adq var0, cj var1) {
      alz var2 = var0.p(var1);
      afh var3 = var2.c();
      return var3.t().k() && var3.d()
         ? true
         : (
            var3 instanceof aju
               ? var2.b(aju.b) == AjuNames.ra()
               : (var3 instanceof ahh ? var2.b(ahh.a) == AhhNames.ra() : (var3 instanceof ahn ? true : (var3 instanceof ajp ? (Integer)var2.b(ajp.a) == 7 : false)))
         );
   }

   public boolean d(cj var1, boolean var2) {
      if (!this.a(var1)) {
         return var2;
      } else {
         amy var3 = this.v.a(var1);
         if (var3.f()) {
            return var2;
         } else {
            afh var4 = this.p(var1).c();
            return var4.t().k() && var4.d();
         }
      }
   }

   public void B() {
      int var1 = this.a(1.0F);
      if (var1 != this.I) {
         this.I = var1;
      }
   }

   public void a(boolean var1, boolean var2) {
      this.F = var1;
      this.G = var2;
   }

   public void c() {
      this.p();
   }

   protected void C() {
      if (this.x.p()) {
         this.p = 1.0F;
         if (this.x.n()) {
            this.r = 1.0F;
         }
      }
   }

   protected void p() {
      if (!this.t.o() && !this.D) {
         int var1 = this.x.A();
         if (var1 > 0) {
            this.x.i(--var1);
            this.x.f(this.x.n() ? 1 : 2);
            this.x.g(this.x.p() ? 1 : 2);
         }

         int var2 = this.x.o();
         if (var2 <= 0) {
            if (this.x.n()) {
               this.x.f(this.s.nextInt(12000) + 3600);
            } else {
               this.x.f(this.s.nextInt(168000) + 12000);
            }
         } else {
            this.x.f(--var2);
            if (var2 <= 0) {
               this.x.a(!this.x.n());
            }
         }

         this.q = this.r;
         if (this.x.n()) {
            this.r = (float)(this.r + 0.01);
         } else {
            this.r = (float)(this.r - 0.01);
         }

         this.r = ns.a(this.r, 0.0F, 1.0F);
         int var3 = this.x.q();
         if (var3 <= 0) {
            if (this.x.p()) {
               this.x.g(this.s.nextInt(12000) + 12000);
            } else {
               this.x.g(this.s.nextInt(168000) + 12000);
            }
         } else {
            this.x.g(--var3);
            if (var3 <= 0) {
               this.x.b(!this.x.p());
            }
         }

         this.o = this.p;
         if (this.x.p()) {
            this.p = (float)(this.p + 0.01);
         } else {
            this.p = (float)(this.p - 0.01);
         }

         this.p = ns.a(this.p, 0.0F, 1.0F);
      }
   }

   protected void D() {
      this.B.a("buildList");
      if (this instanceof bdb && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().isTrue()) {
         UP var8 = db.minecraft.UP();
         if (var8 != null) {
            wn var10 = (wn)var8.Za();
            int var12 = ns.c(var10.s / 16.0);
            int var14 = ns.c(var10.u / 16.0);
            if (!net.badlion.clientcommon.hooks.d.an(var12, var14)) {
               this.E.clear();
               int var16 = this.q();
               if (net.badlion.clientcommon.hooks.d.SERVER_VIEW_DISTANCE != -1) {
                  var16 = Math.min(var16, net.badlion.clientcommon.hooks.d.SERVER_VIEW_DISTANCE);
               }

               for (int var18 = -var16; var18 <= var16; var18++) {
                  for (int var19 = -var16; var19 <= var16; var19++) {
                     this.E.add(new adg(var18 + var12, var19 + var14));
                  }
               }
            }
         }
      } else {
         this.E.clear();

         for (int var1 = 0; var1 < this.j.size(); var1++) {
            wn var2 = this.j.get(var1);
            int var3 = ns.c(var2.s / 16.0);
            int var4 = ns.c(var2.u / 16.0);
            int var5 = this.q();

            for (int var6 = -var5; var6 <= var5; var6++) {
               for (int var7 = -var5; var7 <= var5; var7++) {
                  this.E.add(new adg(var6 + var3, var7 + var4));
               }
            }
         }
      }

      this.B.b();
      if (this.L > 0) {
         this.L--;
      }

      this.B.a("playerCheckLight");
      if (!this.j.isEmpty()) {
         int var9 = this.s.nextInt(this.j.size());
         wn var11 = this.j.get(var9);
         int var13 = ns.c(var11.s) + this.s.nextInt(11) - 5;
         int var15 = ns.c(var11.t) + this.s.nextInt(11) - 5;
         int var17 = ns.c(var11.u) + this.s.nextInt(11) - 5;
         this.x(new cj(var13, var15, var17));
      }

      this.B.b();
   }

   protected abstract int q();

   protected void a(int var1, int var2, amy var3) {
      if (!db.getInstance().getWrapper().getActiveModProfile().getFullbright().useFullbright()) {
         this.B.c("moodSound");
         if (this.L == 0 && !this.D) {
            this.m = this.m * 3 + 1013904223;
            int var4 = this.m >> 2;
            int var5 = var4 & 15;
            int var6 = var4 >> 8 & 15;
            int var7 = var4 >> 16 & 0xFF;
            afh var8 = var3.a(var5, var7, var6);
            var5 += var1;
            var6 += var2;
            if (var8.t() == arm.a && this.getLight(var5, var7, var6) <= this.s.nextInt(8) && this.getLightFor(ads.a, var5, var7, var6) <= 0) {
               wn var9 = this.a(var5 + 0.5, var7 + 0.5, var6 + 0.5, 8.0);
               if (var9 != null && var9.e(var5 + 0.5, var7 + 0.5, var6 + 0.5) > 4.0) {
                  this.a(var5 + 0.5, var7 + 0.5, var6 + 0.5, "ambient.cave.cave", 0.7F, 0.8F + this.s.nextFloat() * 0.2F);
                  this.L = this.s.nextInt(12000) + 6000;
               }
            }
         }

         this.B.c("checkLight");
         var3.m();
      }
   }

   protected void h() {
      this.D();
   }

   public void a(afh var1, cj var2, Random var3) {
      this.e = true;
      var1.b(this, var2, this.p(var2), var3);
      this.e = false;
   }

   public boolean v(cj var1) {
      return this.e(var1, false);
   }

   public boolean w(cj var1) {
      return this.e(var1, true);
   }

   public boolean e(cj var1, boolean var2) {
      ady var3 = this.b(var1);
      float var4 = var3.a(var1);
      if (var4 > 0.15F) {
         return false;
      } else {
         if (var1.o() >= 0 && var1.o() < 256 && this.b(ads.b, var1) < 10) {
            alz var5 = this.p(var1);
            afh var6 = var5.c();
            if ((var6 == afi.j || var6 == afi.i) && (Integer)var5.b(ahv.b) == 0) {
               if (!var2) {
                  return true;
               }

               boolean var7 = this.F(var1.e()) && this.F(var1.f()) && this.F(var1.c()) && this.F(var1.d());
               if (!var7) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   private boolean F(cj var1) {
      return this.p(var1).c().t() == arm.h;
   }

   public boolean f(cj var1, boolean var2) {
      ady var3 = this.b(var1);
      float var4 = var3.a(var1);
      if (var4 > 0.15F) {
         return false;
      } else if (!var2) {
         return true;
      } else {
         if (var1.o() >= 0 && var1.o() < 256 && this.b(ads.b, var1) < 10) {
            afh var5 = this.p(var1).c();
            if (var5.t() == arm.a && afi.aH.d(this, var1)) {
               return true;
            }
         }

         return false;
      }
   }

   public boolean x(cj var1) {
      if (db.getInstance().getWrapper().getActiveModProfile().getFullbright().useFullbright()) {
         return true;
      } else {
         boolean var2 = false;
         if (!this.t.o()) {
            var2 |= this.c(ads.a, var1);
         }

         return var2 | this.c(ads.b, var1);
      }
   }

   private int getRawLight(int var1, int var2, int var3, ads var4) {
      if (var4 == ads.a && this.canSeeSky(var1, var2, var3)) {
         return 15;
      } else {
         afh var5 = this.getBlockState(var1, var2, var3).c();
         int var6 = var4 == ads.a ? 0 : var5.r();
         int var7 = var5.p();
         if (var7 >= 15 && var5.r() > 0) {
            var7 = 1;
         }

         if (var7 < 1) {
            var7 = 1;
         }

         if (var7 >= 15) {
            return 0;
         } else if (var6 >= 14) {
            return var6;
         } else {
            for (cq var11 : cq.n) {
               int var12 = this.getLightFor(var4, var1 + var11.g(), var2 + var11.h(), var3 + var11.i()) - var7;
               if (var12 > var6) {
                  var6 = var12;
               }

               if (var6 >= 14) {
                  return var6;
               }
            }

            return var6;
         }
      }
   }

   private int a(cj var1, ads var2) {
      return this.getRawLight(var1.n(), var1.o(), var1.p(), var2);
   }

   public boolean c(ads var1, cj var2) {
      return !Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getSmoothLightning().isFalse() && db.minecraft.isMainThread()
         ? this.lightingExecutor.a(var1, var2, this)
         : this.checkLightForInternal(var1, var2);
   }

   public boolean checkLightForInternal(ads var1, cj var2) {
      if (!this.a(var2, 17, false)) {
         return false;
      } else {
         int var3 = 0;
         int var4 = 0;
         this.B.a("getBrightness");
         int var5 = this.b(var1, var2);
         int var6 = this.a(var2, var1);
         int var7 = var2.n();
         int var8 = var2.o();
         int var9 = var2.p();
         if (var6 > var5) {
            this.H[var4++] = 133152;
         } else if (var6 < var5) {
            this.H[var4++] = 133152 | var5 << 18;

            while (var3 < var4) {
               int var10 = this.H[var3++];
               int var11 = (var10 & 63) - 32 + var7;
               int var12 = (var10 >> 6 & 63) - 32 + var8;
               int var13 = (var10 >> 12 & 63) - 32 + var9;
               int var14 = var10 >> 18 & 15;
               int var15 = this.getLightFor(var1, var11, var12, var13);
               if (var15 == var14) {
                  this.setLightFor(var1, var11, var12, var13, 0);
                  if (var14 > 0) {
                     int var16 = ns.a(var11 - var7);
                     int var17 = ns.a(var12 - var8);
                     int var18 = ns.a(var13 - var9);
                     if (var16 + var17 + var18 < 17) {
                        for (cq var22 : cq.n) {
                           int var23 = var11 + var22.g();
                           int var24 = var12 + var22.h();
                           int var25 = var13 + var22.i();
                           int var26 = Math.max(1, this.getBlockState(var23, var24, var25).c().p());
                           var15 = this.getLightFor(var1, var23, var24, var25);
                           if (var15 == var14 - var26 && var4 < this.H.length) {
                              this.H[var4++] = var23 - var7 + 32 | var24 - var8 + 32 << 6 | var25 - var9 + 32 << 12 | var14 - var26 << 18;
                           }
                        }
                     }
                  }
               }
            }

            var3 = 0;
         }

         this.B.b();
         this.B.a("checkedPosition < toCheckCount");

         while (var3 < var4) {
            int var27 = this.H[var3++];
            int var28 = (var27 & 63) - 32 + var7;
            int var29 = (var27 >> 6 & 63) - 32 + var8;
            int var30 = (var27 >> 12 & 63) - 32 + var9;
            int var31 = this.getLightFor(var1, var28, var29, var30);
            int var33 = this.getRawLight(var28, var29, var30, var1);
            if (var33 != var31) {
               this.setLightFor(var1, var28, var29, var30, var33);
               if (var33 > var31) {
                  int var34 = Math.abs(var28 - var7);
                  int var35 = Math.abs(var29 - var8);
                  int var36 = Math.abs(var30 - var9);
                  boolean var37 = var4 < this.H.length - 6;
                  if (var34 + var35 + var36 < 17 && var37) {
                     if (this.getLightFor(var1, var28 - 1, var29, var30) < var33) {
                        this.H[var4++] = var28 - 1 - var7 + 32 + (var29 - var8 + 32 << 6) + (var30 - var9 + 32 << 12);
                     }

                     if (this.getLightFor(var1, var28 + 1, var29, var30) < var33) {
                        this.H[var4++] = var28 + 1 - var7 + 32 + (var29 - var8 + 32 << 6) + (var30 - var9 + 32 << 12);
                     }

                     if (this.getLightFor(var1, var28, var29 - 1, var30) < var33) {
                        this.H[var4++] = var28 - var7 + 32 + (var29 - 1 - var8 + 32 << 6) + (var30 - var9 + 32 << 12);
                     }

                     if (this.getLightFor(var1, var28, var29 + 1, var30) < var33) {
                        this.H[var4++] = var28 - var7 + 32 + (var29 + 1 - var8 + 32 << 6) + (var30 - var9 + 32 << 12);
                     }

                     if (this.getLightFor(var1, var28, var29, var30 - 1) < var33) {
                        this.H[var4++] = var28 - var7 + 32 + (var29 - var8 + 32 << 6) + (var30 - 1 - var9 + 32 << 12);
                     }

                     if (this.getLightFor(var1, var28, var29, var30 + 1) < var33) {
                        this.H[var4++] = var28 - var7 + 32 + (var29 - var8 + 32 << 6) + (var30 + 1 - var9 + 32 << 12);
                     }
                  }
               }
            }
         }

         this.B.b();
         return true;
      }
   }

   public boolean a(boolean var1) {
      return false;
   }

   public List<adw> a(amy var1, boolean var2) {
      return null;
   }

   public List<adw> a(aqe var1, boolean var2) {
      return null;
   }

   public List<pk> b(pk var1, aug var2) {
      return this.a(var1, var2, po.d);
   }

   public List<pk> a(pk var1, aug var2, Predicate<? super pk> var3) {
      ArrayList var4 = Lists.newArrayList();
      int var5 = ns.c((var2.a - 2.0) / 16.0);
      int var6 = ns.c((var2.d + 2.0) / 16.0);
      int var7 = ns.c((var2.c - 2.0) / 16.0);
      int var8 = ns.c((var2.f + 2.0) / 16.0);

      for (int var9 = var5; var9 <= var6; var9++) {
         for (int var10 = var7; var10 <= var8; var10++) {
            if (this.a(var9, var10, true)) {
               this.a(var9, var10).a(var1, var2, var4, var3);
            }
         }
      }

      return var4;
   }

   public <T extends pk> List<T> a(Class<? extends T> var1, Predicate<? super T> var2) {
      ArrayList var3 = Lists.newArrayList();

      for (pk var5 : this.f) {
         if (var1.isAssignableFrom(var5.getClass()) && var2.apply((T)var5)) {
            var3.add((T)var5);
         }
      }

      return var3;
   }

   public <T extends pk> List<T> b(Class<? extends T> var1, Predicate<? super T> var2) {
      ArrayList var3 = Lists.newArrayList();

      for (pk var5 : this.j) {
         if (var1.isAssignableFrom(var5.getClass()) && var2.apply((T)var5)) {
            var3.add((T)var5);
         }
      }

      return var3;
   }

   public <T extends pk> List<T> a(Class<? extends T> var1, aug var2) {
      return this.a(var1, var2, po.d);
   }

   public <T extends pk> List<T> a(Class<? extends T> var1, aug var2, Predicate<? super T> var3) {
      int var4 = ns.c((var2.a - 2.0) / 16.0);
      int var5 = ns.c((var2.d + 2.0) / 16.0);
      int var6 = ns.c((var2.c - 2.0) / 16.0);
      int var7 = ns.c((var2.f + 2.0) / 16.0);
      ArrayList var8 = Lists.newArrayList();

      for (int var9 = var4; var9 <= var5; var9++) {
         for (int var10 = var6; var10 <= var7; var10++) {
            if (this.a(var9, var10, true)) {
               this.a(var9, var10).a(var1, var2, var8, var3);
            }
         }
      }

      return var8;
   }

   public <T extends pk> T a(Class<? extends T> var1, aug var2, T var3) {
      List var4 = this.a(var1, var2);
      pk var5 = null;
      double var6 = Double.MAX_VALUE;

      for (int var8 = 0; var8 < var4.size(); var8++) {
         pk var9 = (pk)var4.get(var8);
         if (var9 != var3 && po.d.apply(var9)) {
            double var10 = var3.h(var9);
            if (var10 <= var6) {
               var5 = var9;
               var6 = var10;
            }
         }
      }

      return (T)var5;
   }

   public pk a(int var1) {
      return (pk)this.l.a(var1);
   }

   public List<pk> E() {
      return this.f;
   }

   public void b(cj var1, akw var2) {
      if (this.e(var1)) {
         this.f(var1).e();
      }
   }

   public int a(Class<?> var1) {
      int var2 = 0;

      for (pk var4 : this.f) {
         if ((!(var4 instanceof ps) || !((ps)var4).bZ()) && var1.isAssignableFrom(var4.getClass())) {
            var2++;
         }
      }

      return var2;
   }

   public void b(Collection<pk> var1) {
      this.f.addAll(var1);

      for (pk var3 : var1) {
         Wrapper.getInstance().getActiveModProfile().passEvent(new fo(new aQG(this), var3.getBadlionEntity()));
         this.a(var3);
      }
   }

   public void c(Collection<pk> var1) {
      this.unloadedEntityList.addAll(var1);
   }

   public boolean a(afh var1, cj var2, boolean var3, cq var4, pk var5, zx var6) {
      afh var7 = this.p(var2).c();
      aug var8 = var3 ? null : var1.a(this, var2, var1.Q());
      return var8 != null && !this.a(var8, var5) ? false : (var7.t() == arm.q && var1 == afi.cf ? true : var7.t().j() && var1.a(this, var2, var4, var6));
   }

   public int F() {
      return this.a;
   }

   public void b(int var1) {
      this.a = var1;
   }

   public int a(cj var1, cq var2) {
      alz var3 = this.p(var1);
      return var3.c().b(this, var1, var3, var2);
   }

   public adr G() {
      return this.x.u();
   }

   public int y(cj var1) {
      int var2 = 0;
      var2 = Math.max(var2, this.a(var1.b(), cq.a));
      if (var2 >= 15) {
         return var2;
      } else {
         var2 = Math.max(var2, this.a(var1.a(), cq.b));
         if (var2 >= 15) {
            return var2;
         } else {
            var2 = Math.max(var2, this.a(var1.c(), cq.c));
            if (var2 >= 15) {
               return var2;
            } else {
               var2 = Math.max(var2, this.a(var1.d(), cq.d));
               if (var2 >= 15) {
                  return var2;
               } else {
                  var2 = Math.max(var2, this.a(var1.e(), cq.e));
                  if (var2 >= 15) {
                     return var2;
                  } else {
                     var2 = Math.max(var2, this.a(var1.f(), cq.f));
                     return var2 >= 15 ? var2 : var2;
                  }
               }
            }
         }
      }
   }

   public boolean b(cj var1, cq var2) {
      return this.c(var1, var2) > 0;
   }

   public int c(cj var1, cq var2) {
      alz var3 = this.p(var1);
      afh var4 = var3.c();
      return var4.v() ? this.y(var1) : var4.a(this, var1, var3, var2);
   }

   public boolean z(cj var1) {
      return this.c(var1.b(), cq.a) > 0
         ? true
         : (
            this.c(var1.a(), cq.b) > 0
               ? true
               : (this.c(var1.c(), cq.c) > 0 ? true : (this.c(var1.d(), cq.d) > 0 ? true : (this.c(var1.e(), cq.e) > 0 ? true : this.c(var1.f(), cq.f) > 0)))
         );
   }

   public int A(cj var1) {
      int var2 = 0;

      for (cq var6 : cq.values()) {
         int var7 = this.c(var1.a(var6), var6);
         if (var7 >= 15) {
            return 15;
         }

         if (var7 > var2) {
            var2 = var7;
         }
      }

      return var2;
   }

   public wn a(pk var1, double var2) {
      return this.a(var1.s, var1.t, var1.u, var2);
   }

   public wn a(double var1, double var3, double var5, double var7) {
      double var9 = -1.0;
      wn var11 = null;

      for (int var12 = 0; var12 < this.j.size(); var12++) {
         wn var13 = this.j.get(var12);
         if (po.d.apply(var13)) {
            double var14 = var13.e(var1, var3, var5);
            if ((var7 < 0.0 || var14 < var7 * var7) && (var9 == -1.0 || var14 < var9)) {
               var9 = var14;
               var11 = var13;
            }
         }
      }

      return var11;
   }

   public boolean b(double var1, double var3, double var5, double var7) {
      for (int var9 = 0; var9 < this.j.size(); var9++) {
         wn var10 = this.j.get(var9);
         if (po.d.apply(var10)) {
            double var11 = var10.e(var1, var3, var5);
            if (var7 < 0.0 || var11 < var7 * var7) {
               return true;
            }
         }
      }

      return false;
   }

   public wn a(String var1) {
      for (int var2 = 0; var2 < this.j.size(); var2++) {
         wn var3 = this.j.get(var2);
         if (var1.equals(var3.e_())) {
            return var3;
         }
      }

      return null;
   }

   public wn b(UUID var1) {
      return this.playersById.get(var1);
   }

   public void H() {
   }

   public void I() throws adn {
      this.w.c();
   }

   public void a(long var1) {
      this.x.b(var1);
   }

   public long J() {
      return this.x.b();
   }

   public long K() {
      return this.x.f();
   }

   public long L() {
      return this.x.g();
   }

   public void b(long var1) {
      abS var3 = Wrapper.getInstance().getActiveModProfile().getTimeChanger();
      if (var3.isEnabled()) {
         if (!var3.asg()) {
            return;
         }

         var1 = Wrapper.getInstance().getActiveModProfile().getTimeChanger().a(this.L(), var1);
      }

      this.x.c(var1);
   }

   public cj M() {
      cj var1 = new cj(this.x.c(), this.x.d(), this.x.e());
      if (!this.af().a(var1)) {
         var1 = this.m(new cj(this.af().f(), 0.0, this.af().g()));
      }

      return var1;
   }

   public void B(cj var1) {
      this.x.a(var1);
   }

   public void h(pk var1) {
      int var2 = ns.c(var1.s / 16.0);
      int var3 = ns.c(var1.u / 16.0);
      byte var4 = 2;

      for (int var5 = var2 - var4; var5 <= var2 + var4; var5++) {
         for (int var6 = var3 - var4; var6 <= var3 + var4; var6++) {
            this.a(var5, var6);
         }
      }

      if (!this.f.contains(var1)) {
         Wrapper.getInstance().getActiveModProfile().passEvent(new fo(new aQG(this), var1.getBadlionEntity()));
         this.f.add(var1);
      }
   }

   public boolean a(wn var1, cj var2) {
      return true;
   }

   public void a(pk var1, byte var2) {
   }

   public amv N() {
      return this.v;
   }

   public void c(cj var1, afh var2, int var3, int var4) {
      var2.a(this, var1, this.p(var1), var3, var4);
   }

   public atp O() {
      return this.w;
   }

   public ato P() {
      return this.x;
   }

   public adk Q() {
      return this.x.x();
   }

   public void d() {
   }

   public float h(float var1) {
      return (this.q + (this.r - this.q) * var1) * this.j(var1);
   }

   public void i(float var1) {
      this.q = var1;
      this.r = var1;
   }

   public float j(float var1) {
      return this.o + (this.p - this.o) * var1;
   }

   public void k(float var1) {
      this.o = var1;
      this.p = var1;
   }

   public boolean R() {
      return this.h(1.0F) > 0.9;
   }

   public boolean S() {
      return this.j(1.0F) > 0.2;
   }

   public boolean C(cj var1) {
      if (!this.S()) {
         return false;
      } else if (!this.i(var1)) {
         return false;
      } else if (this.getPrecipitationHeight(var1.n(), var1.p()) > var1.o()) {
         return false;
      } else {
         ady var2 = this.b(var1);
         return var2.d() ? false : (this.f(var1, false) ? false : var2.e());
      }
   }

   public boolean D(cj var1) {
      ady var2 = this.b(var1);
      return var2.f();
   }

   public aua T() {
      return this.z;
   }

   public void a(String var1, ate var2) {
      this.z.a(var1, var2);
   }

   public ate a(Class<? extends ate> var1, String var2) {
      return this.z.a(var1, var2);
   }

   public int b(String var1) {
      return this.z.a(var1);
   }

   public void a(int var1, cj var2, int var3) {
      for (int var4 = 0; var4 < this.u.size(); var4++) {
         this.u.get(var4).a(var1, var2, var3);
      }
   }

   public void b(int var1, cj var2, int var3) {
      this.a((wn)null, var1, var2, var3);
   }

   public void a(wn var1, int var2, cj var3, int var4) {
      try {
         for (int var5 = 0; var5 < this.u.size(); var5++) {
            this.u.get(var5).a(var1, var2, var3, var4);
         }
      } catch (Throwable var8) {
         b var6 = McNames.profStart(var8, "Playing level event");
         c var7 = var6.a("Level event being played");
         var7.a("Block coordinates", McNames.xyz(var3));
         var7.a("Event source", var1);
         var7.a("Event type", var2);
         var7.a("Event data", var4);
         throw new e(var6);
      }
   }

   public int U() {
      return 256;
   }

   public int V() {
      return this.t.o() ? 128 : 256;
   }

   public Random a(int var1, int var2, int var3) {
      long var4 = var1 * 341873128712L + var2 * 132897987541L + this.P().b() + var3;
      this.s.setSeed(var4);
      return this.s;
   }

   public cj a(String var1, cj var2) {
      return this.N().a(this, var1, var2);
   }

   public boolean W() {
      return false;
   }

   public double X() {
      return this.x.u() == adr.c ? 0.0 : 0.0;
   }

   public c a(b var1) {
      c var2 = var1.a("Affected level", 1);
      var2.a("Level name", this.x == null ? "????" : this.x.k());
      var2.a("All players", new adm$3(this));
      var2.a("Chunk stats", new adm$4(this));

      try {
         this.x.a(var2);
      } catch (Throwable var4) {
         var2.a("Level Data Unobtainable", var4);
      }

      return var2;
   }

   public void c(int var1, cj var2, int var3) {
      ana.aPn().a(var1, new aQt(var2), var3);

      for (int var4 = 0; var4 < this.u.size(); var4++) {
         ado var5 = this.u.get(var4);
         var5.b(var1, var2, var3);
      }
   }

   public Calendar Y() {
      if (this.K() % 600L == 0L) {
         this.K.setTimeInMillis(MinecraftServer.az());
      }

      return this.K;
   }

   public void a(double var1, double var3, double var5, double var7, double var9, double var11, dn var13) {
   }

   public auo Z() {
      return this.C;
   }

   public void e(cj var1, afh var2) {
      for (cq var4 : CqNamesC.ra()) {
         cj var5 = var1.a(var4);
         if (this.e(var5)) {
            alz var6 = this.p(var5);
            if (afi.cj.e(var6.c())) {
               var6.c().a(this, var5, var6, var2);
            } else if (var6.c().v()) {
               var5 = var5.a(var4);
               var6 = this.p(var5);
               if (afi.cj.e(var6.c())) {
                  var6.c().a(this, var5, var6, var2);
               }
            }
         }
      }
   }

   public ok E(cj var1) {
      long var2 = 0L;
      float var4 = 0.0F;
      if (this.e(var1)) {
         var4 = this.y();
         var2 = this.f(var1).w();
      }

      return new ok(this.aa(), this.L(), var2, var4);
   }

   public oj aa() {
      return this.P().y();
   }

   public int ab() {
      return this.I;
   }

   public void c(int var1) {
      this.I = var1;
   }

   public int ac() {
      return this.J;
   }

   public void d(int var1) {
      this.J = var1;
   }

   public boolean ad() {
      return this.y;
   }

   public th ae() {
      return this.A;
   }

   public ams af() {
      return this.N;
   }

   public boolean c(int var1, int var2) {
      cj var3 = this.M();
      int var4 = var1 * 16 + 8 - var3.n();
      int var5 = var2 * 16 + 8 - var3.p();
      short var6 = 128;
      return var4 >= -var6 && var4 <= var6 && var5 >= -var6 && var5 <= var6;
   }

   public Yc getBadlionWorld() {
      if (this.badlionWorld == null) {
         this.badlionWorld = new aQG(this);
      }

      return this.badlionWorld;
   }

   public boolean hasCollidingBoundingBoxes(pk var1, aug var2) {
      ch var3 = this.sizeTrackingList;
      var3.reset();
      int var4 = ns.c(var2.a);
      int var5 = ns.c(var2.d + 1.0);
      int var6 = ns.c(var2.b);
      int var7 = ns.c(var2.e + 1.0);
      int var8 = ns.c(var2.c);
      int var9 = ns.c(var2.f + 1.0);
      ams var10 = this.af();
      boolean var11 = var1.aT();
      boolean var12 = this.a(var10, var1);
      alz var13 = afi.b.Q();
      a var14 = this.mutablePos;

      for (int var15 = var4; var15 < var5; var15++) {
         for (int var16 = var8; var16 < var9; var16++) {
            if (this.e(var14.c(var15, 64, var16))) {
               for (int var17 = var6 - 1; var17 < var7; var17++) {
                  var14.c(var15, var17, var16);
                  if (var11 && var12) {
                     var1.h(false);
                  } else if (!var11 && !var12) {
                     var1.h(true);
                  }

                  alz var18 = var13;
                  if (var10.a(var14) || !var12) {
                     var18 = this.p(var14);
                  }

                  var18.c().a(this, var14, var18, var2, var3, var1);
                  if (var3.bDc() != 0) {
                     return true;
                  }
               }
            }
         }
      }

      double var21 = 0.25;
      aug var22 = this.mutableBox;
      var22.copyFrom(var2).expandThis(var21, var21, var21);
      List var23 = this.b(var1, var22);

      for (int var19 = 0; var19 < var23.size(); var19++) {
         if (var1.l != var23 && var1.m != var23) {
            aug var20 = ((pk)var23.get(var19)).S();
            if (var20 != null && var20.b(var2)) {
               return true;
            }

            var20 = var1.j((pk)var23.get(var19));
            if (var20 != null && var20.b(var2)) {
               return true;
            }
         }
      }

      return false;
   }

   public boolean hasCollisionBoxes(aug var1) {
      ch var2 = this.sizeTrackingList;
      var2.reset();
      int var3 = ns.c(var1.a);
      int var4 = ns.c(var1.d + 1.0);
      int var5 = ns.c(var1.b);
      int var6 = ns.c(var1.e + 1.0);
      int var7 = ns.c(var1.c);
      int var8 = ns.c(var1.f + 1.0);
      a var9 = this.mutablePos;

      for (int var10 = var3; var10 < var4; var10++) {
         for (int var11 = var7; var11 < var8; var11++) {
            if (this.e(var9.c(var10, 64, var11))) {
               for (int var12 = var5 - 1; var12 < var6; var12++) {
                  var9.c(var10, var12, var11);
                  alz var13;
                  if (var10 >= -30000000 && var10 < 30000000 && var11 >= -30000000 && var11 < 30000000) {
                     var13 = this.p(var9);
                  } else {
                     var13 = afi.h.Q();
                  }

                  var13.c().a(this, var9, var13, var1, var2, (pk)null);
                  if (var2.bDc() != 0) {
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }
}
