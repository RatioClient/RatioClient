package mc;
import com.google.common.collect.Maps;
import java.util.Map;
import net.badlion.a.aQq;
import net.badlion.a.aQr;

public class bhc {
   public akw tileEntityRendered;

   private Map<Class<? extends akw>, bhd<? extends akw>> m = Maps.newHashMap();
   public static bhc a = new bhc();
   private avn n;
   public static double b;
   public static double c;
   public static double d;
   public bmj e;
   public adm f;
   public pk g;
   public float h;
   public float i;
   public double j;
   public double k;
   public double l;

   private bhc() {
      this.m.put(aln.class, new bhj());
      this.m.put(all.class, new bhh());
      this.m.put(alu.class, new bhi());
      this.m.put(aky.class, new bhe());
      this.m.put(alf.class, new bhg());
      this.m.put(ale.class, new bhf());
      this.m.put(alp.class, new bhl());
      this.m.put(akv.class, new bhb());
      this.m.put(alo.class, new bhk());
      this.m.put(aku.class, new bha());
      this.m.put(aQq.class, new aQr());

      for (bhd var2 : this.m.values()) {
         var2.a(this);
      }
   }

   public <T extends akw> bhd<T> a(Class<? extends akw> var1) {
      bhd var2 = this.m.get(var1);
      if (var2 == null && var1 != akw.class) {
         var2 = this.a((Class<? extends akw>)var1.getSuperclass());
         this.m.put(var1, var2);
      }

      return var2;
   }

   public <T extends akw> bhd<T> b(akw var1) {
      return var1 == null ? null : this.a((Class<? extends akw>)var1.getClass());
   }

   public void a(adm var1, bmj var2, avn var3, pk var4, float var5) {
      if (this.f != var1) {
         this.a(var1);
      }

      this.e = var2;
      this.g = var4;
      this.n = var3;
      this.h = var4.A + (var4.y - var4.A) * var5;
      this.i = var4.B + (var4.z - var4.B) * var5;
      this.j = var4.P + (var4.s - var4.P) * var5;
      this.k = var4.Q + (var4.t - var4.Q) * var5;
      this.l = var4.R + (var4.u - var4.R) * var5;
   }

   public void a(akw var1, float var2, int var3) {
      if (var1.a(this.j, this.k, this.l) < var1.s()) {
         int var4 = this.f.b(var1.v(), 0);
         int var5 = var4 % 65536;
         int var6 = var4 / 65536;
         bqs.a(bqs.r, var5 / 1.0F, var6 / 1.0F);
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         cj var7 = var1.v();
         this.a(var1, var7.n() - b, var7.o() - c, var7.p() - d, var2, var3);
      }
   }

   public void a(akw var1, double var2, double var4, double var6, float var8) {
      this.a(var1, var2, var4, var6, var8, -1);
   }

   public void a(akw var1, double var2, double var4, double var6, float var8, int var9) {
      bhd var10 = this.b(var1);
      if (var10 != null) {
         try {
            var10.a(var1, var2, var4, var6, var8, var9);
         } catch (Throwable var14) {
            b var12 = bHelper.ba(var14, "Rendering Block Entity");
            c var13 = var12.a("Block Entity Details");
            var1.a(var13);
            throw new e(var12);
         }
      }
   }

   public void a(adm var1) {
      this.f = var1;
   }

   public avn a() {
      return this.n;
   }
}
