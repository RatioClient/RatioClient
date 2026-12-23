package net.badlion.a;
import mc.*;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.LinkedList;

class ajL implements adM<JsonObject> {
   ajL(ajI var1, int var2) {
      this.bpY = var1;
      this.bqb = var2;
   }

   public void l(JsonObject var1) {
      if (var1 != null) {
         if (var1.get("success").getAsBoolean()) {
            if (ajI.c(this.bpY) == null) {
               int var2 = var1.get("totalPages").getAsInt();
               ajI.a(this.bpY, new LinkedList());

               for (int var3 = 0; var3 < var2 + 1; var3++) {
                  ajI.c(this.bpY).add(var3);
               }
            }

            if (ajI.d(this.bpY) == 0L) {
               ajI.a(this.bpY, var1.get("lastUpdated").getAsLong());
            }

            this.bpY.bpF = var1.get("totalAuctions").getAsInt();
            long var7 = System.currentTimeMillis();
            JsonArray var4 = var1.get("auctions").getAsJsonArray();

            for (int var5 = 0; var5 < var4.size(); var5++) {
               JsonObject var6 = var4.get(var5).getAsJsonObject();
               ajI.a(this.bpY, var6);
            }

            this.bpY.bpK = (int)(System.currentTimeMillis() - var7);
         } else {
            ajI.c(this.bpY).addLast(this.bqb);
         }
      }
   }
}
