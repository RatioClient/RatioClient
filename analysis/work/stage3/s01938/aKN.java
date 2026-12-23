package net.badlion.a;
import mc.*;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aKN {
   private static final Logger LOGGER = LogManager.getLogger(aKN.class);
   private static VC cLz = null;
   private static volatile boolean active = false;

   public static void update(boolean var0) {
      active = var0;
   }

   public static boolean isActive() {
      return active;
   }

   public static VC a(VC var0) {
      cLz = var0;
      return cLz;
   }

   public static VC bEJ() {
      return cLz == null ? null : cLz;
   }

   public static boolean f(XX var0, Xk var1) {
      return j(var0) && M(var1);
   }

   private static boolean M(Xk var0) {
      UP var1 = db.minecraft.UP();
      if (var1 == null) {
         return false;
      } else {
         Yc var2 = var1.kA();
         if (var2 == null) {
            return false;
         } else {
            boolean var3;
            try {
               var3 = var2.k(var0.a(Xe.NORTH, 1)).alW().alt()
                  || var2.k(var0.a(Xe.SOUTH, 1)).alW().alt()
                  || var2.k(var0.a(Xe.WEST, 1)).alW().alt()
                  || var2.k(var0.a(Xe.EAST, 1)).alW().alt();
            } catch (Throwable var6) {
               LOGGER.error(var0.toString(), var6);
               return false;
            }

            if (var3) {
               XX var4 = var2.k(var0.a(Xe.DOWN, 1));
               if (var4.amn()) {
                  return true;
               }

               XW var5 = var4.alW();
               if (var5.akR()) {
                  return var4.alY() == net.badlion.clientcommon.util.au.TOP;
               }

               if (var5.akX()) {
                  return var4.alX() == net.badlion.clientcommon.util.au.TOP;
               }
            }

            return false;
         }
      }
   }

   private static boolean j(XX var0) {
      XW var1 = var0.alW();
      if (var1.alu()) {
         return false;
      } else if (var1.alv()) {
         return true;
      } else if (var1.alc() || var1.aku() || var1.alw() || var1.alx() || var1.aly() || var1.alg()) {
         return true;
      } else if (var1.akR()) {
         return var0.alY() == net.badlion.clientcommon.util.au.TOP;
      } else if (var1.akX()) {
         return var0.alX() == net.badlion.clientcommon.util.au.TOP;
      } else if (var1.isButton()) {
         return var0.alZ() != net.badlion.clientcommon.util.at.FLOOR;
      } else {
         return !var1.alz() && !var1.aar() && !var1.akA() && !var1.alk() && !var1.alA() ? var1.alB() : true;
      }
   }
}
