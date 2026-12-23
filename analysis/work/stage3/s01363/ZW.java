package net.badlion.a;
import mc.*;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ZW implements ZR {
   public static final Map<String, String> aSQ = new HashMap<>();
   private static final Map<String, String> aSR = new HashMap<>();

   @Override
   public JsonObject j(JsonObject var1) {
      JsonObject var2 = var1.getAsJsonObject("modCategories");
      if (var2 != null) {
         JsonArray var3 = var2.getAsJsonArray("categories");
         if (var3 != null) {
            for (JsonElement var5 : var3) {
               JsonArray var6 = var5.getAsJsonObject().getAsJsonArray("mods");
               if (var6 != null) {
                  ArrayList var7 = new ArrayList();

                  for (int var8 = 0; var8 < var6.size(); var8++) {
                     String var9 = var6.get(var8).getAsString();
                     String var10 = aSQ.get(var9);
                     if (var10 != null) {
                        var9 = var10;
                     }

                     var7.add(var9);
                  }

                  var5.getAsJsonObject().add("mods", db.iQ.toJsonTree(var7).getAsJsonArray());
               }
            }
         }
      }

      JsonArray var11 = var1.getAsJsonArray("boxes");
      if (var11 == null) {
         return var1;
      } else {
         this.b(var11);
         return var1;
      }
   }

   private void b(JsonArray var1) {
      for (JsonElement var3 : var1) {
         JsonObject var4 = var3.getAsJsonObject();
         if (var4.has("boxes")) {
            this.b(var4.get("boxes").getAsJsonArray());
         }

         if (var4.has("identifier")) {
            String var5 = var4.get("identifier").getAsString();
            String var6 = aSR.get(var5);
            if (var6 != null) {
               var4.addProperty("identifier", var6);
            }
         }
      }
   }

   static {
      aSQ.put("AutoFriend", "Auto Friend");
      aSQ.put("BossBar", "Boss Bar");
      aSQ.put("MumbleLink", "Mumble Link");
      aSQ.put("TimeChanger", "Time Changer");
      aSQ.put("WeatherChanger", "Weather Changer");
      aSQ.put("JustEnoughItems", "Just Enough Items");
      aSQ.put("NickHider", "Nick Hider");
      aSQ.put("AutoText", "Auto Text");
      aSQ.put("BlockInfo", "Block Info");
      aSQ.put("ColorSaturation", "Color Saturation");
      aSQ.put("InventoryBlur", "Inventory Blur");
      aSQ.put("MotionBlur", "Motion Blur");
      aSQ.put("PotionStatus", "Potion Status");
      aSQ.put("ArmorStatus", "Armor Status");
      aSQ.put("MiniMap", "Minimap");
      aSR.put("armorstatus", "armor status");
      aSR.put("blockinfo", "block info");
      aSR.put("bossbar", "boss bar");
      aSR.put("boxNames", "potion status");
   }
}
