package net.badlion.a;
import mc.*;

public enum alt {
   OFF,
   ICONS,
   SELF_ICON,
   HEADS;

   @Override
   public String toString() {
      return asA.kg(this.name());
   }
}
