package net.badlion.a;
import mc.*;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class aQQ {
   private final aQS cXJ;
   private final aQR cXK;
   private final aQU cXL;
   private final aQV cXM;
   private final aQW cXN;
   private final aQT cXO;
   private final ConcurrentMap<String, aRp> cXP = new ConcurrentHashMap<>();

   public aQQ(aQS var1, aQR var2, JsonArray var3) {
      this.cXJ = var1;
      this.cXK = var2;
      this.cXL = new aQU(this);
      this.cXM = new aQV(this);
      this.cXN = new aQW(this);
      this.cXO = new aQT(this);
      this.c(var3);
   }

   public void c(JsonArray var1) {
      for (JsonElement var3 : var1) {
         JsonObject var4 = var3.getAsJsonObject();
         aRp var5 = new aRp(var4);
         this.cXP.put(var5.id, var5);
      }
   }

   public aRf a(JsonElement var1, JsonElement var2, double var3, aRe var5) {
      aRf var6 = this.a(var1, var3, var5);
      if (var2 != null) {
         JsonObject var7 = var2.getAsJsonObject();
         this.a(var5, var7, var6);
      }

      return var6;
   }

   public aRf a(JsonElement var1, double var2, aRe var4) {
      JsonObject var5 = var1.getAsJsonObject();
      boolean var6 = var5.has("inventory");
      double var7 = 0.0;
      if (var5.has("currencies")) {
         JsonObject var9 = var5.get("currencies").getAsJsonObject();
         if (var9.has("coin_purse")) {
            var7 = var9.get("coin_purse").getAsDouble();
         }
      }

      aRf var16 = new aRf(var6, var7, var2);
      if (var6) {
         JsonObject var10 = var5.get("inventory").getAsJsonObject();
         JsonObject var11 = var5.has("shared_inventory") ? var5.get("shared_inventory").getAsJsonObject() : null;

         for (aRq var15 : aRq.values()) {
            if ((var15.getKey() != null || var15 == aRq.STORAGE) && (!var15.sharedInv() || var11 != null)) {
               this.a(var15, var15.sharedInv() ? var11 : var10, var16, var4);
            }
         }

         if (var10.has("sacks_counts")) {
            this.b(var10.get("sacks_counts").getAsJsonObject(), var16, var4);
         }
      }

      if (var5.has("pets_data")) {
         JsonObject var17 = var5.get("pets_data").getAsJsonObject();
         if (var17.has("pets")) {
            this.a(var17.get("pets").getAsJsonArray(), var16, var4);
         }
      }

      if (var5.has("currencies")) {
         JsonObject var18 = var5.get("currencies").getAsJsonObject();
         if (var18.has("essence")) {
            this.a(var18.get("essence").getAsJsonObject(), var16, var4);
         }
      }

      return var16;
   }

   public aRf a(JsonElement var1, aRe var2) {
      aRf var3 = new aRf(false, 0.0, 0.0);
      JsonObject var4 = var1.getAsJsonObject();
      this.a(var2, var4, var3);
      return var3;
   }

   private void a(aRe var1, JsonObject var2, aRf var3) {
      if (var2.has("items")) {
         JsonObject var4 = var2.get("items").getAsJsonObject();

         for (Entry var6 : var4.entrySet()) {
            JsonObject var7 = ((JsonElement)var6.getValue()).getAsJsonObject();
            if (!var7.has("borrowing") || !var7.get("borrowing").getAsBoolean()) {
               this.a(aRq.MUSEUM, var7, var3, var1);
            }
         }
      }

      if (var2.has("special")) {
         for (JsonElement var10 : var2.get("special").getAsJsonArray()) {
            JsonObject var11 = var10.getAsJsonObject();
            if (!var11.has("borrowing") || !var11.get("borrowing").getAsBoolean()) {
               this.a(aRq.MUSEUM, var11, var3, var1);
            }
         }
      }
   }

   private void a(JsonObject var1, aRf var2, aRe var3) {
      for (Entry var5 : var1.entrySet()) {
         if (((JsonElement)var5.getValue()).getAsJsonObject().has("current")) {
            aRh var6 = this.cXO.a("ESSENCE_" + (String)var5.getKey(), ((JsonElement)var5.getValue()).getAsJsonObject().get("current").getAsInt(), var3);
            var2.a(aRq.ESSENCE, var6);
         }
      }
   }

   private void b(JsonObject var1, aRf var2, aRe var3) {
      for (Entry var5 : var1.entrySet()) {
         aRh var6 = this.cXN.b((String)var5.getKey(), ((JsonElement)var5.getValue()).getAsInt(), var3);
         var2.a(aRq.SACK, var6);
      }
   }

   private void a(JsonArray var1, aRf var2, aRe var3) {
      for (JsonElement var5 : var1) {
         JsonObject var6 = var5.getAsJsonObject();
         aRo var7 = new aRo(var6);
         aRh var8 = this.cXM.a(var7, var3);
         var2.a(aRq.PET, var8);
      }
   }

   private void a(aRq var1, JsonObject var2, aRf var3, aRe var4) {
      if (var1 == aRq.STORAGE) {
         this.a("backpack_contents", var1, var2, var3, var4);
         this.a("backpack_icons", var1, var2, var3, var4);
      } else {
         String var5 = var1.getKey();
         if (var5.startsWith("bag_contents/")) {
            var5 = var5.replace("bag_contents/", "");
            if (var2.has("bag_contents")) {
               var2 = var2.get("bag_contents").getAsJsonObject();
            }
         }

         if (var2.has(var5)) {
            String var6 = var2.get(var5).getAsJsonObject().get("data").getAsString();
            Object var7 = this.cXK.ia(var6);
            if (var7 == null) {
               return;
            }

            aRt var8 = new aRt(var7, this.cXK);

            for (aRs var11 : var8.nt("i")) {
               aRh var12 = this.a(var11, var4);
               if (var12 != null) {
                  var3.a(var1, var12);
               }
            }
         }
      }
   }

   private void a(String var1, aRq var2, JsonObject var3, aRf var4, aRe var5) {
      if (var3.has(var1)) {
         JsonObject var6 = var3.get(var1).getAsJsonObject();

         for (Entry var8 : var6.entrySet()) {
            String var9 = ((JsonElement)var8.getValue()).getAsJsonObject().get("data").getAsString();
            Object var10 = this.cXK.ia(var9);
            if (var10 != null) {
               aRt var11 = new aRt(var10, this.cXK);

               for (aRs var14 : var11.nt("i")) {
                  aRh var15 = this.a(var14, var5);
                  if (var15 != null) {
                     var4.a(var2, var15);
                  }
               }
            }
         }
      }
   }

   public aRh a(Object var1, aRe var2) {
      if (var1 == null) {
         return null;
      } else {
         aRt var3 = new aRt(var1, this.cXK);
         return this.a((aRs)var3, var2);
      }
   }

   private aRh a(aRs var1, aRe var2) {
      aRn var3;
      try {
         var3 = new aRn(var1, this.cXK);
      } catch (IllegalStateException var5) {
         return null;
      }

      return this.cXL.a(var3, var2);
   }

   public aQS bJQ() {
      return this.cXJ;
   }

   public aQU bJR() {
      return this.cXL;
   }

   public aQV bJS() {
      return this.cXM;
   }

   public aQW bJT() {
      return this.cXN;
   }

   public aQT bJU() {
      return this.cXO;
   }

   public aRp nq(String var1) {
      return this.cXP.get(var1);
   }
}
