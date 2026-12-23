package net.badlion.a;
import mc.*;

import com.google.gson.Gson;
import com.google.gson.JsonObject;

public class ZZ implements ZR {
   @Override
   public JsonObject j(JsonObject var1) {
      if (var1.has("betterframesConfig")) {
         JsonObject var2 = var1.get("betterframesConfig").getAsJsonObject();
         JsonObject var3;
         if (var1.has("playerList")) {
            var3 = var1.get("playerList").getAsJsonObject();
         } else {
            var3 = new JsonObject();
            var1.add("playerList", var3);
         }

         if (var2.has("tabIconPosition")) {
            Gson var4 = new Gson();
            abF.b var5 = (abF.b)var4.fromJson(var2.remove("tabIconPosition"), abF.b.class);
            if (var3.has("blcIconPosition")) {
               var3.remove("blcIconPosition");
            }

            var3.add("blcIconPosition", var4.toJsonTree(var5));
         }

         if (var2.has("pingNumbers")) {
            JsonObject var6 = var2.remove("pingNumbers").getAsJsonObject();
            if (var3.has("showPingNumbers")) {
               var3.remove("showPingNumbers");
            }

            var3.add("showPingNumbers", var6);
         }

         if (var2.has("badlionIconsInTab")) {
            JsonObject var7 = var2.remove("badlionIconsInTab").getAsJsonObject();
            if (var3.has("showBlcIcons")) {
               var3.remove("showBlcIcons");
            }

            var3.add("showBlcIcons", var7);
         }
      }

      return var1;
   }
}
