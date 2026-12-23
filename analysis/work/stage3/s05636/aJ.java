package net.badlion.clientcommon.util;
import mc.*;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import org.lwjgl.BufferUtils;

public final class aJ {
   private ByteBuffer byteBuffer;
   private int capacity;

   public aJ() {
      this(1024);
   }

   public aJ(int var1) {
      this.byteBuffer = BufferUtils.createByteBuffer(this.capacity = var1);
   }

   public void ca(int var1, int var2) {
      int var3 = var1 + var2;
      if (var3 > this.capacity) {
         while (var3 > this.capacity) {
            this.capacity *= 2;
         }

         ByteBuffer var4 = BufferUtils.createByteBuffer(this.capacity);
         ((Buffer)this.byteBuffer).flip();
         var4.put(this.byteBuffer);
         this.byteBuffer = var4;
      }
   }

   public void ensureCapacity(int var1) {
      int var2 = this.byteBuffer.position() + var1;
      if (var2 > this.capacity) {
         while (var2 > this.capacity) {
            this.capacity *= 2;
         }

         ByteBuffer var3 = BufferUtils.createByteBuffer(this.capacity);
         ((Buffer)this.byteBuffer).flip();
         var3.put(this.byteBuffer);
         this.byteBuffer = var3;
      }
   }

   public void k(byte var1) {
      this.ensureCapacity(1);
      this.byteBuffer.put(var1);
   }

   public void h(byte[] var1) {
      this.ensureCapacity(var1.length);
      this.byteBuffer.put(var1);
   }

   public void a(byte[] var1, int var2, int var3) {
      this.ensureCapacity(var3);
      this.byteBuffer.put(var1, var2, var3);
   }

   public void g(ByteBuffer var1) {
      this.ensureCapacity(var1.remaining());
      this.byteBuffer.put(var1);
   }

   public void ec(float var1) {
      this.ensureCapacity(4);
      this.byteBuffer.putFloat(var1);
   }

   public void putInt(int var1) {
      this.ensureCapacity(4);
      this.byteBuffer.putInt(var1);
   }

   public void g(int[] var1, int var2, int var3) {
      this.ensureCapacity(var3 * 4);
      this.byteBuffer.asIntBuffer().put(var1, var2, var3);
   }

   public void aG(long var1) {
      this.ensureCapacity(8);
      this.byteBuffer.putLong(var1);
   }

   public void flip() {
      ((Buffer)this.byteBuffer).flip();
   }

   public void clear() {
      ((Buffer)this.byteBuffer).clear();
   }

   public ByteBuffer getByteBuffer() {
      return this.byteBuffer;
   }

   public void reverse() {
      int var1 = this.byteBuffer.position();

      for (int var2 = 0; var2 < var1 / 2; var2++) {
         byte var3 = this.byteBuffer.get(var2);
         this.byteBuffer.put(var2, this.byteBuffer.get(var1 - var2 - 1));
         this.byteBuffer.put(var1 - var2 - 1, var3);
      }
   }
}
