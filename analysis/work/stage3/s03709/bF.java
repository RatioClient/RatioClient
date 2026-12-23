package net.badlion.a;
import mc.*;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.joml.Vector3d;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;
import org.lwjgl.util.vector.Vector3f;

public class bF extends bfr implements awC {
   @aBP
   public static final bF INSTANCE = new bF(ave.A());
   public static final int fU = 32;
   public static final int fV = 66;
   public static final int fW = 16;
   public static final int fX = 69696;
   public static final int fY = 2;
   private static final bW fZ = new bW("minecraft", null, "shaders/alpha.frag");
   private static final Vector3d ga = new Vector3d();
   private final ave h;
   private final nt gb;
   private final cj.a gc = new cj.a();
   private final cj.a gd = new cj.a();
   private final cj.a ge = new cj.a();
   private final cj.a gf = new cj.a();
   private final cj.a gg = new cj.a();
   private final cj.a gh = new cj.a();
   private ce gi;
   private Set<bht> l = Sets.newLinkedHashSet();
   private Set<bS> gj = Sets.newLinkedHashSet();
   private List<bF.a> m = Lists.newArrayListWithCapacity(69696);
   private bJ gk;
   private double C = Double.MIN_VALUE;
   private double D = Double.MIN_VALUE;
   private double E = Double.MIN_VALUE;
   private int F = Integer.MIN_VALUE;
   private int G = Integer.MIN_VALUE;
   private int H = Integer.MIN_VALUE;
   private double I = Double.MIN_VALUE;
   private double J = Double.MIN_VALUE;
   private double K = Double.MIN_VALUE;
   private double L = Double.MIN_VALUE;
   private double M = Double.MIN_VALUE;
   private final bho N = new bho();
   private final bL gm = new bL();
   private bN gn;
   private int P = -1;
   private int R;
   private int S;
   private int go;
   private int gp;
   private boolean Y;
   private bR gq;
   private double Z;
   private double aa;
   private double ab;
   private boolean ac = true;
   private int gr = 0;

   private bF(ave var1) {
      super(var1);
      this.h = var1;
      this.gb = var1.A;
      GL11.glTexParameteri(3553, 10242, 10497);
      GL11.glTexParameteri(3553, 10243, 10497);
      bfl.i(0);
      this.Y = bqs.f();
      if (this.Y) {
         this.ea();
      } else {
         this.eb();
      }
   }

   private void ea() {
      this.gn = new bP();
      this.gq = new bG(this);
   }

   private void eb() {
      this.gn = new bO();
      this.gq = new bH(this);
   }

   @Override
   public void a(bni var1) {
   }

   @Override
   public void b() {
   }

   @Override
   public void c() {
   }

   @Override
   protected boolean d() {
      return false;
   }

   @Override
   public void a(bdb var1) {
      net.badlion.clientcommon.util.v.a(net.badlion.clientcommon.util.v.b.cDo);
      if (var1 instanceof ce) {
         this.a((ce)var1);
      } else {
         this.a(null);
      }
   }

   public void a(ce var1) {
      if (this.gi != null) {
         this.gi.b(this);
      }

      this.C = Double.MIN_VALUE;
      this.D = Double.MIN_VALUE;
      this.E = Double.MIN_VALUE;
      this.F = Integer.MIN_VALUE;
      this.G = Integer.MIN_VALUE;
      this.H = Integer.MIN_VALUE;
      this.gi = var1;
      if (var1 != null) {
         var1.a(this);
         this.a();
      }
   }

   @Override
   public void ec() {
      this.a(null);
   }

   @aBP
   public void onRenderWorldLast(float var1) {
      bew var2 = this.h.h;
      if (var2 != null) {
         this.gb.a("schematica");
         awE.b(var2.getBadlionEntity(), var1);
         ce var3 = (ce)awE.ckW;
         boolean var4 = var3 != null && var3.ei();
         awE var5 = db.getInstance().getWrapper().getActiveModProfile().getSchematica();
         this.gb.a("schematic");
         if (var4) {
            awE.gI(true);

            try {
               bfl.E();
               this.a(var5, var3, var1);
            } finally {
               awE.gI(false);
               bfl.F();
            }
         }

         this.gb.c("guide");
         if (awE.ckU || var4) {
            bfl.E();
            this.a(var5, var3, var4);
            bfl.F();
         }

         this.gb.b();
         this.gb.b();
      }
   }

   private void a(awE var1, ce var2, float var3) {
      if (this.gi != var2) {
         this.gi = var2;
         this.a();
      }

      ga.set(awE.ckV).sub(this.gi.em().getX(), this.gi.em().getY(), this.gi.em().getZ());
      if (bqs.O && var1.enableAlpha.isTrue()) {
         GL20.glUseProgram(fZ.getProgram());
         GL20.glUniform1f(GL20.glGetUniformLocation(fZ.getProgram(), "alpha_multiplier"), var1.alpha.floatValue());
      }

      int var4 = Math.max(ave.ai(), 30);
      this.c(var3, System.nanoTime() + 1000000000 / var4);
      if (bqs.O && var1.enableAlpha.isTrue()) {
         GL20.glUseProgram(0);
      }
   }

   private void a(awE var1, ce var2, boolean var3) {
      bfl.x();
      bfl.l();
      bfl.a(770, 771, 1, 0);
      GL11.glEnable(2848);
      bE var4 = bE.dX();
      var4.o(-awE.ckV.x, -awE.ckV.y, -awE.ckV.z);
      var4.c(var1.blockDelta.doubleValue());
      if (awE.ckU) {
         var4.dY();
         this.gc.c(awE.ckX.getX(), awE.ckX.getY(), awE.ckX.getZ());
         this.gd.c(awE.ckY.getX(), awE.ckY.getY(), awE.ckY.getZ());
         this.ge.c(awE.ckZ.getX(), awE.ckZ.getY(), awE.ckZ.getZ());
         this.gf.c(awE.cla.getX(), awE.cla.getY(), awE.cla.getZ());
         var4.a(this.gc, 63, 1069481984);
         var4.a(this.gd, 63, 1056964799);
         var4.b();
      }

      var4.dZ();
      if (awE.ckU) {
         var4.a(this.gc, 63, 1069481984);
         var4.a(this.gd, 63, 1056964799);
         var4.a(this.ge, this.gf, 63, 2130755328);
      }

      if (var3) {
         awF var5 = var2.eh();
         this.gg.c(var2.em().getX() + var5.getWidth() - 1, var2.em().getY() + var5.getHeight() - 1, var2.em().getZ() + var5.getLength() - 1);
         this.gh.c(var2.em().getX(), var2.em().getY(), var2.em().getZ());
         var4.a(this.gh, this.gg, 63, 2143223999);
      }

      var4.b();
      bfl.a(false);
      this.gn.ee();
      bfl.a(true);
      GL11.glDisable(2848);
      bfl.k();
      bfl.w();
   }

   private void c(float var1, long var2) {
      bfl.o();
      this.gb.c("culling");
      bic var4 = new bic();
      pk var5 = this.h.ac();
      double var6 = ga.x;
      double var8 = ga.y;
      double var10 = ga.z;
      var4.a(var6, var8, var10);
      bfl.j(7425);
      this.gb.c("prepareterrain");
      this.h.P().a(bmh.g);
      avc.a();
      this.gb.c("terrain_setup");
      this.a(var5, var1, var4, this.gr++, this.p(var6, var8, var10));
      this.gb.c("updatechunks");
      this.a(var2 / 2L);
      this.gb.c("terrain");
      bfl.n(5888);
      bfl.E();
      bfl.l();
      bfl.a(770, 771, 1, 0);
      this.a(adf.a, var1, 2, var5);
      this.a(adf.b, var1, 2, var5);
      this.h.P().b(bmh.g).b(false, false);
      this.a(adf.c, var1, 2, var5);
      this.h.P().b(bmh.g).a();
      bfl.k();
      bfl.j(7424);
      bfl.a(516, 0.1F);
      bfl.n(5888);
      bfl.F();
      bfl.E();
      this.gb.c("entities");
      avc.b();
      bfl.l();
      bfl.a(770, 771, 1, 0);
      this.a(var5, var4, var1);
      bfl.k();
      avc.a();
      this.ed();
      bfl.n(5888);
      bfl.F();
      bfl.o();
      bfl.a(516, 0.1F);
      this.h.P().a(bmh.g);
      bfl.j(7425);
      bfl.a(false);
      bfl.E();
      this.gb.c("translucent");
      bfl.l();
      bfl.a(770, 771, 1, 0);
      this.a(adf.d, var1, 2, var5);
      bfl.k();
      bfl.F();
      bfl.a(true);
      bfl.j(7424);
      bfl.o();
   }

   private boolean p(double var1, double var3, double var5) {
      return var1 >= -1.0 && var3 >= -1.0 && var5 >= -1.0 && var1 <= this.gi.eh().getWidth() && var3 <= this.gi.U() && var5 <= this.gi.eh().getLength();
   }

   private void ed() {
      bfl.g(bqs.r);
      bfl.x();
      bfl.g(bqs.q);
   }

   @Override
   public void refresh() {
      this.a();
   }

   @Override
   public void b(awP var1) {
      this.a((ce)var1);
   }

   @Override
   public void a() {
      Mc.enabled = false;
      if (this.gi != null) {
         this.ac = true;
         this.P = db.getInstance().getWrapper().getActiveModProfile().getSchematica().renderDistance.intValue();
         boolean var1 = this.Y;
         this.Y = bqs.f();
         if (var1 && !this.Y) {
            this.eb();
         } else if (!var1 && this.Y) {
            this.ea();
         }

         if (this.gk != null) {
            this.gk.a();
         }

         this.e();
         this.gk = new bJ(this.gi, this.P, this, this.gq);
         double var2 = ga.x;
         double var4 = ga.z;
         this.gk.a(var2, var4);
      }

      Mc.enabled = true;
   }

   @Override
   protected void e() {
      this.l.clear();
      this.gj.clear();
      this.N.b();
      this.gm.b();
   }

   @Override
   public void a(int var1, int var2) {
   }

   @Override
   public void a(pk var1, bia var2, float var3) {
      this.gb.a("prepare");
      bhc.a.a(this.gi, this.h.P(), this.h.k, var1, var3);
      this.R = 0;
      this.S = 0;
      this.go = 0;
      this.gp = 0;
      double var4 = ga.x;
      double var6 = ga.y;
      double var8 = ga.z;
      bhc.b = var4;
      bhc.c = var6;
      bhc.d = var8;
      bhc.a.j = var4;
      bhc.a.k = var6;
      bhc.a.l = var8;
      this.h.o.i();
      this.gb.c("blockentities");
      avc.b();

      for (bF.a var11 : this.m) {
         for (akw var13 : var11.gt.g().b()) {
            aug var14 = var13.getRenderBoundingBox();
            this.go++;
            if (var2.a(var14)) {
               XH var15 = this.gi.em();
               if (this.h.f.d(var13.v().a(var15.getX(), var15.getY(), var15.getZ()))) {
                  bhc.a.a(var13, var3, -1);
                  this.gp++;
               }
            }
         }
      }

      this.h.o.h();
      this.gb.b();
   }

   @Override
   public String f() {
      int var1 = this.gk.f.length;
      int var2 = 0;

      for (bF.a var4 : this.m) {
         bhq var5 = var4.gt.b;
         if (var5 != bhq.a && !var5.a()) {
            var2++;
         }
      }

      return String.format(Locale.ROOT, "C: %d/%d %sD: %d, %s", var2, var1, this.h.G ? "(s) " : "", this.P, this.N.a());
   }

   @Override
   public String g() {
      return String.format(Locale.ROOT, "E: %d/%d", this.S, this.R);
   }

   @Override
   public void a(pk var1, double var2, bia var4, int var5, boolean var6) {
      awE var7 = db.getInstance().getWrapper().getActiveModProfile().getSchematica();
      if (var7.renderDistance.intValue() != this.P || this.Y != bqs.f()) {
         this.a();
      }

      this.gb.a("camera");
      double var8 = ga.x;
      double var10 = ga.y;
      double var12 = ga.z;
      double var14 = var8 - this.C;
      double var16 = var10 - this.D;
      double var18 = var12 - this.E;
      int var20 = ns.c(var8) >> 4;
      int var21 = ns.c(var10) >> 4;
      int var22 = ns.c(var12) >> 4;
      if (this.F != var20 || this.G != var21 || this.H != var22 || var14 * var14 + var16 * var16 + var18 * var18 > 16.0) {
         this.C = var8;
         this.D = var10;
         this.E = var12;
         this.F = var20;
         this.G = var21;
         this.H = var22;
         this.gk.a(var8, var12);
      }

      this.gb.c("renderlistcamera");
      this.gn.a(var8, var10, var12);
      this.gb.c("culling");
      cj var23 = new cj(var8, var10 + var1.aS(), var12);
      bht var24 = this.gk.a(var23);
      bS var25 = this.gk.H(var23);
      this.ac = this.ac || !this.l.isEmpty() || var8 != this.I || var10 != this.J || var12 != this.K || var1.z != this.L || var1.y != this.M;
      this.I = var8;
      this.J = var10;
      this.K = var12;
      this.L = var1.z;
      this.M = var1.y;
      if (this.ac) {
         this.ac = false;
         this.m = Lists.newArrayListWithCapacity(69696);
         LinkedList var26 = Lists.newLinkedList();
         boolean var27 = this.h.G;
         if (var24 != null) {
            boolean var41 = false;
            bF.a var44 = new bF.a(var24, var25, null, 0);
            Set var47 = this.G(var23);
            if (!var47.isEmpty() && var47.size() == 1) {
               Vector3f var50 = this.a(var1, var2);
               cq var53 = cq.a(var50.x, var50.y, var50.z).d();
               var47.remove(var53);
            }

            if (var47.isEmpty()) {
               var41 = true;
            }

            if (var41 && !var6) {
               this.m.add(var44);
            } else {
               if (var6 && this.gi.p(var23).c().c()) {
                  var27 = false;
               }

               var24.a(var5);
               var25.a(var5);
               var26.add(var44);
            }
         } else {
            int var28 = var23.o() > 0 ? 248 : 8;

            for (int var29 = -this.P; var29 <= this.P; var29++) {
               for (int var30 = -this.P; var30 <= this.P; var30++) {
                  cj var31 = new cj((var29 << 4) + 8, var28, (var30 << 4) + 8);
                  bht var32 = this.gk.a(var31);
                  bS var33 = this.gk.H(var31);
                  if (var32 != null && var4.a(var32.c)) {
                     var32.a(var5);
                     var33.a(var5);
                     var26.add(new bF.a(var32, var33, null, 0));
                  }
               }
            }
         }

         while (!var26.isEmpty()) {
            bF.a var42 = (bF.a)var26.poll();
            bht var45 = var42.gt;
            cq var48 = var42.gv;
            cj var51 = var45.j();
            this.m.add(var42);

            for (cq var35 : cq.n) {
               bht var36 = this.a(var23, var51, var35);
               bS var37 = this.b(var23, var51, var35);
               if ((!var27 || !var42.gw.contains(var35.d()))
                  && (!var27 || var48 == null || var45.g().a(var48.d(), var35))
                  && var36 != null
                  && var36.a(var5)
                  && var4.a(var36.c)) {
                  bF.a var38 = new bF.a(var36, var37, var35, var42.counter + 1);
                  var38.gw.addAll(var42.gw);
                  var38.gw.add(var35);
                  var26.add(var38);
               }
            }
         }
      }

      this.N.e();
      this.gm.e();
      Set var39 = this.l;
      Set var40 = this.gj;
      this.l = Sets.newLinkedHashSet();
      this.gj = Sets.newLinkedHashSet();

      for (bF.a var46 : this.m) {
         bht var49 = var46.gt;
         bS var52 = var46.gu;
         if (var49.l() || var39.contains(var49)) {
            this.ac = true;
            this.l.add(var49);
         }

         if (var52 != null && (var52.l() || var40.contains(var52))) {
            this.ac = true;
            this.gj.add(var52);
         }
      }

      this.l.addAll(var39);
      this.gj.addAll(var40);
      this.gb.b();
   }

   private Set<cq> G(cj var1) {
      bhw var2 = new bhw();
      cj var3 = new cj(var1.n() & -16, var1.o() & -16, var1.p() & -16);

      for (cj.a var5 : cj.b(var3, var3.a(15, 15, 15))) {
         if (this.gi.p(var5).c().c()) {
            var2.a(var5);
         }
      }

      return var2.b(var1);
   }

   private bht a(cj var1, cj var2, cq var3) {
      cj var4 = var2.a(var3, 16);
      if (ns.a(var1.n() - var4.n()) > this.P * 16) {
         return null;
      } else if (var4.o() < 0 || var4.o() >= 256) {
         return null;
      } else {
         return ns.a(var1.p() - var4.p()) > this.P * 16 ? null : this.gk.a(var4);
      }
   }

   private bS b(cj var1, cj var2, cq var3) {
      cj var4 = var2.a(var3, 16);
      if (ns.a(var1.n() - var4.n()) > this.P * 16) {
         return null;
      } else if (var4.o() < 0 || var4.o() >= 256) {
         return null;
      } else {
         return ns.a(var1.p() - var4.p()) > this.P * 16 ? null : this.gk.H(var4);
      }
   }

   @Override
   public int a(adf var1, double var2, int var4, pk var5) {
      avc.a();
      if (var1 == adf.d) {
         this.gb.a("translucent_sort");
         double var6 = ga.x;
         double var8 = ga.y;
         double var10 = ga.z;
         double var12 = var6 - this.Z;
         double var14 = var8 - this.aa;
         double var16 = var10 - this.ab;
         if (var12 * var12 + var14 * var14 + var16 * var16 > 1.0) {
            this.Z = var6;
            this.aa = var8;
            this.ab = var10;
            int var18 = 0;

            for (bF.a var20 : this.m) {
               if (var20.gt.b.d(var1) && var18++ < 15) {
                  this.N.c(var20.gt);
                  this.gm.c(var20.gu);
               }
            }
         }

         this.gb.b();
      }

      this.gb.a("filterempty");
      int var21 = 0;
      boolean var7 = var1 == adf.d;
      int var22 = var7 ? this.m.size() - 1 : 0;
      int var9 = var7 ? -1 : this.m.size();
      int var23 = var7 ? -1 : 1;

      for (int var11 = var22; var11 != var9; var11 += var23) {
         bF.a var24 = this.m.get(var11);
         bht var13 = var24.gt;
         bS var25 = var24.gu;
         if (!var13.g().b(var1)) {
            var21++;
            this.gn.a(var13, var1);
         }

         if (var7 && var25 != null && !var25.g().b(var1)) {
            var21++;
            this.gn.a(var25);
         }
      }

      this.gb.c("render_" + var1);
      this.a(var1);
      this.gb.b();
      return var21;
   }

   private void a(adf var1) {
      this.h.o.i();
      this.gn.a(var1);
      this.h.o.h();
   }

   @Override
   public void j() {
   }

   @Override
   public void a(float var1, int var2) {
   }

   @Override
   public void b(float var1, int var2) {
   }

   @Override
   public boolean a(double var1, double var3, double var5, float var7) {
      return false;
   }

   @Override
   public void a(long var1) {
      this.ac = this.ac | this.N.a(var1);
      Iterator var3 = this.l.iterator();

      while (var3.hasNext()) {
         bht var4 = (bht)var3.next();
         if (!this.N.a(var4)) {
            break;
         }

         var4.clearNeedsUpdate();
         var3.remove();
      }

      this.ac = this.ac | this.gm.a(var1);
      Iterator var6 = this.gj.iterator();

      while (var6.hasNext()) {
         bS var5 = (bS)var6.next();
         if (!this.gm.a(var5)) {
            break;
         }

         var5.clearNeedsUpdate();
         var6.remove();
      }
   }

   @Override
   public void a(pk var1, float var2) {
   }

   @Override
   public void a(bfx var1, bfd var2, pk var3, float var4) {
   }

   @Override
   public void a(wn var1, auh var2, int var3, float var4) {
   }

   @Override
   public void a(cj var1) {
      int var2 = var1.n();
      int var3 = var1.o();
      int var4 = var1.p();
      this.b(var2 - 1, var3 - 1, var4 - 1, var2 + 1, var3 + 1, var4 + 1);
   }

   @Override
   public void b(cj var1) {
      int var2 = var1.n();
      int var3 = var1.o();
      int var4 = var1.p();
      this.b(var2 - 1, var3 - 1, var4 - 1, var2 + 1, var3 + 1, var4 + 1);
   }

   @Override
   public void a(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.b(var1 - 1, var2 - 1, var3 - 1, var4 + 1, var5 + 1, var6 + 1);
   }

   private void b(int var1, int var2, int var3, int var4, int var5, int var6) {
      if (this.gi != null) {
         XH var7 = this.gi.em();
         this.gk.a(var1 - var7.getX(), var2 - var7.getY(), var3 - var7.getZ(), var4 - var7.getX(), var5 - var7.getY(), var6 - var7.getZ());
      }
   }

   @Override
   public void a(String var1, cj var2) {
   }

   @Override
   public void a(String var1, double var2, double var4, double var6, float var8, float var9) {
   }

   @Override
   public void a(wn var1, String var2, double var3, double var5, double var7, float var9, float var10) {
   }

   @Override
   public void a(int var1, boolean var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
   }

   @Override
   public void a(pk var1) {
   }

   @Override
   public void b(pk var1) {
   }

   @Override
   public void k() {
   }

   @Override
   public void a(int var1, cj var2, int var3) {
   }

   @Override
   public void a(wn var1, int var2, cj var3, int var4) {
   }

   @Override
   public void b(int var1, cj var2, int var3) {
   }

   @Override
   public void m() {
      this.ac = true;
   }

   @aBP
   public static void onLoad(bdb var0) {
      if (!(var0 instanceof ce)) {
         INSTANCE.a((ce)awE.ckW);
         var0.a(INSTANCE);
      }
   }

   public static void d(bdb var0) {
      if (!(var0 instanceof ce)) {
         var0.b(INSTANCE);
      }
   }

   class a {
      bht gt;
      bS gu;
      cq gv;
      Set<cq> gw = EnumSet.noneOf(cq.class);
      int counter;

      a(bht var2, bS var3, cq var4, int var5) {
         this.gt = var2;
         this.gu = var3;
         this.gv = var4;
         this.counter = var5;
      }
   }
}
