package net.badlion.a;
import mc.*;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.UUID;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class aOq implements UI {
   private static final Set<Class<? extends pk>> cTY = Collections.newSetFromMap(new IdentityHashMap<>());
   private final pk cf;
   private Boolean cTZ;

   public aOq(pk var1) {
      this.cf = var1;
   }

   @Override
   public int Wy() {
      return this.cf.F();
   }

   @Override
   public boolean lb() {
      return this.cf.equals(ave.A().h);
   }

   @Override
   public boolean Wz() {
      return this.cf instanceof wn;
   }

   @Override
   public boolean WA() {
      return this.cf instanceof ps;
   }

   @Override
   public boolean WB() {
      return this.cf instanceof ws || this.cf instanceof wy && !(this.cf instanceof xc) && !(this.cf instanceof xb);
   }

   @Override
   public boolean WC() {
      return this.cTZ == null ? (this.cTZ = cTY.contains(this.cf.getClass())) : this.cTZ;
   }

   @Override
   public double lO() {
      return this.cf.s;
   }

   @Override
   public double lP() {
      return this.cf.t;
   }

   @Override
   public double lQ() {
      return this.cf.u;
   }

   @Override
   public double WD() {
      return this.cf.p;
   }

   @Override
   public double WE() {
      return this.cf.q;
   }

   @Override
   public double WF() {
      return this.cf.r;
   }

   @Override
   public double getMinY() {
      return this.cf.f.b;
   }

   @Override
   public void x(double var1, double var3, double var5) {
      this.cf.s = var1;
      this.cf.t = var3;
      this.cf.u = var5;
   }

   @Override
   public float getHeight() {
      return this.cf.K;
   }

   @Override
   public Vector3dc bU(float var1) {
      aui var2 = this.cf.e(var1);
      return new Vector3d(var2.a, var2.b, var2.c);
   }

   @Override
   public float WG() {
      return this.cf.y;
   }

   @Override
   public float WH() {
      return this.cf.z;
   }

   @Override
   public UUID WI() {
      return this.cf.aK();
   }

   @Override
   public void b(VN var1) {
      this.cf.d(((aPx)var1).bJp());
   }

   @Override
   public Vector3dc WJ() {
      aui var1 = this.cf.ap();
      return new Vector3d(var1.a, var1.b, var1.c);
   }

   @Override
   public Vector3dc WK() {
      float var1 = -this.cf.y * (float) (Math.PI / 180.0) - (float) Math.PI;
      float var2 = (-this.cf.z + 90.0F) * (float) (Math.PI / 180.0);
      float var3 = ns.b(var1);
      float var4 = ns.a(var1);
      float var5 = -ns.b(var2);
      float var6 = ns.a(var2);
      return new Vector3d(var4 * var5, var6, var3 * var5);
   }

   @Override
   public void b(String var1, float var2, float var3) {
      this.cf.a(var1, var2, var3);
   }

   @Override
   public boolean WL() {
      return this.cf instanceof um;
   }

   @Override
   public boolean WM() {
      return this.cf.l_();
   }

   @Override
   public String WN() {
      return this.cf.aM();
   }

   @Override
   public String getName() {
      return this.cf.e_();
   }

   @Override
   public void refreshDisplayNameCache() {
      this.cf.refreshDisplayNameCache();
   }

   @Override
   public boolean WO() {
      return this.cf instanceof vu;
   }

   @Override
   public int WP() {
      return this.cf instanceof wb ? ((wb)this.cf).cm() : 0;
   }

   @Override
   public boolean WQ() {
      return this.cf instanceof vl;
   }

   @Override
   public boolean WR() {
      return this.cf instanceof wa;
   }

   @Override
   public boolean WS() {
      return this.cf instanceof wa && ((wa)this.cf).cm() == 1;
   }

   @Override
   public boolean WT() {
      return this.cf instanceof vw;
   }

   @Override
   public boolean WU() {
      return this.cf instanceof tk;
   }

   @Override
   public boolean WV() {
      return this.cf instanceof vz;
   }

   @Override
   public boolean WW() {
      return this.cf instanceof uz;
   }

   @Override
   public boolean Xa() {
      return this.cf instanceof uo;
   }

   @Override
   public Ve WX() {
      return this.WW() ? ((uz)this.cf).l().getBadlionItemStack().kC() : null;
   }

   @Override
   public Vg WY() {
      return this.WW() ? ((uz)this.cf).l().getBadlionItemStack() : null;
   }

   @Override
   public int WZ() {
      return this.cf.W;
   }

   @Override
   public Vg Xb() {
      if (this.Xa()) {
         zx var1 = ((uo)this.cf).o();
         if (var1 != null) {
            return var1.getBadlionItemStack();
         }
      }

      return null;
   }

   @Override
   public Xe Xc() {
      return this.Xa() ? Xe.valueOf(((uo)this.cf).b.name()) : null;
   }

   @Override
   public int Xd() {
      return this.Xa() ? ((uo)this.cf).p() : 0;
   }

   @Override
   public UI Xe() {
      pk var1 = this.cf.m;
      return var1 == null ? null : var1.getBadlionEntity();
   }

   @Override
   public boolean Xf() {
      return this.cf instanceof we;
   }

   @Override
   public boolean zM() {
      return this.cf.ax();
   }

   @Override
   public double f(UI var1) {
      return this.cf.h(((aOq)var1).cf);
   }

   @Override
   public double a(Xk var1) {
      return this.cf.b((cj)var1.ajl());
   }

   @Override
   public boolean Xg() {
      return this.cf.V();
   }

   @Override
   public double Xh() {
      return this.cf.v;
   }

   @Override
   public double Xi() {
      return this.cf.w;
   }

   @Override
   public double Xj() {
      return this.cf.x;
   }

   @Override
   public boolean Xk() {
      return this.cf instanceof vo;
   }

   public pk bJe() {
      return this.cf;
   }

   @Override
   public int hashCode() {
      return this.cf.hashCode();
   }

   @Override
   public boolean Xl() {
      return this.cf instanceof ua;
   }

   @Override
   public boolean Xm() {
      return this.cf instanceof wc;
   }

   @Override
   public boolean Xn() {
      return this.cf instanceof vm;
   }

   @Override
   public boolean Xo() {
      return this.cf instanceof wv;
   }

   @Override
   public boolean Xp() {
      return this.cf instanceof ty;
   }

   @Override
   public boolean Xq() {
      return this.cf instanceof vr;
   }

   @Override
   public boolean Xr() {
      return this.cf instanceof aQ;
   }

   @Override
   public float Xs() {
      return ((pr)this.cf).bn();
   }

   @Override
   public boolean Xt() {
      return ((pr)this.cf).bJ();
   }

   @Override
   public double Xu() {
      return this.cf.P;
   }

   @Override
   public double Xv() {
      return this.cf.Q;
   }

   @Override
   public double Xw() {
      return this.cf.R;
   }

   @Override
   public Yc kA() {
      return this.cf.o.getBadlionWorld();
   }

   @Override
   public int Xx() {
      return this.cf instanceof vj ? ((vj)this.cf).a : -1;
   }

   @Override
   public void dO(String var1) {
      this.cf.a(var1);
      this.cf.H().b(3, (byte)1);
   }

   @Override
   public void B(aCN var1) {
      this.cf.nametagTextColor = var1;
   }

   @Override
   public boolean Xy() {
      return this.cf instanceof vn;
   }

   @Override
   public boolean Xz() {
      return this.cf instanceof uk;
   }

   @Override
   public boolean XA() {
      return this.cf instanceof ug;
   }

   @Override
   public boolean isDead() {
      return this.cf.I;
   }

   @Override
   public Vg XB() {
      return this.cf instanceof um ? new aOO(((um)this.cf).q(3)) : null;
   }

   @Override
   public Xi XC() {
      return new aQs(this.cf.f);
   }

   @Override
   public boolean XD() {
      if (this.Xf()) {
         return ((we)this.cf).j_();
      } else {
         return this.cf instanceof ph ? ((ph)this.cf).j_() : false;
      }
   }

   @Override
   public boolean XE() {
      return false;
   }

   @Override
   public NA XF() {
      return this.cf.nameTagHolder;
   }

   @Override
   public MC XG() {
      return this.cf.renderInstance;
   }

   @Override
   public void b(MC var1) {
      this.cf.renderInstance = var1;
   }

   @Override
   public void dz(boolean var1) {
      this.cf.inFrustum = var1;
   }

   @Override
   public boolean XH() {
      return this.cf.inFrustum;
   }

   @Override
   public net.badlion.clientcommon.util.bK XI() {
      return this.cf.cullingQuery;
   }

   @Override
   public void a(net.badlion.clientcommon.util.bK var1) {
      this.cf.cullingQuery = var1;
   }

   @Override
   public boolean XJ() {
      return this.cf instanceof ur;
   }

   @Override
   public boolean XK() {
      return this.cf instanceof xa;
   }

   @Override
   public UI XL() {
      return this.XJ() ? ((ur)this.cf).b.getBadlionEntity() : null;
   }

   @Override
   public boolean XM() {
      return this.cf.au();
   }

   @Override
   public String XN() {
      return null;
   }

   @Override
   public boolean XO() {
      return this.cf.aN();
   }

   @Nullable
   @Override
   public XX XP() {
      return this.cf instanceof uy ? new aQE(((uy)this.cf).l()) : null;
   }

   @Override
   public boolean XQ() {
      return this.cf instanceof tm;
   }

   @Override
   public int XR() {
      if (this.cf instanceof tm) {
         return ((tm)this.cf).cr() ? 1 : 0;
      } else {
         return -1;
      }
   }

   @Override
   public int QQ() {
      return this.cf instanceof ph ? ((ph)this.cf).l() : -1;
   }

   @Override
   public boolean e(Vg var1) {
      if (this.cf instanceof tm) {
         ((tm)this.cf).d(((aOO)var1).bJi());
      }

      return false;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         aOq var2 = (aOq)var1;
         return this.cf.equals(var2.cf);
      } else {
         return false;
      }
   }

   static {
      cTY.add(wc.class);
      cTY.add(vm.class);
      cTY.add(vw.class);
      cTY.add(vo.class);
      cTY.add(ty.class);
      cTY.add(vl.class);
      cTY.add(vn.class);
      cTY.add(vu.class);
      cTY.add(vp.class);
      cTY.add(vt.class);
      cTY.add(vr.class);
      cTY.add(vz.class);
      cTY.add(wb.class);
      cTY.add(wd.class);
      cTY.add(wa.class);
      cTY.add(we.class);
      cTY.add(ug.class);
      cTY.add(uk.class);
      cTY.add(vs.class);
   }
}
