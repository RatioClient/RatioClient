package mc;
import java.util.ArrayList;
import java.util.Arrays;
import net.badlion.a.D;
import net.badlion.a.db;
import net.badlion.a.gk;
import org.apache.commons.lang3.ArrayUtils;

public class ayi extends awd {
   private final ayj u;
   private final ave v;
   private final awd.a[] w;
   private int x = 0;

   public ayi(ayj var1, ave var2) {
      super(var2, var1.l, var1.m, 63, var1.m - 32, 20);
      this.u = var1;
      this.v = var2;
      avb[] var3 = (avb[])ArrayUtils.clone(var2.t.ax);
      gk[] var4 = db.jI.lZ();
      ArrayList<awd.a> var5 = new ArrayList<>();
      Arrays.sort(var3);
      boolean var6 = false;
      String var7 = null;

      for (avb var11 : var3) {
         String var12 = var11.e();
         if (!var12.equals(var7)) {
            var7 = var12;
            var5.add(new ayi.a(var12));
         }

         int var13 = var2.k.a(bnq.a(var11.g(), new Object[0]));
         if (var13 > this.x) {
            this.x = var13;
         }

         var5.add(new ayi.b(var11, null));
      }

      for (gk var17 : var4) {
         String var18 = var17.cI();
         if (!var18.equals(var7)) {
            var7 = var18;
            var5.add(new ayi.a(var18));
         }

         var5.add(new ayi.b((D)var17, null));
         int var19 = var2.k.a(var17.getTitle());
         if (var19 > this.x) {
            this.x = var19;
         }
      }

      this.w = var5.toArray(new awd.a[0]);
   }

   protected int b() {
      return this.w.length;
   }

   public awd.a b(int var1) {
      return this.w[var1];
   }

   protected int d() {
      return super.d() + 15;
   }

   public int c() {
      return super.c() + 32;
   }

   public class a implements awd.a {
      private final String b;
      private final int c;

      public a(String var2) {
         this.b = bnq.a(var2, new Object[0]);
         this.c = ayi.this.v.k.a(this.b);
      }

      public void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8) {
         ayi.this.v.k.a(this.b, ayi.this.v.m.l / 2 - this.c / 2, var3 + var5 - ayi.this.v.k.a - 1, 16777215);
      }

      public boolean a(int var1, int var2, int var3, int var4, int var5, int var6) {
         return false;
      }

      public void b(int var1, int var2, int var3, int var4, int var5, int var6) {
      }

      public void a(int var1, int var2, int var3) {
      }
   }

   public class b implements awd.a {
      private final avb b;
      private final String c;
      private final avs d;
      private final avs e;

      private b(avb var2) {
         this.b = var2;
         this.c = bnq.a(var2.g(), new Object[0]);
         this.d = new avs(0, 0, 0, 75, 20, bnq.a(var2.g(), new Object[0]));
         this.e = new avs(0, 0, 0, 50, 20, bnq.a("controls.reset", new Object[0]));
      }

      b( avb v0,  ayi$1 v1) {
         this(v0);
      }

      public void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8) {
         boolean var9 = ayi.this.u.f == this.b;
         ayi.this.v.k.a(this.c, var2 + 90 - ayi.this.x, var3 + var5 / 2 - ayi.this.v.k.a / 2, 16777215);
         this.e.h = var2 + 190;
         this.e.i = var3;
         this.e.l = this.b.i() != this.b.h();
         this.e.a(ayi.this.v, var6, var7);
         this.d.h = var2 + 105;
         this.d.i = var3;
         this.d.j = avh.c(this.b.i());
         boolean var10 = false;
         if (this.b.i() != 0) {
            for (avb var14 : ayi.this.v.t.ax) {
               if (var14 != this.b && var14.i() == this.b.i()) {
                  var10 = true;
                  break;
               }
            }
         }

         var10 = var10 || db.jI.c(this.b.i(), this.b);
         if (var9) {
            this.d.j = a.p + "> " + a.o + this.d.j + a.p + " <";
         } else if (var10) {
            this.d.j = a.m + this.d.j + a.p;
         }

         this.d.a(ayi.this.v, var6, var7);
      }

      public boolean a(int var1, int var2, int var3, int var4, int var5, int var6) {
         if (this.d.c(ayi.this.v, var2, var3)) {
            ayi.this.u.f = this.b;
            return true;
         } else if (this.e.c(ayi.this.v, var2, var3)) {
            db.minecraft.getGameSettings().y(this.b);
            return true;
         } else {
            return false;
         }
      }

      public void b(int var1, int var2, int var3, int var4, int var5, int var6) {
         this.d.a(var2, var3);
         this.e.a(var2, var3);
      }

      public void a(int var1, int var2, int var3) {
      }
   }
}
