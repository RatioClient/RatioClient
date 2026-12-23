package net.badlion.a;
import mc.*;

import java.util.Locale;

public class aBp extends Exception {
   public aBp(String var1) {
      super(String.format(Locale.ROOT, "Could not retrieve image access: %s", var1));
   }
}
