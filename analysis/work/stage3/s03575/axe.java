package net.badlion.a;
import mc.*;

@aBN
public enum axe {
   ANY("Any%");

   private final String name;

   private axe(String var3) {
      this.name = var3;
   }

   @Override
   public String toString() {
      return this.name;
   }
}
