package net.badlion.a;
import mc.*;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public class aab implements ZR {
   private final Gson ce = new Gson();

   @Override
   public JsonObject j(JsonObject var1) {
      if (var1.has("tntTime")) {
         JsonObject var2 = var1.get("tntTime").getAsJsonObject();
         JsonElement var3 = var2.remove("textColor");
         if (var3 != null) {
            var2.add("tagTextColor", this.c(var3));
         }
      }

      if (var1.has("levelHead")) {
         JsonObject var5 = var1.get("levelHead").getAsJsonObject();
         JsonElement var6 = var5.remove("prefixColor");
         if (var6 != null) {
            var5.add("prefixModColor", this.c(var6));
         }

         JsonElement var4 = var5.remove("suffixColor");
         if (var4 != null) {
            var5.add("suffixModColor", this.c(var4));
         }
      }

      return var1;
   }

   private JsonElement c(JsonElement var1) {
      String var3 = var1.getAsString();
      int var2;
      switch (var3) {
         case "BLACK":
            var2 = 0;
            break;
         case "DARK_BLUE":
            var2 = 170;
            break;
         case "DARK_GREEN":
            var2 = 43520;
            break;
         case "DARK_AQUA":
            var2 = 43690;
            break;
         case "DARK_RED":
            var2 = 11141120;
            break;
         case "DARK_PURPLE":
            var2 = 11141290;
            break;
         case "GOLD":
            var2 = 16755200;
            break;
         case "GRAY":
            var2 = 11184810;
            break;
         case "DARK_GRAY":
            var2 = 5592405;
            break;
         case "BLUE":
            var2 = 5592575;
            break;
         case "GREEN":
            var2 = 5635925;
            break;
         case "AQUA":
            var2 = 5636095;
            break;
         case "RED":
            var2 = 16733525;
            break;
         case "LIGHT_PURPLE":
            var2 = 16733695;
            break;
         case "YELLOW":
            var2 = 16777045;
            break;
         default:
            var2 = -1;
      }

      net.badlion.clientcommon.util.U var5 = new net.badlion.clientcommon.util.U(0xFF000000 | var2);
      return this.ce.toJsonTree(new aCN(var5));
   }
}
