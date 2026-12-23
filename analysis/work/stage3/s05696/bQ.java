package net.badlion.clientcommon.util;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import org.apache.commons.lang3.mutable.MutableInt;

public final class bQ {
   public static List<MutableInt> iB(int var0) {
      ArrayList var1 = new ArrayList(var0);

      for (int var2 = 0; var2 < var0; var2++) {
         var1.add(new MutableInt(-1));
      }

      return var1;
   }
}
