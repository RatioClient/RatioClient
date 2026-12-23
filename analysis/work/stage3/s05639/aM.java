package net.badlion.clientcommon.util;
import mc.*;

import java.nio.Buffer;
import java.nio.IntBuffer;
import org.lwjgl.BufferUtils;

public class aM {
   private IntBuffer cCG;
   private int capacity;

   public aM(int var1) {
      this.cCG = BufferUtils.createIntBuffer(this.capacity = var1);
   }

   public void ensureCapacity(int var1) {
      int var2 = this.cCG.position() + var1;
      if (var2 > this.capacity) {
         while (var2 > this.capacity) {
            this.capacity *= 2;
         }

         IntBuffer var3 = BufferUtils.createIntBuffer(this.capacity);
         ((Buffer)this.cCG).flip();
         var3.put(this.cCG);
         this.cCG = var3;
      }
   }

   public void addInt(int var1) {
      this.ensureCapacity(1);
      this.cCG.put(var1);
   }

   public void flip() {
      ((Buffer)this.cCG).flip();
   }

   public void clear() {
      ((Buffer)this.cCG).clear();
   }

   public IntBuffer bBA() {
      return this.cCG;
   }

   public void h(int[] var1, int var2, int var3) {
      this.ensureCapacity(var3);
      this.cCG.put(var1, var2, var3);
   }

   public void reverse() {
      int var1 = this.cCG.position();

      for (int var2 = 0; var2 < var1 / 2; var2++) {
         int var3 = this.cCG.get(var2);
         this.cCG.put(var2, this.cCG.get(var1 - var2 - 1));
         this.cCG.put(var1 - var2 - 1, var3);
      }
   }
}
