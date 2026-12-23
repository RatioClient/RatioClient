package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class fJ extends Event {
   private String serverName;
   private int port;

   public fJ(String var1, int var2) {
      super(net.badlion.clientcommon.event.a.SERVER_JOIN);
      this.serverName = var1;
      this.port = var2;
   }

   public String getServerName() {
      return this.serverName;
   }

   public int getPort() {
      return this.port;
   }

   public void setPort(int var1) {
      this.port = var1;
   }
}
