package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Consumer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class anV extends aiP {
   private static final Logger LOGGER = LogManager.getLogger(anV.class);
   private UUID bBV;
   private anU bCL;
   private Map<String, Consumer<anU>> bCM = new HashMap<>();
   private boolean failed;
   private boolean Nd;

   @aiK(
      aDT = 5
   )
   private void Cz() {
      this.aQR();
   }

   public void a(String var1, Consumer<anU> var2) {
      if (!this.failed) {
         if (this.aQS()) {
            var2.accept(this.bCL);
         } else {
            synchronized (this) {
               this.bCM.put(var1, var2);
            }
         }
      }
   }

   public void aQR() {
      if (!this.aQS() && !this.Nd && !this.failed) {
         this.Nd = true;
         this.bCL = null;
         this.bBV = null;
         db.jp.l(() -> {
            try {
               UUID var1 = db.minecraft.UP().WI();
               LOGGER.info("Fetching initial skyblock stats for player: {}", var1);
               String var2 = db.iR.toJson(new anT(var1));
               LOGGER.info("Checking initial skyblock stats request : '{}'", var2);
               String var3 = db.getInstance().getWrapper().getHypixelData(var2);
               LOGGER.info("Checking initial skyblock stats response : '{}'", var3);
               anU var4 = (anU)db.iR.fromJson(var3, anU.class);
               if (var4 == null || var4.allProfiles == null) {
                  throw new IllegalStateException("Failed to load profile data!");
               }

               db.jp.b(() -> {
                  synchronized (this) {
                     this.bCL = var4;
                     this.bBV = var1;
                     this.bCM.values().forEach(var1xx -> var1xx.accept(this.bCL));
                     this.bCM.clear();
                     this.Nd = false;
                  }
               }, 0L);
            } catch (Throwable var7) {
               LOGGER.warn("Error checking initial skyblock : " + var7.getMessage());
               synchronized (this) {
                  this.bCM.clear();
                  this.Nd = false;
                  this.failed = true;
               }
            }
         });
      }
   }

   private boolean aQS() {
      return this.bCL != null && this.bBV.equals(db.minecraft.lT().getPlayerUUID());
   }
}
