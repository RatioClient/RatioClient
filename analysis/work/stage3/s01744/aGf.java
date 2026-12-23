package net.badlion.a;
import mc.*;

import java.util.UUID;

public class aGf {
   private final String username;
   private final UUID uuid;
   private final boolean czz;
   private final boolean czA;

   public aGf(UUID var1, aGb var2, boolean var3) {
      this(var2.getName(), var1, var2.yY(), var3);
   }

   public aGf(String var1, UUID var2, boolean var3, boolean var4) {
      this.username = var1;
      this.uuid = var2;
      this.czz = var3;
      this.czA = var4;
      db.getInstance().fo().l(var2, var1);
   }

   public String getUsername() {
      return this.username;
   }

   public UUID getUuid() {
      return this.uuid;
   }

   public boolean yY() {
      return this.czz;
   }

   public boolean bxv() {
      return this.czA;
   }

   public WJ Fm() {
      WJ var1 = db.getInstance().fo().Q(this.uuid);
      return var1 != null ? var1 : db.jl.eN();
   }
}
