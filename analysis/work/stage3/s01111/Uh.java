package net.badlion.a;
import mc.*;

import com.google.common.base.Splitter;
import com.google.common.collect.Iterables;
import java.io.BufferedReader;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.IllegalFormatException;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class Uh {
   private static final Splitter aKN = Splitter.on('=').limit(2);
   private static final Pattern PATTERN = Pattern.compile("%(\\d+\\$)?[\\d\\.]*[df]");
   private static final Object[] aKO = new Object[0];
   private static final Logger LOGGER = LogManager.getLogger(Uh.class);
   private final List<String> aKP = new ArrayList<>();
   private final Map<String, String> aKQ = new HashMap<>();
   private String aKR = null;

   public Uh(List<String> var1) {
      for (String var3 : var1) {
         while (var3.endsWith("/")) {
            var3 = var3.substring(0, var3.length() - 1);
         }

         this.aKP.add(var3 + "/");
      }
   }

   public String translate(String var1, Object... var2) {
      if (var2 == null) {
         var2 = aKO;
      }

      if (db.minecraft.dH(var1) && !this.aKQ.containsKey(var1)) {
         return db.minecraft.d(var1, var2);
      } else {
         this.UA();
         String var3 = this.aKQ.get(var1);
         if (var3 == null) {
            return this == Ug.aKM ? var1 : Ug.aKM.translate(var1, var2);
         } else {
            try {
               return String.format(var3, var2);
            } catch (IllegalFormatException var5) {
               LOGGER.error("Format error: {} ({}) {}", var3, var1, Arrays.toString(var2));
               return var1;
            }
         }
      }
   }

   public String c(Object... var1) {
      return this.translate("options.generic_value", var1);
   }

   public String d(Object... var1) {
      return this.translate("options.percent_value", var1);
   }

   public synchronized void UA() {
      String var1 = db.minecraft.getGameSettings().getLanguage();
      if (this == Ug.aKM) {
         var1 = "en_us";
      }

      if (!var1.equals(this.aKR)) {
         this.aKQ.clear();
         this.aKR = var1;

         for (String var3 : this.aKP) {
            String var4 = var1.toLowerCase(Locale.ROOT) + ".lang";

            try {
               InputStream var5 = this.j(var3, var4);
               if (var5 == null) {
                  LOGGER.warn("Null resource {} {}", var3, var4);
               } else {
                  String var8;
                  try (BufferedReader var6 = net.badlion.clientcommon.util.x.j(var5)) {
                     while ((var8 = var6.readLine()) != null) {
                        var8 = var8.trim();
                        if (!var8.isEmpty() && var8.charAt(0) != '#') {
                           String[] var9 = (String[])Iterables.toArray(aKN.split(var8), String.class);
                           if (var9 != null && var9.length == 2) {
                              String var10 = var9[0];
                              String var11 = PATTERN.matcher(var9[1]).replaceAll("%$1s");
                              this.aKQ.put(var10, var11);
                           }
                        }
                     }
                  }
               }
            } catch (Exception var22) {
               LOGGER.throwing(var22);
               LOGGER.info("Failed to load language file for {} ({}) from domain {}", var1, var22.getMessage(), var3);
            }
         }
      }
   }

   protected abstract InputStream j(String var1, String var2);
}
