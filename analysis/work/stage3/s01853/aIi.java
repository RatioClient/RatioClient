package net.badlion.a;
import mc.*;

import java.util.UUID;

@aBN
public class aIi {
   private final UUID inviteUuid = UUID.randomUUID();
   private UUID invitedUuid;
   private String invitedUsername;

   public aIi(UUID var1) {
      this.invitedUuid = var1;
   }

   public aIi(String var1) {
      this.invitedUsername = var1;
   }

   public UUID bzl() {
      return this.inviteUuid;
   }
}
