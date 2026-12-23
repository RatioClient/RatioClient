package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class eP extends Event {
   private String qH;

   public eP(String var1) {
      super(net.badlion.clientcommon.event.a.CHAT_SENT);
      this.qH = var1;
   }

   public String kH() {
      return this.qH;
   }

   public void am(String var1) {
      this.qH = var1;
   }

   public boolean ku() {
      return this.isCancelled() || this.qH == null || this.qH.trim().isEmpty();
   }
}
