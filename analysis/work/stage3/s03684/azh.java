package net.badlion.a;
import mc.*;

import java.util.UUID;

public class azh {
   private final UUID uuid;
   private String username = "Loading...";

   public azh(UUID var1) {
      this.uuid = var1;
      db.getInstance().fH().LU().a(var1, false, (var1x, var2) -> this.username = var2);
   }

   public azh(UUID var1, String var2) {
      this.uuid = var1;
      this.username = var2;
   }

   public UUID getUuid() {
      return this.uuid;
   }

   public String getUsername() {
      return this.username;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         net.badlion.a.azh var2 = (net.badlion.a.azh)var1;
         return this.uuid.equals(var2.uuid);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.uuid.hashCode();
   }
}
