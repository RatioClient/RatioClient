package net.badlion.a;
import mc.*;

import mc.io.netty.util.Recycler;
import mc.io.netty.util.Recycler.Handle;

public class ck extends pz.a implements net.badlion.clientcommon.util.bM {
   private static final Recycler<ck> gX = new cl();
   private final Handle gY;

   public ck(Handle var1) {
      super(-1, -1, null);
      this.gY = var1;
   }

   @Override
   public void recycle() {
      gX.recycle(this, this.gY);
   }

   public static ck a(int var0, int var1, Object var2) {
      ck var3 = (ck)gX.get();
      var3.a = var0;
      var3.b = var1;
      var3.c = var2;
      var3.d = true;
      return var3;
   }
}
