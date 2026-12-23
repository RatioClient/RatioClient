package net.badlion.a;
import mc.*;

public enum apk {
   TITLE,
   SUB_TITLE,
   TEXT,
   PLAYER;

   public static apk fromLine(String var0) {
      String var1 = WP.ey(var0);
      if (var1.startsWith(" ")) {
         return TEXT;
      } else {
         return aph.iB(var1) != null ? PLAYER : SUB_TITLE;
      }
   }
}
