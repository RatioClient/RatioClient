package net.badlion.a;
import mc.*;

import java.util.Arrays;
import java.util.List;

@aBN
public class adR {
   private adQ version;
   private adR.a severity;
   private List<String> changelog;

   public adR(adQ var1, adR.a var2, String... var3) {
      this(var1, var2, Arrays.asList(var3));
   }

   public adR(adQ var1, adR.a var2, List<String> var3) {
      this.version = var1;
      this.severity = var2;
      this.changelog = var3;
   }

   public adQ auu() {
      return this.version;
   }

   public adR.a auv() {
      return this.severity;
   }

   public List<String> auw() {
      return this.changelog;
   }

   @aBN
   public static enum a {
      OPTIONAL,
      ADVISED,
      CRITICAL;

      public String toColoredString() {
         acv var1;
         switch (this) {
            case OPTIONAL:
            default:
               var1 = acv.GREEN;
               break;
            case ADVISED:
               var1 = acv.YELLOW;
               break;
            case CRITICAL:
               var1 = acv.RED;
         }

         return var1 + this.toString();
      }
   }
}
