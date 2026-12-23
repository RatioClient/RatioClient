package net.badlion.a;
import mc.*;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;

public class aGZ implements TypeAdapterFactory {
   public void a(net.badlion.clientcommon.mods.render.bF var1, JsonObject var2) {
      var2.add("backgroundColor", db.iQ.toJsonTree(var1.getGraphicModeSettings().jg()));
      var2.add("labelColor", db.iQ.toJsonTree(var1.getGraphicModeSettings().ji()));
      var2.add("fancyFont", db.iQ.toJsonTree(var1.getGraphicModeSettings().jm()));
   }

   public void k(JsonElement var1) {
      if (var1.isJsonObject()) {
         JsonObject var2 = var1.getAsJsonObject();
         JsonObject var3 = this.t(var2);
         JsonObject var4 = this.u(var2);
         if (var2.has("backgroundColor")) {
            JsonElement var5 = var2.get("backgroundColor");
            if (!var3.has("backgroundColor")) {
               var3.add("backgroundColor", var5);
               if (var5.isJsonObject()) {
                  var5.getAsJsonObject().add("set", new JsonPrimitive(true));
               }
            }
         }

         if (var2.has("labelColor")) {
            JsonElement var6 = var2.get("labelColor");
            if (!var3.has("textColor")) {
               var3.add("textColor", var6);
               if (var6.isJsonObject()) {
                  var6.getAsJsonObject().add("set", new JsonPrimitive(true));
               }
            }
         }

         if (var2.has("fancyFont")) {
            JsonElement var7 = var2.get("fancyFont");
            if (!var3.has("fancyFont")) {
               var3.add("fancyFont", var7);
               if (var7.isJsonObject()) {
                  var7.getAsJsonObject().add("set", new JsonPrimitive(true));
               }
            }
         }

         if (var2.has("textModShowPrefix")) {
            JsonElement var8 = var2.get("textModShowPrefix");
            if (!var4.has("showPrefix")) {
               var4.add("showPrefix", var8);
               if (var8.isJsonObject()) {
                  var8.getAsJsonObject().add("set", new JsonPrimitive(true));
               }
            }
         }
      }
   }

   private JsonObject t(JsonObject var1) {
      if (var1.has("graphicModeSettings")) {
         return var1.get("graphicModeSettings").getAsJsonObject();
      } else {
         JsonObject var2 = new JsonObject();
         var1.add("graphicModeSettings", var2);
         return var2;
      }
   }

   private JsonObject u(JsonObject var1) {
      if (var1.has("textModeSettings")) {
         return var1.get("textModeSettings").getAsJsonObject();
      } else {
         JsonObject var2 = new JsonObject();
         var1.add("textModeSettings", var2);
         return var2;
      }
   }

   public <T> TypeAdapter<T> create(Gson var1, TypeToken<T> var2) {
      if (!net.badlion.clientcommon.mods.render.bF.class.isAssignableFrom(var2.getRawType())) {
         return null;
      } else {
         TypeAdapter var3 = var1.getDelegateAdapter(this, var2);
         return new aHa(this, var3);
      }
   }
}
