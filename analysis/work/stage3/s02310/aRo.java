package net.badlion.a;
import mc.*;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public class aRo {
   public final String cZY;
   public final double bBM;
   public aRk cZZ;
   public String heldItem = null;
   public final int bBP;
   public String skin = null;
   public final int level;
   public double daa;

   public aRo(JsonElement var1) {
      JsonObject var2 = var1.getAsJsonObject();
      this.cZY = var2.get("type").getAsString();
      if (var2.has("exp")) {
         this.bBM = var2.get("exp").getAsDouble();
      } else {
         this.bBM = 0.0;
      }

      this.cZZ = aRk.valueOf(var2.get("tier").getAsString());
      if (var2.has("heldItem")) {
         JsonElement var3 = var2.get("heldItem");
         if (!var3.isJsonNull()) {
            this.heldItem = var3.getAsString();
            if (this.cZZ != aRk.MYTHIC && aRb.cYR.contains(this.heldItem)) {
               this.cZZ = this.cZZ.rarer();
            }
         }
      }

      this.bBP = var2.has("candyUsed") ? var2.get("candyUsed").getAsInt() : 0;
      if (var2.has("skin")) {
         JsonElement var4 = var2.get("skin");
         if (!var4.isJsonNull()) {
            this.skin = var4.getAsString();
         }
      }

      this.level = this.getLevel();
   }

   public aRo(String var1, double var2, aRk var4, String var5, int var6, String var7) {
      this.cZY = var1;
      this.bBM = var2;
      this.cZZ = var4;
      this.heldItem = var5;
      this.bBP = var6;
      this.skin = var7;
      this.level = this.getLevel();
   }

   private int getLevel() {
      int var1 = this.cZY.equals("GOLDEN_DRAGON") ? 200 : 100;
      int var2 = aQZ.cYC.get(this.cZZ);
      if (this.cZY.equals("BINGO")) {
         var2 = 0;
      }

      double var3 = this.bBM;
      double var5 = aQZ.cYD[var2];
      int var7 = 1;

      for (this.daa = 0.0; var3 >= var5; var5 = aQZ.cYD[var2]) {
         var7++;
         var2++;
         var3 -= var5;
         this.daa += var5;
         if (var7 >= var1) {
            break;
         }
      }

      for (int var8 = var7; var8 < var1; var2++) {
         var8++;
         this.daa = this.daa + aQZ.cYD[var2];
      }

      return var7;
   }
}
