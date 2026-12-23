package net.badlion.a;
import mc.*;

public enum l {
   TOP_LEFT(0, 0),
   TOP_CENTER(1, 0),
   TOP_RIGHT(2, 0),
   MIDDLE_LEFT(0, 1),
   MIDDLE_CENTER(1, 1),
   MIDDLE_RIGHT(2, 1),
   BOTTOM_LEFT(0, 2),
   BOTTOM_CENTER(1, 2),
   BOTTOM_RIGHT(2, 2);

   public static int DIMENSIONS = 3;
   private final int xMultiplier;
   private final int yMultiplier;
   private int width;
   private int height;
   private int quadrantX;
   private int quadrantY;

   private l(int var3, int var4) {
      this.xMultiplier = var3;
      this.yMultiplier = var4;
   }

   public void handleResize(int var1, int var2) {
      this.width = var1;
      this.height = var2;
      this.quadrantX = this.xMultiplier * var1;
      this.quadrantY = this.yMultiplier * var2;
   }

   public int getWidth() {
      return this.width;
   }

   public int getHeight() {
      return this.height;
   }

   public int getQuadrantX() {
      return this.quadrantX;
   }

   public int getQuadrantY() {
      return this.quadrantY;
   }

   public int getXMultiplier() {
      return this.xMultiplier;
   }

   public int getYMultiplier() {
      return this.yMultiplier;
   }

   public float getRelativeX(double var1, double var3) {
      double var5 = var1 - this.getQuadrantX();
      var5 += this.getXMultiplier() * var3 / 2.0;
      return (float)Math.floor(var5) / this.getWidth();
   }

   public float getRelativeY(double var1, double var3) {
      double var5 = var1 - this.getQuadrantY();
      var5 += this.getYMultiplier() * var3 / 2.0;
      return (float)Math.floor(var5) / this.getHeight();
   }

   public static l fromDisplay(double var0, double var2) {
      for (l var7 : values()) {
         float var8 = var7.getQuadrantX();
         float var9 = var7.getQuadrantY();
         float var10 = var7.getQuadrantX() + var7.getWidth();
         float var11 = var7.getQuadrantY() + var7.getHeight();
         if (var0 >= var8 && var0 <= var10 && var2 >= var9 && var2 <= var11) {
            return var7;
         }
      }

      return MIDDLE_CENTER;
   }

   public boolean isLeftSide() {
      return this == TOP_LEFT || this == MIDDLE_LEFT || this == BOTTOM_LEFT;
   }

   public boolean isCenter() {
      return this == TOP_CENTER || this == MIDDLE_CENTER || this == BOTTOM_CENTER;
   }

   public boolean isMiddle() {
      return this == MIDDLE_LEFT || this == MIDDLE_CENTER || this == MIDDLE_RIGHT;
   }

   public boolean isRightSide() {
      return this == TOP_RIGHT || this == MIDDLE_RIGHT || this == BOTTOM_RIGHT;
   }

   public boolean isTopSide() {
      return this == TOP_RIGHT || this == TOP_CENTER || this == TOP_LEFT;
   }

   public boolean isBottomSide() {
      return this == BOTTOM_RIGHT || this == BOTTOM_CENTER || this == BOTTOM_LEFT;
   }
}
