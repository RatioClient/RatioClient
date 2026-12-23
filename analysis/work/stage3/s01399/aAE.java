package net.badlion.a;
import mc.*;

import com.google.common.collect.ImmutableList;
import java.util.Collection;

public enum aAE {
   SOLID,
   TRANSPARENT;

   private static final Collection<aAE> TYPES = ImmutableList.copyOf(values());

   public static Collection<aAE> types() {
      return TYPES;
   }
}
