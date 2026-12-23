package net.badlion.clientcommon.util;
import mc.*;

import java.nio.Buffer;
import java.nio.LongBuffer;
import org.lwjgl.BufferUtils;

public class aN {
   private LongBuffer cGo;

   public aN(int var1) {
      this.cGo = BufferUtils.createLongBuffer(Math.max(1, var1));
   }

   public void aH(long var1) {
      if (this.cGo.remaining() == 0) {
         LongBuffer var3 = BufferUtils.createLongBuffer(this.cGo.capacity() + (int)Math.round(this.cGo.capacity() * 0.75));
         ((Buffer)this.cGo).flip();
         var3.put(this.cGo);
         this.cGo = var3;
      }

      this.cGo.put(var1);
   }

   public void clear() {
      ((Buffer)this.cGo).clear();
   }

   public void flip() {
      ((Buffer)this.cGo).flip();
   }

   public LongBuffer slice() {
      return this.cGo.slice();
   }

   public LongBuffer bBB() {
      return this.cGo;
   }
}
