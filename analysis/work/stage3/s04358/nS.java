package net.badlion.a;
import mc.*;

import com.google.common.base.Predicate;

final class nS implements Predicate<aoH> {
   public boolean a(aoH var1) {
      String var2 = var1.getInternalName();
      return var2.endsWith("_MINIBOSS") || var2.endsWith("_SC") || var2.endsWith("_MONSTER") || var2.endsWith("_BOSS") || var2.endsWith("_ANIMAL");
   }
}
