package net.badlion.clientcommon.util;
import mc.*;

import java.io.Serializable;
import java.nio.ByteBuffer;
import net.badlion.a.aBP;

public final class U implements Serializable {
   public static final U cEe = new U(0, 0, 0, 0);
   public static final U cEf = new U(255, 255, 255, 255);
   @aBP
   private byte red;
   @aBP
   private byte green;
   @aBP
   private byte blue;
   @aBP
   private byte alpha;

   public U() {
      this(0, 0, 0, 255);
   }

   public U(int var1) {
      this(var1 >> 16 & 0xFF, var1 >> 8 & 0xFF, var1 & 0xFF, var1 >> 24 & 0xFF);
   }

   public U(int var1, int var2, int var3) {
      this(var1, var2, var3, 255);
   }

   public U(byte var1, byte var2, byte var3) {
      this(var1, var2, var3, (byte)-1);
   }

   public U(int var1, int var2, int var3, int var4) {
      this.set(var1, var2, var3, var4);
   }

   public U(byte var1, byte var2, byte var3, byte var4) {
      this.set(var1, var2, var3, var4);
   }

   public U(U var1) {
      this.b(var1);
   }

   public U(float var1, float var2, float var3, float var4) {
      this((int)(var1 * 255.0F), (int)(var2 * 255.0F), (int)(var3 * 255.0F), (int)(var4 * 255.0F));
   }

   public void b(U var1) {
      this.set(var1.red, var1.green, var1.blue, var1.alpha);
   }

   public void set(int var1) {
      this.set(var1 >> 16 & 0xFF, var1 >> 8 & 0xFF, var1 & 0xFF, var1 >> 24 & 0xFF);
   }

   public void set(int var1, int var2, int var3, int var4) {
      this.red = (byte)var1;
      this.green = (byte)var2;
      this.blue = (byte)var3;
      this.alpha = (byte)var4;
   }

   public void set(byte var1, byte var2, byte var3, byte var4) {
      this.red = var1;
      this.green = var2;
      this.blue = var3;
      this.alpha = var4;
   }

   public void set(int var1, int var2, int var3) {
      this.set(var1, var2, var3, 255);
   }

   public void set(byte var1, byte var2, byte var3) {
      this.set(var1, var2, var3, (byte)-1);
   }

   public int getRed() {
      return this.red & 0xFF;
   }

   public int getGreen() {
      return this.green & 0xFF;
   }

   public int getBlue() {
      return this.blue & 0xFF;
   }

   public int getAlpha() {
      return this.alpha & 0xFF;
   }

   public float[] bAT() {
      return new float[]{this.getRed() / 255.0F, this.getGreen() / 255.0F, this.getBlue() / 255.0F, this.getAlpha() / 255.0F};
   }

   public void setRed(int var1) {
      this.red = (byte)var1;
   }

   public void setGreen(int var1) {
      this.green = (byte)var1;
   }

   public void setBlue(int var1) {
      this.blue = (byte)var1;
   }

   public void setAlpha(int var1) {
      this.alpha = (byte)var1;
   }

   public void setRed(byte var1) {
      this.red = var1;
   }

   public void setGreen(byte var1) {
      this.green = var1;
   }

   public void setBlue(byte var1) {
      this.blue = var1;
   }

   public void setAlpha(byte var1) {
      this.alpha = var1;
   }

   @Override
   public String toString() {
      return "Color [" + this.getRed() + ", " + this.getGreen() + ", " + this.getBlue() + ", " + this.getAlpha() + "]";
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof U
         && ((U)var1).getRed() == this.getRed()
         && ((U)var1).getGreen() == this.getGreen()
         && ((U)var1).getBlue() == this.getBlue()
         && ((U)var1).getAlpha() == this.getAlpha();
   }

   @Override
   public int hashCode() {
      return this.getRed() << 24 | this.getGreen() << 16 | this.getBlue() << 8 | this.getAlpha();
   }

   public byte getAlphaByte() {
      return this.alpha;
   }

   public byte getBlueByte() {
      return this.blue;
   }

   public byte getGreenByte() {
      return this.green;
   }

   public byte getRedByte() {
      return this.red;
   }

   public void writeRGBA(ByteBuffer var1) {
      var1.put(this.red);
      var1.put(this.green);
      var1.put(this.blue);
      var1.put(this.alpha);
   }

   public void writeRGB(ByteBuffer var1) {
      var1.put(this.red);
      var1.put(this.green);
      var1.put(this.blue);
   }

   public void writeABGR(ByteBuffer var1) {
      var1.put(this.alpha);
      var1.put(this.blue);
      var1.put(this.green);
      var1.put(this.red);
   }

   public void writeARGB(ByteBuffer var1) {
      var1.put(this.alpha);
      var1.put(this.red);
      var1.put(this.green);
      var1.put(this.blue);
   }

   public void writeBGR(ByteBuffer var1) {
      var1.put(this.blue);
      var1.put(this.green);
      var1.put(this.red);
   }

   public void writeBGRA(ByteBuffer var1) {
      var1.put(this.blue);
      var1.put(this.green);
      var1.put(this.red);
      var1.put(this.alpha);
   }

   public void readRGBA(ByteBuffer var1) {
      this.red = var1.get();
      this.green = var1.get();
      this.blue = var1.get();
      this.alpha = var1.get();
   }

   public void readRGB(ByteBuffer var1) {
      this.red = var1.get();
      this.green = var1.get();
      this.blue = var1.get();
   }

   public void readARGB(ByteBuffer var1) {
      this.alpha = var1.get();
      this.red = var1.get();
      this.green = var1.get();
      this.blue = var1.get();
   }

   public void readBGRA(ByteBuffer var1) {
      this.blue = var1.get();
      this.green = var1.get();
      this.red = var1.get();
      this.alpha = var1.get();
   }

   public void readBGR(ByteBuffer var1) {
      this.blue = var1.get();
      this.green = var1.get();
      this.red = var1.get();
   }

   public void readABGR(ByteBuffer var1) {
      this.alpha = var1.get();
      this.blue = var1.get();
      this.green = var1.get();
      this.red = var1.get();
   }

   public void fromHSB(float var1, float var2, float var3) {
      if (var2 == 0.0F) {
         this.red = this.green = this.blue = (byte)(var3 * 255.0F + 0.5F);
      } else {
         float var4 = (var1 - (float)Math.floor(var1)) * 6.0F;
         float var5 = var4 - (float)Math.floor(var4);
         float var6 = var3 * (1.0F - var2);
         float var7 = var3 * (1.0F - var2 * var5);
         float var8 = var3 * (1.0F - var2 * (1.0F - var5));
         switch ((int)var4) {
            case 0:
               this.red = (byte)(var3 * 255.0F + 0.5F);
               this.green = (byte)(var8 * 255.0F + 0.5F);
               this.blue = (byte)(var6 * 255.0F + 0.5F);
               break;
            case 1:
               this.red = (byte)(var7 * 255.0F + 0.5F);
               this.green = (byte)(var3 * 255.0F + 0.5F);
               this.blue = (byte)(var6 * 255.0F + 0.5F);
               break;
            case 2:
               this.red = (byte)(var6 * 255.0F + 0.5F);
               this.green = (byte)(var3 * 255.0F + 0.5F);
               this.blue = (byte)(var8 * 255.0F + 0.5F);
               break;
            case 3:
               this.red = (byte)(var6 * 255.0F + 0.5F);
               this.green = (byte)(var7 * 255.0F + 0.5F);
               this.blue = (byte)(var3 * 255.0F + 0.5F);
               break;
            case 4:
               this.red = (byte)(var8 * 255.0F + 0.5F);
               this.green = (byte)(var6 * 255.0F + 0.5F);
               this.blue = (byte)(var3 * 255.0F + 0.5F);
               break;
            case 5:
               this.red = (byte)(var3 * 255.0F + 0.5F);
               this.green = (byte)(var6 * 255.0F + 0.5F);
               this.blue = (byte)(var7 * 255.0F + 0.5F);
         }
      }
   }

   public float[] toHSB(float[] var1) {
      int var2 = this.getRed();
      int var3 = this.getGreen();
      int var4 = this.getBlue();
      if (var1 == null) {
         var1 = new float[3];
      }

      int var5 = var2 <= var3 ? var3 : var2;
      if (var4 > var5) {
         var5 = var4;
      }

      int var6 = var2 >= var3 ? var3 : var2;
      if (var4 < var6) {
         var6 = var4;
      }

      float var7 = var5 / 255.0F;
      float var8;
      if (var5 != 0) {
         var8 = (float)(var5 - var6) / var5;
      } else {
         var8 = 0.0F;
      }

      float var9;
      if (var8 == 0.0F) {
         var9 = 0.0F;
      } else {
         float var10 = (float)(var5 - var2) / (var5 - var6);
         float var11 = (float)(var5 - var3) / (var5 - var6);
         float var12 = (float)(var5 - var4) / (var5 - var6);
         if (var2 == var5) {
            var9 = var12 - var11;
         } else if (var3 == var5) {
            var9 = 2.0F + var10 - var12;
         } else {
            var9 = 4.0F + var11 - var10;
         }

         var9 /= 6.0F;
         if (var9 < 0.0F) {
            var9++;
         }
      }

      var1[0] = var9;
      var1[1] = var8;
      var1[2] = var7;
      return var1;
   }

   public static U mn(String var0) {
      long var1 = Long.valueOf(var0, 16);
      int var3 = (int)(var1 >> 16 & 255L);
      int var4 = (int)(var1 >> 8 & 255L);
      int var5 = (int)(var1 & 255L);
      int var6 = (int)(var1 >> 24 & 255L);
      return new U(var3, var4, var5, var6);
   }

   public U bAU() {
      int var1 = this.getRed();
      int var2 = this.getGreen();
      int var3 = this.getBlue();
      int var4 = this.getAlpha();
      byte var5 = 3;
      if (var1 == 0 && var2 == 0 && var3 == 0) {
         return new U(var5, var5, var5, var4);
      } else {
         if (var1 > 0 && var1 < var5) {
            var1 = var5;
         }

         if (var2 > 0 && var2 < var5) {
            var2 = var5;
         }

         if (var3 > 0 && var3 < var5) {
            var3 = var5;
         }

         return new U(Math.min((int)(var1 / 0.7), 255), Math.min((int)(var2 / 0.7), 255), Math.min((int)(var3 / 0.7), 255), var4);
      }
   }

   public U bAV() {
      return new U(
         Math.max((int)(this.getRed() * 0.7), 0), Math.max((int)(this.getGreen() * 0.7), 0), Math.max((int)(this.getBlue() * 0.7), 0), this.getAlpha()
      );
   }

   public U bAW() {
      return new U(-1 - this.red, -1 - this.green, -1 - this.blue, this.alpha);
   }
}
