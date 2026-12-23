package net.badlion.clientcommon.util;
import mc.*;

public enum ca {
   AUTO("Auto", 0),
   SMALL("Small", 1),
   NORMAL("Normal", 2),
   LARGE("Large", 3);

   private final String niceName;
   private final int scaleFactor;

   private ca(String var3, int var4) {
      this.niceName = var3;
      this.scaleFactor = var4;
   }

   @Override
   public String toString() {
      return this.niceName;
   }

   public int getScaleFactor() {
      return this.scaleFactor;
   }
}
