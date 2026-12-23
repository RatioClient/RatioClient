package net.badlion.a;
import mc.*;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;

public abstract class apa {
   private final Set<String> bEQ;
   private final Cache<UP, apb> bER;

   protected apa(String... var1) {
      this.bEQ = ImmutableSet.copyOf(var1);
      this.bER = Caffeine.newBuilder().expireAfterAccess(30L, TimeUnit.SECONDS).build();
   }

   protected boolean isEnabled() {
      return true;
   }

   protected boolean o(UP var1) {
      return true;
   }

   public final void a(UP var1, double var2, double var4, double var6) {
      if (this.o(var1)) {
         apb var8 = (apb)this.bER.getIfPresent(var1);
         if (var8 == null) {
            var8 = new apb();
         }

         this.bER.put(var1, var8);
         var8.S(var2, var4, var6);
      }
   }

   public final boolean a(String var1, double var2, double var4, double var6) {
      if (this.isEnabled() && this.bEQ.contains(var1)) {
         for (apb var9 : this.bER.asMap().values()) {
            if (var9.i(var2, var4, var6, 0.5)) {
               return false;
            }
         }

         for (apb var11 : this.bER.asMap().values()) {
            if (var11.i(var2, var4, var6, 0.5)) {
               return false;
            }
         }

         return true;
      } else {
         return true;
      }
   }
}
