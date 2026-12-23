package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;

final class BQ extends Ch {
   BQ(aCU var1) {
      this.BS = var1;
   }

   public void d(aCU var1) {
      if (this.BS.bry() == null) {
         this.BS.q(new JsonObject());
      }

      db.getInstance().fI().a(new jZ(this.BS.bry(), LC.b("Shield Settings"), LC.b("Shield Location"), this.BS), true);
   }
}
