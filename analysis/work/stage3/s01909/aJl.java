package net.badlion.a;
import mc.*;

@aBN
public class aJl {
   private final aJi action;
   private final String address;
   private final int port;
   private final String nickname;
   private final String password;
   private final String channelId;

   public aJl(aJi var1) {
      this.action = var1;
      this.address = null;
      this.port = 0;
      this.nickname = null;
      this.password = null;
      this.channelId = null;
   }

   public aJl(String var1, int var2, String var3, String var4) {
      this.action = aJi.CONNECT;
      this.address = var1;
      this.port = var2;
      this.nickname = var3;
      this.password = var4;
      this.channelId = null;
   }

   public aJl(String var1) {
      this.action = aJi.SWITCH_CHANNEL;
      this.address = null;
      this.port = 0;
      this.nickname = null;
      this.password = null;
      this.channelId = var1;
   }
}
