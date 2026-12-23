package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

class QI implements Um<Float> {
   QI(Qw var1, String var2, String var3) {
      this.aHM = var1;
      this.aHS = var2;
      this.aHT = var3;
   }

   public String b(@Nullable Float var1) {
      String var2 = "" + var1.intValue();
      if (var1 == 0.0F) {
         var2 = this.aHS;
      }

      return this.aHT + ": " + var2;
   }
}
