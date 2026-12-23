package net.badlion.a;
import mc.*;

import java.util.UUID;

@aBN
public class aCv extends aBY {
   private UUID uuid;
   private String username;
   private boolean blocking;

   public UUID getUuid() {
      return this.uuid;
   }

   public String getUsername() {
      return this.username;
   }

   public boolean isBlocking() {
      return this.blocking;
   }
}
