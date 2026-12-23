package mc;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class nt {
   private static final Logger b = LogManager.getLogger();
   private final List<String> c = Lists.newArrayList();
   private final List<Long> d = Lists.newArrayList();
   public boolean a;
   private String e = "";
   private final Map<String, Long> f = Maps.newHashMap();

   public void a() {
      this.f.clear();
      this.e = "";
      this.c.clear();
   }

   public void a(String var1) {
      if (db.minecraft.isMainThread()) {
         if (this.a) {
            if (this.e.length() > 0) {
               this.e = this.e + ".";
            }

            this.e = this.e + var1;
            this.c.add(this.e);
            this.d.add(System.nanoTime());
         }
      }
   }

   public void b() {
      if (db.minecraft.isMainThread()) {
         if (this.a) {
            long var1 = System.nanoTime();
            long var3 = this.d.remove(this.d.size() - 1);
            this.c.remove(this.c.size() - 1);
            long var5 = var1 - var3;
            if (this.f.containsKey(this.e)) {
               this.f.put(this.e, this.f.get(this.e) + var5);
            } else {
               this.f.put(this.e, var5);
            }

            if (var5 > 100000000L) {
               b.warn("Something's taking too long! '" + this.e + "' took aprox " + var5 / 1000000.0 + " ms");
            }

            this.e = !this.c.isEmpty() ? this.c.get(this.c.size() - 1) : "";
         }
      }
   }

   public List<nt.a> b(String var1) {
      if (!this.a) {
         return null;
      } else {
         long var2 = this.f.containsKey("root") ? this.f.get("root") : 0L;
         long var4 = this.f.containsKey(var1) ? this.f.get(var1) : -1L;
         ArrayList var6 = Lists.newArrayList();
         if (var1.length() > 0) {
            var1 = var1 + ".";
         }

         long var7 = 0L;

         for (String var10 : this.f.keySet()) {
            if (var10.length() > var1.length() && var10.startsWith(var1) && var10.indexOf(".", var1.length() + 1) < 0) {
               var7 += this.f.get(var10);
            }
         }

         float var19 = (float)var7;
         if (var7 < var4) {
            var7 = var4;
         }

         if (var2 < var7) {
            var2 = var7;
         }

         for (String var11 : this.f.keySet()) {
            if (var11.length() > var1.length() && var11.startsWith(var1) && var11.indexOf(".", var1.length() + 1) < 0) {
               long var12 = this.f.get(var11);
               double var14 = var12 * 100.0 / var7;
               double var16 = var12 * 100.0 / var2;
               String var18 = var11.substring(var1.length());
               var6.add(new nt.a(var18, var14, var16));
            }
         }

         for (String var22 : this.f.keySet()) {
            this.f.put(var22, this.f.get(var22) * 999L / 1000L);
         }

         if ((float)var7 > var19) {
            var6.add(new nt.a("unspecified", ((float)var7 - var19) * 100.0 / var7, ((float)var7 - var19) * 100.0 / var2));
         }

         Collections.sort(var6);
         var6.add(0, new nt.a(var1, 100.0, var7 * 100.0 / var2));
         return var6;
      }
   }

   public void c(String var1) {
      this.b();
      this.a(var1);
   }

   public String c() {
      return this.c.size() == 0 ? "[UNKNOWN]" : this.c.get(this.c.size() - 1);
   }

   public static final class a implements Comparable<nt.a> {
      public double a;
      public double b;
      public String c;

      public a(String var1, double var2, double var4) {
         this.c = var1;
         this.a = var2;
         this.b = var4;
      }

      public int a(nt.a var1) {
         return var1.a < this.a ? -1 : (var1.a > this.a ? 1 : var1.c.compareTo(this.c));
      }

      @Override
      public int compareTo(nt.a var1) {
         return this.a(var1);
      }

      public int a() {
         return (this.c.hashCode() & 11184810) + 4473924;
      }
   }
}
