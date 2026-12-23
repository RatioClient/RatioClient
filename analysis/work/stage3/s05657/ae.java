package net.badlion.clientcommon.util;
import mc.*;

import com.google.common.util.concurrent.RateLimiter;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.badlion.a.LC;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.db;
import org.apache.commons.lang3.SystemUtils;

public class ae {
   private RateLimiter cEz;
   private RateLimiter cEA;
   private int cEB;
   private int cEC;
   private List<Long> cED;
   private List<Long> cEE;
   private boolean disabled = false;

   public ae() {
      this.cEz = null;
      this.cEA = null;
      this.cED = new ArrayList<>(5);
      this.cEE = new ArrayList<>(5);
      if (SystemUtils.IS_OS_MAC_OSX || SystemUtils.IS_OS_LINUX) {
         this.disabled = true;
      }
   }

   public void reset() {
      this.cEz = null;
      this.cEA = null;
      this.cED.clear();
      this.cEE.clear();
   }

   public boolean hz(boolean var1) {
      if (this.disabled) {
         return true;
      } else {
         RateLimiter var2 = var1 ? this.cEz : this.cEA;
         if (var2 == null) {
            return true;
         } else if (!var2.tryAcquire()) {
            return false;
         } else {
            long var3 = System.currentTimeMillis();
            List var5 = var1 ? this.cED : this.cEE;
            long var6 = var3 - 1000L;
            Iterator var8 = var5.iterator();

            while (var8.hasNext()) {
               long var9 = (Long)var8.next();
               if (var9 < var6) {
                  var8.remove();
               }
            }

            if (var5.size() >= (var1 ? this.cEB : this.cEC)) {
               return false;
            } else {
               var5.add(var3);
               return true;
            }
         }
      }
   }

   public void kE(String var1) {
      if (!this.disabled) {
         try {
            JsonObject var2 = (JsonObject)db.iR.fromJson(var1, JsonObject.class);
            int var3 = var2.get("clicksPerSecondLimit").getAsInt();
            JsonElement var4 = var2.get("clicksPerSecondLimitRight");
            int var5;
            if (var4 != null) {
               var5 = var4.getAsInt();
            } else {
               var5 = var3;
            }

            this.cEz = var3 > 0 ? RateLimiter.create(var3) : null;
            this.cEA = var5 > 0 ? RateLimiter.create(var5) : null;
            if (this.cEz != null) {
               Field var6 = this.cEz.getClass().getDeclaredField("maxBurstSeconds");
               var6.setAccessible(true);
               var6.set(this.cEz, 0.05);
               this.cEz.setRate(var3);
            }

            if (this.cEA != null) {
               Field var8 = this.cEA.getClass().getDeclaredField("maxBurstSeconds");
               var8.setAccessible(true);
               var8.set(this.cEA, 0.05);
               this.cEA.setRate(var5);
            }

            this.cEB = var3;
            this.cEC = var5;
            if (this.cEz != null || this.cEA != null) {
               db.getInstance()
                  .fJ()
                  .a(
                     new aHI()
                        .lM(LC.b("CPS Limiter"))
                        .lN(
                           LC.b("This server has limited your CPS to {0} (left) and {1} (right) per second.", this.toString(this.cEB), this.toString(this.cEC))
                        )
                        .a(aHH.a.INFO)
                        .byS()
                  );
            }
         } catch (Exception var7) {
            var7.printStackTrace();
            this.cEz = null;
            this.cEA = null;
            this.cEB = -1;
            this.cEC = -1;
         }
      }
   }

   private String toString(int var1) {
      return var1 <= 0 ? "Unlimited" : String.valueOf(var1);
   }
}
