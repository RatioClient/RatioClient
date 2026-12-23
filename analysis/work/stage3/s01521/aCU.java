package net.badlion.a;
import mc.*;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@aBN
public class aCU {
   private static final Logger LOGGER = LogManager.getLogger(aCU.class);
   private int cosmeticId;
   private List<Integer> cosmeticIds;
   private aNH cosmeticType;
   private JsonObject cosmeticData;
   private JsonObject globalData;
   private JsonObject sourceData;
   private boolean active;
   private int product_id;
   private String name;
   private int price;
   private int discount_price;
   private String category;
   private aCN modColor;
   private aDk glintData;
   private aCL borderStyle;
   private aDm petData;
   private aDh armBandData;
   private transient boolean fetchedMetadata = false;
   private transient boolean disabled = false;
   private transient aDi cloakGlobalData;
   private transient aDs supporterPassInfo;
   private transient aCW key;
   private transient Xl messageComponent;

   public aCU(aCW var1) {
      this(var1.bru(), var1.brv(), new JsonObject());
   }

   public aCU(int var1, aNH var2, JsonObject var3) {
      this(var1, var2, var3, null);
   }

   public aCU(int var1, aNH var2, JsonObject var3, JsonObject var4) {
      this.cosmeticId = var1;
      this.cosmeticType = var2;
      this.cosmeticData = var3;
      this.globalData = var4;
      a(new aCN(), this.cosmeticType, this.cosmeticId, this.cosmeticData);
   }

   public aCU(int var1, aNH var2, int var3, String var4, int var5, int var6, String var7) {
      this.cosmeticId = var1;
      this.cosmeticType = var2;
      this.product_id = var3;
      this.name = var4;
      this.price = var5;
      this.discount_price = var6;
      this.category = var7;
      a(new aCN(), this.cosmeticType, this.cosmeticId, this.cosmeticData);
   }

   private void brm() {
      if (this.cosmeticData != null && this.cosmeticData.has("borderStyle")) {
         try {
            this.borderStyle = (aCL)db.iR.fromJson(this.cosmeticData.get("borderStyle").getAsString(), aCL.class);
         } catch (Exception var2) {
            LOGGER.info("Error reading cosmetic border data. " + var2.getMessage());
            LOGGER.catching(var2);
         }
      }

      if (this.borderStyle == null) {
         this.borderStyle = new aCL();
      }
   }

   private void brn() {
      if (this.cosmeticData != null && this.cosmeticData.has("petData")) {
         try {
            this.petData = (aDm)db.iR.fromJson(this.cosmeticData.get("petData").getAsString(), aDm.class);
         } catch (Exception var3) {
            LOGGER.info("Error reading cosmetic pet data. " + var3.getMessage());
            LOGGER.catching(var3);
         }
      }

      if (this.petData == null) {
         aDm var1 = new aDm();
         aNM var2 = db.getInstance().eY().a(this.cosmeticId, this.cosmeticType);
         if (var2 != null && var2.bHB() != null && var2.bHB().bIe()) {
            var1.a(aDm.a.HEAD);
         }

         this.a(var1);
      }
   }

   private void bro() {
      if (this.cosmeticData != null && this.cosmeticData.has("glintData")) {
         try {
            this.glintData = (aDk)db.iR.fromJson(this.cosmeticData.get("glintData").getAsString(), aDk.class);
            if (!db.getInstance().getWrapper().getPermissions().contains("premiumplus")) {
               this.glintData.hd(false);
            }
         } catch (Exception var2) {
            LOGGER.error("Error reading cosmetic glint data. ", var2);
         }
      }

      if (this.glintData == null) {
         aDk var1 = new aDk();
         var1.hd(false);
         this.b(var1);
      }
   }

   private void brp() {
      if (this.cosmeticData != null && this.cosmeticData.has("armBandData")) {
         try {
            this.armBandData = (aDh)db.iR.fromJson(this.cosmeticData.get("armBandData").getAsString(), aDh.class);
         } catch (Exception var2) {
            LOGGER.info("Error reading cosmetic arm band data. " + var2.getMessage());
            LOGGER.catching(var2);
         }
      }

      if (this.armBandData == null) {
         aDh var1 = new aDh();
         this.a(var1);
      }
   }

   public void awq() {
      if (this.modColor == null) {
         this.modColor = a(new aCN(), this.cosmeticType, this.cosmeticId, this.cosmeticData);
      }

      this.modColor.awq();
      if (this.glintData != null) {
         this.glintData.getGlintColor().awq();
      }

      int var1 = this.modColor.Ay().getAlpha() << 24 & 0xFF000000;
      int var2 = this.modColor.Ay().getRed() << 16 & 0xFF0000;
      int var3 = this.modColor.Ay().getGreen() << 8 & 0xFF00;
      int var4 = this.modColor.Ay().getBlue() & 0xFF;
      if (this.brw() == null) {
         this.p(new JsonObject());
      }

      switch (this.modColor.bqU()) {
         case STATIC:
            if (this.brw().has("color")) {
               JsonPrimitive var5 = this.brw().get("color").getAsJsonPrimitive();
               if (var5.isNumber()) {
                  int var6 = this.brw().get("color").getAsInt();
                  int var7 = var1 | var2 | var3 | var4;
                  if (var6 == var7) {
                     break;
                  }
               }
            }

            this.brw().addProperty("color", var1 | var2 | var3 | var4);
            LOGGER.debug("SET COLOR: " + (var1 | var2 | var3 | var4));
            break;
         case CHROMA:
         case RAINBOW:
         case BREATHING:
            if (!this.brw().has("color") || !this.brw().get("color").getAsString().equals(this.modColor.bqU().name())) {
               this.brw().addProperty("color", this.modColor.bqU().name());
               LOGGER.debug("SET COLOR MODE: " + this.modColor.bqU());
            }
      }
   }

   public boolean brq() {
      aNM var1 = db.getInstance().eY().a(this.cosmeticId, this.cosmeticType);
      return var1 == null ? false : var1.bHM();
   }

   public boolean brr() {
      aNM var1 = db.getInstance().eY().a(this.cosmeticId, this.cosmeticType);
      return var1 == null ? false : var1.bHN();
   }

   public boolean brs() {
      return this.brv() == aNH.CAPE && this.bru() == 159 || this.brv() == aNH.CAPE && this.bru() == 483 || this.brv() == aNH.CAPE && this.bru() == 842;
   }

   public List<Integer> brt() {
      return this.cosmeticIds;
   }

   public boolean isActive() {
      return this.active;
   }

   public int bru() {
      return this.cosmeticIds != null && !this.cosmeticIds.isEmpty() ? this.cosmeticIds.get(0) : this.cosmeticId;
   }

   public void setActive(boolean var1) {
      this.active = var1;
   }

   public aNH brv() {
      return this.cosmeticType;
   }

   public String getName() {
      this.brD();
      return this.name;
   }

   public JsonObject brw() {
      return this.cosmeticData;
   }

   public void p(JsonObject var1) {
      this.cosmeticData = var1;
      this.messageComponent = null;
   }

   public void setMessage(String var1) {
      this.cosmeticData.addProperty("message", var1);
      this.messageComponent = null;
   }

   public void brx() {
      this.messageComponent = null;
   }

   public JsonObject bry() {
      return this.globalData;
   }

   public void q(JsonObject var1) {
      this.globalData = var1;
   }

   public aCN getModColor() {
      if (this.modColor == null) {
         this.modColor = a(new aCN(), this.cosmeticType, this.cosmeticId, this.cosmeticData);
      }

      return this.modColor;
   }

   public aCL brz() {
      if (this.borderStyle == null) {
         this.brm();
      }

      return this.borderStyle;
   }

   public boolean a(aCL var1) {
      this.borderStyle = var1;

      try {
         if (this.cosmeticData == null) {
            this.cosmeticData = new JsonObject();
         }

         this.cosmeticData.addProperty("borderStyle", db.iR.toJson(this.borderStyle));
         return true;
      } catch (Exception var3) {
         LOGGER.error("Something went wrong trying to parse the border style");
         LOGGER.catching(var3);
         return false;
      }
   }

   public int brA() {
      return this.product_id;
   }

   public int brB() {
      return this.price;
   }

   public void hO(int var1) {
      this.discount_price = var1;
   }

   public int brC() {
      return this.discount_price;
   }

   public String mq() {
      return this.category;
   }

   private void brD() {
      if (!this.fetchedMetadata) {
         this.fetchedMetadata = true;
         aNM var1 = db.getInstance().eY().a(this.cosmeticId, this.cosmeticType);
         if (var1 != null && this.name == null) {
            this.name = var1.getName();
         }
      }
   }

   public aDi brE() {
      return this.cloakGlobalData;
   }

   public void a(aDi var1) {
      this.cloakGlobalData = var1;
   }

   public aDs brF() {
      return this.supporterPassInfo;
   }

   public void a(aDs var1) {
      this.supporterPassInfo = var1;
   }

   public aDm brG() {
      if (this.petData == null) {
         this.brn();
      }

      return this.petData;
   }

   public boolean a(aDm var1) {
      this.petData = var1;

      try {
         if (this.cosmeticData == null) {
            this.cosmeticData = new JsonObject();
         }

         this.cosmeticData.addProperty("petData", db.iR.toJson(this.petData));
         return true;
      } catch (Exception var3) {
         LOGGER.error("Something went wrong trying to parse the pet data");
         LOGGER.catching(var3);
         return false;
      }
   }

   public void b(aDk var1) {
      this.glintData = var1;

      try {
         if (this.cosmeticData == null) {
            this.cosmeticData = new JsonObject();
         }

         this.cosmeticData.addProperty("glintData", db.iR.toJson(this.glintData));
      } catch (Exception var3) {
         LOGGER.error("Something went wrong trying to parse the glint data", var3);
      }
   }

   public aDh brH() {
      if (this.armBandData == null) {
         this.brp();
      }

      return this.armBandData;
   }

   public void a(aDh var1) {
      this.armBandData = var1;

      try {
         if (this.cosmeticData == null) {
            this.cosmeticData = new JsonObject();
         }

         this.cosmeticData.addProperty("armBandData", db.iR.toJson(this.armBandData));
      } catch (Exception var3) {
         LOGGER.error("Something went wrong trying to parse the arm band data", var3);
      }
   }

   public float Cv() {
      return this.cosmeticData != null && this.cosmeticData.has("saturation") ? this.cosmeticData.get("saturation").getAsFloat() : 1.0F;
   }

   public void av(float var1) {
      if (this.cosmeticData == null) {
         this.cosmeticData = new JsonObject();
      }

      this.cosmeticData.addProperty("saturation", var1);
   }

   public boolean brI() {
      return this.cosmeticData == null || !this.cosmeticData.has("show_cloak_particles") || this.cosmeticData.get("show_cloak_particles").getAsBoolean();
   }

   public void hc(boolean var1) {
      if (this.cosmeticData == null) {
         this.cosmeticData = new JsonObject();
      }

      this.cosmeticData.addProperty("show_cloak_particles", var1);
   }

   public String brJ() {
      return this.cosmeticType.name() + "#" + this.cosmeticId;
   }

   public boolean Tw() {
      return this.disabled;
   }

   public void setDisabled(boolean var1) {
      this.disabled = var1;
   }

   public aCW brK() {
      aCW var1 = this.key;
      return var1 == null ? (this.key = new aCW(this.bru(), this.cosmeticType)) : var1;
   }

   public Xl brL() {
      Xl var1 = this.messageComponent;
      if (var1 != null) {
         return var1;
      } else {
         JsonObject var2 = this.cosmeticData;
         if (var2 == null) {
            return null;
         } else {
            JsonElement var3 = var2.get("message");
            return var3 != null && var3.isJsonPrimitive()
               ? (this.messageComponent = WY.getComponentWithFormattingCodesFromAmpersand(var3.getAsString()))
               : null;
         }
      }
   }

   public static aCN a(aCN var0, aNH var1, int var2, JsonObject var3) {
      aCX var4 = db.getInstance().eY();
      aNM var6 = var4.a(new aCW(var2, var1));
      int var5;
      if (var6 != null && var6.bHD()) {
         aNL var7 = var6.bHL();
         var5 = net.badlion.clientcommon.util.W.E(var7.getAlpha(), var7.bqZ(), var7.bra(), var7.brb());
      } else if (var1 == aNH.INSIDER_NAMETAG_ICON && var2 == 1) {
         var5 = -80570;
      } else {
         var5 = -1;
      }

      var0.setColor(var5);
      if (var3 != null) {
         if (var3.has("color")) {
            try {
               JsonPrimitive var9 = var3.get("color").getAsJsonPrimitive();
               if (var9.isNumber()) {
                  var0.setColor(var9.getAsInt());
                  if (var0.Ay().getAlpha() == 0) {
                     var0.Ay().setAlpha(255);
                  }
               } else {
                  var0.d(aCN.a.valueOf(var9.getAsString()));
               }
            } catch (Exception var8) {
               LOGGER.info("Error reading cosmetic extra data. " + var8.getMessage());
               LOGGER.catching(var8);
            }
         } else {
            var3.addProperty("color", var5);
         }
      }

      return var0;
   }

   public boolean brM() {
      if (this.cosmeticData == null) {
         return false;
      } else {
         JsonElement var1 = this.brw().get("rotation_cosmetic");
         return var1 != null && var1.isJsonPrimitive() ? var1.getAsBoolean() : false;
      }
   }

   public boolean isLocked() {
      if (this.cosmeticData == null) {
         return false;
      } else {
         JsonElement var1 = this.brw().get("locked");
         return var1 != null && var1.isJsonPrimitive() ? var1.getAsBoolean() : false;
      }
   }

   public boolean brN() {
      if (this.cosmeticData == null) {
         return false;
      } else {
         JsonElement var1 = this.brw().get("rotation_time");
         if (var1 != null && var1.isJsonPrimitive()) {
            ZoneId var2 = ZoneId.of("UTC");
            LocalDateTime var3 = LocalDateTime.ofInstant(Instant.ofEpochMilli(var1.getAsLong()), var2);
            return var3.getMonth().equals(LocalDateTime.now(var2).getMonth());
         } else {
            return false;
         }
      }
   }

   public boolean brO() {
      if (this.cosmeticData == null) {
         return false;
      } else {
         JsonElement var1 = this.brw().get("rotation_selectable");
         return var1 != null && var1.isJsonPrimitive() ? var1.getAsBoolean() : false;
      }
   }

   public boolean brP() {
      if (this.cosmeticData == null) {
         return false;
      } else {
         JsonElement var1 = this.brw().get("rotation_selected");
         return var1 != null && var1.isJsonPrimitive() ? var1.getAsBoolean() : false;
      }
   }

   @Override
   public String toString() {
      return "CosmeticInfo{cosmeticId=" + this.cosmeticId + ", cosmeticType=" + this.cosmeticType + ", cosmeticData=" + db.iQ.toJson(this.cosmeticData) + '}';
   }

   public boolean brQ() {
      if (this.cosmeticData == null) {
         return false;
      } else {
         JsonElement var1 = this.brw().get("rotation_selectable");
         return var1 != null && var1.isJsonPrimitive();
      }
   }

   public aDa brR() {
      if (this.sourceData == null) {
         return aDa.UNRECOGNIZED;
      } else if (!this.sourceData.has("source")) {
         return aDa.UNRECOGNIZED;
      } else {
         String var1 = this.sourceData.get("source").getAsString();
         if (var1 != null) {
            try {
               return aDa.valueOf(var1);
            } catch (Exception var3) {
               return aDa.UNRECOGNIZED;
            }
         } else {
            return aDa.UNRECOGNIZED;
         }
      }
   }

   public boolean brS() {
      aDk var1 = this.brT();
      return var1 == null ? false : var1.brS();
   }

   public void hd(boolean var1) {
      this.brT().hd(var1);
   }

   public aCN getGlintColor() {
      aDk var1 = this.brT();
      return var1 == null ? null : var1.getGlintColor();
   }

   public aDk brT() {
      if (this.brv() != aNH.CAPE) {
         return null;
      } else {
         if (this.glintData == null) {
            this.bro();
         }

         return this.glintData;
      }
   }
}
