package net.badlion.a;
import mc.*;

public enum axF {
   TITLE(LC.cW("This is the title"), 960, 410, 600, 75, 4.0F),
   SUBTITLE(LC.cW("This is the subtitle"), 960, 630, 372, 40, 2.0F),
   TITLE_TRAP(LC.cW("TRAP TRIGGERED"), 960, 410, 640, 75, 4.0F),
   SUBTITLE_TRAP(LC.cW("Your trap has been set off"), 960, 630, 580, 40, 2.0F);

   private final String previewText;
   private final int x;
   private final int y;
   private final int width;
   private final int height;
   private final float scale;

   private axF(String var3, int var4, int var5, int var6, int var7, float var8) {
      this.previewText = var3;
      this.x = var4;
      this.y = var5;
      this.width = var6;
      this.height = var7;
      this.scale = var8;
   }

   public int getX() {
      return this.x;
   }

   public int getY() {
      return this.y;
   }

   public int getWidth() {
      return this.width;
   }

   public int getHeight() {
      return this.height;
   }

   public float getScale() {
      return this.scale;
   }

   public String getPreviewText() {
      return LC.translate(this.previewText);
   }
}
