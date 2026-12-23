package net.optifine.util;

public class StrUtils {
   public static boolean endsWith(String s, String[] suffixes) {
      if (s == null) return false;
      for (String suf : suffixes) { if (s.endsWith(suf)) return true; }
      return false;
   }
   public static String removePrefixSuffix(String s, String prefix, String suffix) {
      return removeSuffix(removePrefix(s, prefix), suffix);
   }
   public static String removePrefix(String s, String prefix) {
      return (prefix != null && s.startsWith(prefix)) ? s.substring(prefix.length()) : s;
   }
   public static String removeSuffix(String s, String suffix) {
      return (suffix != null && s.endsWith(suffix)) ? s.substring(0, s.length() - suffix.length()) : s;
   }
   public static String replacePrefix(String s, String prefix, String newPrefix) {
      return s.startsWith(prefix) ? newPrefix + s.substring(prefix.length()) : s;
   }
   public static String trimTrailing(String s) { return s.replaceAll("\\s+$", ""); }
}
