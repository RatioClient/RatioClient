package net.badlion.a;
import mc.*;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.Arrays;
import org.lwjgl.BufferUtils;

public class aes {
   private static final int MAP_SIZE = 256;
   private final int[][] aYN = new int[256][];
   private IntBuffer aYO;
   private ByteBuffer aYP;
   private int count = 0;

   public aes() {
      this(8);
   }

   public aes(int var1) {
      this.aYO = BufferUtils.createIntBuffer(var1 * 3);
      this.aYP = BufferUtils.createByteBuffer(var1 * 6);
   }

   public void a(DataOutputStream var1) {
      var1.writeInt(this.count);

      for (int var2 = 0; var2 < this.count; var2++) {
         var1.writeInt(this.aYO.get(var2 * 3));
         var1.writeInt(this.aYO.get(var2 * 3 + 1));
         var1.writeInt(this.aYO.get(var2 * 3 + 2));
         var1.writeByte(this.aYP.get(var2 * 6));
         var1.writeByte(this.aYP.get(var2 * 6 + 1));
         var1.writeByte(this.aYP.get(var2 * 6 + 2));
         var1.writeByte(this.aYP.get(var2 * 6 + 3));
         var1.writeByte(this.aYP.get(var2 * 6 + 4));
         var1.writeByte(this.aYP.get(var2 * 6 + 5));
      }
   }

   public static aes d(DataInputStream var0) {
      int var1 = var0.readInt();
      aes var2 = new aes(var1);
      var2.count = var1;

      for (int var3 = 0; var3 < var1; var3++) {
         var2.a(
            var3,
            var0.readInt(),
            var0.readInt(),
            var0.readInt(),
            var0.readByte(),
            var0.readByte(),
            var0.readByte(),
            var0.readByte(),
            var0.readByte(),
            var0.readByte()
         );
      }

      return var2;
   }

   public int a(int var1, int var2, int var3, byte var4, byte var5, byte var6, byte var7, byte var8, byte var9) {
      int var10 = this.d(var1, var2, var3, var4, var5, var6, var7, var8, var9);
      if (var10 != -1) {
         return var10;
      } else {
         var10 = this.count++;
         this.a(var10, var1, var2, var3, var4, var5, var6, var7, var8, var9);
         return var10;
      }
   }

   private void a(int var1, int var2, int var3, int var4, byte var5, byte var6, byte var7, byte var8, byte var9, byte var10) {
      this.eC(var1);
      this.aYO.put(var1 * 3, var2);
      this.aYO.put(var1 * 3 + 1, var3);
      this.aYO.put(var1 * 3 + 2, var4);
      this.aYP.put(var1 * 6, var5);
      this.aYP.put(var1 * 6 + 1, var6);
      this.aYP.put(var1 * 6 + 2, var7);
      this.aYP.put(var1 * 6 + 3, var8);
      this.aYP.put(var1 * 6 + 4, var9);
      this.aYP.put(var1 * 6 + 5, var10);
      int var11 = b(var2, var3, var4, var5, var6, var7, var8, var9, var10);
      int[] var12 = this.aYN[var11];
      if (var12 == null) {
         var12 = new int[]{var1};
      } else {
         var12 = Arrays.copyOf(var12, var12.length + 1);
         var12[var12.length - 1] = var1;
      }

      this.aYN[var11] = var12;
   }

   private static int b(int var0, int var1, int var2, byte var3, byte var4, byte var5, byte var6, byte var7, byte var8) {
      int var9 = 31 * var0 + var1;
      var9 = 31 * var9 + var2;
      var9 = 31 * var9 + var3;
      var9 = 31 * var9 + var4;
      var9 = 31 * var9 + var5;
      var9 = 31 * var9 + var6;
      var9 = 31 * var9 + var7;
      var9 = 31 * var9 + var8;
      var9 ^= var9 >> 16;
      var9 *= 2146121005;
      var9 ^= var9 >> 15;
      var9 *= -2073254261;
      var9 ^= var9 >> 16;
      return var9 & 0xFF;
   }

   private void eC(int var1) {
      if (var1 * 3 + 3 > this.aYO.capacity()) {
         this.eD(var1 * 3 + 3 - this.aYO.capacity() + 1);
      }

      if (var1 * 6 + 6 > this.aYP.capacity()) {
         this.eE(var1 * 6 + 6 - this.aYP.capacity() + 1);
      }
   }

   private void eD(int var1) {
      int var2 = Math.max(this.aYO.capacity() >> 1, var1);
      IntBuffer var3 = BufferUtils.createIntBuffer(this.aYO.capacity() + var2);
      var3.put(this.aYO);
      ((Buffer)var3).flip();
      ((Buffer)var3).limit(var3.capacity());
      this.aYO = var3;
   }

   private void eE(int var1) {
      int var2 = Math.max(this.aYP.capacity() >> 1, var1);
      ByteBuffer var3 = BufferUtils.createByteBuffer(this.aYP.capacity() + var2);
      var3.put(this.aYP);
      ((Buffer)var3).flip();
      ((Buffer)var3).limit(var3.capacity());
      this.aYP = var3;
   }

   public boolean c(int var1, int var2, int var3, byte var4, byte var5, byte var6, byte var7, byte var8, byte var9) {
      return this.d(var1, var2, var3, var4, var5, var6, var7, var8, var9) != -1;
   }

   public int d(int var1, int var2, int var3, byte var4, byte var5, byte var6, byte var7, byte var8, byte var9) {
      int var10 = b(var1, var2, var3, var4, var5, var6, var7, var8, var9);
      int[] var11 = this.aYN[var10];
      if (var11 == null) {
         return -1;
      } else {
         for (int var15 : var11) {
            if (this.aYO.get(var15 * 3) == var1
               && this.aYO.get(var15 * 3 + 1) == var2
               && this.aYO.get(var15 * 3 + 2) == var3
               && this.aYP.get(var15 * 6) == var4
               && this.aYP.get(var15 * 6 + 1) == var5
               && this.aYP.get(var15 * 6 + 2) == var6
               && this.aYP.get(var15 * 6 + 3) == var7
               && this.aYP.get(var15 * 6 + 4) == var8
               && this.aYP.get(var15 * 6 + 5) == var9) {
               return var15;
            }
         }

         return -1;
      }
   }

   public int eF(int var1) {
      return this.aYO.get(var1 * 3);
   }

   public int eG(int var1) {
      return this.aYO.get(var1 * 3 + 1);
   }

   public int eH(int var1) {
      return this.aYO.get(var1 * 3 + 2);
   }

   public byte eI(int var1) {
      return this.aYP.get(var1 * 6);
   }

   public byte eJ(int var1) {
      return this.aYP.get(var1 * 6 + 1);
   }

   public byte eK(int var1) {
      return this.aYP.get(var1 * 6 + 2);
   }

   public byte eL(int var1) {
      return this.aYP.get(var1 * 6 + 3);
   }

   public byte eM(int var1) {
      return this.aYP.get(var1 * 6 + 4);
   }

   public byte eN(int var1) {
      return this.aYP.get(var1 * 6 + 5);
   }

   public int getSize() {
      return this.count;
   }
}
