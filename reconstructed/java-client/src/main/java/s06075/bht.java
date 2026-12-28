package mc;
import mc.cj.a;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import net.badlion.a.aQq;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.hooks.c;
import net.badlion.clientcommon.mods.render.w;
import org.joml.Vector3i;

public class bht {
   private static final adf[] BLOCK_LAYERS = adf.values();
   protected adm d;

   protected static adm d(bht var0) {
      return var0.d;
   }
   private final bfr e;
   public static int a;
   private final cj f = new a();
   public bhq b = bhq.a;
   private final ReentrantLock g = new ReentrantLock();
   private final ReentrantLock h = new ReentrantLock();
   private bhn i = null;
   private final Set<akw> j = Sets.newHashSet();
   private final int k;
   private final bmt[] m = new bmt[BLOCK_LAYERS.length];
   public aug c;
   private int n = -1;
   public boolean o = true;
   private EnumMap<cq, cj> p = Maps.newEnumMap(cq.class);

   public bht(adm var1, bfr var2, cj var3, int var4) {
      this.d = var1;
      this.e = var2;
      this.k = var4;
      if (!var3.equals(this.j())) {
         this.a(var3);
      }

      if (bqs.f()) {
         for (int var5 = 0; var5 < BLOCK_LAYERS.length; var5++) {
            this.m[var5] = new bmt(bms.a);
         }
      }
   }

   public boolean a(int var1) {
      if (this.n == var1) {
         return false;
      } else {
         this.n = var1;
         return true;
      }
   }

   public bmt b(int var1) {
      return this.m[var1];
   }

   public void setPosition(int var1, int var2, int var3) {
      this.h();
      ((a)this.f).c(var1, var2, var3);
      this.c = new aug(var1, var2, var3, var1 + 16, var2 + 16, var3 + 16);

      for (cq var7 : cq.n) {
         this.p.put(var7, this.f.a(var7, 16));
      }

      this.m();
   }

   public void a(cj var1) {
      this.setPosition(var1.n(), var1.o(), var1.p());
   }

   public void a(float var1, float var2, float var3, bhn var4) {
      bhq var5 = var4.c();
      if (var5.c() != null && !var5.b(adf.d)) {
         this.a(var4.d().a(adf.d), this.f);
         var4.d().a(adf.d).a(var5.c());
         this.a(adf.d, var1, var2, var3, var4.d().a(adf.d), var5);
      }
   }

   protected bff createRegionRenderCache(adm var1, cj var2, cj var3, int var4) {
      return new bff(this.d, var2, var3, var4);
   }

   public void b(float var1, float var2, float var3, bhn var4) {
      bhq var5 = new bhq();
      boolean var6 = true;
      cj var7 = new cj(this.f);
      cj var8 = var7.a(15, 15, 15);
      var4.f().lock();

      bff var9;
      try {
         if (var4.a() != bhn.a.b) {
            return;
         }

         var9 = this.createRegionRenderCache(this.d, var7.a(-1, -1, -1), var8.a(1, 1, 1), 1);
         var4.a(var5);
      } finally {
         var4.f().unlock();
      }

      bhw var10 = new bhw();
      HashSet var11 = Sets.newHashSet();
      net.badlion.clientcommon.hooks.c.aoz.remove(new Vector3i(this.f.n() >> 4, this.f.o() / 16, this.f.p() >> 4));
      w var12 = Wrapper.getInstance().getActiveModProfile().getBedColorChanger();
      if (!var9.W()) {
         a++;
         boolean[] var13 = new boolean[BLOCK_LAYERS.length];
         bgd var14 = ave.A().ae();

         for (a var16 : cj.b(var7, var8)) {
            alz var17 = var9.p(var16);
            afh var18 = var17.c();
            if (var18.c()) {
               var10.a(var16);
            }

            boolean var19 = var12.gi(var18 instanceof afg);
            if (var18.z() || var19) {
               Object var20;
               if (var19) {
                  cj var21 = new cj(var16);
                  var20 = new aQq(zd.o, var21, this.d);
                  var5.a((akw)var20);
                  var11.add(var20);
               } else {
                  var20 = var9.s(new cj(var16));
               }

               bhd var41 = bhc.a.b((akw)var20);
               if (var20 != null && var41 != null) {
                  var5.a((akw)var20);
                  if (var41.a()) {
                     var11.add(var20);
                  }
               }
            }

            if (!var19) {
               adf var40 = var18.m();
               int var42 = var40.ordinal();
               if (var18.b() != -1) {
                  bfd var22 = var4.d().a(var42);
                  if (!var5.d(var40)) {
                     var5.c(var40);
                     this.a(var22, var7);
                  }

                  var13[var42] |= var14.a(var17, var16, var9, var22);
               }
            }
         }

         for (adf var38 : adf.values()) {
            if (var13[var38.ordinal()]) {
               var5.a(var38);
            }

            if (var5.d(var38)) {
               this.a(var38, var1, var2, var3, var4.d().a(var38), var5);
            }
         }

         for (adf var39 : adf.values()) {
            if (var4.d().a(var39).n) {
               throw new RuntimeException("All world renderers should be finished drawing by now. Layer used:" + var13[var39.ordinal()]);
            }
         }
      }

      var5.a(var10.a());
      this.g.lock();

      try {
         HashSet var30 = Sets.newHashSet(var11);
         HashSet var31 = Sets.newHashSet(this.j);
         var30.removeAll(this.j);
         var31.removeAll(var11);
         this.j.clear();
         this.j.addAll(var11);
         this.e.a(var31, var30);
      } finally {
         this.g.unlock();
      }
   }

   protected void b() {
      this.g.lock();

      try {
         if (this.i != null && this.i.a() != bhn.a.d) {
            this.i.e();
            this.i = null;
         }
      } finally {
         this.g.unlock();
      }
   }

   public ReentrantLock c() {
      return this.g;
   }

   public bhn d() {
      this.g.lock();

      bhn var1;
      try {
         this.b();
         this.i = new bhn(this, bhn.b.a);
         var1 = this.i;
      } finally {
         this.g.unlock();
      }

      return var1;
   }

   public bhn e() {
      this.g.lock();

      bhn var2;
      try {
         if (this.i != null && this.i.a() == bhn.a.a) {
            return null;
         }

         if (this.i != null && this.i.a() != bhn.a.d) {
            this.i.e();
            this.i = null;
         }

         this.i = new bhn(this, bhn.b.b);
         this.i.a(this.b);
         bhn var1 = this.i;
         var2 = var1;
      } finally {
         this.g.unlock();
      }

      return var2;
   }

   protected void a(bfd var1, cj var2) {
      var1.a(7, bms.a);
      var1.c((double)(-var2.n()), (double)(-var2.o()), (double)(-var2.p()));
   }

   protected void a(adf var1, float var2, float var3, float var4, bfd var5, bhq var6) {
      if (var1 == adf.d && !var6.b(var1)) {
         var5.a(var2, var3, var4);
         var6.a(var5.a());
      }

      var5.e();
   }

   private void m() {
   }

   public void f() {
      bfl.b(-8.0F, -8.0F, -8.0F);
      bfl.a(1.000001F, 1.000001F, 1.000001F);
      bfl.b(8.0F, 8.0F, 8.0F);
   }

   public bhq g() {
      return this.b;
   }

   public void a(bhq var1) {
      this.h.lock();

      try {
         this.b = var1;
      } finally {
         this.h.unlock();
      }
   }

   public void h() {
      this.b();
      this.b = bhq.a;
   }

   public void a() {
      this.h();

      for (int var1 = 0; var1 < BLOCK_LAYERS.length; var1++) {
         if (this.m[var1] != null) {
            this.m[var1].c();
         }
      }
   }

   public cj j() {
      return this.f;
   }

   public void a(boolean var1) {
      this.o = var1;
   }

   public void clearNeedsUpdate() {
      this.o = false;
   }

   public boolean l() {
      return this.o;
   }

   public cj a(cq var1) {
      return this.p.get(var1);
   }
}
