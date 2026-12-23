package net.badlion.clientcommon.util;
import mc.*;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

public class bC {
   public static bC.a cHL = new bC.a(1, true, null);
   public static bC.a cHM = new bC.a(1, false, null);
   public static bC.a cHN = new bC.a(2, true, null);
   public static bC.a cHO = new bC.a(3, false, null);
   public static bC.a cHP = new bC.a(4, true, null);
   public static bC.a cHQ = new bC.a(4, true, null);
   public static bC.a cHR = new bC.a(4, true, null);
   private static final byte[] cHS = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
   private static final int cHT = 1229472850;
   private static final int cHU = 1347179589;
   private static final int cHV = 1951551059;
   private static final int cHW = 1229209940;
   private static final int cHX = 1229278788;
   private static final byte cHY = 0;
   private static final byte cHZ = 2;
   private static final byte cIa = 3;
   private static final byte cIb = 4;
   private static final byte cIc = 6;
   private final InputStream cId;
   private final CRC32 crc;
   private final byte[] buffer;
   private int chunkLength;
   private int cIe;
   private int cIf;
   private int width;
   private int height;
   private int cIg;
   private int cIh;
   private int cIi;
   private byte[] palette;
   private byte[] cIj;
   private byte[] cIk;

   public bC(InputStream var1) {
      this.cId = var1;
      this.crc = new CRC32();
      this.buffer = new byte[4096];
      this.readFully(this.buffer, 0, cHS.length);
      if (!j(this.buffer)) {
         throw new IOException("Not a valid PNG file");
      } else {
         this.iz(1229472850);
         this.bCs();
         this.bCv();

         while (true) {
            this.bCw();
            switch (this.cIe) {
               case 1229209940:
                  if (this.cIh == 3 && this.palette == null) {
                     throw new IOException("Missing PLTE chunk");
                  }

                  return;
               case 1347179589:
                  this.bCt();
                  break;
               case 1951551059:
                  this.bCu();
            }

            this.bCv();
         }
      }
   }

   public int getHeight() {
      return this.height;
   }

   public int getWidth() {
      return this.width;
   }

   public boolean hasAlpha() {
      return this.cIh == 6 || this.cIj != null || this.cIk != null;
   }

   public boolean bCr() {
      return this.cIh == 6 || this.cIh == 2 || this.cIh == 3;
   }

   public bC.a a(bC.a var1) {
      switch (this.cIh) {
         case 0:
            if (var1 != cHM && var1 != cHL) {
               return cHM;
            }

            return var1;
         case 1:
         case 5:
         default:
            throw new UnsupportedOperationException("Not yet implemented");
         case 2:
            if (var1 != cHR && var1 != cHP && var1 != cHQ && var1 != cHO) {
               return cHO;
            }

            return var1;
         case 3:
            if (var1 != cHR && var1 != cHP && var1 != cHQ) {
               return cHP;
            }

            return var1;
         case 4:
            return cHN;
         case 6:
            return var1 != cHR && var1 != cHP && var1 != cHQ && var1 != cHO ? cHP : var1;
      }
   }

   public void a(ByteBuffer var1, int var2, bC.a var3) {
      int var4 = var1.position();
      int var5 = (this.width * this.cIg + 7) / 8 * this.cIi;
      byte[] var6 = new byte[var5 + 1];
      byte[] var7 = new byte[var5 + 1];
      byte[] var8 = this.cIg < 8 ? new byte[this.width + 1] : null;
      Inflater var9 = new Inflater();

      try {
         for (int var10 = 0; var10 < this.height; var10++) {
            this.a(var9, var6, 0, var6.length);
            this.d(var6, var7);
            ((Buffer)var1).position(var4 + var10 * var2);
            switch (this.cIh) {
               case 0:
                  if (var3 != cHM && var3 != cHL) {
                     throw new UnsupportedOperationException("Unsupported format for this image");
                  }

                  this.a(var1, var6);
                  break;
               case 1:
               case 5:
               default:
                  throw new UnsupportedOperationException("Not yet implemented");
               case 2:
                  if (var3 == cHR) {
                     this.b(var1, var6);
                  } else if (var3 == cHP) {
                     this.c(var1, var6);
                  } else if (var3 == cHQ) {
                     this.d(var1, var6);
                  } else {
                     if (var3 != cHO) {
                        throw new UnsupportedOperationException("Unsupported format for this image");
                     }

                     this.a(var1, var6);
                  }
                  break;
               case 3:
                  switch (this.cIg) {
                     case 1:
                        this.c(var6, var8);
                        break;
                     case 2:
                        this.b(var6, var8);
                        break;
                     case 3:
                     case 5:
                     case 6:
                     case 7:
                     default:
                        throw new UnsupportedOperationException("Unsupported bitdepth for this image");
                     case 4:
                        this.a(var6, var8);
                        break;
                     case 8:
                        var8 = var6;
                  }

                  if (var3 == cHR) {
                     this.h(var1, var8);
                  } else if (var3 == cHP) {
                     this.i(var1, var8);
                  } else {
                     if (var3 != cHQ) {
                        throw new UnsupportedOperationException("Unsupported format for this image");
                     }

                     this.j(var1, var8);
                  }
                  break;
               case 4:
                  if (var3 != cHN) {
                     throw new UnsupportedOperationException("Unsupported format for this image");
                  }

                  this.a(var1, var6);
                  break;
               case 6:
                  if (var3 == cHR) {
                     this.e(var1, var6);
                  } else if (var3 == cHP) {
                     this.a(var1, var6);
                  } else if (var3 == cHQ) {
                     this.f(var1, var6);
                  } else {
                     if (var3 != cHO) {
                        throw new UnsupportedOperationException("Unsupported format for this image");
                     }

                     this.g(var1, var6);
                  }
            }

            byte[] var11 = var6;
            var6 = var7;
            var7 = var11;
         }
      } finally {
         var9.end();
      }
   }

   private void a(ByteBuffer var1, byte[] var2) {
      var1.put(var2, 1, var2.length - 1);
   }

   private void b(ByteBuffer var1, byte[] var2) {
      if (this.cIk != null) {
         byte var3 = this.cIk[1];
         byte var4 = this.cIk[3];
         byte var5 = this.cIk[5];
         byte var6 = 1;

         for (int var7 = var2.length; var6 < var7; var6 += 3) {
            byte var8 = var2[var6];
            byte var9 = var2[var6 + 1];
            byte var10 = var2[var6 + 2];
            byte var11 = -1;
            if (var8 == var3 && var9 == var4 && var10 == var5) {
               var11 = 0;
            }

            var1.put(var11).put(var10).put(var9).put(var8);
         }
      } else {
         byte var12 = 1;

         for (int var13 = var2.length; var12 < var13; var12 += 3) {
            var1.put((byte)-1).put(var2[var12 + 2]).put(var2[var12 + 1]).put(var2[var12]);
         }
      }
   }

   private void c(ByteBuffer var1, byte[] var2) {
      if (this.cIk != null) {
         byte var3 = this.cIk[1];
         byte var4 = this.cIk[3];
         byte var5 = this.cIk[5];
         byte var6 = 1;

         for (int var7 = var2.length; var6 < var7; var6 += 3) {
            byte var8 = var2[var6];
            byte var9 = var2[var6 + 1];
            byte var10 = var2[var6 + 2];
            byte var11 = -1;
            if (var8 == var3 && var9 == var4 && var10 == var5) {
               var11 = 0;
            }

            var1.put(var8).put(var9).put(var10).put(var11);
         }
      } else {
         byte var12 = 1;

         for (int var13 = var2.length; var12 < var13; var12 += 3) {
            var1.put(var2[var12]).put(var2[var12 + 1]).put(var2[var12 + 2]).put((byte)-1);
         }
      }
   }

   private void d(ByteBuffer var1, byte[] var2) {
      if (this.cIk != null) {
         byte var3 = this.cIk[1];
         byte var4 = this.cIk[3];
         byte var5 = this.cIk[5];
         byte var6 = 1;

         for (int var7 = var2.length; var6 < var7; var6 += 3) {
            byte var8 = var2[var6];
            byte var9 = var2[var6 + 1];
            byte var10 = var2[var6 + 2];
            byte var11 = -1;
            if (var8 == var3 && var9 == var4 && var10 == var5) {
               var11 = 0;
            }

            var1.put(var10).put(var9).put(var8).put(var11);
         }
      } else {
         byte var12 = 1;

         for (int var13 = var2.length; var12 < var13; var12 += 3) {
            var1.put(var2[var12 + 2]).put(var2[var12 + 1]).put(var2[var12]).put((byte)-1);
         }
      }
   }

   private void e(ByteBuffer var1, byte[] var2) {
      byte var3 = 1;

      for (int var4 = var2.length; var3 < var4; var3 += 4) {
         var1.put(var2[var3 + 3]).put(var2[var3 + 2]).put(var2[var3 + 1]).put(var2[var3]);
      }
   }

   private void f(ByteBuffer var1, byte[] var2) {
      byte var3 = 1;

      for (int var4 = var2.length; var3 < var4; var3 += 4) {
         var1.put(var2[var3 + 2]).put(var2[var3 + 1]).put(var2[var3 + 0]).put(var2[var3 + 3]);
      }
   }

   private void g(ByteBuffer var1, byte[] var2) {
      byte var3 = 1;

      for (int var4 = var2.length; var3 < var4; var3 += 4) {
         var1.put(var2[var3]).put(var2[var3 + 1]).put(var2[var3 + 2]);
      }
   }

   private void h(ByteBuffer var1, byte[] var2) {
      if (this.cIj != null) {
         int var3 = 1;

         for (int var4 = var2.length; var3 < var4; var3++) {
            int var5 = var2[var3] & 255;
            byte var6 = this.palette[var5 * 3 + 0];
            byte var7 = this.palette[var5 * 3 + 1];
            byte var8 = this.palette[var5 * 3 + 2];
            byte var9 = this.cIj[var5];
            var1.put(var9).put(var8).put(var7).put(var6);
         }
      } else {
         int var10 = 1;

         for (int var11 = var2.length; var10 < var11; var10++) {
            int var12 = var2[var10] & 255;
            byte var13 = this.palette[var12 * 3 + 0];
            byte var14 = this.palette[var12 * 3 + 1];
            byte var15 = this.palette[var12 * 3 + 2];
            byte var16 = -1;
            var1.put(var16).put(var15).put(var14).put(var13);
         }
      }
   }

   private void i(ByteBuffer var1, byte[] var2) {
      if (this.cIj != null) {
         int var3 = 1;

         for (int var4 = var2.length; var3 < var4; var3++) {
            int var5 = var2[var3] & 255;
            byte var6 = this.palette[var5 * 3 + 0];
            byte var7 = this.palette[var5 * 3 + 1];
            byte var8 = this.palette[var5 * 3 + 2];
            byte var9 = this.cIj[var5];
            var1.put(var6).put(var7).put(var8).put(var9);
         }
      } else {
         int var10 = 1;

         for (int var11 = var2.length; var10 < var11; var10++) {
            int var12 = var2[var10] & 255;
            byte var13 = this.palette[var12 * 3 + 0];
            byte var14 = this.palette[var12 * 3 + 1];
            byte var15 = this.palette[var12 * 3 + 2];
            byte var16 = -1;
            var1.put(var13).put(var14).put(var15).put(var16);
         }
      }
   }

   private void j(ByteBuffer var1, byte[] var2) {
      if (this.cIj != null) {
         int var3 = 1;

         for (int var4 = var2.length; var3 < var4; var3++) {
            int var5 = var2[var3] & 255;
            byte var6 = this.palette[var5 * 3 + 0];
            byte var7 = this.palette[var5 * 3 + 1];
            byte var8 = this.palette[var5 * 3 + 2];
            byte var9 = this.cIj[var5];
            var1.put(var8).put(var7).put(var6).put(var9);
         }
      } else {
         int var10 = 1;

         for (int var11 = var2.length; var10 < var11; var10++) {
            int var12 = var2[var10] & 255;
            byte var13 = this.palette[var12 * 3 + 0];
            byte var14 = this.palette[var12 * 3 + 1];
            byte var15 = this.palette[var12 * 3 + 2];
            byte var16 = -1;
            var1.put(var15).put(var14).put(var13).put(var16);
         }
      }
   }

   private void a(byte[] var1, byte[] var2) {
      byte var3 = 1;

      for (int var4 = var2.length; var3 < var4; var3 += 2) {
         int var5 = var1[1 + (var3 >> 1)] & 255;
         switch (var4 - var3) {
            default:
               var2[var3 + 1] = (byte)(var5 & 15);
            case 1:
               var2[var3] = (byte)(var5 >> 4);
         }
      }
   }

   private void b(byte[] var1, byte[] var2) {
      byte var3 = 1;

      for (int var4 = var2.length; var3 < var4; var3 += 4) {
         int var5 = var1[1 + (var3 >> 2)] & 255;
         switch (var4 - var3) {
            default:
               var2[var3 + 3] = (byte)(var5 & 3);
            case 3:
               var2[var3 + 2] = (byte)(var5 >> 2 & 3);
            case 2:
               var2[var3 + 1] = (byte)(var5 >> 4 & 3);
            case 1:
               var2[var3] = (byte)(var5 >> 6);
         }
      }
   }

   private void c(byte[] var1, byte[] var2) {
      byte var3 = 1;

      for (int var4 = var2.length; var3 < var4; var3 += 8) {
         int var5 = var1[1 + (var3 >> 3)] & 255;
         switch (var4 - var3) {
            default:
               var2[var3 + 7] = (byte)(var5 & 1);
            case 7:
               var2[var3 + 6] = (byte)(var5 >> 1 & 1);
            case 6:
               var2[var3 + 5] = (byte)(var5 >> 2 & 1);
            case 5:
               var2[var3 + 4] = (byte)(var5 >> 3 & 1);
            case 4:
               var2[var3 + 3] = (byte)(var5 >> 4 & 1);
            case 3:
               var2[var3 + 2] = (byte)(var5 >> 5 & 1);
            case 2:
               var2[var3 + 1] = (byte)(var5 >> 6 & 1);
            case 1:
               var2[var3] = (byte)(var5 >> 7);
         }
      }
   }

   private void d(byte[] var1, byte[] var2) {
      switch (var1[0]) {
         case 0:
            break;
         case 1:
            this.i(var1);
            break;
         case 2:
            this.e(var1, var2);
            break;
         case 3:
            this.f(var1, var2);
            break;
         case 4:
            this.g(var1, var2);
            break;
         default:
            throw new IOException("invalide filter type in scanline: " + var1[0]);
      }
   }

   private void i(byte[] var1) {
      int var2 = this.cIi;
      int var3 = var2 + 1;

      for (int var4 = var1.length; var3 < var4; var3++) {
         var1[var3] += var1[var3 - var2];
      }
   }

   private void e(byte[] var1, byte[] var2) {
      int var3 = this.cIi;
      int var4 = 1;

      for (int var5 = var1.length; var4 < var5; var4++) {
         var1[var4] += var2[var4];
      }
   }

   private void f(byte[] var1, byte[] var2) {
      int var3 = this.cIi;

      int var4;
      for (var4 = 1; var4 <= var3; var4++) {
         var1[var4] += (byte)((var2[var4] & 255) >>> 1);
      }

      for (int var5 = var1.length; var4 < var5; var4++) {
         var1[var4] += (byte)((var2[var4] & 255) + (var1[var4 - var3] & 255) >>> 1);
      }
   }

   private void g(byte[] var1, byte[] var2) {
      int var3 = this.cIi;

      int var4;
      for (var4 = 1; var4 <= var3; var4++) {
         var1[var4] += var2[var4];
      }

      for (int var5 = var1.length; var4 < var5; var4++) {
         int var6 = var1[var4 - var3] & 255;
         int var7 = var2[var4] & 255;
         int var8 = var2[var4 - var3] & 255;
         int var9 = var6 + var7 - var8;
         int var10 = var9 - var6;
         if (var10 < 0) {
            var10 = -var10;
         }

         int var11 = var9 - var7;
         if (var11 < 0) {
            var11 = -var11;
         }

         int var12 = var9 - var8;
         if (var12 < 0) {
            var12 = -var12;
         }

         if (var10 <= var11 && var10 <= var12) {
            var8 = var6;
         } else if (var11 <= var12) {
            var8 = var7;
         }

         var1[var4] += (byte)var8;
      }
   }

   private void bCs() {
      this.iA(13);
      this.b(this.buffer, 0, 13);
      this.width = this.readInt(this.buffer, 0);
      this.height = this.readInt(this.buffer, 4);
      this.cIg = this.buffer[8] & 255;
      this.cIh = this.buffer[9] & 255;
      label43:
      switch (this.cIh) {
         case 0:
            if (this.cIg != 8) {
               throw new IOException("Unsupported bit depth: " + this.cIg);
            }

            this.cIi = 1;
            break;
         case 1:
         case 5:
         default:
            throw new IOException("unsupported color format: " + this.cIh);
         case 2:
            if (this.cIg != 8) {
               throw new IOException("Unsupported bit depth: " + this.cIg);
            }

            this.cIi = 3;
            break;
         case 3:
            switch (this.cIg) {
               case 1:
               case 2:
               case 4:
               case 8:
                  this.cIi = 1;
                  break label43;
               case 3:
               case 5:
               case 6:
               case 7:
               default:
                  throw new IOException("Unsupported bit depth: " + this.cIg);
            }
         case 4:
            if (this.cIg != 8) {
               throw new IOException("Unsupported bit depth: " + this.cIg);
            }

            this.cIi = 2;
            break;
         case 6:
            if (this.cIg != 8) {
               throw new IOException("Unsupported bit depth: " + this.cIg);
            }

            this.cIi = 4;
      }

      if (this.buffer[10] != 0) {
         throw new IOException("unsupported compression method");
      } else if (this.buffer[11] != 0) {
         throw new IOException("unsupported filtering method");
      } else if (this.buffer[12] != 0) {
         throw new IOException("unsupported interlace method");
      }
   }

   private void bCt() {
      int var1 = this.chunkLength / 3;
      if (var1 >= 1 && var1 <= 256 && this.chunkLength % 3 == 0) {
         this.palette = new byte[var1 * 3];
         this.b(this.palette, 0, this.palette.length);
      } else {
         throw new IOException("PLTE chunk has wrong length");
      }
   }

   private void bCu() {
      switch (this.cIh) {
         case 0:
            this.iA(2);
            this.cIk = new byte[2];
            this.b(this.cIk, 0, 2);
         case 1:
         default:
            break;
         case 2:
            this.iA(6);
            this.cIk = new byte[6];
            this.b(this.cIk, 0, 6);
            break;
         case 3:
            if (this.palette == null) {
               throw new IOException("tRNS chunk without PLTE chunk");
            }

            this.cIj = new byte[this.palette.length / 3];
            Arrays.fill(this.cIj, (byte)-1);
            this.b(this.cIj, 0, this.cIj.length);
      }
   }

   private void bCv() {
      if (this.cIf > 0) {
         this.aN(this.cIf + 4);
      } else {
         this.readFully(this.buffer, 0, 4);
         int var1 = this.readInt(this.buffer, 0);
         int var2 = (int)this.crc.getValue();
         if (var2 != var1) {
            throw new IOException("Invalid CRC");
         }
      }

      this.cIf = 0;
      this.chunkLength = 0;
      this.cIe = 0;
   }

   private void bCw() {
      this.readFully(this.buffer, 0, 8);
      this.chunkLength = this.readInt(this.buffer, 0);
      this.cIe = this.readInt(this.buffer, 4);
      this.cIf = this.chunkLength;
      this.crc.reset();
      this.crc.update(this.buffer, 4, 4);
   }

   private void iz(int var1) {
      this.bCw();
      if (this.cIe != var1) {
         throw new IOException("Expected chunk: " + Integer.toHexString(var1));
      }
   }

   private void iA(int var1) {
      if (this.chunkLength != var1) {
         throw new IOException("Chunk has wrong size");
      }
   }

   private int b(byte[] var1, int var2, int var3) {
      if (var3 > this.cIf) {
         var3 = this.cIf;
      }

      this.readFully(var1, var2, var3);
      this.crc.update(var1, var2, var3);
      this.cIf -= var3;
      return var3;
   }

   private void a(Inflater var1) {
      while (this.cIf == 0) {
         this.bCv();
         this.iz(1229209940);
      }

      int var2 = this.b(this.buffer, 0, this.buffer.length);
      var1.setInput(this.buffer, 0, var2);
   }

   private void a(Inflater var1, byte[] var2, int var3, int var4) {
      try {
         do {
            int var5 = var1.inflate(var2, var3, var4);
            if (var5 <= 0) {
               if (var1.finished()) {
                  throw new EOFException();
               }

               if (!var1.needsInput()) {
                  throw new IOException("Can't inflate " + var4 + " bytes");
               }

               this.a(var1);
            } else {
               var3 += var5;
               var4 -= var5;
            }
         } while (var4 > 0);
      } catch (DataFormatException var6) {
         throw (IOException)new IOException("inflate error").initCause(var6);
      }
   }

   private void readFully(byte[] var1, int var2, int var3) {
      do {
         int var4 = this.cId.read(var1, var2, var3);
         if (var4 < 0) {
            throw new EOFException();
         }

         var2 += var4;
         var3 -= var4;
      } while (var3 > 0);
   }

   private int readInt(byte[] var1, int var2) {
      return var1[var2] << 24 | (var1[var2 + 1] & 0xFF) << 16 | (var1[var2 + 2] & 0xFF) << 8 | var1[var2 + 3] & 0xFF;
   }

   private void aN(long var1) {
      while (var1 > 0L) {
         long var3 = this.cId.skip(var1);
         if (var3 < 0L) {
            throw new EOFException();
         }

         var1 -= var3;
      }
   }

   private static boolean j(byte[] var0) {
      for (int var1 = 0; var1 < cHS.length; var1++) {
         if (var0[var1] != cHS[var1]) {
            return false;
         }
      }

      return true;
   }

   public static class a {
      final int numComponents;
      final boolean cIl;

      private a(int var1, boolean var2) {
         this.numComponents = var1;
         this.cIl = var2;
      }

      public int getNumComponents() {
         return this.numComponents;
      }

      public boolean bCx() {
         return this.cIl;
      }
   }
}
