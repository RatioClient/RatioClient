package net.badlion.clientcommon.cef;
import mc.*;

public enum m {
   READY("ready"),
   MUTATE("mutate"),
   MOD_MENU_INTEROP("modMenuInterop"),
   CLOSE_MENU("closeMenu"),
   INVOKE_PROFILER("invokeProfiler"),
   REPORT_WEB_CLIENT_EXCEPTION("reportWebClientException"),
   SEND_NOTIFICATION("sendNotification");

   private final String name;

   private m(String var3) {
      this.name = var3;
   }

   public String getName() {
      return this.name;
   }
}
