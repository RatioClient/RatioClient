package net.badlion.a;
import mc.*;

public class aeu {
   int aYV = 0;
   int aYW = 0;
   int aYX = 0;
   int aYY = 0;
   int aYZ = 0;
   int aZa = 0;
   int aZb = 0;
   int aZc = 0;
   int aZd = 0;
   int aZe = 0;
   int aZf = 0;
   int aZg = 0;
   int aZh = 0;
   int aZi = 0;
   int aZj = 0;
   int aZk = 0;
   int aZl = 0;
   int aZm = 0;

   public void e(byte var1) {
      int var2 = var1 & 15;
      int var3 = (var1 & 240) >> 4;
      this.aYV += var2;
      this.aYW += var3;
      this.aYX++;
   }

   public void f(byte var1) {
      int var2 = var1 & 15;
      int var3 = (var1 & 240) >> 4;
      this.aYY += var2;
      this.aYZ += var3;
      this.aZa++;
   }

   public void g(byte var1) {
      int var2 = var1 & 15;
      int var3 = (var1 & 240) >> 4;
      this.aZb += var2;
      this.aZc += var3;
      this.aZd++;
   }

   public void h(byte var1) {
      int var2 = var1 & 15;
      int var3 = (var1 & 240) >> 4;
      this.aZe += var2;
      this.aZf += var3;
      this.aZg++;
   }

   public void i(byte var1) {
      int var2 = var1 & 15;
      int var3 = (var1 & 240) >> 4;
      this.aZh += var2;
      this.aZi += var3;
      this.aZj++;
   }

   public void j(byte var1) {
      int var2 = var1 & 15;
      int var3 = (var1 & 240) >> 4;
      this.aZk += var2;
      this.aZl += var3;
      this.aZm++;
   }

   public byte avf() {
      if (this.aYX == 0) {
         return -16;
      } else {
         int var1 = this.aYW / this.aYX;
         int var2 = this.aYV / this.aYX;
         return (byte)((var1 & 15) << 4 | var2 & 15);
      }
   }

   public byte avg() {
      if (this.aZa == 0) {
         return -16;
      } else {
         int var1 = this.aYZ / this.aZa;
         int var2 = this.aYY / this.aZa;
         return (byte)((var1 & 15) << 4 | var2 & 15);
      }
   }

   public byte avh() {
      if (this.aZd == 0) {
         return -16;
      } else {
         int var1 = this.aZc / this.aZd;
         int var2 = this.aZb / this.aZd;
         return (byte)((var1 & 15) << 4 | var2 & 15);
      }
   }

   public byte avi() {
      if (this.aZg == 0) {
         return -16;
      } else {
         int var1 = this.aZf / this.aZg;
         int var2 = this.aZe / this.aZg;
         return (byte)((var1 & 15) << 4 | var2 & 15);
      }
   }

   public byte avj() {
      if (this.aZj == 0) {
         return -16;
      } else {
         int var1 = this.aZi / this.aZj;
         int var2 = this.aZh / this.aZj;
         return (byte)((var1 & 15) << 4 | var2 & 15);
      }
   }

   public byte avk() {
      if (this.aZm == 0) {
         return -16;
      } else {
         int var1 = this.aZl / this.aZm;
         int var2 = this.aZk / this.aZm;
         return (byte)((var1 & 15) << 4 | var2 & 15);
      }
   }

   public void reset() {
      this.aYV = 0;
      this.aYW = 0;
      this.aYX = 0;
      this.aYY = 0;
      this.aYZ = 0;
      this.aZa = 0;
      this.aZb = 0;
      this.aZc = 0;
      this.aZd = 0;
      this.aZe = 0;
      this.aZf = 0;
      this.aZg = 0;
      this.aZh = 0;
      this.aZi = 0;
      this.aZj = 0;
      this.aZk = 0;
      this.aZl = 0;
      this.aZm = 0;
   }
}
