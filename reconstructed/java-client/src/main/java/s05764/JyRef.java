package net.badlion.clientcommon.util;

import mc.jy;

public final class JyRef {
   private JyRef() {
   }

   public static jy of(String var0, String var1) {
      return new jy(var0, var1);
   }

   public static jy mipmaps(String var0, jy var1, int var2) {
      return new jy(var1.b(), var0 + "/mipmaps/" + var1.a() + '.' + var2 + ".png");
   }
}
