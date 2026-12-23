package net.badlion.a;
import mc.*;

import java.util.Comparator;

final class vz implements Comparator<OJ> {
   public int a(OJ var1, OJ var2) {
      return -Long.compare(var1.getFile().lastModified(), var2.getFile().lastModified());
   }
}
