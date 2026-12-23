package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class fH extends Event {
   private final VG rs;

   public fH(VG var1) {
      super(net.badlion.clientcommon.event.a.SERVER_CONNECT);
      this.rs = var1;
   }

   public VG lz() {
      return this.rs;
   }
}
