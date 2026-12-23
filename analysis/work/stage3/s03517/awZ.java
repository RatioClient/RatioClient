package net.badlion.a;
import mc.*;

import java.util.Locale;

public class awZ extends Exception {
   public awZ(String var1) {
      super(String.format(Locale.ROOT, "Unsupported format: %s", var1));
   }
}
