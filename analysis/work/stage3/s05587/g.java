package net.badlion.clientcommon.type.cosmetics.response;
import mc.*;

import com.google.gson.JsonObject;
import java.util.UUID;
import net.badlion.a.aBN;
import net.badlion.a.aNH;

@aBN
public class g {
   private UUID uuid;
   private aNH cosmeticType;
   private Integer cosmeticId;
   private JsonObject extraData;
   private Boolean resendAllPlayers;
   private Float tickOffset;

   public g(UUID var1, aNH var2, int var3) {
      this.cosmeticType = var2;
      this.uuid = var1;
      this.cosmeticId = var3;
   }

   public g(boolean var1) {
      this.resendAllPlayers = var1;
   }

   public Boolean bwV() {
      return this.resendAllPlayers;
   }

   public aNH brv() {
      return this.cosmeticType;
   }

   public Integer bwW() {
      return this.cosmeticId;
   }

   public JsonObject bwX() {
      return this.extraData;
   }

   public UUID getUuid() {
      return this.uuid;
   }

   public Float bwY() {
      return this.tickOffset;
   }

   public g f(Float var1) {
      this.tickOffset = var1;
      return this;
   }

   public g r(JsonObject var1) {
      this.extraData = var1;
      return this;
   }

   public boolean isInfinite() {
      if (this.cosmeticType != aNH.EMOTE) {
         return false;
      } else {
         return this.extraData != null && this.extraData.has("infinite") ? this.extraData.get("infinite").getAsBoolean() : false;
      }
   }

   public boolean isRunning() {
      if (this.cosmeticType != aNH.EMOTE) {
         return false;
      } else {
         return this.extraData != null && this.extraData.has("running") ? this.extraData.get("running").getAsBoolean() : false;
      }
   }

   public int bwZ() {
      return this.extraData != null && this.extraData.has("keepAlive") ? this.extraData.get("keepAlive").getAsInt() : 0;
   }
}
