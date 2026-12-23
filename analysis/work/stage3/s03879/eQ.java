package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class eQ extends Event {
   private final int x;
   private final int z;

   public eQ(int var1, int var2) {
      super(net.badlion.clientcommon.event.a.CHUNK_LOAD);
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
