package net.badlion.a;
import mc.*;

import java.nio.ByteBuffer;

public final class aJH extends aJw<ByteBuffer> {
   public aJH(ByteBuffer var1, byte[] var2, int var3, int var4) {
      super(var1, var2, var3, var4);
   }

   public aJH(ByteBuffer var1, byte[] var2, int var3) {
      super(var1, var2, var3);
   }

   public aJH(ByteBuffer var1, byte[] var2) {
      super(var1, var2);
   }

   public aJH(ByteBuffer var1, int var2) {
      super(var1, var2);
   }

   @Override
   protected void c(byte[] var1, int var2, int var3) {
      this.cJN.put(var1, var2, var3);
   }
}
