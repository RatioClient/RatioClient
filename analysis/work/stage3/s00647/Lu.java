package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;

class Lu implements Runnable {
   Lu(Lt var1, No var2, JsonObject var3) {
      this.arG = var1;
      this.arE = var2;
      this.arF = var3;
   }

   @Override
   public void run() {
      JsonObject var1 = (JsonObject)db.iR.toJsonTree(new Nn(this.arE, this.arF));
      aJb var2 = new aJb(db.minecraft.lT().getPlayerUUID(), "mixpanel-analytics", db.iR.toJsonTree(new aJd("MIXPANEL_EVENT", var1)).getAsJsonObject());
      String var3 = db.iR.toJson(var2);
      Lt.access$000().debug("Sending mixpanel message to stream service: " + var3);
      db.getInstance().getWrapper().sendStreamsMessage(var3);
   }
}
