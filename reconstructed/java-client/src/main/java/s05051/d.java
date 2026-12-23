package net.badlion.clientcommon.cef;
import mc.*;


import me.friwi.jcefmaven.MavenCefAppHandlerAdapter;
import net.badlion.a.aBP;

class d extends MavenCefAppHandlerAdapter {
   package final net.badlion.clientcommon.cef.b nd;

   d(net.badlion.clientcommon.cef.b var1) {
      this.nd = var1;
   }

   @aBP
   public void onContextInitialized() {
      net.badlion.clientcommon.cef.b.a(this.nd).registerSchemeHandlerFactory("HTTP", "blcinternal", new k());
   }

   @aBP
   public void onScheduleMessagePumpWork(long var1) {
   }
}
