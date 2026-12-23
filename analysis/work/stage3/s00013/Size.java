package com.mlomb.freetypejni;
import mc.*;

public class Size extends Utils.Pointer {
   public Size(long var1) {
      super(var1);
   }

   public SizeMetrics getMetrics() {
      long var1 = FreeType.FT_Size_Get_metrics(this.pointer);
      return var1 <= 0L ? null : new SizeMetrics(var1);
   }
}
