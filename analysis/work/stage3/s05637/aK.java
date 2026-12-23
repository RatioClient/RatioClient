package net.badlion.clientcommon.util;
import mc.*;

import java.nio.Buffer;
import java.nio.FloatBuffer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.BufferUtils;

public final class aK {
   private static final Logger LOGGER = LogManager.getLogger(aK.class);
   private FloatBuffer cGl;
   private int capacity;

   public aK() {
      this(1024);
   }

   public aK(int var1) {
      this.cGl = this.createFloatBuffer(this.capacity = var1);
   }

   public int getCapacity() {
      return this.capacity;
   }

   public void ensureCapacity(int var1) {
      int var2 = this.cGl.position() + var1;
      if (var2 > this.capacity) {
         while (var2 > this.capacity) {
            this.capacity *= 2;
         }

         FloatBuffer var3;
         try {
            var3 = this.createFloatBuffer(this.capacity);
         } catch (Throwable var5) {
            LOGGER.error("Failed to allocate a buffer of size " + this.capacity);
            throw var5;
         }

         ((Buffer)this.cGl).flip();
         var3.put(this.cGl);
         this.cGl = var3;
      }
   }

   private FloatBuffer createFloatBuffer(int var1) {
      if (var1 << 2 > 536870911) {
         LOGGER.error("Tried to allocate a buffer with size {}, overflows {}", var1, var1 << 2);
      }

      return BufferUtils.createFloatBuffer(var1);
   }

   public void ed(float var1) {
      this.ensureCapacity(1);
      this.cGl.put(var1);
   }

   public void d(float[] var1) {
      this.ensureCapacity(var1.length);
      this.cGl.put(var1);
   }

   public void a(float[] var1, int var2, int var3) {
      this.ensureCapacity(var3);
      this.cGl.put(var1, var2, var3);
   }

   public void a(int var1, float[] var2) {
      FloatBuffer var3 = this.cGl;
      if (var1 + var2.length > var3.capacity()) {
         int var4 = var1 + var2.length - var3.capacity();
         this.ensureCapacity(var3.capacity() - var3.position() + var4);
         var3 = this.cGl;
      }

      int var5 = var3.position();
      ((Buffer)var3).position(var1);
      var3.put(var2);
      ((Buffer)var3).position(var5);
   }

   public void flip() {
      ((Buffer)this.cGl).flip();
   }

   public void clear() {
      ((Buffer)this.cGl).clear();
   }

   public FloatBuffer bBz() {
      return this.cGl;
   }
}
