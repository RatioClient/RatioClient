package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class gF implements gG {
   private static final Logger LOGGER = LogManager.getLogger(gF.class);
   private gG.a dh = gG.a.NORMAL;

   @Override
   public void a(gG.a var1) {
   }

   @Override
   public boolean b(gG.a var1) {
      return this.dh == var1 ? true : this.c(var1);
   }

   @Override
   public void cL() {
      if (this.dh != gG.a.NORMAL) {
         this.c(gG.a.NORMAL);
      }
   }

   private boolean c(gG.a var1) {
      try {
         String var2 = db.getInstance().getWrapper().setCursor("{\"cursorType\": " + var1.ordinal() + "}");
         JsonObject var3 = (JsonObject)db.iR.fromJson(var2, JsonObject.class);
         if (var3.has("error")) {
            LOGGER.error("Failed to enable cursor : " + var3.get("error").getAsString());
            return false;
         } else if (var3.has("success")) {
            boolean var4 = var3.get("success").getAsBoolean();
            if (var4) {
               this.dh = var1;
            } else {
               LOGGER.error("Failed to enable cursor : Success = false");
            }

            return var4;
         } else {
            LOGGER.error("Failed to enable cursor : Invalid json");
            return false;
         }
      } catch (UnsatisfiedLinkError var5) {
         return false;
      } catch (Exception var6) {
         LOGGER.error("Failed to enable cursor : " + var6.getMessage(), var6);
         return false;
      }
   }
}
