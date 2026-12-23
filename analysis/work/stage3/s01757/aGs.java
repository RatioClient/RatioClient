package net.badlion.a;
import mc.*;

import java.util.UUID;

@aBN
public class aGs {
   private final aGh type;
   private final String friend;

   public aGs(aGh var1, String var2) {
      this.type = var1;
      this.friend = var2;
   }

   public aGs(aGh var1, UUID var2) {
      this.type = var1;
      this.friend = var2.toString();
   }
}
