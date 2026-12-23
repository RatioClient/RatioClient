package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.StringUtils;

public class aMX extends Exception {
   public aMX(aMW var1, String var2) {
      super(String.format("Error while preprocessing '%s' in pack '%s', line %s: %s", var1.cQd, var1.cRP.getName(), StringUtils.join(var1.cRW, " "), var2));
   }

   public aMX(aMW var1, Throwable var2, String var3) {
      super(
         String.format("Error while preprocessing '%s' in pack '%s', line %s: %s", var1.cQd, var1.cRP.getName(), StringUtils.join(var1.cRW, " "), var3), var2
      );
   }

   public aMX(aMW var1, Throwable var2) {
      super(String.format("Error while preprocessing '%s' in pack '%s', line %s", var1.cQd, var1.cRP.getName(), StringUtils.join(var1.cRW, " ")), var2);
   }
}
