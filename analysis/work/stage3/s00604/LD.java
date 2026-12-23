package net.badlion.a;
import mc.*;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.text.MessageFormat;
import java.util.HashSet;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.PropertyResourceBundle;
import java.util.ResourceBundle;
import java.util.ResourceBundle.Control;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LD {
   private static final Logger LOGGER = LogManager.getLogger(LD.class);
   private static final String[] asc = new String[]{"en", "fr", "es", "cs", "de", "hr", "it", "ko", "nl", "pl", "pt", "ro", "ru", "sv", "tr", "zh", "ar"};
   private static final Pattern asd = Pattern.compile("\\{\\d+}");
   private String ase;
   private ResourceBundle asf;

   public void init() {
      this.Mh();
   }

   @Deprecated
   protected String c(String var1, Object... var2) {
      if (this.ase != null && !this.ase.equals("en") && this.asf != null) {
         String var3 = this.a(this.asf, var1);
         if (var3 != null) {
            return MessageFormat.format(this.escape(var3), var2);
         }
      }

      return MessageFormat.format(this.escape(var1), var2);
   }

   public String escape(String var1) {
      if (var1 == null) {
         return "";
      } else {
         Matcher var2 = asd.matcher(var1);
         HashSet var3 = new HashSet();

         while (var2.find()) {
            var3.add(var2.start());
            var3.add(var2.end() - 1);
         }

         StringBuilder var4 = new StringBuilder();

         for (int var5 = 0; var5 < var1.length(); var5++) {
            char var6 = var1.charAt(var5);
            boolean var7 = (var6 == '{' || var6 == '}') && !var3.contains(var5);
            if (var7) {
               var4.append("'");
               var4.append(var6);
               var4.append("'");
            } else {
               var4.append(var6);
               if (var6 == '\'') {
                  var4.append(var6);
               }
            }
         }

         return var4.toString();
      }
   }

   public void Mh() {
      String var1 = db.minecraft.getGameSettings().getLanguage().substring(0, 2);
      boolean var2 = false;

      for (int var3 = 0; var3 < asc.length; var3++) {
         if (var1.equals(asc[var3])) {
            var2 = true;
            break;
         }
      }

      if (!var2) {
         var1 = "en";
      }

      this.cX(var1);
   }

   protected void cX(String var1) {
      this.i(var1, "locales.client");
   }

   protected void i(String var1, String var2) {
      if (var1 != null && !var1.equals("en") && !var1.equals(this.ase)) {
         try {
            ResourceBundle var3 = ResourceBundle.getBundle(var2, new Locale(var1), new LD.a());
            if (var3 != null && var3.getLocale().toString().equalsIgnoreCase(var1)) {
               this.asf = var3;
               this.ase = var1;
            }
         } catch (Exception var4) {
            if (!var1.equals("xx")) {
               LOGGER.error("Error loading language .properties file for translation.", var4);
            }
         }
      } else {
         if (var1 != null && var1.equals("en") && !var1.equals(this.ase)) {
            this.asf = null;
            this.ase = var1;
         }
      }
   }

   public String Mi() {
      return this.ase;
   }

   private String a(ResourceBundle var1, String var2) {
      try {
         return (String)var1.getObject(var2);
      } catch (MissingResourceException var4) {
         return var2;
      }
   }

   public static class a extends Control {
      @Override
      public ResourceBundle newBundle(String var1, Locale var2, String var3, ClassLoader var4, boolean var5) {
         String var6 = this.toBundleName(var1, var2);
         String var7 = this.toResourceName(var6, "properties");
         PropertyResourceBundle var8 = null;
         InputStream var9 = null;
         if (var5) {
            URL var10 = var4.getResource(var7);
            if (var10 != null) {
               URLConnection var11 = var10.openConnection();
               if (var11 != null) {
                  var11.setUseCaches(false);
                  var9 = var11.getInputStream();
               }
            }
         } else {
            var9 = var4.getResourceAsStream(var7);
         }

         if (var9 != null) {
            try {
               var8 = new PropertyResourceBundle(new InputStreamReader(var9, StandardCharsets.UTF_8));
            } finally {
               var9.close();
            }
         }

         return var8;
      }
   }
}
