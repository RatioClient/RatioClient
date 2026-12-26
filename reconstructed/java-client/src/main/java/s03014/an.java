package net.badlion.a;
import mc.*;
import mc.ave;


import com.mojang.authlib.GameProfile;
import java.util.UUID;

public class an extends net.badlion.clientcommon.util.b {
   @Override
   public void a(UUID var1, String var2) {
      GameProfile var3 = new GameProfile(var1, var2);
      ave.A().ab().loadProfileTextures(var3, new ao(this, var3, var1), false, true);
   }

   static org.apache.logging.log4j.Logger access$000() {
      return LOGGER;
   }

   @Override
   public VL a(net.badlion.clientcommon.util.b.bR var1) {
      return new aPv(var1.getDisplayName(), var1.getUuid(), var1.getAccessToken(), var1.bzZ() ? "MOJANG" : "LEGACY", var1.getUserID());
   }
}
