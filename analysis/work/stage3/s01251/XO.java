package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.io.File;

class XO implements Runnable {
   XO(XK var1, File var2, String var3) {
      this.aPL = var1;
      this.acT = var2;
      this.aPM = var3;
   }

   @Override
   public void run() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("path", this.acT.getAbsolutePath());
      XK.LC().info("Copying screenshot " + this.acT.getAbsolutePath());
      String var2 = db.getInstance().getWrapper().copyImage(db.iR.toJson(var1));
      XK.LC().info("Response: " + var2);
      JsonObject var3 = (JsonObject)db.iR.fromJson(var2, JsonObject.class);
      if (var3.has("success") && var3.get("success").getAsBoolean()) {
         db.getInstance().fJ().a(new aHI().lM(LC.b("Success")).lN(LC.b("Image copied!")).a(aHH.a.SUCCESS).aC(3000L).byS());
      } else {
         db.getInstance().fJ().a(new aHI().lM(LC.b("Error")).lN(LC.b("Could not copy screenshot {0}", this.aPM)).a(aHH.a.ERROR).aC(3000L).byS());
      }
   }
}
