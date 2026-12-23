package net.badlion.a;
import mc.*;

import com.google.common.collect.Lists;
import java.util.Collection;

public class ts extends tq {
   private final sA Oc;

   public ts(sA var1) {
      this.Oc = var1;
      this.setup();
   }

   @Override
   protected Collection<zu<?>> wE() {
      return Lists.newArrayList(
         new zu[]{
            ((AO)new AO(LC.b("Presets")).bT("replay-common-menu-content-container-entry")).f(new tt(this)),
            ((AO)new AO(LC.b("Path Smoothing")).bT("replay-common-menu-content-container-entry")).f(new tu(this))
         }
      );
   }
}
