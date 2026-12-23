package net.badlion.a;
import mc.*;

public class aQp {
   public static final jy[] cXf;

   private aQp() {
   }

   static {
      zd[] var0 = zd.values();
      cXf = new jy[var0.length];

      for (zd var4 : var0) {
         String var5 = var4.l();
         if (var5.equals("silver")) {
            var5 = "light_gray";
         }

         jy var6 = new jy("textures/entity/bed/" + var5 + ".png");
         cXf[var4.a()] = var6;
      }
   }
}
