package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;

class ajN implements Runnable {
   ajN(ajI var1, JsonObject var2, boolean var3) {
      this.bpY = var1;
      this.bqc = var2;
      this.bqd = var3;
   }

   @Override
   public void run() {
      this.bpY.a(this.bqc, true, this.bqd, false);
   }
}
