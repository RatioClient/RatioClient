package net.badlion.a;
import mc.*;

public enum alq {
   NEVER,
   LEAP_HELD,
   ALWAYS;

   @Override
   public String toString() {
      return asA.kg(this.name());
   }
}
