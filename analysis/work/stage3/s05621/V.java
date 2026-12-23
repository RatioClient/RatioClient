package net.badlion.clientcommon.util;
import mc.*;

import net.badlion.a.aJv;

public enum V {
   RGBA(V.a.FOURTH, V.a.FIRST, V.a.SECOND, V.a.THIRD),
   ABGR(V.a.FIRST, V.a.FOURTH, V.a.THIRD, V.a.SECOND),
   ARGB(V.a.FIRST, V.a.SECOND, V.a.THIRD, V.a.FOURTH);

   private final V.a alphaIndex;
   private final V.a redIndex;
   private final V.a greenIndex;
   private final V.a blueIndex;

   private V(V.a var3, V.a var4, V.a var5, V.a var6) {
      this.alphaIndex = var3;
      this.redIndex = var4;
      this.greenIndex = var5;
      this.blueIndex = var6;
   }

   public int getAlpha(int var1) {
      return this.alphaIndex.get(var1);
   }

   public float getAlphaF(int var1) {
      return this.getAlpha(var1) / 255.0F;
   }

   public int getRed(int var1) {
      return this.redIndex.get(var1);
   }

   public float getRedF(int var1) {
      return this.getRed(var1) / 255.0F;
   }

   public int getGreen(int var1) {
      return this.greenIndex.get(var1);
   }

   public float getGreenF(int var1) {
      return this.getGreen(var1) / 255.0F;
   }

   public int getBlue(int var1) {
      return this.blueIndex.get(var1);
   }

   public float getBlueF(int var1) {
      return this.getBlue(var1) / 255.0F;
   }

   public int replaceAlpha(int var1, int var2) {
      return this.asFormat(var2, this.getRed(var1), this.getGreen(var1), this.getBlue(var1));
   }

   public int asFormat(int var1, int var2, int var3, int var4) {
      return this.alphaIndex.store(var1) | this.redIndex.store(var2) | this.greenIndex.store(var3) | this.blueIndex.store(var4);
   }

   public int asFormat(float var1, float var2, float var3, float var4) {
      return this.alphaIndex.store((int)(var1 * 255.0F) & 0xFF)
         | this.redIndex.store((int)(var2 * 255.0F) & 0xFF)
         | this.greenIndex.store((int)(var3 * 255.0F) & 0xFF)
         | this.blueIndex.store((int)(var4 * 255.0F) & 0xFF);
   }

   public int to(V var1, int var2) {
      return convert(this, var1, var2);
   }

   public int from(V var1, int var2) {
      return convert(var1, this, var2);
   }

   public static int convert(V var0, V var1, int var2) {
      return var1.asFormat(var0.getAlpha(var2), var0.getRed(var2), var0.getGreen(var2), var0.getBlue(var2));
   }

   public static int aligned(int var0) {
      return aJv.cJG ? Integer.reverseBytes(var0) : var0;
   }

   static enum a {
      FIRST(24),
      SECOND(16),
      THIRD(8),
      FOURTH(0);

      private final int shift;

      private a(int var3) {
         this.shift = var3;
      }

      public int get(int var1) {
         return var1 >>> this.shift & 0xFF;
      }

      public int store(int var1) {
         return var1 << this.shift;
      }
   }
}
