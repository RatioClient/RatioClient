package mc;
import mc.adp.a;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import net.badlion.a.abU;
import net.badlion.a.afR;
import net.badlion.a.db;

public class bdb extends adm {
   private bcy a;
   public bcz b;
   private final Set<pk> c = Sets.newHashSet();
   private final Set<pk> d = Sets.newHashSet();

   static Set a(bdb var0) {
      return var0.c;
   }

   static Set b(bdb var0) {
      return var0.d;
   }
   private final HashMap<String, UUID> playerNameToUUID = Maps.newHashMap();
   private final ave I = ave.A();

   static ave c(bdb var0) {
      return var0.I;
   }
   private final Set<adg> J = Sets.newHashSet();

   public bdb(bcy var1, adp var2, int var3, oj var4, nt var5) {
      super(new atx(), new ato(var2, "MpServer"), anm.a(var3), var5, true);
      this.a = var1;
      this.P().a(var4);
      this.B(new cj(8, 64, 8));
      this.t.a(this);
      this.v = this.k();
      this.z = new atz();
      this.B();
      this.C();
   }

   @Override
   public void c() {
      super.c();
      this.a(this.K() + 1L);
      if (this.Q().b("doDaylightCycle")) {
         this.b(this.L() + 1L);
      }

      this.B.a("reEntryProcessing");

      for (int var1 = 0; var1 < 10 && !this.d.isEmpty(); var1++) {
         pk var2 = this.d.iterator().next();
         this.d.remove(var2);
         if (!this.f.contains(var2)) {
            if (db.getInstance().fC().ayw() && var2 instanceof wn) {
               Iterator var3 = this.j.iterator();

               while (var3.hasNext()) {
                  if (var3.next() == var2) {
                     var3.remove();
                  }
               }
            }

            this.d(var2);
         }
      }

      this.B.c("chunkCache");
      this.b.d();
      this.B.c("blocks");
      this.h();
      this.B.b();
   }

   public void a(int var1, int var2, int var3, int var4, int var5, int var6) {
   }

   @Override
   protected amv k() {
      this.b = new bcz(this);
      return this.b;
   }

   @Override
   protected void h() {
      super.h();
      this.J.retainAll(this.E);
      if (this.J.size() == this.E.size()) {
         this.J.clear();
      }

      int var1 = 0;

      for (adg var3 : this.E) {
         if (this.J.add(var3)) {
            int var4 = var3.a * 16;
            int var5 = var3.b * 16;
            this.B.a("getChunk");
            amy var6 = this.a(var3.a, var3.b);
            this.a(var4, var5, var6);
            this.B.b();
            if (++var1 >= 10) {
               return;
            }
         }
      }
   }

   public void b(int var1, int var2, boolean var3) {
      if (var3) {
         this.b.c(var1, var2);
      } else {
         this.b.b(var1, var2);
      }

      if (!var3) {
         this.b(var1 * 16, 0, var2 * 16, var1 * 16 + 15, 256, var2 * 16 + 15);
      }
   }

   @Override
   public boolean d(pk var1) {
      boolean var2 = super.d(var1);
      this.c.add(var1);
      if (!var2) {
         this.d.add(var1);
      } else if (var1 instanceof va) {
         this.I.W().a(new bpd((va)var1));
      }

      if (var1 instanceof bet && var1.aK().version() == 4) {
         this.playerNameToUUID.put(var1.e_(), var1.aK());
      }

      return var2;
   }

   @Override
   public void e(pk var1) {
      afR var2 = db.getInstance().fC();
      if (!(var1 instanceof uo) || !var2.ayv()) {
         super.e(var1);
         this.c.remove(var1);
      }
   }

   @Override
   protected void a(pk var1) {
      super.a(var1);
      if (this.d.contains(var1)) {
         this.d.remove(var1);
      }
   }

   @Override
   protected void b(pk var1) {
      super.b(var1);
      boolean var2 = false;
      if (this.c.contains(var1)) {
         if (var1.ai()) {
            this.d.add(var1);
            var2 = true;
         } else {
            this.c.remove(var1);
         }
      }
   }

   public void a(int var1, pk var2) {
      pk var3 = this.a(var1);
      if (var3 != null) {
         this.e(var3);
      }

      this.c.add(var2);
      var2.d(var1);
      if (!this.d(var2)) {
         this.d.add(var2);
      }

      if (var2 instanceof bet && var2.aK().version() == 4) {
         this.playerNameToUUID.put(var2.e_(), var2.aK());
      }

      this.l.a(var1, var2);
   }

   @Override
   public pk a(int var1) {
      return (pk)(var1 == this.I.h.F() ? this.I.h : super.a(var1));
   }

   public UUID getPlayerUUIDByName(String var1) {
      return this.playerNameToUUID.get(var1);
   }

   public pk e(int var1) {
      pk var2 = (pk)this.l.d(var1);
      if (var2 != null) {
         this.c.remove(var2);
         this.e(var2);
      }

      return var2;
   }

   public boolean b(cj var1, alz var2) {
      int var3 = var1.n();
      int var4 = var1.o();
      int var5 = var1.p();
      this.a(var3, var4, var5, var3, var4, var5);
      return super.a(var1, var2, 3);
   }

   @Override
   public void H() {
      this.a.a().a(new fa("Quitting"));
   }

   @Override
   protected void p() {
   }

   @Override
   protected int q() {
      return this.I.t.c;
   }

   public void b(int var1, int var2, int var3) {
      byte var4 = 16;
      Random var5 = this.s;
      zx var6 = this.I.h.bA();
      boolean var7 = this.I.c.l() == adp.a.c && var6 != null && afh.a(var6.b()) == afi.cv;
      cj.a var8 = new cj.a();

      for (int var9 = 0; var9 < 100; var9++) {
         int var10 = var1 + var5.nextInt(var4) - var5.nextInt(var4);
         int var11 = var2 + var5.nextInt(var4) - var5.nextInt(var4);
         int var12 = var3 + var5.nextInt(var4) - var5.nextInt(var4);
         var8.c(var10, var11, var12);
         alz var13 = this.p(var8);
         var13.c().c(this, var8, var13, var5);
         if (var7 && var13.c() == afi.cv) {
            this.a(cy.J, var10 + 0.5F, var11 + 0.5F, var12 + 0.5F, 0.0, 0.0, 0.0, new int[0]);
         }
      }
   }

   public void a() {
      if (!this.unloadedEntityList.isEmpty()) {
         this.f.removeAll(this.unloadedEntityList);

         for (pk var2 : this.unloadedEntityList) {
            int var3 = var2.ae;
            int var4 = var2.ag;
            if (var2.ad && this.a(var3, var4, true)) {
               this.a(var3, var4).b(var2);
            }

            this.b(var2);
         }

         this.unloadedEntityList.clear();
      }

      for (int var5 = 0; var5 < this.f.size(); var5++) {
         pk var6 = this.f.get(var5);
         if (var6.m != null) {
            if (!var6.m.I && var6.m.l == var6) {
               continue;
            }

            var6.m.l = null;
            var6.m = null;
         }

         if (var6.I) {
            int var7 = var6.ae;
            int var8 = var6.ag;
            if (var6.ad && this.a(var7, var8, true)) {
               this.a(var7, var8).b(var6);
            }

            this.f.remove(var5--);
            this.b(var6);
         }
      }
   }

   @Override
   public c a(b var1) {
      c var2 = super.a(var1);
      var2.a("Forced entities", new bdb$1(this));
      var2.a("Retry entities", new bdb$2(this));
      var2.a("Server brand", new bdb$3(this));
      var2.a("Server type", new bdb$4(this));
      return var2;
   }

   public void a(cj var1, String var2, float var3, float var4, boolean var5) {
      this.a(var1.n() + 0.5, var1.o() + 0.5, var1.p() + 0.5, var2, var3, var4, var5);
   }

   @Override
   public void a(double var1, double var3, double var5, String var7, float var8, float var9, boolean var10) {
      double var11 = this.I.ac().e(var1, var3, var5);
      bpf var13 = new bpf(new jy(var7), var8, var9, (float)var1, (float)var3, (float)var5);
      if (var10 && var11 > 100.0) {
         double var14 = Math.sqrt(var11) / 40.0;
         this.I.W().a(var13, (int)(var14 * 20.0));
      } else {
         this.I.W().a(var13);
      }
   }

   @Override
   public void a(double var1, double var3, double var5, double var7, double var9, double var11, dn var13) {
      this.I.j.a(new bdq.c(this, var1, var3, var5, var7, var9, var11, this.I.j, var13));
   }

   public void a(auo var1) {
      this.C = var1;
   }

   @Override
   public void b(long var1) {
      if (var1 < 0L) {
         var1 = -var1;
         this.Q().a("doDaylightCycle", "false");
      } else {
         this.Q().a("doDaylightCycle", "true");
      }

      super.b(var1);
   }

   @Override
   public float j(float var1) {
      abU var2 = db.getInstance().getWrapper().getActiveModProfile().getWeatherChanger();
      return var2.isEnabled() ? var2.asp() : super.j(var1);
   }

   @Override
   public float h(float var1) {
      abU var2 = db.getInstance().getWrapper().getActiveModProfile().getWeatherChanger();
      return var2.isEnabled() ? var2.ass() : super.h(var1);
   }

   @Override
   public void i() {
      abU var1 = db.getInstance().getWrapper().getActiveModProfile().getWeatherChanger();
      if (var1.asq() && this.j.size() > 0) {
         wn var2 = this.j.get(0);
         if (Math.random() < 0.002 * var1.ast()) {
            double[] var3 = var1.asv();
            var3[0] += var2.s;
            var3[1] += var2.t;
            var3[2] += var2.u;
            this.c(new uv(this, var3[0], var3[1], var3[2]));
            if (var1.asr()) {
               this.a(var3[0], var3[1], var3[2], "ambient.weather.thunder", 10000.0F, 0.8F + this.s.nextFloat() * 0.2F, false);
               this.a(var3[0], var3[1], var3[2], "random.explode", 2.0F, 0.5F + this.s.nextFloat() * 0.2F, false);
            }
         }
      }

      super.i();
   }
}
