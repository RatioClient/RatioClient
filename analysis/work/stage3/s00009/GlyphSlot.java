package com.mlomb.freetypejni;
import mc.*;


public class GlyphSlot extends Utils.Pointer {
   public GlyphSlot(long var1) {
      super(var1);
   }

   public Bitmap getBitmap() {
      long var1 = FreeType.FT_GlyphSlot_Get_bitmap(this.pointer);
      return var1 <= 0L ? null : new Bitmap(var1);
   }

   public long getLinearHoriAdvance() {
      return FreeType.FT_GlyphSlot_Get_linearHoriAdvance(this.pointer);
   }

   public long getLinearVertAdvance() {
      return FreeType.FT_GlyphSlot_Get_linearVertAdvance(this.pointer);
   }

   public GlyphSlot.Advance getAdvance() {
      return FreeType.FT_GlyphSlot_Get_advance(this.pointer);
   }

   public int getFormat() {
      return FreeType.FT_GlyphSlot_Get_format(this.pointer);
   }

   public int getBitmapLeft() {
      return FreeType.FT_GlyphSlot_Get_bitmap_left(this.pointer);
   }

   public int getBitmapTop() {
      return FreeType.FT_GlyphSlot_Get_bitmap_top(this.pointer);
   }

   public GlyphMetrics getMetrics() {
      long var1 = FreeType.FT_GlyphSlot_Get_metrics(this.pointer);
      return var1 <= 0L ? null : new GlyphMetrics(var1);
   }

   public boolean renderGlyph(FreeTypeConstants.FT_Render_Mode var1) {
      return FreeType.FT_Render_Glyph(this.pointer, var1.ordinal());
   }

   public static class Advance {
      private final int x;
      private final int y;

      public Advance(int var1, int var2) {
         this.x = var1;
         this.y = var2;
      }

      public int getX() {
         return this.x;
      }

      public int getY() {
         return this.y;
      }

      @Override
      public String toString() {
         return "(" + this.x + "," + this.y + ")";
      }
   }
}
