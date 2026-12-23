package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;

class Lv implements Runnable {
   Lv(Lt var1, String var2, JsonObject var3) {
      this.arG = var1;
      this.arH = var2;
      this.arF = var3;
   }

   @Override
   public void run() {
      JsonObject var1 = (JsonObject)db.iR.toJsonTree(new Nm(this.arH, this.arF));
      aJb var2 = new aJb(db.minecraft.lT().getPlayerUUID(), "braze-analytics", db.iR.toJsonTree(new aJd("BRAZE_EVENT", var1)).getAsJsonObject());
      String var3 = db.iR.toJson(var2);
      Lt.access$000().info("Sending braze message to stream service: " + var3);
      db.getInstance().getWrapper().sendStreamsMessage(var3);
   }
}
