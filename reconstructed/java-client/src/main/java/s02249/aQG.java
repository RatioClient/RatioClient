package net.badlion.a;
import mc.*;
import mc.cy;
import mc.adm;
import mc.ads;
import mc.ady;
import mc.afh;
import mc.alz;
import mc.amv;
import mc.amy;
import mc.anm;
import mc.arm;
import mc.ato;
import mc.aug;
import mc.aui;
import mc.ave;
import mc.cj;
import mc.cq;
import mc.pk;
import mc.pt;
import mc.tt;
import mc.wn;


import com.google.common.base.Function;
import com.google.common.collect.Lists;
import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class aQG implements Yc {
   public adm anh() {
      return this.bJN();
   }

   private static final List<arm> cXC = Arrays.asList(arm.j, arm.r);
   private static final Function<pk, UI> cXD = new aQH();
   private final adm fj;

   public aQG(adm var1) {
      this.fj = var1;
   }

   public static cj.a av(int var0, int var1, int var2) {
      df var3 = df.gf();
      cj.a var4 = (cj.a)var3.la;
      if (var4 == null) {
         var4 = new cj.a(var0, var1, var2);
         var3.la = var4;
      } else {
         var4.c(var0, var1, var2);
      }

      return var4;
   }

   @Override
   public String R(int var1, int var2, int var3) {
      return this.fj.b(av(var1, var2, var3)).ah;
   }

   @Override
   public String S(int var1, int var2, int var3) {
      return this.fj.b(av(var1, var2, var3)).ah;
   }

   @Override
   public void r(long var1) {
      this.fj.P().c(var1);
   }

   @Override
   public long anc() {
      return this.fj.L();
   }

   @Override
   public void be(int var1, int var2) {
      amy var3 = this.fj.N().d(var1, var2);
      O.a(var3);
   }

   @Override
   public UP q(UUID var1) {
      wn var2 = this.fj.b(var1);
      return var2 == null ? null : var2.getBadlionEntity();
   }

   @Override
   public XX k(Xk var1) {
      return new aQE(this.fj.p(av(var1.getX(), var1.getY(), var1.getZ())));
   }

   @Override
   public UT l(Xk var1) {
      return new aOy(this.fj.s(av(var1.getX(), var1.getY(), var1.getZ())));
   }

   @Override
   public List<UI> e(double var1, double var3, double var5, double var7, double var9, double var11) {
      List var13 = this.fj.a(pk.class, aug.a(var1, var3, var5, var7, var9, var11));
      return Lists.transform(var13, cXD);
   }

   @Override
   public boolean isClient() {
      return !this.fj.D;
   }

   @Override
   public double and() {
      return this.fj.P().c();
   }

   @Override
   public double ane() {
      return this.fj.P().d();
   }

   @Override
   public double anf() {
      return this.fj.P().e();
   }

   @Override
   public List<UP> ang() {
      return (List<UP>)(List)Lists.transform(this.fj.j, cXD); // jar areturn has no checkcast: unchecked double-cast, javac21-safe
   }

   @Override
   public List<UI> getEntities() {
      return Lists.transform(this.fj.f, cXD);
   }

   @Override
   public UI ea(int var1) {
      pk var2 = this.fj.a(var1);
      return var2 == null ? null : var2.getBadlionEntity();
   }

   public adm bJN() {
      return this.fj;
   }

   @Override
   public Yg m(Xk var1) {
      return new aQN(this.fj.f(av(var1.getX(), var1.getY(), var1.getZ())));
   }

   @Override
   public void a(aOk var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      this.a(var1, var2, var4, var6, var8, var10, var12, false);
   }

   @Override
   public void a(aOk var1, double var2, double var4, double var6, double var8, double var10, double var12, boolean var14) {
      if (var1 == aOk.POPCORN) {
         ave.A().j.a(new v(this.fj, var2, var4, var6, var10));
      } else if (var1 == aOk.SALT) {
         ave.A().j.a(new x(this.fj, var2, var4, var6, var8, var10, var12));
      } else if (var1 == aOk.END_ROD) {
         ave.A().j.a(new u(this.fj, var2, var4, var6, var8, var10, var12));
      } else {
         cy var15 = bec.getParticle(var1);
         if (var15 != null) {
            this.fj.a(var15, var14, var2, var4, var6, var8, var10, var12);
         }
      }
   }

   @Override
   public UI z(float var1, float var2, float var3) {
      tt var4 = new tt(this.fj);
      var4.b(var1, var2, var3);
      var4.k(true);
      this.fj.d(var4);
      return new aOq(var4);
   }

   @Override
   public void m(UI var1) {
      pk var2 = ((aOq)var1).bJe();
      this.fj.e(var2);
   }

   @Override
   public UP eU(String var1) {
      for (wn var3 : this.fj.j) {
         if (var3.e_().equals(var1)) {
            return var3.getBadlionEntity();
         }
      }

      return null;
   }

   @Override
   public XT ani() {
      return XT.fromMinecraftId(this.fj.t.q());
   }

   @Override
   public Xw a(UI var1, Vector3dc var2, Vector3dc var3, int var4, boolean var5) {
      Vector3d var6 = var2.add(var3.x() * var4, var3.y() * var4, var3.z() * var4, new Vector3d());
      return new aQz(this.fj.rayTraceBlocks(new aui(var2.x(), var2.y(), var2.z()), new aui(var6.x(), var6.y(), var6.z()), var5, false, true, var4));
   }

   @Override
   public Xw a(Vector3dc var1, Vector3dc var2) {
      return new aQz(this.fj.a(new aui(var1.x(), var1.y(), var1.z()), new aui(var2.x(), var2.y(), var2.z())));
   }

   @Override
   public avM.a a(Xk var1, boolean var2, boolean var3, boolean var4, int var5) {
      cj var6 = new cj(var1.getX(), var1.getY(), var1.getZ());
      cj var7 = new cj(var1.getX(), var1.getY() - 1, var1.getZ());
      bdb var8 = ave.A().f;
      amy var9 = var8.f(var6);
      alz var10 = var9.g(var6);
      alz var11 = var9.g(var7);
      ady var12 = this.fj.b(var6);
      if (!var4 || !(var12.g() <= 0.0F) && !var12.a(pt.a).isEmpty()) {
         if (!var2 && var10.c().t().d()) {
            return avM.a.NONE;
         } else if (!var10.c().b((adm)var8, var6, cq.b)) {
            return avM.a.NONE;
         } else if (!var11.c().o()) {
            return avM.a.NONE;
         } else if (cXC.contains(var11.c().t())) {
            return avM.a.NONE;
         } else if (var9.a(ads.b, var6) > var5) {
            return avM.a.NONE;
         } else if (var9.a(ads.a, var6) <= var5) {
            return avM.a.BLOCK_LIGHT;
         } else {
            return !var3 ? avM.a.NONE : avM.a.SKY_LIGHT;
         }
      } else {
         return avM.a.NONE;
      }
   }

   @Override
   public XW c(Ve var1) {
      return null;
   }

   @Override
   public int eo() {
      return 0;
   }

   @Override
   public int anj() {
      return 0;
   }

   @Override
   public Xj ank() {
      return null;
   }

   @Override
   public float cB(float var1) {
      return this.fj.b(var1);
   }

   @Override
   public int anl() {
      return this.fj.ac();
   }

   @Override
   public float cC(float var1) {
      return this.fj.j(var1);
   }

   @Override
   public float cD(float var1) {
      return this.fj.h(var1);
   }

   @Override
   public Path anm() {
      bpo var1 = ave.A().G();
      return var1 == null ? Paths.get("").toAbsolutePath() : new File(var1.U()).toPath();
   }
}
