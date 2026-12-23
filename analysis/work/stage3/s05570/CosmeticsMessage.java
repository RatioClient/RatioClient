package net.badlion.clientcommon.type.cosmetics.request;
import mc.*;

import com.google.gson.JsonObject;
import net.badlion.a.aBN;
import net.badlion.a.aBP;

@aBP
@aBN
public class CosmeticsMessage {
   private final String type;
   private final JsonObject data;

   public CosmeticsMessage(String var1, JsonObject var2) {
      this.type = var1;
      this.data = var2;
   }

   public String type() {
      return this.type;
   }

   public JsonObject data() {
      return this.data;
   }
}
