package net.badlion.a;
import mc.*;

public final class aJG extends aJx<net.badlion.clientcommon.util.aK> {
   public aJG(net.badlion.clientcommon.util.aK var1, float[] var2, int var3, int var4) {
      super(var1, var2, var3, var4);
   }

   public aJG(net.badlion.clientcommon.util.aK var1, float[] var2, int var3) {
      super(var1, var2, var3);
   }

   public aJG(net.badlion.clientcommon.util.aK var1, float[] var2) {
      super(var1, var2);
   }

   public aJG(net.badlion.clientcommon.util.aK var1, int var2) {
      super(var1, var2);
   }

   @Override
   protected void b(float[] var1, int var2, int var3) {
      net.badlion.clientcommon.util.aK var4 = this.cJN;
      var4.ensureCapacity(var3);
      var4.bBz().put(var1, var2, var3);
   }
}
