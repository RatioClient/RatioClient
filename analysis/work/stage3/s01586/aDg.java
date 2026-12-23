package net.badlion.a;
import mc.*;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import org.apache.commons.lang3.EnumUtils;

public enum aDg {
   ARM(LC.cW("Arm")),
   BACK(LC.cW("Back"));

   private String niceName;

   private aDg(String var3) {
      this.niceName = var3;
   }

   @Override
   public String toString() {
      return LC.translate(this.niceName);
   }

   public static aDg fromGlobalData(JsonObject var0) {
      if (var0 == null) {
         return ARM;
      } else {
         JsonElement var1 = var0.get("location");
         if (var1 == null) {
            return ARM;
         } else {
            String var2 = var1.getAsString();
            return safeValueOf(var2);
         }
      }
   }

   public static aDg safeValueOf(String var0) {
      aDg var1 = (aDg)EnumUtils.getEnum(aDg.class, var0);
      return var1 == null ? ARM : var1;
   }
}
