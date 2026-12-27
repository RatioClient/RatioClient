package net.badlion.a;
import mc.*;


import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import java.util.Map.Entry;

public class et implements JsonDeserializer<net.badlion.a.ex> {
   public ex deserialize(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      return this.b(var1, var2, var3);
   }

   public net.badlion.a.ex b(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      if (!var1.isJsonObject()) {
         return null;
      } else {
         JsonObject var4 = var1.getAsJsonObject();
         net.badlion.a.ex var5 = new net.badlion.a.ex();
         if (var4.has("name")) {
            var5.name = var4.get("name").getAsString();
         }

         if (var4.has("primaryMesh")) {
            var5.primaryMesh = var4.get("primaryMesh").getAsString();
         }

         if (var4.has("scale")) {
            var5.scale = var4.get("scale").getAsFloat();
         }

         if (var4.has("scaleGui")) {
            var5.scaleGui = var4.get("scaleGui").getAsFloat();
         }

         if (var4.has("scaleItems")) {
            var5.scaleItems = var4.get("scaleItems").getAsFloat();
         }

         if (var4.has("renderHeldItems")) {
            var5.renderHeldItems = var4.get("renderHeldItems").getAsBoolean();
         }

         if (var4.has("leftHands")) {
            this.a(var5.leftHands, var4.get("leftHands"), var3);
         }

         if (var4.has("rightHands")) {
            this.a(var5.rightHands, var4.get("rightHands"), var3);
         }

         if (var4.has("head")) {
            var5.head = var4.get("head").getAsString();
         }

         if (var4.has("meshes")) {
            var5.meshes = (Map<String, net.badlion.a.eq>)var3.deserialize(var4.get("meshes"), new net.badlion.a.eu(this).getType());
         }

         return var5;
      }
   }

   private void a(Map<String, net.badlion.a.ey> var1, JsonElement var2, JsonDeserializationContext var3) {
      var1.clear();
      if (var2.isJsonArray()) {
         for (String var7 : a(var2.getAsJsonArray())) {
            var1.put(var7, new net.badlion.a.ey(var7));
         }
      } else if (var2.isJsonObject()) {
         for (Entry var9 : ((JsonObject)var2).entrySet()) {
            net.badlion.a.ey var10 = (net.badlion.a.ey)var3.deserialize((JsonElement)var9.getValue(), net.badlion.a.ey.class);
            var10.pz = (String)var9.getKey();
            var1.put(var10.pz, var10);
         }
      }
   }

   public static String[] a(JsonArray var0) {
      ArrayList<String> var1 = new ArrayList<>(var0.size());
      int var2 = 0;

      for (int var3 = var0.size(); var2 < var3; var2++) {
         JsonElement var4 = var0.get(var2);
         if (var4.isJsonPrimitive()) {
            var1.add(var4.getAsString());
         }
      }

      return var1.toArray(new String[0]);
   }
}
