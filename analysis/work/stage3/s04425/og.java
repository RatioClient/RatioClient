package net.badlion.a;
import mc.*;

public enum og {
   SHOW_ALL(LC.cW("Show All")),
   BIN_ONLY(LC.cW("BIN Only")),
   AUCTION_ONLY(LC.cW("Auction Only"));

   private final String name;

   private og(String var3) {
      this.name = var3;
   }

   public String getName() {
      return LC.translate(this.name);
   }
}
