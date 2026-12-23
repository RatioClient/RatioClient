package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;

public class aBD {
   private JsonObject crM = null;

   public aBD() {
      String var1;
      if (db.getInstance().getWrapper().getBuildType() == aBL.PRODUCTION3) {
         var1 = "https://assets.badlion.net/client/patch-notes/3.0/patch_notes.json";
      } else if (db.getInstance().getWrapper().getBuildType() == aBL.INSIDER3) {
         var1 = "https://assets.badlion.net/client/patch-notes/3.0/insider_patch_notes.json";
      } else if (db.getInstance().getWrapper().getBuildType() == aBL.INSIDER) {
         var1 = "https://assets.badlion.net/client/patch-notes/insider_patch_notes.json";
      } else {
         var1 = "https://assets.badlion.net/client/patch-notes/patch_notes.json";
      }

      net.badlion.clientcommon.util.t.c(var1, var1x -> {
         String var2 = var1x.getContent();
         if (var1x.isSuccess() && !var2.isEmpty() && !var2.startsWith("<?xml")) {
            this.crM = (JsonObject)db.iR.fromJson(var2, JsonObject.class);
         }
      });
   }

   public JsonObject bpS() {
      return this.crM;
   }
}
