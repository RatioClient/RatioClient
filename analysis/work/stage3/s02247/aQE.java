package net.badlion.a;
import mc.*;

import com.google.common.collect.UnmodifiableIterator;
import java.awt.Color;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map.Entry;
import org.jetbrains.annotations.Nullable;

public class aQE implements XX {
   private static final List<zd> cXt = Arrays.asList(zd.e, zd.b, zd.o, zd.m);
   private static final List<zd> cXu = Arrays.asList(zd.e, zd.b, zd.p);
   private final alz cXv;

   public aQE(alz var1) {
      this.cXv = var1;
   }

   @Override
   public XW alW() {
      return new aQD(this.cXv.c());
   }

   public alz bJL() {
      return this.cXv;
   }

   @Override
   public Xe kD() {
      return Xe.values()[((cq)this.cXv.b(age.O)).ordinal()];
   }

   @Override
   public net.badlion.clientcommon.util.au alX() {
      amo var1 = bY.a(this.cXv, "half");
      if (var1 == null) {
         return null;
      } else {
         try {
            return net.badlion.clientcommon.util.au.values()[((ahh.a)this.cXv.b(var1)).ordinal()];
         } catch (Exception var3) {
            return null;
         }
      }
   }

   @Override
   public net.badlion.clientcommon.util.au alY() {
      aju.a var1 = (aju.a)this.cXv.b(aju.b);

      try {
         return net.badlion.clientcommon.util.au.values()[var1.ordinal()];
      } catch (Exception var3) {
         return null;
      }
   }

   @Override
   public net.badlion.clientcommon.util.at alZ() {
      cq var1 = (cq)this.cXv.b(afn.a);

      try {
         return net.badlion.clientcommon.util.at.values()[var1.ordinal()];
      } catch (Exception var3) {
         return null;
      }
   }

   @Override
   public XX a(Yc var1, Xk var2) {
      return new aQE(this.cXv.c().a(this.cXv, ((aQG)var1).bJN(), ((aQt)var2).bJG()));
   }

   @Override
   public boolean ama() {
      return (Boolean)this.cXv.b(agu.a);
   }

   @Override
   public boolean amb() {
      amo var1 = bY.a(this.cXv, "powered");
      return var1 == null ? false : (Boolean)this.cXv.b(var1);
   }

   @Override
   public boolean amd() {
      afh var1 = this.cXv.c();
      if (!(var1 instanceof ajz)) {
         return false;
      } else {
         amo var2 = bY.a(this.cXv, "variant");
         return var2 == null ? false : this.cXv.b(var2) == ajz.a.c;
      }
   }

   @Override
   public boolean amc() {
      afh var1 = this.cXv.c();
      if (!(var1 instanceof ajz)) {
         return false;
      } else {
         amo var2 = bY.a(this.cXv, "variant");
         return var2 == null ? false : this.cXv.b(var2) == ajz.a.a;
      }
   }

   @Override
   public boolean ame() {
      afh var1 = this.cXv.c();
      if (!(var1 instanceof ajy)) {
         return false;
      } else {
         amo var2 = bY.a(this.cXv, "variant");
         return var2 == null ? false : this.cXv.b(var2) == ajy.a.g;
      }
   }

   @Override
   public int amg() {
      if (this.cXv.c() == afi.L) {
         zd var1 = (zd)this.cXv.b(afv.a);
         if (var1 != null) {
            return var1.ordinal();
         }
      }

      return -1;
   }

   @Override
   public Xe g(Xk var1) {
      if (this.cXv.c() instanceof aki) {
         Xe[] var2 = new Xe[]{Xe.SOUTH, Xe.WEST};

         for (Xe var6 : var2) {
            for (int var7 = 1; var7 < 42; var7++) {
               Xk var8 = var1.a(var6, var7);
               XX var9 = db.minecraft.kA().k(var8);
               if (var9.alW().ala()) {
                  if (var9.amh() == var6.getOpposite()) {
                     return var6;
                  }
                  break;
               }

               if (!var9.alW().akZ()) {
                  break;
               }
            }
         }
      }

      return null;
   }

   @Override
   public Xe amh() {
      if (this.cXv.c() instanceof akj) {
         amo var1 = bY.a(this.cXv, "facing");
         if (var1 != null) {
            cq var2 = (cq)this.cXv.b(var1);
            return var2 == null ? null : Xe.valueOf(var2.name());
         }
      }

      return null;
   }

   @Override
   public boolean aml() {
      afh var1 = this.cXv.c();
      return var1 == afi.cu && var1 instanceof afv && this.cXv.b(afv.a) == zd.j
         || var1 instanceof aiu
         || var1 == afi.L && (this.cXv.b(afv.a) == zd.d || this.cXv.b(afv.a) == zd.h);
   }

   @Override
   public boolean amm() {
      afh var1 = this.cXv.c();
      return var1 instanceof ajy && this.cXv.b(ajy.a) == ajy.a.e;
   }

   @Override
   public boolean amn() {
      return this.cXv == null ? false : this.cXv.c().t().a();
   }

   @Override
   public boolean ams() {
      return false;
   }

   @Override
   public int h(Xk var1) {
      return 0;
   }

   @Override
   public boolean amt() {
      return this.cXv.c() instanceof agg;
   }

   @Override
   public boolean amu() {
      return false;
   }

   @Nullable
   @Override
   public XU amv() {
      return null;
   }

   @Override
   public boolean aas() {
      return this.cXv.c() == afi.ct;
   }

   @Override
   public boolean amw() {
      return this.cXv.c() == afi.bQ;
   }

   @Override
   public boolean amx() {
      return this.cXv.c() instanceof afs;
   }

   @Override
   public boolean amy() {
      return this.cXv.c() == afi.cg;
   }

   @Override
   public WS amz() {
      int var1 = ((afs)this.cXv.c()).b;
      return WS.values()[var1];
   }

   @Override
   public boolean amB() {
      return this.cXv.c() instanceof ako;
   }

   @Override
   public long i(Xk var1) {
      throw new UnsupportedOperationException("Not implemented");
   }

   @Override
   public String amC() {
      throw new UnsupportedOperationException("Not implemented");
   }

   @Override
   public Color a(UA var1) {
      return null;
   }

   @Override
   public boolean amE() {
      return this.cXv.c() instanceof ahv && this.cXv.c().t() == arm.h;
   }

   @Override
   public boolean ami() {
      return this.cXv.c() == afi.cu && cXt.contains(this.cXv.b(afv.a));
   }

   @Override
   public boolean amj() {
      return this.cXv.c() == afi.cu && cXu.contains(this.cXv.b(afv.a));
   }

   @Override
   public int amf() {
      amo var1 = bY.a(this.cXv, "variant");
      if (var1 != null) {
         Collection var2 = var1.c();
         int var3 = 0;

         for (Object var5 : var2) {
            if (var5.equals(this.cXv.b(var1))) {
               return var3;
            }

            var3++;
         }
      }

      return -1;
   }

   @Override
   public XU amk() {
      zd var1 = (zd)this.cXv.b(ajs.a);

      try {
         return XU.valueOf(var1.name());
      } catch (IllegalArgumentException var3) {
         return XU.WHITE;
      }
   }

   @Override
   public boolean amo() {
      return this.cXv.c() instanceof afz;
   }

   @Override
   public boolean amp() {
      return this.cXv.c() instanceof ags;
   }

   @Override
   public int amq() {
      return 0;
   }

   @Override
   public boolean amr() {
      return false;
   }

   @Override
   public String getPropertyValue(String var1) {
      if (var1 == null) {
         return null;
      } else {
         UnmodifiableIterator var2 = this.cXv.b().entrySet().iterator();

         while (var2.hasNext()) {
            Entry var3 = (Entry)var2.next();
            amo var4 = (amo)var3.getKey();
            if (var4 != null && var1.equals(var4.a())) {
               Comparable var5 = (Comparable)var3.getValue();
               return var5 == null ? null : var5.toString();
            }
         }

         return null;
      }
   }

   @Override
   public Integer eS(String var1) {
      try {
         return Integer.parseInt(this.getPropertyValue(var1));
      } catch (Exception var3) {
         return null;
      }
   }

   @Override
   public Object amA() {
      return this.cXv;
   }

   @Override
   public boolean c(XX var1) {
      return this.cXv.c().t() == ((aQE)var1).cXv.c().t();
   }

   @Override
   public boolean akK() {
      return this.cXv == afi.a.Q();
   }

   @Override
   public float b(Yc var1, Xk var2) {
      return this.cXv.c().g((adm)var1.anh(), (cj)var2.ajl());
   }

   @Override
   public ane amD() {
      return new ane(new aQl(new jy(this.cXv.c().H.a())), this.cXv.c().H.d(), this.cXv.c().H.e());
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         aQE var2 = (aQE)var1;
         return this.cXv.equals(var2.cXv);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.cXv.hashCode();
   }
}
