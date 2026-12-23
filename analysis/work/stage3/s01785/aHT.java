package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@aBN
public class aHT {
   private final UUID uuid;
   private aHW partyLeader;
   private final Map<UUID, aHW> members = new HashMap<>();

   public aHT(UUID var1, String var2) {
      this.uuid = UUID.randomUUID();
      this.partyLeader = new aHW(var1, var2, aHX.LEADER, -43691);
   }

   public UUID byZ() {
      return this.uuid;
   }

   public aHW bza() {
      return this.partyLeader;
   }

   public void a(aHW var1) {
      this.partyLeader = var1;
   }

   public Map<UUID, aHW> bzb() {
      return this.members;
   }

   public aHW O(UUID var1) {
      return this.members.get(var1);
   }

   public void a(UUID var1, String var2, aHX var3) {
      this.members.put(var1, new aHW(var1, var2, var3, -171));
   }

   public void P(UUID var1) {
      this.members.remove(var1);
   }
}
