package net.badlion.clientcommon.util;
import mc.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.BasicFileAttributes;
import java.text.DecimalFormat;
import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ay {
   private static final Logger LOGGER = LogManager.getLogger(ay.class);
   private static final DecimalFormat bJk = new DecimalFormat("#,##0.#");
   private static final String[] cFi = new String[]{"B", "KB", "MB", "GB", "TB"};

   public static long mu(String var0) {
      File var1 = new File(db.minecraft.UE(), "saves");
      if (var1.exists()) {
         File var2 = new File(var1, var0 + "/level.dat");
         if (var2.exists()) {
            try {
               BasicFileAttributes var3 = Files.readAttributes(var2.toPath(), BasicFileAttributes.class);
               return var3.creationTime().toMillis();
            } catch (IOException var4) {
               LOGGER.error("Failed to read save file creation time!");
               LOGGER.catching(var4);
            }
         }
      }

      return 0L;
   }

   public static String aF(long var0) {
      int var2 = (int)(Math.log10(var0) / 3.0);
      double var3 = 1 << var2 * 10;
      return var2 <= cFi.length && var2 >= 0 ? bJk.format(var0 / var3) + " " + cFi[var2] : null;
   }
}
