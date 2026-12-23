package net.badlion.a;
import mc.*;

public enum alE {
   FAILED,
   ADJACENT,
   OPENED,
   CLEARED,
   COMPLETED;

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public WY asColor() {
      switch (this) {
         case FAILED:
            return WY.RED;
         case CLEARED:
            return WY.WHITE;
         case COMPLETED:
            return WY.GREEN;
         default:
            return WY.DARK_GRAY;
      }
   }
}
