package net.badlion.a;
import mc.*;

import java.util.regex.Pattern;

public class afm {
   private final Pattern bbc;
   private final String originalName;
   private final Pattern bbd;
   private final String bbe;

   public afm(Pattern var1, String var2, Pattern var3, String var4) {
      this.bbc = var1;
      this.originalName = var2;
      this.bbd = var3;
      this.bbe = var4;
   }

   public Pattern axk() {
      return this.bbc;
   }

   public String axl() {
      return this.originalName;
   }

   public Pattern axm() {
      return this.bbd;
   }

   public String axn() {
      return this.bbe;
   }
}
