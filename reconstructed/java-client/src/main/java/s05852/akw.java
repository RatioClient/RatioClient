package mc;

import mc.ahq.a;
import com.google.common.collect.Maps;
import java.util.Map;
import net.badlion.a.aQq;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class akw {
   private static final Logger a = LogManager.getLogger();
   private static Map<String, Class<? extends akw>> f = Maps.newHashMap();
   private static Map<Class<? extends akw>, String> g = Maps.newHashMap();

   static Map G() {
      return g;
   }
   protected adm b;
   protected cj c = cj.a;
   protected boolean d;
   private int h = -1;
   protected afh e;
   public static final aug INFINITE_EXTENT_AABB = new aug(
      Double.NEGATIVE_INFINITY,
      Double.NEGATIVE_INFINITY,
      Double.NEGATIVE_INFINITY,
      Double.POSITIVE_INFINITY,
      Double.POSITIVE_INFINITY,
      Double.POSITIVE_INFINITY
   );

   private static void a(Class<? extends akw> var0, String var1) {
      if (f.containsKey(var1)) {
         throw new IllegalArgumentException("Duplicate id: " + var1);
      } else {
         f.put(var1, var0);
         g.put(var0, var1);
      }
   }

   public adm z() {
      return this.b;
   }

   public void a(adm var1) {
      this.b = var1;
   }

   public boolean t() {
      return this.b != null;
   }

   public void a(dn var1) {
      this.c = new cj(var1.f("x"), var1.f("y"), var1.f("z"));
   }

   public void b(dn var1) {
      String var2 = g.get(this.getClass());
      if (var2 == null) {
         throw new RuntimeException(this.getClass() + " is missing a mapping! This is a bug!");
      } else {
         var1.a("id", var2);
         var1.a("x", this.c.n());
         var1.a("y", this.c.o());
         var1.a("z", this.c.p());
      }
   }

   public static akw c(dn var0) {
      akw var1 = null;

      try {
         Class var2 = f.get(var0.j("id"));
         if (var2 != null) {
            var1 = (akw)var2.newInstance();
         }
      } catch (Exception var3) {
         var3.printStackTrace();
      }

      if (var1 != null) {
         var1.a(var0);
      } else {
         a.warn("Skipping BlockEntity with id " + var0.j("id"));
      }

      return var1;
   }

   public int u() {
      if (this.h == -1) {
         alz var1 = this.b.p(this.c);
         this.h = var1.c().c(var1);
      }

      return this.h;
   }

   public void p_() {
      if (this.b != null) {
         alz var1 = this.b.p(this.c);
         this.h = var1.c().c(var1);
         this.b.b(this.c, this);
         if (this.w() != afi.a) {
            this.b.e(this.c, this.w());
         }
      }
   }

   public double a(double var1, double var3, double var5) {
      double var7 = this.c.n() + 0.5 - var1;
      double var9 = this.c.o() + 0.5 - var3;
      double var11 = this.c.p() + 0.5 - var5;
      return var7 * var7 + var9 * var9 + var11 * var11;
   }

   public double s() {
      return 4096.0;
   }

   public cj v() {
      return this.c;
   }

   public afh w() {
      if (this.e == null) {
         this.e = this.b.p(this.c).c();
      }

      return this.e;
   }

   public ff y_() {
      return null;
   }

   public boolean x() {
      return this.d;
   }

   public void y() {
      this.d = true;
   }

   public void D() {
      this.d = false;
   }

   public boolean c(int var1, int var2) {
      return false;
   }

   public void E() {
      this.e = null;
      this.h = -1;
   }

   public void a(c var1) {
      var1.a("Name", new akw$1(this));
      if (this.b != null) {
         cDebugHelper.a(var1, this.c, this.w(), this.u());
         var1.a("Actual block type", new akw$2(this));
         var1.a("Actual block data value", new akw$3(this));
      }
   }

   public void a(cj var1) {
      this.c = var1;
   }

   public boolean F() {
      return false;
   }

   public aug getRenderBoundingBox() {
      aug var1 = INFINITE_EXTENT_AABB;
      afh var2 = this.w();
      if (var2 == afi.bC) {
         var1 = new aug(this.v(), this.v().a(1, 1, 1));
      } else if (var2 == afi.ae || var2 == afi.cg) {
         var1 = new aug(this.v().a(-1, 0, -1), this.v().a(2, 2, 2));
      } else if (var2 != null && var2 != afi.bY) {
         Object var3 = null;

         try {
            var3 = var2.a(this.b, this.v(), this.b.p(this.v()));
         } catch (Exception var5) {
            var3 = new aug(this.v().a(-1, 0, -1), this.v().a(1, 1, 1));
         }

         if (var3 != null) {
            var1 = (aug)var3;
         }
      }

      return var1;
   }

   static {
      a(alh.class, "Furnace");
      a(aky.class, "Chest");
      a(alf.class, "EnderChest");
      a(a.class, "RecordPlayer");
      a(alc.class, "Trap");
      a(ald.class, "Dropper");
      a(aln.class, "Sign");
      a(all.class, "MobSpawner");
      a(alm.class, "Music");
      a(alu.class, "Piston");
      a(akx.class, "Cauldron");
      a(ale.class, "EnchantTable");
      a(alp.class, "Airportal");
      a(akz.class, "Control");
      a(akv.class, "Beacon");
      a(alo.class, "Skull");
      a(alb.class, "DLDetector");
      a(alj.class, "Hopper");
      a(ala.class, "Comparator");
      a(alg.class, "FlowerPot");
      a(aku.class, "Banner");
      a(aQq.class, "Bed");
   }
}
