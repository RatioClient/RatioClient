package net.badlion.clientcommon.manager.buffer;
import mc.*;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import net.badlion.clientcommon.util.aJ;

public class b extends a {
   public aJ asL = new aJ();

   public void Mu() {
      ((Buffer)this.asL.getByteBuffer()).position(0);
      ((Buffer)this.asL.getByteBuffer()).limit(this.asJ);
   }

   public void Mv() {
      ((Buffer)this.asL.getByteBuffer()).limit(this.asL.getByteBuffer().capacity());
   }

   @Override
   public void a(ByteBuffer var1, int var2) {
      ((Buffer)this.asL.getByteBuffer()).position(var2);
      this.asL.g(var1);
   }

   @Override
   public void r(int var1, int var2, int var3) {
      int var4 = var2 - var1;
      this.asK.ao(var3, var4);
      byte[] var5 = new byte[var4];
      ((Buffer)this.asL.getByteBuffer()).position(var1);
      this.asL.getByteBuffer().get(var5);
      this.asL.ca(var3, var4);
      ((Buffer)this.asL.getByteBuffer()).position(var3);
      this.asL.h(var5);
   }
}
