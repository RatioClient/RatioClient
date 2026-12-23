package net.badlion.a;
import mc.*;

import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class awW {
   private static final Logger LOGGER = LogManager.getLogger(awW.class);
   public static final Map<String, awW> clq = new LinkedHashMap<>();
   public static String clr;

   public abstract awF v(VN var1);

   public abstract boolean a(VN var1, awF var2);

   public abstract String getName();

   public abstract String getExtension();

   public static awF s(File var0) {
      try {
         VN var1 = awY.t(var0);
         awW var2;
         if (var1.ej("Materials")) {
            String var3 = var1.getString("Materials");
            var2 = clq.get(var3);
            if (var2 == null) {
               throw new awZ(var3);
            }
         } else {
            var2 = clq.get("Structure");
         }

         return var2.v(var1);
      } catch (Exception var4) {
         LOGGER.error("Failed to read schematic!", var4);
         return null;
      }
   }

   public static awF c(File var0, String var1) {
      return s(new File(var0, var1));
   }

   public static boolean a(File var0, String var1, awF var2) {
      try {
         if (var1 == null) {
            var1 = clr;
         }

         if (!clq.containsKey(var1)) {
            throw new awZ(var1);
         } else {
            VN var3 = db.minecraft.Vp().adw();
            clq.get(var1).a(var3, var2);
            File var4 = var0.getParentFile();
            if (var4 != null) {
               var4.mkdirs();
            }

            try (DataOutputStream var5 = new DataOutputStream(new GZIPOutputStream(new FileOutputStream(var0)))) {
               var3.a("Schematic", var5);
            }

            return true;
         }
      } catch (Exception var18) {
         LOGGER.error("Failed to write schematic!", var18);
         return false;
      }
   }

   public static boolean a(File var0, String var1, String var2, awF var3) {
      return a(new File(var0, var1), var2, var3);
   }

   public static void a(File var0, String var1, awF var2, UP var3) {
      boolean var4 = a(var0, var1, var2);
      String var5 = (var4 ? LC.b("Successfully saved") + " " : LC.b("There was a problem saving the schematic") + " ") + var0.getName() + ".";
      var3.f(net.badlion.clientcommon.util.ab.mp(var5));
   }

   public static String kU(String var0) {
      if (!clq.containsKey(var0)) {
         LOGGER.warn("No format with id {}; returning invalid for name", var0, new awZ(var0).fillInStackTrace());
         return "Invalid";
      } else {
         return clq.get(var0).getName();
      }
   }

   public static String getExtension(String var0) {
      if (var0 == null) {
         var0 = clr;
      }

      if (!clq.containsKey(var0)) {
         LOGGER.warn("No format with id {}; returning default extension", var0, new awZ(var0).fillInStackTrace());
         var0 = clr;
      }

      return clq.get(var0).getExtension();
   }

   static {
      clq.put("Alpha", new awV());
      if (db.getInstance().fr().ordinal() >= aBS.v1_12.ordinal()) {
         clq.put("Structure", new awX());
      }

      clr = "Alpha";
   }
}
