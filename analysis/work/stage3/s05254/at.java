package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.util.Comparator;
import java.util.Map.Entry;

class at implements Comparator<Entry<Integer, Integer>> {
   at(as var1) {
      this.bLv = var1;
   }

   public int compare(Entry<Integer, Integer> var1, Entry<Integer, Integer> var2) {
      if ((Integer)var1.getValue() > (Integer)var2.getValue()) {
         return 1;
      } else {
         return var1.getValue() < var2.getValue() ? -1 : 0;
      }
   }
}
