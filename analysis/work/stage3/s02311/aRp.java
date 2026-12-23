package net.badlion.a;
import mc.*;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class aRp {
   public final String id;
   public final String name;
   public final aRk dab;
   public final Double dac;
   public final List<List<aRp.b>> dad;
   public final aRp.c dae;
   public final String category;
   public final Map<String, aRp.a> daf;

   public aRp(JsonObject var1) {
      this.id = var1.get("id").getAsString();
      this.name = var1.get("name").getAsString();
      if (var1.has("tier")) {
         this.dab = aRk.valueOf(var1.get("tier").getAsString());
      } else {
         this.dab = null;
      }

      if (var1.has("npc_sell_price")) {
         this.dac = var1.get("npc_sell_price").getAsDouble();
      } else {
         this.dac = null;
      }

      if (var1.has("prestige")) {
         JsonObject var2 = var1.get("prestige").getAsJsonObject();
         String var3 = var2.get("item_id").getAsString();
         ArrayList var4 = new ArrayList();

         for (JsonElement var6 : var2.get("costs").getAsJsonArray()) {
            var4.add(new aRp.b(var6.getAsJsonObject()));
         }

         this.dae = new aRp.c(var4, var3);
      } else {
         this.dae = null;
      }

      if (var1.has("upgrade_costs")) {
         this.dad = new ArrayList<>();

         for (JsonElement var16 : var1.get("upgrade_costs").getAsJsonArray()) {
            ArrayList var18 = new ArrayList();

            for (JsonElement var7 : var16.getAsJsonArray()) {
               var18.add(new aRp.b(var7.getAsJsonObject()));
            }

            this.dad.add(var18);
         }
      } else {
         this.dad = null;
      }

      if (var1.has("category")) {
         this.category = var1.get("category").getAsString();
      } else {
         this.category = null;
      }

      if (var1.has("gemstone_slots")) {
         this.daf = new HashMap<>();
         HashMap var13 = new HashMap();

         for (JsonElement var17 : var1.get("gemstone_slots").getAsJsonArray()) {
            JsonObject var19 = var17.getAsJsonObject();
            String var21 = var19.get("slot_type").getAsString();
            Integer var22 = (Integer)var13.get(var21);
            if (var22 == null) {
               var22 = 0;
            }

            ArrayList var8 = new ArrayList();
            if (var19.has("costs")) {
               for (JsonElement var10 : var19.get("costs").getAsJsonArray()) {
                  JsonObject var11 = var10.getAsJsonObject();
                  var8.add(new aRp.b(var11));
               }
            }

            aRp.a var23 = new aRp.a(var8, var21);
            var13.put(var21, var22 + 1);
            this.daf.put(var21 + "_" + var22, var23);
         }
      } else {
         this.daf = null;
      }
   }

   public static class a {
      public final List<aRp.b> dag;
      public final String dah;

      public a(List<aRp.b> var1, String var2) {
         this.dag = var1;
         this.dah = var2;
      }
   }

   public static class b {
      public final double amount;
      public final String rA;

      public b(JsonObject var1) {
         if (var1.has("amount")) {
            this.amount = var1.get("amount").getAsDouble();
         } else {
            this.amount = var1.get("coins").getAsDouble();
         }

         String var2 = var1.get("type").getAsString();
         if (var2.equals("ESSENCE")) {
            this.rA = "ESSENCE_" + var1.get("essence_type").getAsString();
         } else if (var2.equals("ITEM")) {
            this.rA = var1.get("item_id").getAsString();
         } else {
            this.rA = null;
         }
      }
   }

   public static class c {
      public final List<aRp.b> dag;
      public final String rA;

      public c(List<aRp.b> var1, String var2) {
         this.dag = var1;
         this.rA = var2;
      }
   }
}
