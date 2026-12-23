package net.badlion.a;
import mc.*;

import java.nio.ByteBuffer;
import net.badlion.clientcommon.util.Internals;

public class Mi {
   public final ByteBuffer auX;
   public final ByteBuffer auY;
   private boolean auZ = false;

   public Mi(ByteBuffer var1, ByteBuffer var2) {
      this.auX = var1;
      this.auY = var2;
   }

   public void free() {
      if (!this.auZ) {
         this.auZ = true;
         Internals.UNSAFE.freeMemory(aJv.getAddress0(this.auX));
         if (this.auY != null) {
            Internals.UNSAFE.freeMemory(aJv.getAddress0(this.auY));
         }
      }
   }
}
