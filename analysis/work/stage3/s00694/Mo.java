package net.badlion.a;
import mc.*;

import java.util.Arrays;

public class Mo {
   private int[] data;
   private int size;
   private int capacity;

   public Mo(int var1) {
      this.data = new int[var1];
      this.capacity = var1;
   }

   public void add(int var1) {
      if (this.size == this.capacity) {
         this.grow();
      }

      this.data[this.size++] = var1;
   }

   public void E(int var1, int var2, int var3) {
      int var4 = this.size;
      if (this.capacity - var4 < 3) {
         this.grow();
      }

      int[] var5 = this.data;
      var5[var4] = var1;
      var5[var4 + 1] = var2;
      var5[var4 + 2] = var3;
      this.size = var4 + 3;
   }

   public void l(int var1, int var2, int var3, int var4) {
      int var5 = this.size;
      if (this.capacity - var5 < 4) {
         this.grow();
      }

      int[] var6 = this.data;
      var6[var5] = var1;
      var6[var5 + 1] = var2;
      var6[var5 + 2] = var3;
      var6[var5 + 3] = var4;
      this.size = var5 + 4;
   }

   private void grow() {
      int var1 = this.capacity *= 2;
      this.data = Arrays.copyOf(this.data, var1);
   }

   public void clear() {
      this.size = 0;
   }

   public int size() {
      return this.size;
   }

   public int[] data() {
      return this.data;
   }
}
