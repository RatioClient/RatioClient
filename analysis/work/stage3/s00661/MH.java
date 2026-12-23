package net.badlion.a;
import mc.*;

public enum MH {
   WINDOWS,
   MACOS,
   LINUX,
   UNKNOWN;

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static MH getCurrentOperatingSystem() {
      switch (XR.akk()) {
         case OSX:
            return MACOS;
         case WINDOWS:
            return WINDOWS;
         case LINUX:
            return LINUX;
         default:
            return UNKNOWN;
      }
   }
}
