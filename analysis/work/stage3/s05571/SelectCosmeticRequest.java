package net.badlion.clientcommon.type.cosmetics.request;
import mc.*;

import net.badlion.a.aBN;
import net.badlion.a.aBP;
import net.badlion.a.aNH;

@aBP
@aBN
public class SelectCosmeticRequest {
   private final aNH type;
   private final int cosmeticId;

   public SelectCosmeticRequest(aNH var1, int var2) {
      this.type = var1;
      this.cosmeticId = var2;
   }
}
