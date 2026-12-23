package net.badlion.a;
import mc.*;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;
import org.apache.commons.codec.binary.Base64;

public class asB {
   private static final Pattern bXj = Pattern.compile("(?i)§[0-9A-FK-OR]");
   private static final Pattern bXk = Pattern.compile("^(?:\\s|§r)*|(?:\\s|§r)*$");
   private static final Pattern TD = Pattern.compile("[A-Za-z0-9_]+");
   private static final Pattern bXl = Pattern.compile("(?i)§R");
   private static final Gson aTv = new Gson();

   public static String kh(String var0) {
      return bXj.matcher(var0).replaceAll("");
   }

   public static String ki(String var0) {
      return bXk.matcher(var0).replaceAll("");
   }

   public static boolean kj(String var0) {
      return TD.matcher(var0).matches();
   }

   public static String kk(String var0) {
      return bXl.matcher(var0).replaceAll("");
   }

   public static String ke(String var0) {
      JsonObject var1 = new JsonObject();
      var1.addProperty("url", "http://textures.minecraft.net/texture/" + var0);
      JsonObject var2 = new JsonObject();
      var2.add("SKIN", var1);
      JsonObject var3 = new JsonObject();
      var3.add("textures", var2);
      return Base64.encodeBase64String(aTv.toJson(var3).getBytes(StandardCharsets.UTF_8));
   }
}
