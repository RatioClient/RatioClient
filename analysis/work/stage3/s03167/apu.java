package net.badlion.a;
import mc.*;

public enum apu {
   UNKNOWN(LC.cW("Haven't Visited")),
   NOT_UNLOCKED(LC.cW("Not Unlocked")),
   IN_COMBAT(LC.cW("In Combat...")),
   UNLOCKED(null);

   private String message;

   private apu(String var3) {
      this.message = var3;
   }

   public String getMessage() {
      return LC.translate(this.message);
   }
}
