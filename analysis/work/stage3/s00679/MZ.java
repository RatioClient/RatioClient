package net.badlion.a;
import mc.*;

public class MZ {
   private final int width;
   private final int height;
   private final int aAa;
   private final int aAb;
   private final int aAc;
   private final int aAd;
   private final float advance;
   private final boolean aAe;
   private byte[] aAf;

   public MZ(byte[] var1, int var2, int var3, int var4, int var5, int var6, int var7, float var8, boolean var9) {
      this.aAf = var1;
      this.width = var2;
      this.height = var3;
      this.aAa = var4;
      this.aAb = var5;
      this.aAc = var6;
      this.aAd = var7;
      this.advance = var8;
      this.aAe = var9;
   }

   public byte[] PS() {
      return this.aAf;
   }

   public void PT() {
      this.aAf = null;
   }

   public int getWidth() {
      return this.width;
   }

   public int getHeight() {
      return this.height;
   }

   public int PU() {
      return this.aAa;
   }

   public int PV() {
      return this.aAb;
   }

   public int PW() {
      return this.aAc;
   }

   public int PX() {
      return this.aAd;
   }

   public float getAdvance() {
      return this.advance;
   }

   public boolean PY() {
      return this.aAe;
   }
}
