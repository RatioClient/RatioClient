package net.badlion.a;
import mc.*;
import mc.auh.a;
import mc.jy;
import mc.nb;
import mc.auh;
import mc.adm;
import mc.adp;
import mc.arm;
import mc.aug;
import mc.auh;
import mc.ave;
import mc.pk;
import mc.ps;
import mc.wl;
import mc.wm;
import mc.wn;


import java.util.UUID;
import org.joml.Vector3d;

public class aQ extends bew implements ahX {
   public aQ(ave var1, adm var2, bcy var3, nb var4) {
      super(var1, var2, var3, var4);
      this.bA.c = true;
      this.bA.b = true;
      db.getInstance().fC().wr().a(this);
      db.getInstance().fI().k(sA.class);
      db.getInstance().getWrapper().getActiveModProfile().getReplay().azq();
   }

   @Override
   public boolean dK() {
      pk var1 = ave.A().ac();
      return var1 != null && !var1.equals(this);
   }

   @Override
   public void m(double var1, double var3, double var5) {
      this.n(this.s + var1, this.t + var3, this.u + var5);
   }

   @Override
   public void n(double var1, double var3, double var5) {
      this.P = this.p = this.s = var1;
      this.Q = this.q = this.t = var3;
      this.R = this.r = this.u = var5;
      float var7 = this.J / 2.0F;
      float var8 = this.K;
      this.a(new aug(var1 - var7, var3, var5 - var7, var1 + var7, var3 + var8, var5 + var7));
   }

   @Override
   public void d(float var1, float var2) {
      this.B = this.z = XG.cz(var1);
      this.A = this.y = var2;
   }

   @Override
   public void t_() {
      ahU var1 = db.getInstance().fC().wr().aBO();
      aga var2 = db.getInstance().fC().ayt();
      if (var2.ayY() != null || var2.ayX() != null) {
         this.a(var2);
      }

      if (var1 instanceof ahY) {
         pk var3 = ave.A().ac();
         if (var3 instanceof wn) {
            this.bi.c = 0;
            this.bi.a[0] = ((wn)var3).bZ();
         }
      }

      if (var1 instanceof ahZ) {
         super.t_();
         this.bA.b = true;
      }
   }

   @Override
   public void forceUpdate() {
      this.W++;
      this.t_();
   }

   @Override
   public void a(aga var1) {
      if (var1.ayX() != null && db.minecraft.kA() != null) {
         for (UP var3 : db.minecraft.kA().ang()) {
            if (var3.WI().equals(var1.ayX().WI())) {
               db.minecraft.d(var3);
               db.getInstance().fC().wr().q(var3);
               break;
            }
         }
      } else if (var1.ayY() != null) {
         this.n(var1.ayY().x, var1.ayY().y, var1.ayY().z);
         this.d(var1.aza(), var1.azb());
      }

      var1.ayZ();
   }

   @Override
   public void dL() {
      this.h = this.f;
      this.i = this.g;
      this.g = this.g + (this.z - this.g) * 0.5F;
      this.f = this.f + (this.y - this.f) * 0.5F;
   }

   @Override
   public Vector3d dM() {
      return new Vector3d(this.s, this.t, this.u);
   }

   @Override
   public float getPitch() {
      return this.B;
   }

   @Override
   public float getYaw() {
      return this.A;
   }

   @Override
   public Vector3d dN() {
      return new Vector3d(this.P, this.Q, this.R);
   }

   @Override
   public void dO() {
      auh var1 = ave.A().s;
      if (var1 != null && var1.a == Enum.valueOf(a.class, "c") && var1.d != null && (var1.d instanceof wn || var1.d instanceof ps)) {
         db.getInstance().fC().wr().q(var1.d.getBadlionEntity());
      }
   }

   @Override
   public boolean dP() {
      pk var1 = ave.A().ac();
      return var1 != null && !var1.equals(this) && var1 instanceof wn;
   }

   @Override
   public UI F(int var1) {
      pk var2 = this.o.a(var1);
      return var2 == null ? null : var2.getBadlionEntity();
   }

   @Override
   public boolean ad() {
      return false;
   }

   @Override
   public boolean ae() {
      return false;
   }

   public boolean a(cj var1, cq var2, zx var3) {
      return false;
   }

   @Override
   public void Z() {
   }

   @Override
   public boolean v() {
      if (!this.dK()) {
         return false;
      } else {
         UUID var1 = db.minecraft.Vj().WI();
         bdc var2 = ave.A().u().a(var1);
         return var2 != null && var2.b() == adp.a.e;
      }
   }

   @Override
   public boolean ax() {
      return this.dK() ? ave.A().ac().ax() : true;
   }

   @Override
   public boolean aj() {
      return this.dK() ? ave.A().ac().aj() : false;
   }

   @Override
   public boolean a(arm var1) {
      return this.dK() ? ave.A().ac().a(var1) : false;
   }

   @Override
   public boolean at() {
      return this.dK() ? ave.A().ac().at() : false;
   }

   @Override
   public boolean ab() {
      return this.dK() ? ave.A().ac().ab() : false;
   }

   @Override
   public boolean V() {
      return this.dK() ? ave.A().ac().V() : false;
   }

   @Override
   public jy i() {
      pk var1 = ave.A().ac();
      return var1 != null && !var1.equals(this) && var1 instanceof bet ? ((bet)var1).i() : super.i();
   }

   @Override
   public String l() {
      pk var1 = this.c.ac();
      return var1 != null && !var1.equals(this) && var1 instanceof bet ? ((bet)var1).l() : super.l();
   }

   @Override
   public float l(float var1) {
      pk var2 = ave.A().ac();
      return var2 != null && !var2.equals(this) && var2 instanceof wn ? ((wn)var2).l(var1) : 0.0F;
   }
}
