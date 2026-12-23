package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;
import org.jetbrains.annotations.Nullable;

public class fj extends Event {
   private final aKv.b qP;

   public fj(aKv.b var1) {
      super(net.badlion.clientcommon.event.a.HYPIXEL_CHANGE_LOCATION);
      this.qP = var1;
   }

   @Nullable
   public aKv.b kQ() {
      return this.qP;
   }
}
