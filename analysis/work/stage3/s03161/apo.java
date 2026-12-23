package net.badlion.a;
import mc.*;

public enum apo {
   ROUGH("Rough"),
   FLAWED("Flawed"),
   FINE("Fine"),
   FLAWLESS("Flawless"),
   PERFECT("Perfect");

   private final String name;

   private apo(String var3) {
      this.name = var3;
   }

   public String getName() {
      return this.name;
   }
}
