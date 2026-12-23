package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class eR extends Event {
   private final int x;
   private final int z;

   public eR(int var1, int var2) {
      super(net.badlion.clientcommon.event.a.CHUNK_UNLOAD);
      this.x = var1;
      this.z = var2;
   }

   public int getX() {
      return this.x;
   }

   public int getZ() {
      return this.z;
   }
}
