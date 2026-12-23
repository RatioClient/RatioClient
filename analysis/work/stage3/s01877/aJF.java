package net.badlion.a;
import mc.*;

public final class aJF extends aJw<net.badlion.clientcommon.util.aJ> {
   public aJF(net.badlion.clientcommon.util.aJ var1, byte[] var2, int var3, int var4) {
      super(var1, var2, var3, var4);
   }

   public aJF(net.badlion.clientcommon.util.aJ var1, byte[] var2, int var3) {
      super(var1, var2, var3);
   }

   public aJF(net.badlion.clientcommon.util.aJ var1, byte[] var2) {
      super(var1, var2);
   }

   public aJF(net.badlion.clientcommon.util.aJ var1, int var2) {
      super(var1, var2);
   }

   @Override
   protected void c(byte[] var1, int var2, int var3) {
      net.badlion.clientcommon.util.aJ var4 = this.cJN;
      var4.ensureCapacity(var3);
      var4.getByteBuffer().put(var1, var2, var3);
   }
}
