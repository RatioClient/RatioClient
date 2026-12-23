package net.badlion.a;
import mc.*;

public class Wp {
   private final WJ resourceLocation;
   private final float x;
   private final float y;
   private final float width;
   private final float height;
   private final float aAH;
   private final float aAI;

   public Wp(WJ var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.resourceLocation = var1;
      this.x = var2;
      this.y = var3;
      this.width = var4;
      this.height = var5;
      this.aAH = var6;
      this.aAI = var7;
   }

   public WJ afC() {
      return this.resourceLocation;
   }

   public float x() {
      return this.x;
   }

   public float y() {
      return this.y;
   }

   public float afD() {
      return this.width;
   }

   public float afE() {
      return this.height;
   }

   public float afF() {
      return this.aAH;
   }

   public float afG() {
      return this.aAI;
   }
}
