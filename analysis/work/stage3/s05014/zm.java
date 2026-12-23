package net.badlion.a;
import mc.*;

public class zm implements zi {
   private final float x;
   private final float y;
   private final float width;
   private final float height;
   private final float VJ;

   public zm(float var1, float var2, float var3, float var4, float var5) {
      this.x = var1;
      this.y = var2;
      this.width = var3;
      this.height = var4;
      this.VJ = var5;
   }

   @Override
   public float getX() {
      return this.x;
   }

   @Override
   public float getY() {
      return this.y;
   }

   @Override
   public float getWidth() {
      return this.width;
   }

   @Override
   public float getHeight() {
      return this.height;
   }

   @Override
   public float AG() {
      return this.VJ;
   }
}
