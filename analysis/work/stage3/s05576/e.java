package net.badlion.clientcommon.type.cosmetics.request;
import mc.*;

import com.google.gson.JsonObject;
import net.badlion.a.aBN;
import net.badlion.a.aNH;

@aBN
public class e {
   private aNH cosmeticType;
   private int cosmeticId;
   private JsonObject extraData;

   public e(aNH var1, int var2) {
      this.cosmeticType = var1;
      this.cosmeticId = var2;
   }

   public e(aNH var1, int var2, JsonObject var3) {
      this.cosmeticType = var1;
      this.cosmeticId = var2;
      this.extraData = var3;
   }
}
