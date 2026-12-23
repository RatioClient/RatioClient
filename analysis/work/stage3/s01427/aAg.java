package net.badlion.a;
import mc.*;

import com.google.common.collect.Sets;
import java.util.EnumSet;
import java.util.Set;

public final class aAg {
   private final Set<? extends aAh> cpV;

   private aAg(Set<? extends aAh> var1) {
      this.cpV = var1;
   }

   public boolean a(aAh var1) {
      return this.cpV.contains(var1);
   }

   public static aAg a(aAh... var0) {
      return new aAg(Sets.newHashSet(var0));
   }

   public static aAg a(aAf... var0) {
      return new aAg(EnumSet.of(var0[0], var0));
   }
}
