package net.badlion.a;
import mc.*;

import java.util.Arrays;

public class ael {
   private short[] data;
   private int len;

   public ael() {
      this(8);
   }

   public ael(int var1) {
      this.data = new short[var1];
   }

   public void a(int var1, short var2) {
      if (var1 >= this.data.length) {
         this.resize(Math.max(Math.max(var1, this.data.length << 1), 8));
      }

      this.data[var1] = var2;
      if (var1 + 1 > this.len) {
         this.len = var1 + 1;
      }
   }

   public void c(short var1) {
      this.a(this.len, var1);
   }

   public int size() {
      return this.len;
   }

   private void resize(int var1) {
      this.data = Arrays.copyOf(this.data, var1);
   }

   public short get(int var1) {
      return this.data[var1];
   }
}
