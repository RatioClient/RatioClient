package net.badlion.clientcommon.hooks;
import mc.*;

import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;
import java.awt.image.DataBuffer;
import java.awt.image.DataBufferByte;
import java.awt.image.DataBufferInt;
import java.awt.image.WritableRaster;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import javax.imageio.ImageIO;
import net.badlion.a.aBO;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

@aBO
public class o {
   private static final Logger LOGGER = LogManager.getLogger(o.class);
   public static IntBuffer ape = ByteBuffer.allocateDirect(16777216).order(ByteOrder.nativeOrder()).asIntBuffer();

   public static int[][] generateMipmapData(int var0, int var1, int[][] var2) {
      int[][] var3 = new int[var0 + 1][];
      var3[0] = var2[0];
      if (var0 > 0) {
         for (int var4 = 1; var4 <= var0; var4++) {
            if (var2[var4] != null) {
               var3[var4] = var2[var4];
            } else {
               int[] var5 = var3[var4 - 1];
               int[] var6 = new int[var5.length >> 2];
               int var7 = var1 >> var4;
               int var8 = var6.length / var7;
               int var9 = var7 << 1;

               for (int var10 = 0; var10 < var7; var10++) {
                  for (int var11 = 0; var11 < var8; var11++) {
                     int var12 = 2 * (var10 + var11 * var9);
                     var6[var10 + var11 * var7] = blendLinear(var5[var12], var5[var12 + 1], var5[var12 + var9], var5[var12 + var9 + 1]);
                  }
               }

               var3[var4] = var6;
            }
         }
      }

      return var3;
   }

   private static int blendLinear(int var0, int var1, int var2, int var3) {
      return blendColors(blendColors(var0, var1), blendColors(var2, var3));
   }

   private static int blendColors(int var0, int var1) {
      int var2 = var0 >>> 24 & 0xFF;
      int var3 = var1 >>> 24 & 0xFF;
      int var4 = var2 + var3 >>> 1;
      if (var2 == 0 && var3 == 0) {
         var2 = 1;
         var3 = 1;
      } else {
         if (var2 == 0) {
            var4 >>>= 1;
         }

         if (var3 == 0) {
            var4 >>>= 1;
         }
      }

      int var5 = (var0 >>> 16 & 0xFF) * var2;
      int var6 = (var0 >>> 8 & 0xFF) * var2;
      int var7 = (var0 & 0xFF) * var2;
      int var8 = (var1 >>> 16 & 0xFF) * var3;
      int var9 = (var1 >>> 8 & 0xFF) * var3;
      int var10 = (var1 & 0xFF) * var3;
      int var11 = var2 + var3;
      int var12 = (var5 + var8) / var11;
      int var13 = (var6 + var9) / var11;
      int var14 = (var7 + var10) / var11;
      return var4 << 24 | var12 << 16 | var13 << 8 | var14;
   }

   public static void uploadTextureSub(int var0, int[] var1, int var2, int var3, int var4, int var5, boolean var6, boolean var7, boolean var8) {
      if (var1 == null) {
         LOGGER.warn("Tried to load empty sub texture buffer!");
      } else {
         IntBuffer var9 = ape;
         if (var1.length > var9.limit()) {
            var9 = ByteBuffer.allocateDirect(var1.length * 4).order(ByteOrder.nativeOrder()).asIntBuffer();
            ape = var9;
         }

         ((Buffer)var9).clear();
         setTextureBlurMipmap(var6, var8);
         setTextureClamped(var7);
         var9.put(var1);
         ((Buffer)var9).flip();
         GL11.glTexSubImage2D(3553, var0, var4, var5, var2, var3, 32993, 33639, var9);
         ((Buffer)var9).clear();
      }
   }

   public static void uploadTextureImageSubImpl(BufferedImage var0, int var1, int var2, boolean var3, boolean var4) {
      IntBuffer var5 = ape;
      if (var5.limit() < var0.getWidth() * var0.getHeight()) {
         var5 = ByteBuffer.allocateDirect(var0.getWidth() * var0.getHeight() * 4).order(ByteOrder.nativeOrder()).asIntBuffer();
      }

      ((Buffer)var5).clear();
      setTextureBlurred(var3);
      setTextureClamped(var4);
      int var6 = var0.getWidth();
      int var7 = var0.getHeight();
      if (!extractPixelsDirect(var0, var5)) {
         WritableRaster var8 = var0.getRaster();
         ColorModel var9 = var0.getColorModel();
         int var10 = 0;
         int var13 = var8.getNumBands();
         int var14 = var8.getDataBuffer().getDataType();
         Object var12;
         switch (var14) {
            case 0:
               var12 = new byte[var13];
               break;
            case 1:
               var12 = new short[var13];
               break;
            case 2:
            default:
               throw new IllegalArgumentException("Unknown data buffer type: " + var14);
            case 3:
               var12 = new int[var13];
               break;
            case 4:
               var12 = new float[var13];
               break;
            case 5:
               var12 = new double[var13];
         }

         for (int var15 = 0; var15 < var7; var10 += var6) {
            int var11 = var10;

            for (int var16 = 0; var16 < var6; var16++) {
               var5.put(var11++, var9.getRGB(var8.getDataElements(var16, var15, var12)));
            }

            var15++;
         }
      }

      ((Buffer)var5).flip();
      GL11.glTexSubImage2D(3553, 0, var1, var2, var6, var7, 32993, 33639, var5);
      ((Buffer)var5).clear();
   }

   public static void uploadTextureImageSubImpl(int[] var0, int var1, int var2, int var3, int var4, boolean var5, boolean var6) {
      IntBuffer var7 = ape;
      if (var7.limit() < var0.length) {
         var7 = ByteBuffer.allocateDirect(var0.length * 4).order(ByteOrder.nativeOrder()).asIntBuffer();
      }

      ((Buffer)var7).clear();
      setTextureBlurred(var5);
      setTextureClamped(var6);
      var7.put(var0);
      ((Buffer)var7).flip();
      GL11.glTexSubImage2D(3553, 0, var3, var4, var1, var2, 32993, 33639, var7);
      ((Buffer)var7).clear();
   }

   public static BufferedImage readBufferedImage(InputStream var0) {
      BufferedImage var1;
      try {
         var1 = ImageIO.read(var0);
      } finally {
         IOUtils.closeQuietly(var0);
      }

      return var1;
   }

   public static BufferedImage copyImage(BufferedImage var0) {
      ColorModel var1 = var0.getColorModel();
      boolean var2 = var1.isAlphaPremultiplied();
      WritableRaster var3 = var0.copyData(null);
      return new BufferedImage(var1, var3, var2, null);
   }

   public static int[] getPixelData(BufferedImage var0) {
      DataBuffer var1 = var0.getRaster().getDataBuffer();
      if (var1 instanceof DataBufferInt) {
         return ((DataBufferInt)var1).getData();
      } else {
         switch (var0.getType()) {
            case 5:
            case 6:
               return extractBytePixels(((DataBufferByte)var1).getData(), var0.getWidth(), var0.getHeight(), var0.getColorModel().hasAlpha());
            default:
               int var2 = var0.getWidth();
               int var3 = var0.getHeight();
               int[] var4 = new int[var2 * var3];
               var0.getRGB(0, 0, var2, var3, var4, 0, var2);
               return var4;
         }
      }
   }

   private static void setTextureClamped(boolean var0) {
      int var1 = var0 ? 10496 : 10497;
      GL11.glTexParameteri(3553, 10242, var1);
      GL11.glTexParameteri(3553, 10243, var1);
   }

   private static void setTextureBlurred(boolean var0) {
      setTextureBlurMipmap(var0, false);
   }

   private static void setTextureBlurMipmap(boolean var0, boolean var1) {
      if (var0) {
         GL11.glTexParameteri(3553, 10241, var1 ? 9987 : 9729);
         GL11.glTexParameteri(3553, 10240, 9729);
      } else {
         GL11.glTexParameteri(3553, 10241, var1 ? 9986 : 9728);
         GL11.glTexParameteri(3553, 10240, 9728);
      }
   }

   private static boolean extractPixelsDirect(BufferedImage var0, IntBuffer var1) {
      DataBuffer var2 = var0.getRaster().getDataBuffer();
      if (var2 instanceof DataBufferInt) {
         int var3 = var1.position();
         var1.put(((DataBufferInt)var2).getData());
         ((Buffer)var1).position(var3);
         return true;
      } else {
         switch (var0.getType()) {
            case 5:
            case 6:
               extractBytePixels(var1, ((DataBufferByte)var2).getData(), var0.getWidth(), var0.getColorModel().hasAlpha());
               return true;
            default:
               return false;
         }
      }
   }

   private static void extractBytePixels(IntBuffer var0, byte[] var1, int var2, boolean var3) {
      if (var3) {
         readAlphaImageARGB(var0, var1, var2);
      } else {
         readNonAlphaImage(var0, var1, var2);
      }
   }

   private static void readAlphaImageARGB(IntBuffer var0, byte[] var1, int var2) {
      byte var3 = 0;
      int var4 = 0;
      int var5 = 0;

      for (int var6 = var1.length; var3 + 3 < var6; var3 += 4) {
         var0.put(var4 * var2 + var5, (var1[var3] & 255) << 24 | var1[var3 + 1] & 255 | (var1[var3 + 2] & 255) << 8 | (var1[var3 + 3] & 255) << 16);
         if (++var5 == var2) {
            var5 = 0;
            var4++;
         }
      }
   }

   private static void readNonAlphaImage(IntBuffer var0, byte[] var1, int var2) {
      byte var3 = 0;
      int var4 = 0;
      int var5 = 0;

      for (int var6 = var1.length; var3 + 2 < var6; var3 += 3) {
         var0.put(var4 * var2 + var5, 0xFF000000 | var1[var3] & 255 | (var1[var3 + 1] & 255) << 8 | (var1[var3 + 2] & 255) << 16);
         if (++var5 == var2) {
            var5 = 0;
            var4++;
         }
      }
   }

   private static int[] extractBytePixels(byte[] var0, int var1, int var2, boolean var3) {
      int[] var4 = new int[var1 * var2];
      if (var3) {
         readAlphaImageARGB(var4, var0, var1);
      } else {
         readNonAlphaImage(var4, var0, var1);
      }

      return var4;
   }

   private static void readAlphaImageARGB(int[] var0, byte[] var1, int var2) {
      byte var3 = 0;
      int var4 = 0;
      int var5 = 0;

      for (int var6 = var1.length; var3 + 3 < var6; var3 += 4) {
         var0[var4 * var2 + var5] = (var1[var3] & 255) << 24 | var1[var3 + 1] & 255 | (var1[var3 + 2] & 255) << 8 | (var1[var3 + 3] & 255) << 16;
         if (++var5 == var2) {
            var5 = 0;
            var4++;
         }
      }
   }

   private static void readNonAlphaImage(int[] var0, byte[] var1, int var2) {
      byte var3 = 0;
      int var4 = 0;
      int var5 = 0;

      for (int var6 = var1.length; var3 + 2 < var6; var3 += 3) {
         var0[var4 * var2 + var5] = 0xFF000000 | var1[var3] & 255 | (var1[var3 + 1] & 255) << 8 | (var1[var3 + 2] & 255) << 16;
         if (++var5 == var2) {
            var5 = 0;
            var4++;
         }
      }
   }

   public static void setDataBuffer(IntBuffer var0) {
      ape = var0;
   }
}
