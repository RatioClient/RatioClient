package net.badlion.a;
import mc.*;

public enum als {
   NONE,
   SIMPLIFIED,
   LEGAL_MAP;

   @Override
   public String toString() {
      return asA.kg(this.name());
   }
}
