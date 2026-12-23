package net.badlion.a;
import mc.*;

import java.util.Arrays;

public class aMN implements aJV {
   private final aMW cRu;

   public aMN(aMW var1) {
      this.cRu = var1;
   }

   @Override
   public Object mJ(String var1) {
      try {
         String var2 = this.cRu.cRZ.get(var1);
         return var2 == null ? 0.0F : Float.parseFloat(var2);
      } catch (Exception var3) {
         throw new aJU("Cannot resolve '" + var1 + "', " + var3.getMessage());
      }
   }

   @Override
   public Object r(String var1, Object[] var2) {
      if ("defined".equals(var1)) {
         return this.cRu.cRZ.containsKey(var2[0]);
      } else {
         throw new aJU("Unable to resolve function '" + var1 + "'" + (var2 == null ? "" : " " + Arrays.toString(var2)));
      }
   }
}
