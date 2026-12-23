package net.badlion.a;
import mc.*;

import java.util.regex.Pattern;

@aBN
public class adi extends adk {
   private final adn statsType;

   public adi(Pattern var1, String var2, adn var3) {
      super(var1, var2);
      this.statsType = var3;
   }

   public void c(adF var1) {
      this.statsType.getConsumer().accept(var1, this);
   }
}
