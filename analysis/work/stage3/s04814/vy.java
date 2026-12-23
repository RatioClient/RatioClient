package net.badlion.a;
import mc.*;

import java.util.Comparator;

final class vy implements Comparator<WK> {
   public int a(WK var1, WK var2) {
      return db.getInstance().fu().M(var1.aix()) ? -1 : (db.getInstance().fu().M(var2.aix()) ? 1 : 0);
   }
}
