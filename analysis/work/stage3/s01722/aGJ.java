package net.badlion.a;
import mc.*;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;

public class aGJ implements TypeAdapterFactory {
   private static final Gson aTv = new Gson();

   public void k(JsonElement var1) {
      if (var1.isJsonObject()) {
         JsonObject var2 = var1.getAsJsonObject();
         if (var2.has("b")) {
            var2.add("boxLines", var2.get("b"));
            var2.remove("b");
            JsonElement var3 = var2.get("boxLines");
            if (var3.isJsonArray()) {
               for (JsonElement var6 : var3.getAsJsonArray()) {
                  if (var6.isJsonObject()) {
                     JsonObject var7 = var6.getAsJsonObject();
                     if (var7.has("a")) {
                        var7.add("boxes", var7.get("a"));
                        var7.remove("a");
                        JsonElement var8 = var7.get("boxes");
                        if (var8.isJsonArray()) {
                           for (JsonElement var11 : var8.getAsJsonArray()) {
                              if (var11.isJsonObject()) {
                                 JsonObject var12 = var11.getAsJsonObject();
                                 if (var12.has("a")) {
                                    var12.add("text", var12.get("a"));
                                    var12.remove("a");
                                 }

                                 if (var12.has("b")) {
                                    var12.add("variable", var12.get("b"));
                                    var12.remove("b");
                                 }

                                 if (var12.has("c")) {
                                    var12.add("modColor", var12.get("c"));
                                    var12.remove("c");
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         if (var2.has("c")) {
            var2.add("widthOffset", var2.get("c"));
            var2.remove("c");
         }

         if (var2.has("d")) {
            var2.add("currentWidth", var2.get("d"));
            var2.remove("d");
         }

         if (var2.has("e")) {
            var2.add("currentHeight", var2.get("e"));
            var2.remove("e");
         }

         if (var2.has("f")) {
            var2.add("lastState", var2.get("f"));
            var2.remove("f");
         }
      }
   }

   public <T> TypeAdapter<T> create(Gson var1, TypeToken<T> var2) {
      if (!aue.class.isAssignableFrom(var2.getRawType())) {
         return null;
      } else {
         TypeAdapter var3 = var1.getDelegateAdapter(this, var2);
         return new aGK(this, var3);
      }
   }
}
