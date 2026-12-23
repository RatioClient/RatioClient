package net.badlion.a;
import mc.*;

public interface UV {
   boolean ZF();

   boolean ZG();

   boolean ZH();

   boolean ZI();

   boolean ZJ();

   Runnable ZK();

   boolean ZL();

   String getValue();

   public static enum a {
      OPEN_URL,
      OPEN_FILE,
      RUN_COMMAND,
      TWITCH_USER_INFO,
      SUGGEST_COMMAND,
      CHANGE_PAGE,
      RUN_METHOD;
   }
}
