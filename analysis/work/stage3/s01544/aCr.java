package net.badlion.a;
import mc.*;

import java.util.UUID;

@aBN
public class aCr {
   private final UUID punishedUuid;
   private final boolean muting;
   private final String reason;
   private final long time;
   private final String channel;

   public aCr(UUID var1, boolean var2, String var3, long var4, String var6) {
      this.punishedUuid = var1;
      this.muting = var2;
      this.reason = var3;
      this.time = var4;
      this.channel = var6;
   }
}
