package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aFL {
   private static final Logger LOGGER = LogManager.getLogger(aFL.class);
   private final Map<Integer, aFJ> cyN = new HashMap<>();
   private final Map<Integer, aFK> cyO = new ConcurrentHashMap<>();
   private aFJ cyP = null;
   private boolean cyQ = false;
   private aFH cyR;
   private long cyS = 0L;

   public void a(aCX var1) {
      for (aNM var3 : var1.bsD().values()) {
         if (var3.buI() == aNH.SPRAY) {
            this.a(var3.bru(), var3.getName(), 1.5, 1.5);
         }
      }
   }

   public static boolean X(int var0) {
      if (var0 == 40) {
         return true;
      } else {
         net.badlion.clientcommon.type.cosmetics.response.a var1 = db.getInstance().eY().bsc();
         if (var1 == null) {
            return false;
         } else {
            for (aCU var3 : var1.buK()) {
               if (var3.brv() == aNH.SPRAY && var3.bru() == var0) {
                  return true;
               }
            }

            return false;
         }
      }
   }

   private void a(int var1, String var2, double var3, double var5) {
      aFJ var7 = new aFJ(var1, var2, var3, var5);
      this.cyN.put(var1, var7);
   }

   public int bwz() {
      return aFK.bwn() - this.cyO.size();
   }

   public void bwA() {
      if (this.cyP != null) {
         aFK var1 = this.cyR.cZ();
         if (db.getInstance().eY().bsE().bwF()) {
            if (var1 != null) {
               db.getInstance().eY().bsE().a(var1);
               if (db.getInstance().fC().isRecording()) {
                  net.badlion.clientcommon.type.cosmetics.response.g var2 = new net.badlion.clientcommon.type.cosmetics.response.g(
                     db.minecraft.UP().WI(), aNH.SPRAY, var1.bwx()
                  );
                  var2.r((JsonObject)db.iR.toJsonTree(var1));
                  db.getInstance().fC().ayk().a(var2);
               }
            } else {
               db.getInstance().eY().bsE().a(null);
            }
         }
      }

      if (!db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getDisableSprays().isTrue() && !this.cyO.isEmpty()) {
         int var5 = this.bwz();

         for (aFK var3 : this.cyO.values()) {
            aFJ var4 = this.cyN.get(var3.bwx());
            if (var4 != null) {
               this.cyR.a(var3, var4, var3.getIndex() - var5);
            }
         }
      }
   }

   public void bwB() {
      if (this.cyP != null) {
         this.cyQ = true;
      }
   }

   protected void a(aFK var1) {
      this.cyP = null;
      this.cyQ = false;
      if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getSpraySound().booleanValue()) {
         db.minecraft.n((float)var1.bwq(), (float)var1.bwr(), (float)var1.bws());
      }

      var1.az(200L);
      this.cyO.put(var1.bwx(), var1);
      LOGGER.info("Sending spray to server: " + var1.bwx());
      net.badlion.clientcommon.type.cosmetics.request.e var2 = new net.badlion.clientcommon.type.cosmetics.request.e(
         aNH.SPRAY, var1.bwx(), (JsonObject)db.iR.toJsonTree(var1)
      );
      db.getInstance().eY().a(var2);
      LOGGER.info("Sent spray to server: " + var1.bwx());
   }

   public void b(aFK var1) {
      if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getSpraySound().booleanValue()) {
         db.minecraft.q(() -> db.minecraft.n((float)var1.bwq(), (float)var1.bwr(), (float)var1.bws()));
      }

      this.cyO.put(var1.bwx(), var1);
   }

   public void a(aFJ var1) {
      this.cyQ = false;
      this.cyP = var1;
   }

   public boolean bwC() {
      if (this.cyP != null) {
         this.cyS = System.currentTimeMillis();
         this.bwB();
         return true;
      } else {
         return false;
      }
   }

   public boolean bwD() {
      long var1 = System.currentTimeMillis();
      if (var1 - this.cyS < 500L) {
         return true;
      } else if (this.cyP != null) {
         this.cyS = var1;
         this.a(null);
         return true;
      } else {
         return false;
      }
   }

   public void bwE() {
      Iterator var1 = this.cyO.values().iterator();

      while (var1.hasNext()) {
         aFK var2 = (aFK)var1.next();
         long var3 = var2.bwy();
         if (var3 <= 0L) {
            var1.remove();
         }

         var2.az(var3 - 1L);
      }
   }

   public boolean aA(long var1) {
      return System.currentTimeMillis() - this.cyS < var1;
   }

   protected boolean bwF() {
      return this.cyP != null && this.cyQ;
   }

   public boolean bwG() {
      return this.cyP != null && !this.cyQ;
   }

   public aFJ bwH() {
      return this.cyP;
   }

   public aFH bwI() {
      return this.cyR;
   }

   public void a(aFH var1) {
      this.cyR = var1;
   }

   public Map<Integer, aFJ> bwJ() {
      return this.cyN;
   }

   public Map<Integer, aFK> bwK() {
      return this.cyO;
   }
}
