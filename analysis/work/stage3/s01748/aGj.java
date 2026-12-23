package net.badlion.a;
import mc.*;

import java.util.UUID;

@aBN
public class aGj {
   private final aGj.a type;
   private final UUID uuid;
   private final aGb friendData;

   public aGj(aGj.a var1, UUID var2, aGb var3) {
      this.type = var1;
      this.uuid = var2;
      this.friendData = var3;
   }

   public aGj.a bxz() {
      return this.type;
   }

   public UUID getUuid() {
      return this.uuid;
   }

   public aGb bxA() {
      return this.friendData;
   }

   public static enum a {
      STATE,
      SERVER,
      STATUS;
   }
}
