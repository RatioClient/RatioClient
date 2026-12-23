package net.badlion.a;
import mc.*;

import java.util.UUID;

@aBN
@aJe("CANCEL_INVITE_REQUEST")
public class azE extends azn {
   private UUID targetedUserId;
   private String roomId;

   public azE(UUID var1, String var2) {
      this.targetedUserId = var1;
      this.roomId = var2;
   }
}
