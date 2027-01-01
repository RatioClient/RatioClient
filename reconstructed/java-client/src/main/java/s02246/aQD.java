package net.badlion.a;
import mc.*;
import mc.aap;
import mc.ack;
import mc.ads;
import mc.aez;
import mc.afa;
import mc.afe;
import mc.afg;
import mc.afh;
import mc.adm;
import mc.alz;
import mc.amy;
import mc.aku;
import mc.arm;
import mc.cj;
import mc.yo;
import mc.zw;
import mc.zx;
import mc.ave;
import mc.afi;
import mc.afm;
import mc.afn;
import mc.afr;
import mc.age;
import mc.agf;
import mc.agi;
import mc.agt;
import mc.agu;
import mc.agw;
import mc.ahe;
import mc.ahh;
import mc.ahn;
import mc.ahr;
import mc.aia;
import mc.aib;
import mc.ajj;
import mc.ajs;
import mc.ajt;
import mc.aju;
import mc.ajv;
import mc.akc;
import mc.aki;
import mc.akj;
import mc.akl;
import mc.akm;
import mc.aku;
import mc.alz;
import mc.amy;
import mc.arm;
import mc.cj;
import mc.co;
import mc.jy;
import mc.pe;
import mc.pf;
import mc.wn;
import mc.yl;
import mc.yo;
import mc.za;
import mc.zw;
import mc.zx;
import mc.zy;


import java.util.Arrays;
import java.util.Locale;
import java.util.Optional;
import org.jetbrains.annotations.NotNull;

public class aQD implements XW {
   private final afh block;

   public aQD(afh var1) {
      this.block = var1;
   }

   public afh bJK() {
      return this.block;
   }

   @Override
   public boolean b(XX var1) {
      return this.block.z();
   }

   @Override
   public boolean akl() {
      return this.block == afi.bm || this.block == afi.bl;
   }

   @Override
   public boolean aae() {
      return this.block == afi.aM;
   }

   @Override
   public boolean akm() {
      return this.block == afi.q
         || this.block == afi.p
         || this.block == afi.o
         || this.block == afi.x
         || this.block == afi.aC
         || this.block == afi.aD
         || this.block == afi.bP
         || this.block == afi.ag;
   }

   @Override
   public boolean akn() {
      return this.akm() || this.block == afi.ah || this.block == afi.Z;
   }

   @Override
   public boolean ako() {
      return this.block == afi.aX
         || this.block == afi.co
         || this.block == afi.bB
         || this.block == afi.cG
         || this.block == afi.cH
         || this.block == afi.m
         || this.block == afi.bw
         || this.block == afi.v;
   }

   @Override
   public boolean akp() {
      return this.block == afi.r || this.block == afi.s;
   }

   @Override
   public boolean akq() {
      return this.block == afi.f;
   }

   @Override
   public boolean akr() {
      return this.block == afi.j || this.block == afi.i;
   }

   @Override
   public boolean aks() {
      return this.block == afi.l || this.block == afi.k;
   }

   @Override
   public boolean aad() {
      return this.block == afi.ce;
   }

   @Override
   public boolean akt() {
      return this.block instanceof age;
   }

   @Override
   public boolean aku() {
      return this.block instanceof agu;
   }

   @Override
   public boolean akv() {
      return this.block instanceof afa.a;
   }

   @Override
   public boolean akw() {
      return this.block instanceof afa.b;
   }

   @Override
   public boolean akx() {
      return this.block instanceof ajv;
   }

   @Override
   public boolean aky() {
      return this.block instanceof akm;
   }

   @Override
   public boolean akz() {
      return this.block instanceof afe;
   }

   @Override
   public boolean akA() {
      return this.block instanceof ahr;
   }

   @Override
   public int a(Xk var1, boolean var2) {
      aQt var3 = (aQt)var1;
      amy var4 = ave.A().f.f(var3.bJG());
      return var4.a(var2 ? ads.a : ads.b, var3.bJG().a(0, var3.getY() == 255 ? 0 : 1, 0));
   }

   @Override
   public float akB() {
      bew var1 = ave.A().h;
      float var2 = this.g(var1);
      float var3 = (float)(this.block.g(null, null) * (var1.b(this.block) ? 1.5 : 5.0));
      return var3 / var2;
   }

   @Override
   public float akC() {
      return this.akB() * 5.0F;
   }

   @Override
   public String e(Xk var1) {
      aOO var2 = (aOO)this.f(var1);
      return !var2.isEmpty() && var2.bJi() != null && var2.bJi().b() != null ? var2.getDisplayName() : "";
   }

   @Override
   public Ve akD() {
      return new aOI(zw.a(this.block));
   }

   @NotNull
   @Override
   public Vg f(Xk var1) {
      cj var2 = ((aQt)var1).bJG();
      if (this.block.t() != arm.a && ave.A().f.p(var2).c() != afi.a) {
         zw var3 = this.block.c((adm)ave.A().f, var2);
         if (var3 == null) {
            return aOE.cUp;
         } else {
            afh var4 = var3 instanceof yo && !this.block.M() ? afh.a(var3) : this.block;
            int var5 = var4.j(ave.A().f, var2);
            if (this.block instanceof afa) {
               var5 = ((aku)ave.A().f.s(var2)).b();
            }

            return new aOO(new zx(var3, 1, var5));
         }
      } else {
         return aOE.cUp;
      }
   }

   @Override
   public boolean akE() {
      za var1 = (za)zy.o;
      zx var2 = new zx(var1);
      return var1.a(var2, this.block) != 1.0F;
   }

   @Override
   public boolean akF() {
      yl var1 = (yl)zy.p;
      boolean var2 = var1.a(new zx(var1), this.block) != 1.0;
      boolean var3 = Arrays.asList(afi.f, afi.X, afi.r, afi.s, afi.ae, afi.aU, afi.aZ, afi.bk, afi.au).contains(this.block);
      return var2 || var3 && this.akB() > 0.0F;
   }

   @Override
   public boolean akG() {
      za var1 = (za)zy.n;
      zx var2 = new zx(var1);
      return var1.a(var2, this.block) != 1.0F;
   }

   @Override
   public boolean akH() {
      return false;
   }

   @Override
   public boolean akI() {
      aap var1 = zy.be;
      zx var2 = new zx(var1);
      boolean var3 = this.block.t() == arm.j
         || this.block == afi.G
         || this.block == afi.H
         || this.block instanceof afm && !(this.block instanceof agw) && this.block != afi.g
         || this.block == afi.bn
         || this.block == afi.bS;
      boolean var4 = var1.a(var2, this.block) != 1.0F && this.akB() > 0.0F;
      return var3 || var4;
   }

   @Override
   public boolean akJ() {
      return false;
   }

   private float g(wn var1) {
      zx var2 = var1.bZ();
      float var3 = var1.bZ() != null ? var1.bZ().a(this.block) : 1.0F;
      if (var3 > 1.0F) {
         int var4 = ack.c(var1);
         if (var4 > 0 && var2 != null) {
            var3 += var4 * var4 + 1;
         }
      }

      if (var1.a(pe.e)) {
         var3 *= 1.0F + (var1.b(pe.e).c() + 1) * 0.2F;
      }

      if (var1.a(pe.f)) {
         float var5;
         switch (var1.b(pe.f).c()) {
            case 0:
               var5 = 0.3F;
               break;
            case 1:
               var5 = 0.09F;
               break;
            case 2:
               var5 = 0.0027F;
               break;
            case 3:
            default:
               var5 = 8.1E-4F;
         }

         var3 *= var5;
      }

      if (var1.a(arm.h) && !ack.j(var1)) {
         var3 /= 5.0F;
      }

      if (!var1.C) {
         var3 /= 5.0F;
      }

      return var3;
   }

   @Override
   public boolean akK() {
      return this.block == null || this.block == afi.a;
   }

   @Override
   public boolean afN() {
      return this.block == afi.ae || this.block == afi.cg;
   }

   @Override
   public boolean akL() {
      return this.block == afi.bG;
   }

   @Override
   public boolean akM() {
      return this.block == afi.bF;
   }

   @Override
   public boolean akO() {
      return this.block == afi.F || this.block == afi.J;
   }

   @Override
   public boolean akN() {
      return this.block == afi.bi;
   }

   @Override
   public boolean akP() {
      return this.block == afi.aI;
   }

   @Override
   public boolean akQ() {
      return this.block == afi.cB;
   }

   @Override
   public boolean akR() {
      return this.block instanceof aju;
   }

   @Override
   public boolean akS() {
      return this.block == afi.cJ;
   }

   @Override
   public boolean akT() {
      return this.block == afi.cI;
   }

   @Override
   public boolean akV() {
      return this.block == afi.cA;
   }

   @Override
   public boolean akU() {
      return this.block == afi.bT;
   }

   @Override
   public boolean akW() {
      return this.block == afi.cq;
   }

   @Override
   public boolean aaz() {
      return this.block instanceof afg;
   }

   @Override
   public boolean aax() {
      return this.block == afi.bY;
   }

   @Override
   public boolean akX() {
      return this.block instanceof ahh;
   }

   @Override
   public double b(XX var1, Yc var2, Xk var3) {
      return this.block.B();
   }

   @Override
   public double c(XX var1, Yc var2, Xk var3) {
      return this.block.D();
   }

   @Override
   public double d(XX var1, Yc var2, Xk var3) {
      return this.block.F();
   }

   @Override
   public double e(XX var1, Yc var2, Xk var3) {
      return this.block.C();
   }

   @Override
   public double f(XX var1, Yc var2, Xk var3) {
      return this.block.E();
   }

   @Override
   public double g(XX var1, Yc var2, Xk var3) {
      return this.block.G();
   }

   @Override
   public String akY() {
      return ((jy)afh.c.c(this.block)).toString();
   }

   @Override
   public boolean akZ() {
      return this.block instanceof aki;
   }

   @Override
   public boolean ala() {
      return this.block instanceof akj;
   }

   @Override
   public boolean alb() {
      return this.block == afi.ab;
   }

   @Override
   public boolean alc() {
      return this.block instanceof agt;
   }

   @Override
   public boolean aar() {
      return this.block instanceof ahn;
   }

   @Override
   public boolean ald() {
      return this.block instanceof afr;
   }

   @Override
   public boolean ale() {
      return false;
   }

   @Override
   public boolean alf() {
      return false;
   }

   @Override
   public boolean alg() {
      return this.block instanceof akl;
   }

   @Override
   public boolean aaZ() {
      return this.block instanceof ajs || this.block instanceof ajt;
   }

   @Override
   public boolean alh() {
      return this.block == afi.Z || this.block == afi.bH;
   }

   @Override
   public boolean ali() {
      return this.block == afi.P || this.block == afi.Q;
   }

   @Override
   public boolean alj() {
      return this.block == afi.Q;
   }

   @Override
   public boolean alk() {
      return this.block == afi.ay;
   }

   @Override
   public boolean aaq() {
      return this.block == afi.cv;
   }

   @Override
   public XX all() {
      return new aQE(this.block.Q());
   }

   @Override
   public boolean alm() {
      return this.block instanceof ahe;
   }

   @Override
   public boolean aln() {
      return this.block instanceof agf;
   }

   @Override
   public boolean alo() {
      return false;
   }

   @Override
   public boolean alp() {
      return this.block instanceof aib;
   }

   @Override
   public boolean alq() {
      return false;
   }

   @Override
   public boolean alr() {
      return false;
   }

   @Override
   public boolean als() {
      return false;
   }

   @Override
   public boolean alt() {
      return this.block == afi.aJ || this.block == afi.aH;
   }

   @Override
   public boolean alu() {
      return this.block == afi.aJ;
   }

   @Override
   public boolean alv() {
      return this.block instanceof afm
         && (this.block instanceof agi || this.block instanceof agw || this.block instanceof aia || this.block instanceof ajj || this.block instanceof akc);
   }

   @Override
   public boolean alw() {
      return this.block == afi.ca;
   }

   @Override
   public boolean alx() {
      return false;
   }

   @Override
   public boolean aly() {
      return this.block == afi.aM;
   }

   @Override
   public boolean alz() {
      return this.block == afi.aF;
   }

   @Override
   public boolean isButton() {
      return this.block instanceof afn;
   }

   @Override
   public boolean alA() {
      return false;
   }

   @Override
   public boolean alB() {
      return this.block == afi.bn;
   }

   @Override
   public boolean alC() {
      return this.block == afi.bx;
   }

   @Override
   public boolean alD() {
      return this.block == afi.af;
   }

   @Override
   public boolean alE() {
      return this.block == afi.bm;
   }

   @Override
   public boolean alF() {
      return this.block == afi.bl;
   }

   @Override
   public boolean alG() {
      return this.block == afi.t;
   }

   @Override
   public boolean alH() {
      return false;
   }

   @Override
   public boolean alI() {
      return false;
   }

   @Override
   public boolean alJ() {
      return this.block == afi.aX;
   }

   @Override
   public XS alK() {
      if (this.ali()) {
         return XS.MUSHROOM;
      } else if (this.aae()) {
         return XS.SUGAR_CANE;
      } else if (this.block == afi.cb) {
         return XS.CARROT;
      } else if (this.block == afi.cc) {
         return XS.POTATO;
      } else if (this.block == afi.bN) {
         return XS.COCOA_BEANS;
      } else if (this.block == afi.aU) {
         return XS.PUMPKIN;
      } else if (this.block == afi.bk) {
         return XS.MELON;
      } else if (this.block == afi.aK) {
         return XS.CACTUS;
      } else if (this.block == afi.aj) {
         return XS.WHEAT;
      } else {
         return this.block == afi.bB ? XS.NETHER_WART : XS.NONE;
      }
   }

   @Override
   public boolean alL() {
      return this.block == afi.b;
   }

   @Override
   public boolean alM() {
      return this.block == afi.e;
   }

   @Override
   public boolean alN() {
      return this.block == afi.h;
   }

   @Override
   public boolean alO() {
      return this.block == afi.cn;
   }

   @Override
   public boolean alP() {
      return this.block == afi.cu;
   }

   @Override
   public boolean alQ() {
      return this.block instanceof aez;
   }

   @Override
   public boolean alR() {
      return false;
   }

   @Override
   public boolean alS() {
      return false;
   }

   @Override
   public boolean alT() {
      return false;
   }

   @Override
   public Optional<UX> alU() {
      String var1 = ((jy)afh.c.c(this.block)).a();

      try {
         return Optional.of(UX.valueOf(var1.toUpperCase(Locale.ROOT)));
      } catch (IllegalArgumentException var3) {
         return Optional.empty();
      }
   }

   @Override
   public boolean alV() {
      return false;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 != null && this.getClass() == var1.getClass()) {
         aQD var2 = (aQD)var1;
         return this.block == var2.block;
      } else {
         return false;
      }
   }
}
