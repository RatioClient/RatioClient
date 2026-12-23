package net.badlion.a;
import mc.*;

import java.util.HashSet;
import java.util.Set;

public class aLv {
   public static final aMo<aLv> cNx = new aLw();
   private final Set<WJ> cNy = new HashSet<>();

   public boolean B(WJ var1) {
      return this.cNy.contains(var1);
   }

   public boolean isEmpty() {
      return this.cNy.isEmpty();
   }

   public Set<WJ> getEntries() {
      return this.cNy;
   }
}
