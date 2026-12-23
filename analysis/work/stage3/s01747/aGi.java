package net.badlion.a;
import mc.*;

@aBN
public class aGi {
   private final String username;
   private final aGe onlineStatus;
   private final aGd setting;
   private final boolean showServerToFriends;
   private final boolean showLastOnline;

   public aGi(String var1, aGe var2, aGd var3, boolean var4, boolean var5) {
      this.username = var1;
      this.onlineStatus = var2;
      this.setting = var3;
      this.showServerToFriends = var4;
      this.showLastOnline = var5;
   }

   public aGi() {
      this.username = "";
      this.onlineStatus = aGe.OFFLINE;
      this.setting = aGd.EVERYONE;
      this.showServerToFriends = false;
      this.showLastOnline = true;
   }

   public String getUsername() {
      return this.username;
   }

   public aGe bxt() {
      return this.onlineStatus;
   }

   public aGd bxw() {
      return this.setting;
   }

   public boolean bxx() {
      return this.showServerToFriends;
   }

   public boolean bxy() {
      return this.showLastOnline;
   }
}
