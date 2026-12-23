package net.badlion.a;
import mc.*;

import java.io.File;
import java.io.FileInputStream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class awY {
   private static final Logger LOGGER = LogManager.getLogger(awY.class);
   public static final Vg cls = db.minecraft.UW().b(db.getInstance().fr().ordinal() > aBS.v1_12.ordinal() ? UX.GRASS_BLOCK : UX.GRASS);

   public static VN t(File var0) {
      try {
         return db.minecraft.Vp().f(new FileInputStream(var0));
      } catch (Exception var2) {
         LOGGER.warn("Failed compressed read, trying normal read...", var2);
         return db.minecraft.Vp().l(var0);
      }
   }

   public static Vg kV(String var0) {
      WJ var1 = null;
      int var2 = 0;
      String[] var3 = var0.split(",");
      if (var3.length >= 1) {
         var1 = db.jd.dY(var3[0]);
         if (var3.length >= 2) {
            try {
               var2 = Integer.parseInt(var3[1]);
            } catch (NumberFormatException var6) {
            }
         }
      }

      if (var1 == null) {
         return cls;
      } else {
         Vg var4 = db.minecraft.UW().a(db.minecraft.UW().m(var1), 1, var2);
         if (!var4.isEmpty()) {
            return var4;
         } else {
            Vg var5 = db.minecraft.UW().a(db.minecraft.UW().n(var1), 1, var2);
            return !var5.isEmpty() ? var5 : cls;
         }
      }
   }

   public static Vg w(VN var0) {
      Vg var1 = cls.aaL();
      if (var0 != null && var0.ej("Icon")) {
         var1.c(var0.en("Icon"));
         if (var1.isEmpty()) {
            var1 = cls;
         }
      }

      return var1;
   }

   public static Vg u(File var0) {
      try {
         return w(t(var0));
      } catch (Exception var2) {
         LOGGER.error("Failed to read schematic icon!", var2);
         return cls;
      }
   }
}
