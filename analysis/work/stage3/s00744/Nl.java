package net.badlion.a;
import mc.*;

public class Nl {
   private float x;
   private float y;
   private float z;
   private float width;
   private float height;
   private boolean hJ = false;
   private boolean aAD;
   private PM aAE;
   private float aAF;
   private float aAG;
   private float aAH;
   private float aAI;
   private boolean aAJ;
   private final String key;
   private final WJ aAK;
   private final float[] aAL = new float[36];
   private float azG;
   private float azH;
   private float azI;
   private float azJ;
   private float azK;

   public Nl(WJ var1, String var2, boolean var3) {
      this.aAK = var1;
      this.key = var2;
      this.aAD = var3;
   }

   public float ch(int var1) {
      float var2 = this.aAE.getWidth() / this.aAH;
      return this.aAE.e(var1, this.aAF * var2);
   }

   public float ci(int var1) {
      float var2 = this.aAE.getHeight() / this.aAI;
      return this.aAE.f(var1, this.aAG * var2);
   }

   public float cj(int var1) {
      float var2 = this.aAE.getWidth() / this.aAH;
      return this.aAE.g(var1, (this.aAH - this.width - this.aAF) * var2);
   }

   public float ck(int var1) {
      float var2 = this.aAE.getHeight() / this.aAI;
      return this.aAE.h(var1, (this.aAI - this.height - this.aAG) * var2);
   }

   public String getKey() {
      return this.key;
   }

   public WJ Qo() {
      return this.aAK;
   }

   public boolean a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, boolean var10) {
      boolean var11 = this.PD();
      if (var1 != this.x) {
         this.x = var1;
         var11 = true;
      }

      if (var2 != this.y) {
         this.y = var2;
         var11 = true;
      }

      if (var3 != this.z) {
         this.z = var3;
         var11 = true;
      }

      if (var4 != this.width) {
         this.width = var4;
         var11 = true;
      }

      if (var5 != this.height) {
         this.height = var5;
         var11 = true;
      }

      if (var6 != this.aAF) {
         this.aAF = var6;
         var11 = true;
      }

      if (var7 != this.aAG) {
         this.aAG = var7;
         var11 = true;
      }

      if (var8 != this.aAH) {
         this.aAH = var8;
         var11 = true;
      }

      if (var9 != this.aAI) {
         this.aAI = var9;
         var11 = true;
      }

      if (var10 != this.aAJ) {
         this.aAJ = var10;
         var11 = true;
      }

      return var11;
   }

   private boolean PD() {
      net.badlion.clientcommon.util.aF.a var1 = net.badlion.clientcommon.util.aF.cFW.bzy();
      if (var1 == null) {
         return false;
      } else {
         float var2 = var1.bBy().m00();
         float var3 = var1.bBy().m11();
         float var4 = var1.bBy().m30();
         float var5 = var1.bBy().m31();
         float var6 = var1.bBy().m32();
         boolean var7 = false;
         if (this.azG != var2) {
            this.azG = var2;
            var7 = true;
         }

         if (this.azH != var3) {
            this.azH = var3;
            var7 = true;
         }

         if (this.azI != var4) {
            this.azI = var4;
            var7 = true;
         }

         if (this.azJ != var5) {
            this.azJ = var5;
            var7 = true;
         }

         if (this.azK != var6) {
            this.azK = var6;
            var7 = true;
         }

         return var7;
      }
   }

   public void aB(int var1, int var2) {
      this.a(0, this.x, this.y + this.height, this.z, this.ch(var1), this.ck(var2), 1.0F, 1.0F, 1.0F, 1.0F);
      this.a(1, this.x + this.width, this.y + this.height, this.z, this.cj(var1), this.ck(var2), 1.0F, 1.0F, 1.0F, 1.0F);
      this.a(2, this.x + this.width, this.y, this.z, this.cj(var1), this.ci(var2), 1.0F, 1.0F, 1.0F, 1.0F);
      this.a(3, this.x, this.y, this.z, this.ch(var1), this.ci(var2), 1.0F, 1.0F, 1.0F, 1.0F);
   }

   private void a(int var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10) {
      var1 *= 9;
      this.aAL[var1++] = this.azI + var2 * this.azG;
      this.aAL[var1++] = this.azJ + var3 * this.azH;
      this.aAL[var1++] = this.azK + var4;
      this.aAL[var1++] = var5;
      this.aAL[var1++] = var6;
      this.aAL[var1++] = var7;
      this.aAL[var1++] = var8;
      this.aAL[var1++] = var9;
      this.aAL[var1] = var10;
   }

   public void a(PM var1) {
      this.aAE = var1;
   }

   public boolean eG() {
      return this.hJ;
   }

   public void dm(boolean var1) {
      this.hJ = var1;
   }

   public float[] Qp() {
      return this.aAL;
   }

   public PM Qq() {
      return this.aAE;
   }
}
