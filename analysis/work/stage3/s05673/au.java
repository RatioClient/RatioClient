package net.badlion.clientcommon.util;
import mc.*;

public enum au {
   TOP("top"),
   BOTTOM("bottom"),
   DOUBLE("double");

   private final String name;

   private au(String var3) {
      this.name = var3;
   }

   @Override
   public String toString() {
      return this.name;
   }

   public String getName() {
      return this.name;
   }
}
