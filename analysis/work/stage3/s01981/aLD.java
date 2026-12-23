package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import javax.imageio.ImageIO;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aLD extends aMd {
   private static final Logger LOGGER = LogManager.getLogger(aLD.class);
   private static final Xz cNT = db.jd.abT();
   private final aMe<aLD.a> cNU = new aMe<>();
   final aMe<List<aMf>> cNV = new aMe<>();
   private final aMe<WJ> cNW = new aMe<>();
   private final aMe<net.badlion.clientcommon.util.U> cNX = new aMe<>();
   private final aMe<Integer> cNY = new aMe<Integer>().Y(0);
   private final aMe<Integer> cNZ = new aMe<Integer>().Y(0);
   private int width;
   private int height;
   private int[] cqs;
   private float[][] cOa;
   private volatile boolean Nd = false;

   @Override
   protected void bEC() {
      this.cNU.w(new aLE(this));
      this.a("format", this.cNU, aMp.q(aLD.a.values()));
      this.cNV.w(new aLF(this));
      this.a("blocks", this.cNV, aMp.a(aMf.cNx));
      this.cNW.w(new aLG(this));
      this.a("source", this.cNW, aMp.cQt);
      this.cNX.w(new aLH(this));
      this.a("color", this.cNX, aMp.cQq);
      this.a("yVariance", this.cNY, aMp.cQo);
      this.a("yOffset", this.cNZ, aMp.cQo);
   }

   public boolean k(XX var1) {
      for (aMf var3 : this.cNV.get()) {
         if (var3.k(var1)) {
            return true;
         }
      }

      return false;
   }

   public net.badlion.clientcommon.util.U a(Xj var1, Xk var2, int var3) {
      if (this.Nd) {
         return null;
      } else if (this.cNU.get() == aLD.a.FIXED) {
         return this.cNX.get();
      } else {
         aLC var4 = new aLC();
         if (var3 > 0) {
            int var5 = 0;
            int var6 = 0;
            int var7 = 0;
            int var8 = 0;
            int var9 = var2.getX();
            int var10 = var2.getZ();
            int var11 = var2.getY();

            for (int var12 = var9 - var3; var12 <= var9 + var3; var12++) {
               for (int var13 = var10 - var3; var13 <= var10 + var3; var13++) {
                  var1.a(var4, var12, var11, var13);
                  net.badlion.clientcommon.util.U var14 = this.b(var4, var12, var11, var13);
                  if (var14 != null) {
                     var5 += var14.getRed();
                     var6 += var14.getGreen();
                     var7 += var14.getBlue();
                     var8++;
                  }
               }
            }

            if (var8 > 0) {
               return new net.badlion.clientcommon.util.U(var5 / var8, var6 / var8, var7 / var8);
            }
         }

         var1.a(var4, var2.getX(), var2.getY(), var2.getZ());
         return this.b(var4, var2.getX(), var2.getY(), var2.getZ());
      }
   }

   public Integer iW(int var1) {
      if (this.Nd) {
         return null;
      } else if (this.cNU.get() == aLD.a.FIXED) {
         return db.jU.e(this.cNX.get());
      } else if (!this.bFG()) {
         return null;
      } else {
         var1 = Math.min(this.cqs.length - 1, Math.max(0, var1));
         return var1 >= this.cqs.length ? null : this.cqs[var1] & 16777215;
      }
   }

   public net.badlion.clientcommon.util.U b(aLC var1, int var2, int var3, int var4) {
      if (this.bFG() && var1 != null && !this.Nd) {
         Integer var5;
         if (this.cNU.get() == aLD.a.VANILLA) {
            int var6 = (int)((1.0F - var1.cNR) * (this.width - 1.0F));
            int var7 = (int)((1.0F - var1.cNS * var1.cNR) * (this.height - 1.0F));
            var5 = this.iW(var6 + var7 * this.width);
         } else {
            if (this.cNU.get() != aLD.a.GRID) {
               return this.cNX.get();
            }

            int var13 = var1.cNQ;
            int var15 = var3;
            int var8 = this.cNY.get();
            if (var8 > 0) {
               long var9 = Double.doubleToLongBits(var2);
               long var11 = 31 + (int)(var9 ^ var9 >>> 32);
               var9 = Double.doubleToLongBits(var3);
               var11 = 31L * var11 + (int)(var9 ^ var9 >>> 32);
               var9 = Double.doubleToLongBits(var4);
               var11 = 31L * var11 + (int)(var9 ^ var9 >>> 32);
               var15 = (int)(var3 + (var11 % (1 + var8 * 2) - var8));
            }

            var15 -= this.cNZ.get();
            var5 = this.iW(var13 + var15 * this.width);
         }

         if (var5 == null) {
            return null;
         } else {
            int var14 = var5 >> 16 & 0xFF;
            int var17 = var5 >> 8 & 0xFF;
            int var18 = var5 & 0xFF;
            return new net.badlion.clientcommon.util.U(var14, var17, var18);
         }
      } else {
         return null;
      }
   }

   public Integer bFF() {
      return !this.bFG() ? null : this.iW(cNT.nextInt(this.cqs.length));
   }

   public int size() {
      return this.bFG() && !this.Nd ? this.width * this.height : 0;
   }

   public synchronized boolean bFG() {
      if (this.cqs != null && this.cqs.length == 0) {
         return false;
      } else if (this.cqs != null) {
         return true;
      } else {
         this.Nd = true;

         boolean var8;
         try {
            WJ var1 = this.cNW.get();
            WI var2 = db.minecraft.UN().o(var1);
            if (var2 == null) {
               LOGGER.error("Could not find colormap file: {}", var1);
               this.width = this.height = 0;
               this.cqs = new int[0];
               return false;
            }

            try (InputStream var30 = var2.getInputStream()) {
               BufferedImage var5 = ImageIO.read(var30);
               int var6 = this.width = var5.getWidth();
               int var7 = this.height = var5.getHeight();
               this.cqs = var5.getRGB(0, 0, var6, var7, null, 0, var6);
               var8 = this.cqs.length != 0;
            } catch (IOException var28) {
               LOGGER.catching(var28);
               this.width = this.height = 0;
               this.cqs = new int[0];
               return false;
            }
         } finally {
            this.Nd = false;
         }

         return var8;
      }
   }

   public int width() {
      return this.width;
   }

   public int height() {
      return this.height;
   }

   public float[][] bFH() {
      if (this.cOa == null) {
         if (this.cqs == null) {
            this.bFG();
         }

         this.cOa = new float[this.cqs.length][3];

         for (int var1 = 0; var1 < this.cqs.length; var1++) {
            int var2 = this.cqs[var1];
            float var3 = (var2 >> 16 & 0xFF) / 255.0F;
            float var4 = (var2 >> 8 & 0xFF) / 255.0F;
            float var5 = (var2 & 0xFF) / 255.0F;
            float[] var6 = this.cOa[var1];
            var6[0] = var3;
            var6[1] = var4;
            var6[2] = var5;
         }
      }

      return this.cOa;
   }

   public aMe<WJ> bFI() {
      return this.cNW;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         aLD var2 = (aLD)var1;
         return this.bGr().equals(var2.bGr());
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.bGr().hashCode();
   }

   public static enum a {
      FIXED,
      VANILLA,
      GRID;
   }
}
