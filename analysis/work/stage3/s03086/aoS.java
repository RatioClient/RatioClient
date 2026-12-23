package net.badlion.a;
import mc.*;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@aBN
public class aoS {
   private final String material;
   private final int durability;
   private final String skin;
   private final String name;
   private final String category;
   @SerializedName("npc_sell_price")
   private final float npcSellPrice;
   private final String furniture;
   private final String id;
   private aoS.a essence;

   public aoS(String var1, int var2, String var3, String var4, String var5, float var6, String var7, JsonArray var8, String var9) {
      this.material = var1;
      this.durability = var2;
      this.skin = var3;
      this.name = var4;
      this.category = var5;
      this.npcSellPrice = var6;
      this.id = var7;
      this.furniture = var9;
      if (var8 != null) {
         HashMap var10 = new HashMap();

         for (int var11 = 0; var11 < var8.size(); var11++) {
            JsonArray var12 = var8.get(var11).getAsJsonArray();

            for (int var13 = 0; var13 < var12.size(); var13++) {
               String var14 = "essence_type";
               if (var12.get(var13).getAsJsonObject().has("item_id")) {
                  var14 = "item_id";
               }

               Object var15 = (List)var10.get(var12.get(var13).getAsJsonObject().get(var14).getAsString());
               if (var15 == null) {
                  var15 = new ArrayList();
                  if (var13 > 0) {
                     for (int var16 = 0; var16 < var13; var16++) {
                        var15.add(0);
                     }
                  }
               }

               var15.add(var12.get(var13).getAsJsonObject().get("amount").getAsInt());
               var10.put(var12.get(var13).getAsJsonObject().get(var14).getAsString(), var15);
            }
         }

         this.essence = new aoS.a(var10);
      }
   }

   public static aoS m(JsonObject var0) {
      String var1 = var0.get("name").getAsString();
      String var2 = var0.has("material") ? var0.get("material").getAsString() : null;
      int var3 = var0.has("durability") ? var0.get("durability").getAsNumber().intValue() : 0;
      String var4 = null;
      if (var0.has("skin")) {
         JsonElement var5 = var0.get("skin");
         if (var5.isJsonPrimitive() && var5.getAsJsonPrimitive().isString()) {
            var4 = var5.getAsString();
         } else if (var5.isJsonObject()
            && var5.getAsJsonObject().has("value")
            && var5.getAsJsonObject().get("value").isJsonPrimitive()
            && var5.getAsJsonObject().getAsJsonPrimitive("value").isString()) {
            var4 = var5.getAsJsonObject().get("value").getAsString();
         }
      }

      String var10 = var0.has("category") ? var0.get("category").getAsString() : null;
      float var6 = var0.has("npc_sell_price") ? var0.get("npc_sell_price").getAsNumber().floatValue() : 0.0F;
      String var7 = var0.has("id") ? var0.get("id").getAsString() : null;
      JsonArray var8 = var0.has("upgrade_costs") ? var0.get("upgrade_costs").getAsJsonArray() : null;
      String var9 = var0.has("furniture") ? var0.get("furniture").getAsString() : null;
      return new aoS(var2, var3, var4, var1, var10, var6, var7, var8, var9);
   }

   public String getName() {
      return this.name;
   }

   public aoS.a aSi() {
      return this.essence;
   }

   public float aSj() {
      return this.npcSellPrice;
   }

   public int aSk() {
      return this.durability;
   }

   public String mq() {
      return this.category;
   }

   public String getId() {
      return this.id;
   }

   public String aSl() {
      return this.material;
   }

   public String aSm() {
      return this.skin;
   }

   public boolean aSn() {
      return this.furniture != null;
   }

   public static class a {
      private final Map<String, List<Integer>> bEy;

      public a(Map<String, List<Integer>> var1) {
         this.bEy = var1;
      }

      public Map<String, List<Integer>> aSo() {
         return this.bEy;
      }
   }
}
