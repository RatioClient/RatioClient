package net.badlion.a;
import mc.*;

public enum dS {
   NONE(LC.cW("None")),
   BOTTOM_RIGHT(LC.cW("Bottom Right")),
   BOTTOM_LEFT(LC.cW("Bottom Left")),
   TOP_RIGHT(LC.cW("Top Right")),
   TOP_LEFT(LC.cW("Top Left"));

   @aBP
   private final String message;

   private dS(String var3) {
      this.message = var3;
   }

   @Override
   public String toString() {
      return LC.translate(this.message);
   }
}
