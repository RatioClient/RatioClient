package net.badlion.clientcommon.util;
import mc.*;

import java.util.Arrays;
import org.apache.commons.lang3.mutable.MutableInt;

public class bU {
   private MutableInt[] cIM;

   public bU(int var1) {
      this.cIM = new MutableInt[var1];
   }

   public MutableInt iC(int var1) {
      if (var1 >= this.cIM.length) {
         this.cIM = Arrays.copyOf(this.cIM, var1 + 1);
      }

      MutableInt var2 = this.cIM[var1];
      if (var2 == null) {
         this.cIM[var1] = var2 = new MutableInt(-1);
      }

      return var2;
   }
}
