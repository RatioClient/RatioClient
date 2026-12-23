package net.badlion.a;
import mc.*;

import java.util.UUID;

public abstract class VE implements VL {
   private UUID uuid;

   @Override
   public final UUID getPlayerUUID() {
      UUID var1 = this.uuid;
      return var1 == null ? (this.uuid = this.acS()) : var1;
   }

   protected abstract UUID acS();
}
