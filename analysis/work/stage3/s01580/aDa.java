package net.badlion.a;
import mc.*;

public enum aDa {
   GAMIFICATION(0),
   PREMIUM(1),
   PREMIUM_PLUS(2),
   COSMETIC_ROTATION(3),
   STORE(4),
   STORE_ADMIN(5),
   STAFF(6),
   UNRECOGNIZED(-1);

   private final int value;

   private aDa(int var3) {
      this.value = var3;
   }
}
