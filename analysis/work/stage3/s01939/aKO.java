package net.badlion.a;
import mc.*;

public enum aKO {
   ANY("any"),
   MAIN_HAND("main"),
   OFF_HAND("off");

   private final String key;

   private aKO(String var3) {
      this.key = var3;
   }

   @Override
   public String toString() {
      return this.key;
   }
}
