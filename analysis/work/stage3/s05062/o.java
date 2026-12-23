package net.badlion.clientcommon.cef;
import mc.*;

public enum o {
   INITIALIZATION("initialization"),
   OPEN_MENU("openMenu"),
   INVOKE_TUTORIAL("invokeTutorial");

   private final String eventName;

   private o(String var3) {
      this.eventName = var3;
   }

   public String getEventName() {
      return this.eventName;
   }
}
