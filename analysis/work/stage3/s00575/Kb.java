package net.badlion.a;
import mc.*;

public enum Kb {
   SMALL(LC.cW("Small"), 0.5F),
   NORMAL(LC.cW("Normal"), 1.0F),
   LARGE(LC.cW("Large"), 1.5F),
   EXTRA_LARGE(LC.cW("Extra Large"), 2.0F);

   public static float DISPLAY_MULTIPLIER = 1.0F;
   private final String name;
   private final float scaleFactor;

   private Kb(String var3, float var4) {
      this.name = var3;
      this.scaleFactor = var4;
   }

   public String getName() {
      return LC.translate(this.name);
   }

   public float getScaleFactor() {
      return this.scaleFactor * DISPLAY_MULTIPLIER;
   }
}
