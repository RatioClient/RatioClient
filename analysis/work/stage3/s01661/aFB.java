package net.badlion.a;
import mc.*;

public class aFB {
   private final int aaS;
   private final int width;
   private final int height;
   private float saturation;
   private volatile boolean Sb;
   private volatile boolean cyE;

   aFB(int var1, int var2, int var3) {
      this.aaS = var1;
      this.width = var2;
      this.height = var3;
      this.saturation = -1.0F;
   }

   public void av(float var1) {
      this.saturation = var1;
   }

   public float Cv() {
      return this.saturation;
   }

   public int Da() {
      return this.aaS;
   }

   public int getWidth() {
      return this.width;
   }

   public int getHeight() {
      return this.height;
   }

   public boolean ei() {
      return this.Sb;
   }

   public boolean isComplete() {
      return this.cyE;
   }

   public void bwg() {
      this.Sb = true;
   }

   public void complete() {
      this.Sb = false;
      this.cyE = true;
   }
}
