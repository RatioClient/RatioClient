package net.badlion.clientcommon.hooks;
import mc.*;

import java.nio.ByteBuffer;
import net.badlion.a.aBP;
import net.badlion.clientcommon.redirect.GLTweaker;

@aBP
public class EncryptionHooks {
   @aBP
   public static byte[] hookDecryptedLoadClass(String var0, ByteBuffer var1) {
      if (var0 != null && !var0.equals("net/badlion/client/redirect/RenderThread")) {
         return GLTweaker.hookClass(var1, null);
      } else {
         byte[] var2 = new byte[var1.limit()];
         var1.get(var2);
         return var2;
      }
   }
}
