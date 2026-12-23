package net.badlion.a;
import mc.*;

import java.util.Arrays;

public class aef {
   private byte[] data;
   private int len;

   public aef() {
      this(8);
   }

   public aef(int var1) {
      this.data = new byte[var1];
   }

   public void put(int var1, byte var2) {
      if (var1 >= this.data.length) {
         this.resize(Math.max(Math.max(var1, this.data.length << 1), 8));
      }

      this.data[var1] = var2;
      if (var1 + 1 > this.len) {
         this.len = var1 + 1;
      }
   }

   public void c(byte var1) {
      this.put(this.len, var1);
   }

   public int size() {
      return this.len;
   }

   private void resize(int var1) {
      this.data = Arrays.copyOf(this.data, var1);
   }

   public byte get(int var1) {
      return this.data[var1];
   }
}
