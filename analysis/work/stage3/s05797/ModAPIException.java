package net.hypixel.modapi.error;
import mc.*;

import org.jetbrains.annotations.ApiStatus.Internal;

public class ModAPIException extends RuntimeException {
   private final String identifier;
   private final ErrorReason reason;

   @Internal
   public ModAPIException(String var1, ErrorReason var2) {
      super(String.format("Received error response '%s' from packet '%s'", var2, var1));
      this.identifier = var1;
      this.reason = var2;
   }

   public String getIdentifier() {
      return this.identifier;
   }

   public ErrorReason getReason() {
      return this.reason;
   }

   @Override
   public String toString() {
      return "ModAPIException{identifier='" + this.identifier + '\'' + ", reason=" + this.reason + "} " + super.toString();
   }
}
