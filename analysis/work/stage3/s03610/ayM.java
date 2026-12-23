package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ayM extends axR {
   private final transient UUID uuid;
   private final transient Map<UUID, Runnable> col = new HashMap<>();
   private final transient ayN com;

   public ayM(axR var1, ayN var2) {
      this(UUID.randomUUID(), var1, var2);
   }

   public ayM(UUID var1, axR var2, ayN var3) {
      super(var2);
      this.uuid = var1;
      this.com = var3;
   }

   public UUID aLx() {
      return this.uuid;
   }

   public void bmY() {
      for (Runnable var4 : this.col.values().toArray(new Runnable[0])) {
         var4.run();
      }
   }

   public UUID M(Runnable var1) {
      UUID var2 = UUID.randomUUID();
      this.col.put(var2, var1);
      return var2;
   }

   public void F(UUID var1) {
      this.col.remove(var1);
   }

   public void bmZ() {
      this.col.clear();
   }

   @Override
   public void bmr() {
      this.com.a(this);
   }
}
