package net.badlion.a;
import mc.*;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Locale;
import java.util.regex.Pattern;
import org.apache.commons.io.IOUtils;

public class acd {
   private static final Gson aTv = new GsonBuilder()
      .registerTypeAdapter(Locale.class, new ada())
      .registerTypeAdapter(Pattern.class, new adb())
      .registerTypeAdapter(acf.class, new adc())
      .registerTypeAdapter(adQ.class, new net.badlion.a.add())
      .registerTypeAdapter(Date.class, new acZ())
      .create();

   public static acg a(aco<?> var0, URI var1, int var2) {
      String var3 = null;
      HttpURLConnection var4 = null;

      Object var6;
      try {
         var4 = (HttpURLConnection)var1.toURL().openConnection();
         if (var2 >= 0) {
            var4.setConnectTimeout(var2);
            var4.setReadTimeout(var2);
         }

         var4.setRequestProperty("User-Agent", "AutoTip v" + aaN.aTx);
         InputStream var5;
         if (var4.getResponseCode() < 400) {
            var5 = var4.getInputStream();
         } else {
            var5 = var4.getErrorStream();
         }

         try {
            var3 = IOUtils.toString(var5, StandardCharsets.UTF_8);
         } finally {
            IOUtils.closeQuietly(var5);
         }

         aaN.LOGGER.debug(var0.asP() + " JSON: " + var3);
         return (acg)aTv.fromJson(var3, var0.asP().getReplyClass());
      } catch (JsonParseException | IOException var15) {
         aaN.LOGGER.info(var0.asP() + " JSON: " + var3);
         var6 = null;
      } finally {
         if (var4 != null) {
            var4.disconnect();
         }
      }

      return (acg)var6;
   }

   public static acg a(aco<?> var0, URI var1) {
      return a(var0, var1, -1);
   }
}
