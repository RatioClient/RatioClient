package net.badlion.a;
import mc.*;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.badlion.odin.OdinNative;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

public abstract class azf {
   private static final Logger LOGGER = LogManager.getLogger(azf.class);
   protected final azi coB;
   protected volatile long coI = -1L;
   protected boolean coJ = false;
   protected String coK = null;
   private final Map<UUID, Long> coL = new ConcurrentHashMap<>();
   @Nullable
   protected net.badlion.clientcommon.util.aN coM = null;
   protected float coN = 0.0F;
   protected float coO = 0.0F;
   protected float coP = 0.0F;
   private Float coQ = null;

   protected azf(azi var1) {
      this.coB = var1;
   }

   protected void lj(String var1) {
      if (ayZ.bnf()) {
         StringBuilder var2 = new StringBuilder();
         int var3 = this.coL.size();
         var2.append("(").append(var3).append(")").append(": ");
         var2.append("[");
         this.coL.keySet().forEach(var1x -> var2.append(var1x.toString()).append(", "));
         if (var3 != 0) {
            var2.setLength(var2.length() - 2);
         }

         var2.append("]");
         new ayZ("publicProximity", var1)
            .j("publicProximityState", net.badlion.a.aza.bnA().bnw().isTrue())
            .j("publicProximityRoom", this.coI)
            .j("awaitingProximityJoin", this.coJ)
            .j("proximityLobbyId", this.coK)
            .j("proximityOdinPeers", var2.toString())
            .j("hypixelLocation", db.iS.bEb())
            .execute();
      }
   }

   protected void reset() {
      this.lj("reset");
      this.coN = this.coO = this.coP = 0.0F;
      this.coM = null;
      this.bnP();
   }

   public void bnP() {
      this.coJ = false;
      if (this.coI != -1L) {
         if (this.coB.boa()) {
            OdinNative.getInstance().LeaveRoom(this.coI);
         }

         this.coI = -1L;
      }

      if (!this.coL.isEmpty()) {
         this.coL.clear();
      }

      this.coK = null;
      this.coQ = null;
      if (this.coM != null) {
         this.coM.clear();
      }
   }

   protected void bnQ() {
      UP var1 = db.minecraft.UP();
      VF var2 = db.minecraft.UY();
      if (this.coM == null) {
         this.coM = new net.badlion.clientcommon.util.aN(128);
      } else {
         this.coM.clear();
      }

      try {
         if (var1 == null || var2 == null || var1.kA() == null) {
            return;
         }

         for (UP var4 : var1.kA().ang()) {
            if (!var4.lb() && this.coL.containsKey(var4.WI())) {
               VH var5 = var2.o(var4.WI());
               if (var5 != null) {
                  String var6 = var5.ada();
                  if (var6 == null || !var6.contains("[NPC] ")) {
                     double var7 = this.a(var1, var4);
                     if (var7 != 0.0) {
                        long var9 = this.coL.getOrDefault(var4.WI(), -1L);
                        if (var9 != -1L) {
                           this.coM.aH(var9);
                           this.coM.aH(Double.doubleToLongBits(var7));
                        }
                     }
                  }
               }
            }
         }
      } finally {
         this.coM.flip();
      }
   }

   protected double a(UP var1, UP var2) {
      double var3 = var1.c(var2);
      if (this.coQ != null) {
         var3 /= this.coQ * this.coQ;
      } else {
         var3 /= 400.0;
      }

      var3 = Math.min(1.0, var3);
      double var5;
      if (var3 == 1.0) {
         var5 = 0.0;
      } else {
         double var7 = 20.0 * Math.log10(1.0 - var3);
         var5 = Math.pow(10.0, var7 / 20.0);
      }

      return var5;
   }

   protected boolean a(long var1, UUID var3, long var4) {
      if (var1 != this.coI) {
         return false;
      } else {
         this.lj("trackPeer -> " + var3.toString() + " : " + var4);
         this.coL.put(var3, var4);
         return true;
      }
   }

   protected boolean f(long var1, long var3) {
      if (var1 != this.coI) {
         return false;
      } else {
         this.lj("untrackPeer -> " + var3);
         this.coL.values().remove(var3);
         return true;
      }
   }

   protected float bnR() {
      UP var1 = db.minecraft.UP();
      if (var1 == null) {
         return 0.0F;
      } else {
         return this.coQ != null ? (float)(var1.lO() / this.coQ.floatValue()) : (float)(var1.lO() / 20.0);
      }
   }

   protected float bnS() {
      UP var1 = db.minecraft.UP();
      if (var1 == null) {
         return 0.0F;
      } else {
         return this.coQ != null ? (float)(var1.lP() / this.coQ.floatValue()) : (float)(var1.lP() / 20.0);
      }
   }

   protected float bnT() {
      UP var1 = db.minecraft.UP();
      if (var1 == null) {
         return 0.0F;
      } else {
         return this.coQ != null ? (float)(var1.lQ() / this.coQ.floatValue()) : (float)(var1.lQ() / 20.0);
      }
   }

   protected void dH(float var1) {
      if (var1 > 0.0F) {
         this.coQ = var1;
      } else {
         LOGGER.warn("Received invalid voice proximity distance: {}", var1);
      }
   }

   protected abstract void update();

   protected abstract boolean bnK();
}
