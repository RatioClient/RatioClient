package net.badlion.clientcommon.type.cosmetics.request;
import mc.*;

import com.google.gson.JsonObject;
import net.badlion.a.aBN;
import net.badlion.a.aCU;
import net.badlion.a.aNH;

@aBN
public class g {
   private int cosmetic;
   private aNH type;
   private boolean delete;
   private JsonObject extra_data;

   public g(aCU var1) {
      this.cosmetic = var1.bru();
      this.type = var1.brv();
      this.delete = false;
      this.extra_data = var1.brw();
   }

   public g(aCU var1, boolean var2) {
      this.cosmetic = var1.bru();
      this.type = var1.brv();
      this.delete = var2;
      this.extra_data = var1.brw();
   }
}
