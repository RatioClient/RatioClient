package net.badlion.a;
import mc.*;

import mc.io.netty.buffer.ByteBufProcessor;

public final class azU implements ByteBufProcessor {
   public static final byte cpt = 0;
   public static final byte SHORT = 1;
   public static final byte cpv = 2;
   public int cpw;
   public byte cpx;
   public byte cpy = 1;

   public boolean process(byte var1) {
      byte var2 = this.cpx++;
      this.cpw |= (var1 & 127) << var2 * 7;
      if (var2 > 2) {
         this.cpy = 2;
         return false;
      } else if ((var1 & 128) != 128) {
         this.cpy = 0;
         return false;
      } else {
         return true;
      }
   }
}
