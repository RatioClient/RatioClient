package net.badlion.clientcommon.util;
import mc.*;

import mc.io.netty.buffer.ByteBuf;

public class bt {
   public static int b(ByteBuf var0) {
      int var1 = 0;
      int var2 = Math.min(5, var0.readableBytes());

      for (int var3 = 0; var3 < var2; var3++) {
         byte var4 = var0.readByte();
         var1 |= (var4 & 127) << var3 * 7;
         if ((var4 & 128) != 128) {
            return var1;
         }
      }

      throw new RuntimeException("VarInt too big");
   }
}
