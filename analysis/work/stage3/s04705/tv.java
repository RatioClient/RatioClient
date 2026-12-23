package net.badlion.a;
import mc.*;

import java.util.Collection;
import java.util.Collections;

public class tv extends tq {
   private final long currentTime;
   private final long Oe;

   public tv(long var1, long var3) {
      this.currentTime = var1;
      this.Oe = var3;
      this.setup();
   }

   @Override
   protected Collection<zu<?>> wE() {
      return Collections.singletonList(((AO)new AO(LC.b("Circle Path")).bT("replay-common-menu-content-container-entry")).f(new tw(this)));
   }
}
