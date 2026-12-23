package net.badlion.a;
import mc.*;

import java.util.UUID;

public class aCj extends aCd {
   private final UUID uuid;

   public aCj(aBZ var1, String var2, UUID var3, String var4) {
      super(var1, var2, var4);
      this.uuid = var3;
      db.getInstance().fo().l(var3, var2);
   }

   public UUID getUuid() {
      return this.uuid;
   }
}
