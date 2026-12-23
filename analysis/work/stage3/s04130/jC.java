package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;

class jC implements At.a {
   jC(jn var1) {
      this.BR = var1;
   }

   @Override
   public void onClick() {
      jn.a(this.BR, jn.a.STORE);
      this.BR.pS();
      this.BR.pT();
      Lt var1 = db.getInstance().fn();
      var1.a(No.CLIENT_COSMETIC_MENU_STORE_OPEN, new JsonObject());
   }
}
