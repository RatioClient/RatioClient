package net.badlion.a;
import mc.*;
import mc.zx;
import mc.dn;
import mc.adm;
import mc.adp;
import mc.afh;
import mc.akw;
import mc.amy;
import mc.ato;
import mc.auk;
import mc.aul;
import mc.aum;
import mc.auo;
import mc.ave;
import mc.avh;
import mc.cj;
import mc.cq;
import mc.ek;
import mc.em;
import mc.ff;
import mc.fi;
import mc.fk;
import mc.fl;
import mc.fn;
import mc.fo;
import mc.fp;
import mc.gg;
import mc.gj;
import mc.gp;
import mc.gt;
import mc.gx;
import mc.gz;
import mc.gz.a;
import mc.ha;
import mc.hd;
import mc.hf;
import mc.hg;
import mc.hi;
import mc.hj;
import mc.hk;
import mc.hl;
import mc.hn;
import mc.hq;
import mc.hr;
import mc.hs;
import mc.ht;
import mc.ib;
import mc.lf;
import mc.ns;
import mc.pf;
import mc.pi;
import mc.pk;
import mc.pp;
import mc.pr;
import mc.ps;
import mc.pz;
import mc.uf;
import mc.um;
import mc.uo;
import mc.up;
import mc.uq;
import mc.ur;
import mc.ux;
import mc.uy;
import mc.uz;
import mc.va;
import mc.vj;
import mc.wm;
import mc.wn;
import mc.wq;
import mc.wr;
import mc.ws;
import mc.wt;
import mc.ww;
import mc.wx;
import mc.wz;
import mc.xa;
import mc.xb;
import mc.xc;
import mc.xd;


import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import com.google.gson.JsonObject;
import io.netty.buffer.Unpooled;
import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.locks.Lock;
import net.badlion.clientcommon.emotes.emotes.Emote;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.logging.log4j.LogManager;

public class aO extends afQ {
   private ek networkManager;
   private zx fe;
   private zx ff;
   private zx fg;
   private zx fh;
   private zx fi;
   private adm fj;

   public aO(aP var1) {
      super(var1);
   }

   @Override
   public void dE() {
      if (this.networkManager != null && this.networkManager.g() && this.networkManager.i() instanceof bcy) {
         bew var1 = ave.A().h;
         bda var2 = ave.A().c;
         bdb var3 = ave.A().f;
         bcy var4 = (bcy)this.networkManager.i();
         gt var5 = new gt(var1.F(), var2.l(), var3.P().t(), var1.am, ave.A().t.az, var4.a, var3.G(), var1.cq());
         this.b(var5);
         String var6 = var1.w();
         if (var6 != null) {
            gg var7 = new gg("MC|Brand", new em(Unpooled.buffer()).a(var6));
            this.b(var7);
         }

         ht var19 = new ht(var3.M());
         this.b(var19);
         gx var8 = new gx(var1.bA);
         this.b(var8);
         hi var9 = new hi(var1.bi.c);
         this.b(var9);
         hg var10 = new hg(var3.af(), hg.a.d);
         this.b(var10);
         this.dG();
         fi var11 = new fi(var1.s, var1.t, var1.u, var1.y, var1.z, Collections.emptySet());
         this.b(var11);
         LinkedList<ff> var12 = new LinkedList<ff>();
         this.dF();
         this.fj = var1.e();
         this.a((wn)var1, var12);
         this.b(var12);
         this.ayh();

         for (ff var14 : var12) {
            this.b(var14);
         }

         auo var20 = var3.Z();
         this.b(var20);
         bnk var21 = ave.A().R().e();
         if (var21 instanceof bnc) {
            File var15 = ((bnc)var21).a;

            try {
               byte[] var16 = Files.readAllBytes(var15.toPath());
               String var17 = DigestUtils.shaHex(var16);
               this.b(new hd("~~replay~~", var17));
               this.jC.a(var16, var17);
            } catch (Exception var18) {
               afQ.LOGGER.error("Could not save resource pack", var18);
            }
         }
      }
   }

   public void dF() {
      if (ave.A().u() != null) {
         gz var1 = new gz(a.a);

         for (bdc var4 : ave.A().u().d()) {
            var1.b.add(new gz.b(var4.a(), var4.c(), var4.b(), var4.k()));
         }

         for (pk var7 : ave.A().f.f) {
            if (var7 instanceof bex) {
               bex var5 = (bex)var7;
               var1.b.add(new gz.b(var5.cd(), 0, adp.a.d, var7.f_()));
            }
         }

         this.b(var1);
      }
   }

   public void b(auo var1) {
      HashSet var2 = Sets.newHashSet();

      for (aul var4 : var1.g()) {
         this.b(new hr(var4, 0));
      }

      for (int var7 = 0; var7 < 19; var7++) {
         auk var8 = var1.a(var7);
         if (var8 != null && !var2.contains(var8)) {
            for (ff var6 : this.a(var1, var8)) {
               this.b(var6);
            }

            var2.add(var8);
         }
      }
   }

   private List<ff> a(auo var1, auk var2) {
      ArrayList var3 = Lists.newArrayList();
      var3.add(new hq(var2, 0));

      for (int var4 = 0; var4 < 19; var4++) {
         if (var1.a(var4) == var2) {
            var3.add(new hj(var4, var2));
         }
      }

      for (aum var5 : var1.i(var2)) {
         var3.add(new hs(var5));
      }

      return var3;
   }

   public void dG() {
      List var1 = ave.A().f.b.d;
      if (!var1.isEmpty()) {
         gp var2 = new gp(var1);
         this.b(var2);

         for (amy var4 : (java.util.List<amy>)var1) {
            for (akw var6 : var4.r().values()) {
               ff var7 = var6.y_();
               if (var7 != null) {
                  this.b(var7);
               }
            }
         }
      }
   }

   public void b(List<ff> var1) {
      for (pk var4 : ave.A().f.f) {
         if (var4 instanceof wn) {
            o var5 = ((wn)var4).controller;
            if (var5.cB()) {
               Emote var6 = var5.co;
               if (var6 != null) {
                  int var7 = db.getInstance().fk().ac(var6.id);
                  if (var7 != -1) {
                     JsonObject var8 = new JsonObject();
                     var8.addProperty("infinite", var5.cn.pw);
                     db.getInstance().fC().ayk().a(new net.badlion.clientcommon.type.cosmetics.response.g(var4.aK(), aNH.EMOTE, var7).r(var8).f(var5.cn.pt));
                  }
               }
            }
         }

         if (!(var4 instanceof bew)) {
            LogManager.getLogger().info("Saving entity packets: " + var4.getClass().getName());
            this.a(var4, var1);
         }
      }
   }

   public void a(wn var1, List<ff> var2) {
      if (this.jC.isRecording()) {
         this.a((pk)var1, var2);
      }
   }

   public void b(ff var1) {
      db.getInstance().fC().d(new aN(var1));
   }

   public void a(ek var1) {
      this.networkManager = var1;
   }

   private void a(pk var1, List<ff> var2) {
      ff var3 = this.y(var1);
      this.b(var3);
      if (!var1.H().d()) {
         this.b(new hk(var1.F(), var1.H(), true));
      }

      dn var4 = var1.aV();
      if (var4 != null) {
         this.b(new gj(var1.F(), var4));
      }

      if (!(var3 instanceof fn)) {
      }

      if (var1.m != null) {
         if (var2 != null) {
            var2.add(new hl(0, var1, var1.m));
         } else {
            this.b(new hl(0, var1, var1.m));
         }
      }

      if (var1 instanceof ps && ((ps)var1).cd() != null) {
         if (var2 != null) {
            var2.add(new hl(1, var1, ((ps)var1).cd()));
         } else {
            this.b(new hl(1, var1, ((ps)var1).cd()));
         }
      }

      if (var1 instanceof pr) {
         for (int var5 = 0; var5 < 5; var5++) {
            zx var6 = ((pr)var1).p(var5);
            if (var6 != null) {
               this.b(new hn(var1.F(), var5, var6));
            }
         }
      }

      if (var1 instanceof wn) {
         wn var8 = (wn)var1;
         if (var8.bJ()) {
            this.b(new ha(var8, new cj(var1)));
         }
      }

      if (var1 instanceof pr) {
         pr var9 = (pr)var1;

         for (pf var7 : var9.bl()) {
            this.b(new ib(var1.F(), var7));
         }
      }

      if (var1 instanceof wn) {
         int var10 = ns.d(var1.y * 256.0F / 360.0F);
         hf var12 = new hf(var1, (byte)var10);
         this.b(var12);
      }
   }

   public ff y(pk var1) {
      if (var1.I) {
         LogManager.getLogger().warn("Fetching addPacket for removed entity");
      }

      if (var1 instanceof uz) {
         return new fk(var1, 2, 1);
      } else if (var1 instanceof wn) {
         return new fp((wn)var1);
      } else if (var1 instanceof va) {
         va var10 = (va)var1;
         return new fk(var1, 10, var10.s().a());
      } else if (var1 instanceof ux) {
         return new fk(var1, 1);
      } else if (var1 instanceof pi) {
         return new fn((pr)var1);
      } else if (var1 instanceof ur) {
         wn var9 = ((ur)var1).b;
         return new fk(var1, 90, var9 != null ? var9.F() : var1.F());
      } else if (var1 instanceof wq) {
         pk var8 = ((wq)var1).c;
         return new fk(var1, 60, var8 != null ? var8.F() : var1.F());
      } else if (var1 instanceof wx) {
         return new fk(var1, 61);
      } else if (var1 instanceof xc) {
         return new fk(var1, 73, ((xc)var1).o());
      } else if (var1 instanceof xb) {
         return new fk(var1, 75);
      } else if (var1 instanceof xa) {
         return new fk(var1, 65);
      } else if (var1 instanceof wr) {
         return new fk(var1, 72);
      } else if (var1 instanceof wt) {
         return new fk(var1, 76);
      } else if (var1 instanceof ws) {
         ws var7 = (ws)var1;
         fk var12 = null;
         byte var15 = 63;
         if (var1 instanceof ww) {
            var15 = 64;
         } else if (var1 instanceof xd) {
            var15 = 66;
         }

         if (var7.a != null) {
            var12 = new fk(var1, var15, ((ws)var1).a.F());
         } else {
            var12 = new fk(var1, var15, 0);
         }

         var12.d((int)(var7.b * 8000.0));
         var12.e((int)(var7.c * 8000.0));
         var12.f((int)(var7.d * 8000.0));
         return var12;
      } else if (var1 instanceof wz) {
         return new fk(var1, 62);
      } else if (var1 instanceof vj) {
         return new fk(var1, 50);
      } else if (var1 instanceof uf) {
         return new fk(var1, 51);
      } else if (var1 instanceof uy) {
         uy var6 = (uy)var1;
         return new fk(var1, 70, afh.f(var6.l()));
      } else if (var1 instanceof um) {
         return new fk(var1, 78);
      } else if (var1 instanceof uq) {
         return new fo((uq)var1);
      } else if (var1 instanceof uo) {
         uo var5 = (uo)var1;
         fk var11 = new fk(var1, 71, var5.b.b());
         cj var14 = var5.n();
         var11.a(ns.d(var14.n() * 32));
         var11.b(ns.d(var14.o() * 32));
         var11.c(ns.d(var14.p() * 32));
         return var11;
      } else if (var1 instanceof up) {
         up var2 = (up)var1;
         fk var3 = new fk(var1, 77);
         cj var4 = var2.n();
         var3.a(ns.d(var4.n() * 32));
         var3.b(ns.d(var4.o() * 32));
         var3.c(ns.d(var4.p() * 32));
         return var3;
      } else if (var1 instanceof pp) {
         return new fl((pp)var1);
      } else {
         throw new IllegalArgumentException("Don't know how to add " + var1.getClass() + "!");
      }
   }

   @Override
   public void tick() {
      bew var1 = ave.A().h;
      if (var1 != null) {
         Lock var2 = this.jC.ays();
         var2.lock();

         try {
            if (var1.e() != this.fj) {
               this.fj = var1.e();
               this.a(var1, null);
            }

            if (var1.bi.h() != this.fe) {
               this.fe = var1.bi.h();
               this.b(new hn(var1.F(), 0, this.fe));
            }

            if (var1.bi.b[0] != this.ff) {
               this.ff = var1.bi.b[0];
               this.b(new hn(var1.F(), 1, this.ff));
            }

            if (var1.bi.b[1] != this.fg) {
               this.fg = var1.bi.b[1];
               this.b(new hn(var1.F(), 2, this.fg));
            }

            if (var1.bi.b[2] != this.fh) {
               this.fh = var1.bi.b[2];
               this.b(new hn(var1.F(), 3, this.fh));
            }

            if (var1.bi.b[3] != this.fi) {
               this.fi = var1.bi.b[3];
               this.b(new hn(var1.F(), 4, this.fi));
            }
         } finally {
            var2.unlock();
         }
      }
   }
}
