package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;

public class aaa implements ZR {
   @Override
   public JsonObject j(JsonObject var1) {
      String var2 = "showItemPickupInfo";
      if (!var1.has(var2)) {
         return var1;
      } else {
         JsonObject var3 = var1.getAsJsonObject(var2);
         var1.add("showItemInfo", var3);
         return var1;
      }
   }
}
