package net.badlion.a;
import mc.*;

import java.net.IDN;
import java.util.Hashtable;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import javax.naming.directory.Attributes;
import javax.naming.directory.InitialDirContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class XP {
   private static final Logger LOGGER = LogManager.getLogger(XP.class);

   public static XP.b eP(String var0) {
      if (var0 == null) {
         return null;
      } else {
         String[] var1 = var0.split(":");
         if (var0.startsWith("[")) {
            int var2 = var0.indexOf("]");
            if (var2 > 0) {
               String var3 = var0.substring(1, var2);
               String var4 = var0.substring(var2 + 1).trim();
               if (var4.startsWith(":")) {
                  var4 = var4.substring(1);
                  var1 = new String[]{var3, var4};
               } else {
                  var1 = new String[]{var3};
               }
            }
         }

         if (var1.length > 2) {
            var1 = new String[]{var0};
         }

         String var5 = var1[0];
         int var6 = var1.length > 1 ? s(var1[1], 25565) : 25565;
         if (var6 == 25565) {
            String[] var8 = eR(var5);
            var5 = var8[0];
            var6 = s(var8[1], 25565);
         }

         return new XP.b(var5, var6, null);
      }
   }

   public static XP.a eQ(String var0) {
      return new XP.a(false, false, null, null);
   }

   public static int b(String var0, List<aBK> var1) {
      if (var0 == null) {
         return -1;
      } else {
         var0 = var0.toUpperCase(Locale.ROOT);

         for (aBK var3 : var1) {
            if (Objects.equals(var0, var3.getServerName())) {
               return var3.vg();
            }
         }

         return -1;
      }
   }

   private static String[] eR(String var0) {
      try {
         Class.forName("com.sun.jndi.dns.DnsContextFactory");
         Hashtable var1 = new Hashtable();
         var1.put("java.naming.factory.initial", "com.sun.jndi.dns.DnsContextFactory");
         var1.put("java.naming.provider.url", "dns:");
         var1.put("com.sun.jndi.dns.timeout.retries", "1");
         InitialDirContext var2 = new InitialDirContext(var1);
         Attributes var3 = var2.getAttributes("_minecraft._tcp." + var0, new String[]{"SRV"});
         String[] var4 = var3.get("srv").get().toString().split(" ", 4);
         return new String[]{var4[3], var4[2]};
      } catch (Throwable var5) {
         return new String[]{var0, Integer.toString(25565)};
      }
   }

   private static int s(String var0, int var1) {
      try {
         return Integer.parseInt(var0.trim());
      } catch (Exception var3) {
         return var1;
      }
   }

   public static class a {
      private final boolean enabled;
      private final boolean aPN;
      private final String serverName;

      private a(boolean var1, boolean var2, String var3) {
         this.enabled = var1;
         this.aPN = var2;
         this.serverName = var3;
      }

      public boolean isEnabled() {
         return this.enabled;
      }

      public boolean akj() {
         return this.aPN;
      }

      public String getServerName() {
         return this.serverName;
      }
   }

   public static class b {
      private final String aPO;
      private final int aPP;

      private b(String var1, int var2) {
         this.aPO = var1;
         this.aPP = var2;
      }

      public String getIP() {
         try {
            return IDN.toASCII(this.aPO);
         } catch (IllegalArgumentException var2) {
            return "";
         }
      }

      public int getPort() {
         return this.aPP;
      }
   }
}
