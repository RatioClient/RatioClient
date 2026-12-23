package net.badlion.a;
import mc.*;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class aDL {
   public static final aHn cvY = new aHn(0, 0, 0, 0, null, null, null, Collections.emptyList());
   private static final Logger LOGGER = LogManager.getLogger(aDL.class);
   private final aHl cvZ = new aHl();
   private final aHk cwa = new aHk();
   private final Map<aCW, aDL.c> cwb = new HashMap<>();
   private final Cache<aDL.a, aHn> cwc = Caffeine.newBuilder().expireAfterAccess(10L, TimeUnit.MINUTES).build();

   public aDL.c e(aCW var1) {
      return Objects.requireNonNull(this.cwb.get(var1));
   }

   public aDL.c f(aCW var1) {
      return this.cwb.get(var1);
   }

   public aDL.c al(aCU var1) {
      return this.cwb.get(new aCW(var1.bru(), var1.brv()));
   }

   public aHn a(aDJ var1, aDL.b var2, aCU var3) {
      aDL.c var4 = this.cwb.get(var3.brK());
      return (aHn)this.cwc.getIfPresent(new aDL.a(var1.ak(var3), var4.getDirName(), var2.location));
   }

   public void a(aDJ var1, aCU var2, aNZ var3) {
      aCW var4 = var2.brK();
      aDL.c var5 = this.cwb.get(var4);
      if (var5 == null) {
         this.cwb.put(var4, var5 = new aDL.c(var4));
      }

      if (!var5.Nd) {
         var5.Nd = true;
         aDL.c var6 = var5;
         db.jp.l(() -> {
            try {
               var6.dirName = var3.bHI();
               ArrayList var6x = new ArrayList();
               var6x.add(var3);
               List var7 = var3.buq();
               if (var7 != null) {
                  var6x.addAll(var7);
               }

               for (aNZ var9 : var6x) {
                  this.a(var1, var2, var9, var6);
               }

               var6.loaded = true;
            } catch (Exception var10) {
               LOGGER.error("Error loading cosmetic {}/{}", var4.brv(), var4.bru(), var10);
            }
         });
      }
   }

   public void a(aDJ var1, aDL.c var2, aCZ var3, aCU var4) {
      aHp var5 = var3.a(var2);
      aDL.b var6 = var1.b(var3, var4);
      if (var5 == null || var3.a(var2, var6)) {
         if (var6 != null) {
            aDL.a var7 = new aDL.a(var1.ak(var4), var2.getDirName(), var6.location);
            Cache var8 = this.cwc;
            aHn var9 = (aHn)var8.getIfPresent(var7);
            if (var9 == cvY) {
               return;
            }

            if (var9 == null) {
               db.jp.l(() -> {
                  aHn var3x = this.cwa.lJ(var7.makeString());
                  if (var3x != null) {
                     var8.put(var7, var3x);
                  }
               });
               var8.put(var7, cvY);
               return;
            }

            var5 = new aHp(var9, var6);
            if (var6.cwd != -1) {
               var5.u(var6.cwd, var6.cwh);
            } else if (var6.cwi) {
               var5.init(var6.cwh);
            } else {
               var5.ap(var6.cwe, var6.cwf, var6.cwg);
            }
         }

         aCX var10 = db.getInstance().eY();
         aNZ var11 = var10.b(var4.brK());
         var3.b(var2).a(var5, var11.bIv().bIF());
      }
   }

   public void a(aDJ var1, aCU var2, aNZ var3, aDL.c var4) {
      String var5 = var3.bHI();
      aHr var6 = this.cvZ.lK(var1.ak(var2) + var4.dirName + "/" + var5 + ".md5mesh");
      var6.init();
      var4.a(var6);
   }

   public void a(aDJ var1, aCZ var2, aCU var3) {
      aDL.c var4 = this.cwb.get(var3.brK());
      if (var4.loaded) {
         this.a(var1, var4, var2, var3);
      }
   }

   private static final class a {
      private final String cvN;
      private final String modelName;
      private final String location;

      a(String var1, String var2, String var3) {
         this.cvN = var1;
         this.modelName = var2;
         this.location = var3;
      }

      String makeString() {
         return this.cvN + this.modelName + '/' + this.location;
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof aDL.a)) {
            return false;
         } else {
            aDL.a var2 = (aDL.a)var1;
            if (!this.cvN.equals(var2.cvN)) {
               return false;
            } else {
               return !this.modelName.equals(var2.modelName) ? false : this.location.equals(var2.location);
            }
         }
      }

      @Override
      public int hashCode() {
         int var1 = this.cvN.hashCode();
         var1 = 31 * var1 + this.modelName.hashCode();
         return 31 * var1 + this.location.hashCode();
      }
   }

   public static class b {
      String location;
      int cwd = -1;
      int cwe;
      int cwf;
      int cwg;
      boolean cwh = true;
      boolean cwi = false;

      public b(String var1) {
         this.location = var1;
         this.cwi = true;
         this.cwh = false;
      }

      public b(String var1, int var2) {
         this.location = var1;
         this.cwd = var2;
      }

      public b(String var1, int var2, boolean var3) {
         this.location = var1;
         this.cwd = var2;
         this.cwh = var3;
      }

      public b(String var1, int var2, int var3, int var4) {
         this.location = var1;
         this.cwe = var2;
         this.cwf = var3;
         this.cwg = var4;
      }
   }

   public static class c {
      private final List<aHr> oZ = new ArrayList<>();
      private final aCW key;
      public String dirName;
      public volatile boolean loaded;
      private volatile boolean Nd;

      public c(aCW var1) {
         this.key = var1;
      }

      public aCW brK() {
         return this.key;
      }

      public aHr hV(int var1) {
         return this.oZ.get(var1);
      }

      public String getDirName() {
         return this.dirName;
      }

      public void a(aHr var1) {
         this.oZ.add(var1);
      }

      public List<aHr> bvd() {
         return this.oZ;
      }

      public aNH buI() {
         return this.key.brv();
      }
   }
}
