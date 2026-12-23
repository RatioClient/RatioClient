package net.badlion.a;
import mc.*;

public enum ok {
   HIGHEST_BID(LC.cW("Highest Bid")),
   LOWEST_BID(LC.cW("Lowest Bid")),
   ENDING_SOON(LC.cW("Ending Soon"));

   private final String name;

   private ok(String var3) {
      this.name = var3;
   }

   public String getName() {
      return LC.translate(this.name);
   }
}
