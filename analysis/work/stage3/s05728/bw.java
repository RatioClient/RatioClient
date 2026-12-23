package net.badlion.clientcommon.util;
import mc.*;

import java.util.TreeMap;

final class bw extends TreeMap<Long, String> {
   bw() {
      this.put(1000L, "k");
      this.put(1000000L, "M");
      this.put(1000000000L, "B");
      this.put(1000000000000L, "T");
      this.put(1000000000000000L, "Q");
   }
}
