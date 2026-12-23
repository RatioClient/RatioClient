package com.mlomb.freetypejni;
import mc.*;

public class SizeMetrics extends Utils.Pointer {
   public SizeMetrics(long var1) {
      super(var1);
   }

   public int getAscender() {
      return FreeType.FT_Size_Metrics_Get_ascender(this.pointer);
   }

   public int getDescender() {
      return FreeType.FT_Size_Metrics_Get_descender(this.pointer);
   }

   public int getHeight() {
      return FreeType.FT_Size_Metrics_Get_height(this.pointer);
   }

   public int getMaxAdvance() {
      return FreeType.FT_Size_Metrics_Get_max_advance(this.pointer);
   }

   public int getXppem() {
      return FreeType.FT_Size_Metrics_Get_x_ppem(this.pointer);
   }

   public int getYppem() {
      return FreeType.FT_Size_Metrics_Get_y_ppem(this.pointer);
   }

   public int getXScale() {
      return FreeType.FT_Size_Metrics_Get_x_scale(this.pointer);
   }

   public int getYScale() {
      return FreeType.FT_Size_Metrics_Get_y_scale(this.pointer);
   }
}
