package net.badlion.a;
import mc.*;

import java.util.UUID;

@aBN
public class aHW {
   private final UUID uuid;
   private final String username;
   private final int color;
   private aHX role;

   public aHW(UUID var1, String var2, aHX var3, int var4) {
      this.uuid = var1;
      this.username = var2;
      this.color = var4;
      this.role = var3;
      db.getInstance().fo().l(var1, var2);
   }

   public UUID getUuid() {
      return this.uuid;
   }

   public String getUsername() {
      return this.username;
   }

   public int getColor() {
      return this.color;
   }

   public aHX bzh() {
      return this.role;
   }

   public void a(aHX var1) {
      this.role = var1;
   }
}
