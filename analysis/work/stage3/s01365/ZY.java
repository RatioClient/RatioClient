package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;

public class ZY implements ZR {
   @Override
   public JsonObject j(JsonObject var1) {
      String var2 = "betterframesConfig";
      if (!var1.has(var2)) {
         return var1;
      } else {
         JsonObject var3 = var1.getAsJsonObject(var2);
         JsonObject var4 = new JsonObject();
         JsonObject var5 = var3.getAsJsonObject("badlionFontNameTags");
         if (var5 != null) {
            var4.add("badlionFont", var5);
         }

         JsonObject var6 = var3.getAsJsonObject("nametagBorders");
         if (var6 != null) {
            var4.add("nameTagBorders", var6);
         }

         JsonObject var7 = var3.getAsJsonObject("showF5NameTags");
         if (var7 != null) {
            var4.add("showInF5", var7);
         }

         JsonObject var8 = var3.getAsJsonObject("nametagsTextShadow");
         if (var8 != null) {
            var4.add("textShadow", var8);
         }

         var1.add("nameTags", var4);
         return var1;
      }
   }
}
