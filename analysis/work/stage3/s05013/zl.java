package net.badlion.a;
import mc.*;

public class zl implements zi {
   private final zu<?> VI;
   private final float radius;
   private final float VJ;

   public zl(zu<?> var1) {
      this(var1, 0.0F);
   }

   public zl(zu<?> var1, float var2) {
      this(var1, var2, 0.0F);
   }

   public zl(zu<?> var1, float var2, float var3) {
      this.VI = var1;
      this.radius = var2;
      this.VJ = var3;
   }

   @Override
   public float getX() {
      return this.VI.getX() - this.radius;
   }

   @Override
   public float getY() {
      return this.VI.getY() - this.radius;
   }

   @Override
   public float getWidth() {
      return this.VI.getWidth() + this.radius * 2.0F;
   }

   @Override
   public float getHeight() {
      return this.VI.getHeight() + this.radius * 2.0F;
   }

   @Override
   public float AG() {
      return this.VJ;
   }
}
