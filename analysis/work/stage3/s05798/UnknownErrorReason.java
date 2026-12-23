package net.hypixel.modapi.error;
import mc.*;

public class UnknownErrorReason implements ErrorReason {
   private final int id;

   UnknownErrorReason(int var1) {
      this.id = var1;
   }

   @Override
   public int getId() {
      return this.id;
   }

   @Override
   public String toString() {
      return "UnknownErrorReason{id=" + this.id + '}';
   }
}
