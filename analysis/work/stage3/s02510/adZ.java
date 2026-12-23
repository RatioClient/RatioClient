package net.badlion.a;
import mc.*;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import org.lwjgl.BufferUtils;

public class adZ {
   public static final byte aXA = 21;
   private aes aXB = new aes();
   private final aeb[] aXC;
   private final aeb[] aXD;
   private final adV aXz;
   private final byte aXE;
   public double minX;
   public double minY;
   public double minZ;
   public double maxX;
   public double maxY;
   public double maxZ;
   private int aXF;
   private int aXG;

   public adZ(byte var1, adV var2) {
      this.aXE = var1;
      this.aXz = var2;
      this.aXC = new aeb[450 / var1 + 1];
      this.aXD = new aeb[450 / var1 + 1];
   }

   public void a(
      int var1,
      int var2,
      int var3,
      int var4,
      int var5,
      int var6,
      byte var7,
      byte var8,
      byte var9,
      byte var10,
      byte var11,
      byte var12,
      boolean var13,
      boolean var14,
      boolean var15,
      boolean var16,
      boolean var17,
      boolean var18,
      boolean var19
   ) {
      if (this.aXF == 0) {
         this.minX = var1;
         this.minY = var2;
         this.minZ = var3;
         this.maxX = var1 + this.aXE;
         this.maxY = var2 + this.aXE;
         this.maxZ = var3 + this.aXE;
      } else {
         this.minX = Math.min(this.minX, (double)var1);
         this.minY = Math.min(this.minY, (double)var2);
         this.minZ = Math.min(this.minZ, (double)var3);
         this.maxX = Math.max(this.maxX, (double)(var1 + this.aXE));
         this.maxY = Math.max(this.maxY, (double)(var2 + this.aXE));
         this.maxZ = Math.max(this.maxZ, (double)(var3 + this.aXE));
      }

      var1 = (var1 - this.aXz.auO()) / this.aXE;
      var3 = (var3 - this.aXz.auP()) / this.aXE;
      int var20 = this.aXB.a(var4, var5, var6, var7, var8, var9, var10, var11, var12);
      int var21 = (var13 ? 1 : 0) + (var14 ? 1 : 0) + (var15 ? 1 : 0) + (var16 ? 1 : 0) + (var17 ? 1 : 0) + (var18 ? 1 : 0);
      if (var19) {
         aeb var22 = this.a(true, var2, true);
         var22.a((byte)var1, (byte)var3, adZ.a.a(var13, var14, var15, var16, var17, var18), var20);
         this.aXG += var21;
      } else {
         aeb var25 = this.a(false, var2, true);
         var25.a((byte)var1, (byte)var3, adZ.a.a(var13, var14, var15, var16, var17, var18), var20);
         this.aXF += var21;
      }
   }

   private aeb a(boolean var1, int var2, boolean var3) {
      aeb[] var4 = var1 ? this.aXD : this.aXC;
      int var5 = (var2 - -68) / this.aXE;
      aeb var6 = var4[var5];
      if (var6 == null && var3) {
         var6 = new aeb(this.aXE, (short)var2);
         var4[var5] = var6;
      }

      return var6;
   }

   public aex a(boolean var1, adV var2) {
      int var3 = var2.auT() * 63 * 16 * 8;
      int var4 = var2.auU() * 63 * 16 * 8;
      int var5 = var1 ? 17 : 40;
      ByteBuffer var6 = BufferUtils.createByteBuffer((this.aXF + this.aXG) * var5);
      ArrayList var7 = new ArrayList();
      int var8 = this.aXz.auO();
      int var9 = this.aXz.auP();
      aec var10 = new aec(var6, this.aXE);
      int var11 = 0;

      for (UA var15 : UA.values()) {
         for (aeb var19 : this.aXC) {
            if (var19 != null) {
               var19.c(var8x -> {
                  var8x.offsetX = var3;
                  var8x.aXZ = var4;
                  if (var1) {
                     var8x.a(var6, var8, var9, this.aXE, var15, this.aXB);
                  } else {
                     var8x.a(var6, var8, var9, this.aXE, var15, this.aXB, (var1xx, var2xx, var3xx) -> {
                        if (var1xx >= 0 && var1xx < 64 / this.aXE && var3xx >= 0 && var3xx < 64 / this.aXE && var2xx >= -68 && var2xx <= 382) {
                           aeb var4xx = this.a(false, var2xx, false);
                           return var4xx == null ? false : var4xx.b((byte)var1xx, (byte)var3xx);
                        } else {
                           return false;
                        }
                     });
                  }
               });
            }
         }

         int var24 = var6.position() / var5 - var11;
         int var27 = var10.a(var24, var11, var8, var9, var15);
         var7.add(new aex.a(var15, false, var27, var11));
         var11 += var27;
      }

      for (UA var23 : UA.values()) {
         for (aeb var31 : this.aXD) {
            if (var31 != null) {
               var31.c(var8x -> {
                  var8x.offsetX = var3;
                  var8x.aXZ = var4;
                  if (var1) {
                     var8x.a(var6, var8, var9, this.aXE, var23, this.aXB);
                  } else {
                     var8x.a(var6, var8, var9, this.aXE, var23, this.aXB, (var1xx, var2xx, var3xx) -> {
                        if (var1xx >= 0 && var1xx < 64 / this.aXE && var3xx >= 0 && var3xx < 64 / this.aXE) {
                           aeb var4xx = this.a(true, var2xx, false);
                           return var4xx == null ? false : var4xx.b((byte)var1xx, (byte)var3xx);
                        } else {
                           return false;
                        }
                     });
                  }
               });
            }
         }

         int var26 = var6.position() / var5 - var11;
         int var29 = var10.a(var26, var11, var8, var9, var23);
         var7.add(new aex.a(var23, true, var29, var11));
         var11 += var29;
      }

      ((Buffer)var6).flip();
      return new aex(var7, var6, db.minecraft.Vr().f(this.minX, this.minY, this.minZ, this.maxX, this.maxY, this.maxZ));
   }

   public void a(DataOutputStream var1) {
      var1.write(this.aXE);
      this.aXz.write(var1);
      this.aXB.a(var1);
      var1.writeInt(this.aXF);
      var1.writeInt(this.aXG);
      var1.writeDouble(this.minX);
      var1.writeDouble(this.minY);
      var1.writeDouble(this.minZ);
      var1.writeDouble(this.maxX);
      var1.writeDouble(this.maxY);
      var1.writeDouble(this.maxZ);
      this.a(var1, this.aXC);
      this.a(var1, this.aXD);
   }

   public static adZ c(DataInputStream var0) {
      byte var1 = var0.readByte();
      adV var2 = adV.b(var0);
      adZ var3 = new adZ(var1, var2);
      var3.aXB = aes.d(var0);
      var3.aXF = var0.readInt();
      var3.aXG = var0.readInt();
      var3.minX = var0.readDouble();
      var3.minY = var0.readDouble();
      var3.minZ = var0.readDouble();
      var3.maxX = var0.readDouble();
      var3.maxY = var0.readDouble();
      var3.maxZ = var0.readDouble();
      a(var0, var3.aXC, var3.aXE);
      a(var0, var3.aXD, var3.aXE);
      return var3;
   }

   private void a(DataOutputStream var1, aeb[] var2) {
      int var3 = 0;

      for (aeb var7 : var2) {
         if (var7 == null) {
            var3++;
         } else {
            var1.writeShort(var3);
            var3 = 0;
            var7.a(var1);
         }
      }

      var1.writeShort(var3);
   }

   private static void a(DataInputStream var0, aeb[] var1, int var2) {
      for (int var4 = 0; var4 < var1.length; var4++) {
         var4 += var0.readShort();
         if (var4 >= var1.length) {
            return;
         }

         var1[var4] = aeb.a(var0, var2);
      }

      var0.readShort();
   }

   public int getScale() {
      return this.aXE;
   }

   public static class a {
      public static final int aXH = 17;
      public static final int aXI = 1;
      public static final int aXJ = 6;
      public static final int aXK = 4;
      public static final int aXL = 4;
      public static final int aXM = 10;
      private static final float aXN = 1.0F;
      private static final float aXO = 0.8F;
      private static final float aXP = 0.6F;
      private static final float aXQ = 0.5F;
      private static final float aXR = 0.4F;
      private static final float aXS = 0.6F;
      private static final float aXT = 0.8F;
      private static final float aXU = 1.0F;
      protected byte aXV;
      protected short y;
      protected byte aXW;
      protected int colorIndex;
      protected byte aXX;
      protected int aXY;
      protected int offsetX;
      protected int aXZ;

      private void a(ByteBuffer var1, int var2, int var3, int var4, int var5, byte var6, byte var7) {
         var1.putFloat(var2);
         var1.putFloat(var3);
         var1.putFloat(var4);
         var1.putInt(var5);
         var1.put(var6);
         var1.put(var7);
         var1.put((byte)0);
         var1.put((byte)0);
      }

      private void a(ByteBuffer var1, int var2, int var3, int var4, int var5, byte var6) {
         var1.put((byte)net.badlion.clientcommon.util.W.getRed(var5));
         var1.put((byte)net.badlion.clientcommon.util.W.getGreen(var5));
         var1.put((byte)net.badlion.clientcommon.util.W.getBlue(var5));
         var1.putShort((short)(var2 - this.offsetX));
         var1.putShort((short)var3);
         var1.putShort((short)(var4 - this.aXZ));
         var1.put(var6);
      }

      public int k(int var1, float var2) {
         int var3 = net.badlion.clientcommon.util.W.getRed(var1);
         int var4 = net.badlion.clientcommon.util.W.getGreen(var1);
         int var5 = net.badlion.clientcommon.util.W.getBlue(var1);
         int var6 = net.badlion.clientcommon.util.W.getAlpha(var1);
         return Integer.reverseBytes(net.badlion.clientcommon.util.W.S((int)(var3 * var2), (int)(var4 * var2), (int)(var5 * var2), (int)(var6 * var2)));
      }

      public void a(ByteBuffer var1, int var2, int var3, byte var4, UA var5, aes var6) {
         if (this.b(var5)) {
            if (var5 == UA.UP) {
               int var7 = this.k(var6.eF(this.colorIndex), 1.0F);
               this.a(var1, this.aXV * var4 + var2, this.y, this.aXW * var4 + var3, var7, (byte)0, var4);
            }

            if (var5 == UA.DOWN) {
               int var8 = this.k(var6.eG(this.colorIndex), 0.5F);
               this.a(var1, this.aXV * var4 + var2, this.y, this.aXW * var4 + var3, var8, (byte)1, var4);
            }

            if (var5 == UA.NORTH) {
               int var9 = this.k(var6.eH(this.colorIndex), 0.8F);
               this.a(var1, this.aXV * var4 + var2, this.y, this.aXW * var4 + var3, var9, (byte)2, var4);
            }

            if (var5 == UA.SOUTH) {
               int var10 = this.k(var6.eH(this.colorIndex), 0.8F);
               this.a(var1, this.aXV * var4 + var2, this.y, this.aXW * var4 + var3, var10, (byte)3, var4);
            }

            if (var5 == UA.EAST) {
               int var11 = this.k(var6.eH(this.colorIndex), 0.6F);
               this.a(var1, this.aXV * var4 + var2, this.y, this.aXW * var4 + var3, var11, (byte)4, var4);
            }

            if (var5 == UA.WEST) {
               int var12 = this.k(var6.eH(this.colorIndex), 0.6F);
               this.a(var1, this.aXV * var4 + var2, this.y, this.aXW * var4 + var3, var12, (byte)5, var4);
            }
         }
      }

      public void b(ByteBuffer var1, int var2, int var3, byte var4, UA var5, aes var6) {
         if (this.b(var5)) {
            if (var5 == UA.UP) {
               byte var7 = var6.eI(this.colorIndex);
               int var8 = this.k(var6.eG(this.colorIndex), 1.0F);
               this.a(var1, this.aXV * var4 + var4 + var2, this.y + var4, this.aXW * var4 + var4 + var3, var8, var7);
               this.a(var1, this.aXV * var4 + var4 + var2, this.y + var4, this.aXW * var4 + var3, var8, var7);
               this.a(var1, this.aXV * var4 + var2, this.y + var4, this.aXW * var4 + var3, var8, var7);
               this.a(var1, this.aXV * var4 + var2, this.y + var4, this.aXW * var4 + var4 + var3, var8, var7);
            }

            if (var5 == UA.DOWN) {
               byte var9 = var6.eJ(this.colorIndex);
               int var14 = this.k(var6.eG(this.colorIndex), 0.5F);
               this.a(var1, this.aXV * var4 + var4 + var2, this.y, this.aXW * var4 + var4 + var3, var14, var9);
               this.a(var1, this.aXV * var4 + var2, this.y, this.aXW * var4 + var4 + var3, var14, var9);
               this.a(var1, this.aXV * var4 + var2, this.y, this.aXW * var4 + var3, var14, var9);
               this.a(var1, this.aXV * var4 + var4 + var2, this.y, this.aXW * var4 + var3, var14, var9);
            }

            if (var5 == UA.NORTH) {
               byte var10 = var6.eK(this.colorIndex);
               int var15 = this.k(var6.eH(this.colorIndex), 0.8F);
               this.a(var1, this.aXV * var4 + var4 + var2, this.y + var4, this.aXW * var4 + var3, var15, var10);
               this.a(var1, this.aXV * var4 + var4 + var2, this.y, this.aXW * var4 + var3, var15, var10);
               this.a(var1, this.aXV * var4 + var2, this.y, this.aXW * var4 + var3, var15, var10);
               this.a(var1, this.aXV * var4 + var2, this.y + var4, this.aXW * var4 + var3, var15, var10);
            }

            if (var5 == UA.SOUTH) {
               byte var11 = var6.eL(this.colorIndex);
               int var16 = this.k(var6.eH(this.colorIndex), 0.8F);
               this.a(var1, this.aXV * var4 + var4 + var2, this.y + var4, this.aXW * var4 + var4 + var3, var16, var11);
               this.a(var1, this.aXV * var4 + var2, this.y + var4, this.aXW * var4 + var4 + var3, var16, var11);
               this.a(var1, this.aXV * var4 + var2, this.y, this.aXW * var4 + var4 + var3, var16, var11);
               this.a(var1, this.aXV * var4 + var4 + var2, this.y, this.aXW * var4 + var4 + var3, var16, var11);
            }

            if (var5 == UA.EAST) {
               byte var12 = var6.eM(this.colorIndex);
               int var17 = this.k(var6.eH(this.colorIndex), 0.6F);
               this.a(var1, this.aXV * var4 + var4 + var2, this.y + var4, this.aXW * var4 + var4 + var3, var17, var12);
               this.a(var1, this.aXV * var4 + var4 + var2, this.y, this.aXW * var4 + var4 + var3, var17, var12);
               this.a(var1, this.aXV * var4 + var4 + var2, this.y, this.aXW * var4 + var3, var17, var12);
               this.a(var1, this.aXV * var4 + var4 + var2, this.y + var4, this.aXW * var4 + var3, var17, var12);
            }

            if (var5 == UA.WEST) {
               byte var13 = var6.eN(this.colorIndex);
               int var18 = this.k(var6.eH(this.colorIndex), 0.6F);
               this.a(var1, this.aXV * var4 + var2, this.y + var4, this.aXW * var4 + var4 + var3, var18, var13);
               this.a(var1, this.aXV * var4 + var2, this.y + var4, this.aXW * var4 + var3, var18, var13);
               this.a(var1, this.aXV * var4 + var2, this.y, this.aXW * var4 + var3, var18, var13);
               this.a(var1, this.aXV * var4 + var2, this.y, this.aXW * var4 + var4 + var3, var18, var13);
            }
         }
      }

      public void a(ByteBuffer var1, int var2, int var3, byte var4, UA var5, aes var6, adY var7) {
         if (this.b(var5)) {
            if (var5 == UA.UP) {
               byte var8 = var6.eI(this.colorIndex);
               boolean var9 = var7.isBlockAt(this.aXV, this.y + var4, this.aXW - 1);
               boolean var10 = var7.isBlockAt(this.aXV + 1, this.y + var4, this.aXW);
               boolean var11 = var7.isBlockAt(this.aXV, this.y + var4, this.aXW + 1);
               boolean var12 = var7.isBlockAt(this.aXV - 1, this.y + var4, this.aXW);
               boolean var13 = var7.isBlockAt(this.aXV + 1, this.y + var4, this.aXW - 1);
               boolean var14 = var7.isBlockAt(this.aXV - 1, this.y + var4, this.aXW - 1);
               boolean var15 = var7.isBlockAt(this.aXV + 1, this.y + var4, this.aXW + 1);
               boolean var16 = var7.isBlockAt(this.aXV - 1, this.y + var4, this.aXW + 1);
               this.a(
                  var1,
                  this.aXV * var4 + var4 + var2,
                  this.y + var4,
                  this.aXW * var4 + var4 + var3,
                  this.k(var6.eF(this.colorIndex), c(var11, var10, var15) * 1.0F),
                  var8
               );
               this.a(
                  var1,
                  this.aXV * var4 + var4 + var2,
                  this.y + var4,
                  this.aXW * var4 + var3,
                  this.k(var6.eF(this.colorIndex), c(var9, var10, var13) * 1.0F),
                  var8
               );
               this.a(var1, this.aXV * var4 + var2, this.y + var4, this.aXW * var4 + var3, this.k(var6.eF(this.colorIndex), c(var9, var12, var14) * 1.0F), var8);
               this.a(
                  var1,
                  this.aXV * var4 + var2,
                  this.y + var4,
                  this.aXW * var4 + var4 + var3,
                  this.k(var6.eF(this.colorIndex), c(var11, var12, var16) * 1.0F),
                  var8
               );
            }

            if (var5 == UA.DOWN) {
               byte var17 = var6.eJ(this.colorIndex);
               boolean var22 = var7.isBlockAt(this.aXV, this.y - var4, this.aXW - 1);
               boolean var27 = var7.isBlockAt(this.aXV + 1, this.y - var4, this.aXW);
               boolean var32 = var7.isBlockAt(this.aXV, this.y - var4, this.aXW + 1);
               boolean var37 = var7.isBlockAt(this.aXV - 1, this.y - var4, this.aXW);
               boolean var42 = var7.isBlockAt(this.aXV + 1, this.y - var4, this.aXW - 1);
               boolean var47 = var7.isBlockAt(this.aXV - 1, this.y - var4, this.aXW - 1);
               boolean var52 = var7.isBlockAt(this.aXV + 1, this.y - var4, this.aXW + 1);
               boolean var57 = var7.isBlockAt(this.aXV - 1, this.y - var4, this.aXW + 1);
               this.a(
                  var1,
                  this.aXV * var4 + var4 + var2,
                  this.y,
                  this.aXW * var4 + var4 + var3,
                  this.k(var6.eG(this.colorIndex), c(var32, var27, var52) * 0.5F),
                  var17
               );
               this.a(
                  var1, this.aXV * var4 + var2, this.y, this.aXW * var4 + var4 + var3, this.k(var6.eG(this.colorIndex), c(var32, var37, var57) * 0.5F), var17
               );
               this.a(var1, this.aXV * var4 + var2, this.y, this.aXW * var4 + var3, this.k(var6.eG(this.colorIndex), c(var22, var37, var47) * 0.5F), var17);
               this.a(
                  var1, this.aXV * var4 + var4 + var2, this.y, this.aXW * var4 + var3, this.k(var6.eG(this.colorIndex), c(var22, var27, var42) * 0.5F), var17
               );
            }

            if (var5 == UA.NORTH) {
               byte var18 = var6.eK(this.colorIndex);
               boolean var23 = var7.isBlockAt(this.aXV, this.y + var4, this.aXW - 1);
               boolean var28 = var7.isBlockAt(this.aXV + 1, this.y, this.aXW - 1);
               boolean var33 = var7.isBlockAt(this.aXV, this.y - var4, this.aXW - 1);
               boolean var38 = var7.isBlockAt(this.aXV - 1, this.y, this.aXW - 1);
               boolean var43 = var7.isBlockAt(this.aXV + 1, this.y + var4, this.aXW - 1);
               boolean var48 = var7.isBlockAt(this.aXV - 1, this.y + var4, this.aXW - 1);
               boolean var53 = var7.isBlockAt(this.aXV + 1, this.y - var4, this.aXW - 1);
               boolean var58 = var7.isBlockAt(this.aXV - 1, this.y - var4, this.aXW - 1);
               this.a(
                  var1,
                  this.aXV * var4 + var4 + var2,
                  this.y + var4,
                  this.aXW * var4 + var3,
                  this.k(var6.eH(this.colorIndex), c(var23, var28, var43) * 0.8F),
                  var18
               );
               this.a(
                  var1, this.aXV * var4 + var4 + var2, this.y, this.aXW * var4 + var3, this.k(var6.eH(this.colorIndex), c(var33, var28, var53) * 0.8F), var18
               );
               this.a(var1, this.aXV * var4 + var2, this.y, this.aXW * var4 + var3, this.k(var6.eH(this.colorIndex), c(var33, var38, var58) * 0.8F), var18);
               this.a(
                  var1, this.aXV * var4 + var2, this.y + var4, this.aXW * var4 + var3, this.k(var6.eH(this.colorIndex), c(var23, var38, var48) * 0.8F), var18
               );
            }

            if (var5 == UA.SOUTH) {
               byte var19 = var6.eL(this.colorIndex);
               boolean var24 = var7.isBlockAt(this.aXV, this.y + var4, this.aXW + 1);
               boolean var29 = var7.isBlockAt(this.aXV + 1, this.y, this.aXW + 1);
               boolean var34 = var7.isBlockAt(this.aXV, this.y - var4, this.aXW + 1);
               boolean var39 = var7.isBlockAt(this.aXV - 1, this.y, this.aXW + 1);
               boolean var44 = var7.isBlockAt(this.aXV + 1, this.y + var4, this.aXW + 1);
               boolean var49 = var7.isBlockAt(this.aXV - 1, this.y + var4, this.aXW + 1);
               boolean var54 = var7.isBlockAt(this.aXV + 1, this.y - var4, this.aXW + 1);
               boolean var59 = var7.isBlockAt(this.aXV - 1, this.y - var4, this.aXW + 1);
               this.a(
                  var1,
                  this.aXV * var4 + var4 + var2,
                  this.y + var4,
                  this.aXW * var4 + var4 + var3,
                  this.k(var6.eH(this.colorIndex), c(var24, var29, var44) * 0.8F),
                  var19
               );
               this.a(
                  var1,
                  this.aXV * var4 + var2,
                  this.y + var4,
                  this.aXW * var4 + var4 + var3,
                  this.k(var6.eH(this.colorIndex), c(var24, var39, var49) * 0.8F),
                  var19
               );
               this.a(
                  var1, this.aXV * var4 + var2, this.y, this.aXW * var4 + var4 + var3, this.k(var6.eH(this.colorIndex), c(var34, var39, var59) * 0.8F), var19
               );
               this.a(
                  var1,
                  this.aXV * var4 + var4 + var2,
                  this.y,
                  this.aXW * var4 + var4 + var3,
                  this.k(var6.eH(this.colorIndex), c(var34, var29, var54) * 0.8F),
                  var19
               );
            }

            if (var5 == UA.EAST) {
               byte var20 = var6.eM(this.colorIndex);
               boolean var25 = var7.isBlockAt(this.aXV + 1, this.y + var4, this.aXW);
               boolean var30 = var7.isBlockAt(this.aXV + 1, this.y, this.aXW - 1);
               boolean var35 = var7.isBlockAt(this.aXV + 1, this.y - var4, this.aXW);
               boolean var40 = var7.isBlockAt(this.aXV + 1, this.y, this.aXW + 1);
               boolean var45 = var7.isBlockAt(this.aXV + 1, this.y + var4, this.aXW - 1);
               boolean var50 = var7.isBlockAt(this.aXV + 1, this.y + var4, this.aXW + 1);
               boolean var55 = var7.isBlockAt(this.aXV + 1, this.y - var4, this.aXW - 1);
               boolean var60 = var7.isBlockAt(this.aXV + 1, this.y - var4, this.aXW + 1);
               this.a(
                  var1,
                  this.aXV * var4 + var4 + var2,
                  this.y + var4,
                  this.aXW * var4 + var4 + var3,
                  this.k(var6.eH(this.colorIndex), c(var25, var40, var50) * 0.6F),
                  var20
               );
               this.a(
                  var1,
                  this.aXV * var4 + var4 + var2,
                  this.y,
                  this.aXW * var4 + var4 + var3,
                  this.k(var6.eH(this.colorIndex), c(var35, var40, var60) * 0.6F),
                  var20
               );
               this.a(
                  var1, this.aXV * var4 + var4 + var2, this.y, this.aXW * var4 + var3, this.k(var6.eH(this.colorIndex), c(var35, var30, var55) * 0.6F), var20
               );
               this.a(
                  var1,
                  this.aXV * var4 + var4 + var2,
                  this.y + var4,
                  this.aXW * var4 + var3,
                  this.k(var6.eH(this.colorIndex), c(var25, var30, var45) * 0.6F),
                  var20
               );
            }

            if (var5 == UA.WEST) {
               byte var21 = var6.eN(this.colorIndex);
               boolean var26 = var7.isBlockAt(this.aXV - 1, this.y + var4, this.aXW);
               boolean var31 = var7.isBlockAt(this.aXV - 1, this.y, this.aXW - 1);
               boolean var36 = var7.isBlockAt(this.aXV - 1, this.y - var4, this.aXW);
               boolean var41 = var7.isBlockAt(this.aXV - 1, this.y, this.aXW + 1);
               boolean var46 = var7.isBlockAt(this.aXV - 1, this.y + var4, this.aXW - 1);
               boolean var51 = var7.isBlockAt(this.aXV - 1, this.y + var4, this.aXW + 1);
               boolean var56 = var7.isBlockAt(this.aXV - 1, this.y - var4, this.aXW - 1);
               boolean var61 = var7.isBlockAt(this.aXV - 1, this.y - var4, this.aXW + 1);
               this.a(
                  var1,
                  this.aXV * var4 + var2,
                  this.y + var4,
                  this.aXW * var4 + var4 + var3,
                  this.k(var6.eH(this.colorIndex), c(var26, var41, var51) * 0.6F),
                  var21
               );
               this.a(
                  var1, this.aXV * var4 + var2, this.y + var4, this.aXW * var4 + var3, this.k(var6.eH(this.colorIndex), c(var26, var31, var46) * 0.6F), var21
               );
               this.a(var1, this.aXV * var4 + var2, this.y, this.aXW * var4 + var3, this.k(var6.eH(this.colorIndex), c(var36, var31, var56) * 0.6F), var21);
               this.a(
                  var1, this.aXV * var4 + var2, this.y, this.aXW * var4 + var4 + var3, this.k(var6.eH(this.colorIndex), c(var36, var41, var61) * 0.6F), var21
               );
            }
         }
      }

      private static float c(boolean var0, boolean var1, boolean var2) {
         int var3 = d(var0, var1, var2);
         if (var3 == 3) {
            return 1.0F;
         } else if (var3 == 2) {
            return 0.8F;
         } else {
            return var3 == 1 ? 0.6F : 0.4F;
         }
      }

      private static int d(boolean var0, boolean var1, boolean var2) {
         return var0 && var1 ? 0 : 3 - ((var0 ? 1 : 0) + (var1 ? 1 : 0) + (var2 ? 1 : 0));
      }

      public static byte a(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5) {
         return (byte)((var0 ? 1 : 0) | (var1 ? 1 : 0) << 1 | (var2 ? 1 : 0) << 2 | (var3 ? 1 : 0) << 3 | (var4 ? 1 : 0) << 4 | (var5 ? 1 : 0) << 5);
      }

      // $VF: Unable to simplify switch on enum
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      private boolean b(UA var1) {
         switch (var1) {
            case UP:
               return (this.aXX & 1) == 1;
            case DOWN:
               return (this.aXX >> 1 & 1) == 1;
            case NORTH:
               return (this.aXX >> 2 & 1) == 1;
            case SOUTH:
               return (this.aXX >> 3 & 1) == 1;
            case EAST:
               return (this.aXX >> 4 & 1) == 1;
            case WEST:
               return (this.aXX >> 5 & 1) == 1;
            default:
               throw new IllegalStateException();
         }
      }

      public int getX() {
         return this.aXV;
      }

      public int getZ() {
         return this.aXW;
      }
   }
}
