package net.badlion.a;
import mc.*;

import java.util.Locale;
import java.util.TreeMap;
import java.util.concurrent.ThreadLocalRandom;
import org.apache.http.client.utils.URIBuilder;

public class XR {
   private static final TreeMap<Integer, String> aPQ = new TreeMap<>();

   public static XR.a akk() {
      String var0 = System.getProperty("os.name").toLowerCase(Locale.ROOT);
      return var0.contains("win")
         ? XR.a.WINDOWS
         : (
            var0.contains("mac")
               ? XR.a.OSX
               : (
                  var0.contains("solaris")
                     ? XR.a.SOLARIS
                     : (var0.contains("sunos") ? XR.a.SOLARIS : (var0.contains("linux") ? XR.a.LINUX : (var0.contains("unix") ? XR.a.LINUX : XR.a.UNKNOWN)))
               )
         );
   }

   public static String dZ(int var0) {
      int var1 = aPQ.floorKey(var0);
      return var0 == var1 ? aPQ.get(var0) : aPQ.get(var1) + dZ(var0 - var1);
   }

   public static double c(double var0, double var2) {
      return var0 == var2 ? var0 : ThreadLocalRandom.current().nextDouble(Math.min(var0, var2), Math.max(var0, var2));
   }

   public static String a(String var0, String var1, String var2, String var3) {
      URIBuilder var4 = new URIBuilder(var0);
      var4.addParameter("utm_campaign", var1);
      var4.addParameter("utm_medium", var2);
      var4.addParameter("utm_source", var3);
      return var4.build().toString();
   }

   public static String t(String var0, int var1) {
      if (db.getInstance().fr().is1_19_4AndUp() && var1 == -1) {
         return var0;
      } else {
         char var2 = '\ue100';
         return var1 >= 57600 ? "**:**" : var0;
      }
   }

   public static Xl a(Xl var0, int var1) {
      if (db.getInstance().fr().is1_19_4AndUp() && var1 == -1) {
         return var0;
      } else {
         char var2 = '\ue100';
         return var1 >= 57600 ? db.jd.dU("**:**") : var0;
      }
   }

   static {
      aPQ.put(1000, "M");
      aPQ.put(900, "CM");
      aPQ.put(500, "D");
      aPQ.put(400, "CD");
      aPQ.put(100, "C");
      aPQ.put(90, "XC");
      aPQ.put(50, "L");
      aPQ.put(40, "XL");
      aPQ.put(10, "X");
      aPQ.put(9, "IX");
      aPQ.put(5, "V");
      aPQ.put(4, "IV");
      aPQ.put(1, "I");
   }

   public static enum a {
      LINUX,
      SOLARIS,
      WINDOWS,
      OSX,
      UNKNOWN;
   }
}
