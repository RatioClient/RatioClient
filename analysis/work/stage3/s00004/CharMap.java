package com.mlomb.freetypejni;
import mc.*;


public class CharMap extends Utils.Pointer {
   public CharMap(long var1) {
      super(var1);
   }

   public static int getCharmapIndex(CharMap var0) {
      return FreeType.FT_Get_Charmap_Index(var0.getPointer());
   }
}
