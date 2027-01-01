package net.badlion.a;
import mc.*;
import mc.aag;
import mc.zw;
import mc.pf;
import mc.aai;
import mc.aap;
import mc.aaq;
import mc.aay;
import mc.afi;
import mc.cx;
import mc.jy;
import mc.yj;
import mc.yl;
import mc.yn;
import mc.yo;
import mc.yt;
import mc.za;
import mc.zq;
import mc.zr;
import mc.zv;
import mc.zw;
import mc.zy;


import com.google.common.base.Function;
import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

public class aOI implements Ve {
   public zw getItem() {
      return this.bJh();
   }

   private static final Function<pf, Xy> cUt = new aOJ();
   private final zw cUu;

   public aOI(zw var1) {
      this.cUu = var1;
   }

   @Override
   public boolean ZZ() {
      zw var1 = this.cUu;
      return var1 instanceof yo && ((yo)var1).d() == afi.W;
   }

   @Override
   public boolean aaa() {
      return this.cUu.equals(zy.f);
   }

   @Override
   public boolean aab() {
      return this.cUu instanceof aai;
   }

   @Override
   public boolean aac() {
      return this.cUu.equals(zy.aR);
   }

   @Override
   public boolean aad() {
      return this.cUu == zy.bX;
   }

   @Override
   public boolean aae() {
      return this.cUu == zy.aJ;
   }

   @Override
   public boolean aaf() {
      return this.cUu instanceof zv;
   }

   @Override
   public boolean aag() {
      return this.cUu == zy.bv;
   }

   @Override
   public boolean aah() {
      return this.cUu instanceof aag;
   }

   @Override
   public boolean aai() {
      return this.cUu instanceof yl;
   }

   @Override
   public boolean aaj() {
      return this.cUu instanceof aay;
   }

   @Override
   public boolean aak() {
      return false;
   }

   @Override
   public boolean aal() {
      zw var1 = this.cUu;
      return var1 instanceof za || var1 instanceof aay || var1 instanceof yt || var1 instanceof aap || var1 instanceof zr || var1 instanceof zq;
   }

   @Override
   public boolean aam() {
      return this.cUu instanceof aaq;
   }

   @Override
   public List<Xy> f(Vg var1) {
      if (!this.aab()) {
         return null;
      } else {
         List var2 = ((aai)this.cUu).h(((aOO)var1).bJi());
         return var2 == null ? Collections.emptyList() : Lists.transform(var2, cUt);
      }
   }

   @Override
   public int g(Vg var1) {
      return this.cUu.d(((aOO)var1).bJi());
   }

   @Override
   public String h(Vg var1) {
      return this.cUu.a(((aOO)var1).bJi());
   }

   @Override
   public boolean aan() {
      return this.cUu.m();
   }

   public zw bJh() {
      return this.cUu;
   }

   @Override
   public boolean a(Ve var1) {
      return var1 != null && this.cUu == var1.getItem();
   }

   @Override
   public boolean aao() {
      return this.cUu == zy.aK;
   }

   @Override
   public boolean isBlock() {
      return this.cUu instanceof yo;
   }

   @Override
   public String getName() {
      return ((jy)zw.e.c(this.cUu)).a();
   }

   @Override
   public int aap() {
      return zw.b(this.cUu);
   }

   @Override
   public boolean aaq() {
      zw var1 = this.cUu;
      return var1 instanceof yo && ((yo)var1).d() == afi.cv;
   }

   @Override
   public boolean aar() {
      zw var1 = this.cUu;
      return var1 instanceof yo && ((yo)var1).d() == afi.cp;
   }

   @Override
   public boolean aas() {
      zw var1 = this.cUu;
      return var1 instanceof yo && ((yo)var1).d() == afi.ct;
   }

   @Override
   public boolean aat() {
      zw var1 = this.cUu;
      return var1 instanceof yo && ((yo)var1).d() == afi.z;
   }

   @Override
   public boolean aau() {
      return this.cUu == zy.bd;
   }

   @Override
   public String aav() {
      return this.cUu instanceof yj ? ((yj)this.cUu).x_().c() : null;
   }

   @Override
   public String aaw() {
      if (this.cUu instanceof za) {
         return ((za)this.cUu).h();
      } else {
         return this.cUu instanceof aay ? ((aay)this.cUu).h() : null;
      }
   }

   @Override
   public int j(Vg var1) {
      return this.cUu instanceof yj ? ((yj)this.cUu).b(((aOO)var1).bJi()) : 0;
   }

   @Override
   public boolean aax() {
      zw var1 = this.cUu;
      return var1 instanceof yo && ((yo)var1).d() == afi.bY;
   }

   @Override
   public boolean aay() {
      return this.cUu == zy.cd;
   }

   @Override
   public boolean a(Vn var1) {
      switch (var1) {
         case ENDER_CHEST:
            zw var2 = this.cUu;
            return var2 instanceof yo && ((yo)var2).d() == afi.bQ;
         case ARROW:
            return this.cUu == zy.g;
         case SHULKER_BOX:
            return false;
         case AXE:
            return this.cUu instanceof yl;
         case HOE:
            return this.cUu instanceof zv;
         case SHEARS:
            return this.cUu instanceof aap;
         case SHOVEL:
            return this.cUu instanceof aaq;
         case PICKAXE:
            return this.cUu instanceof aag;
         default:
            return false;
      }
   }

   @Override
   public boolean aaz() {
      return this.cUu instanceof yn;
   }

   @Override
   public int aaA() {
      return this.cUu.j();
   }

   @Override
   public String XN() {
      return null;
   }

   @Override
   public Optional<Vl> aaB() {
      String var1 = ((jy)zw.e.c(this.cUu)).a();

      try {
         return Optional.of(Vl.valueOf(var1.toUpperCase(Locale.ROOT)));
      } catch (IllegalArgumentException var3) {
         return Optional.empty();
      }
   }

   @Override
   public int aaC() {
      return this.cUu.b();
   }
}
