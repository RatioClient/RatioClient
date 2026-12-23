package net.badlion.a;
import mc.*;

public enum alp {
   NONE,
   SINGLE_COLOR,
   CLASS_COLORS;

   @Override
   public String toString() {
      return asA.kg(this.name());
   }
}
