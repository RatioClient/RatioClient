package net.badlion.a;
import mc.*;

import com.google.common.base.Predicate;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

public class aMb {
   private static final Logger LOGGER = LogManager.getLogger(aMb.class);
   private static final Map<String, aMb.a> cQb = new ConcurrentHashMap<>();
   private static final Map<String, aMd> cQc = new ConcurrentHashMap<>();

   public static <W extends aMd> W b(String var0, Class<W> var1) {
      aMb.a var2 = cQb.get(var0);
      if (var2 == null) {
         return null;
      } else {
         aMd var3 = cQc.get(var0);
         if (var3 == null) {
            try {
               var3 = (aMd)var1.getConstructor().newInstance();
               var3.c(var2);
               var3.bEC();
               var3.bGm();
               cQc.put(var0, var3);
            } catch (Exception var5) {
               LOGGER.throwing(var5);
               return null;
            }
         }

         return (W)var3;
      }
   }

   public static <W extends aMd> W a(aMb.a var0, Class<W> var1) {
      return b(var0.bGp() + var0.getFileName() + ".properties", var1);
   }

   public static aMb.a mV(String var0) {
      return cQb.get(var0);
   }

   public static List<aMb.a> a(String var0, boolean var1, @Nullable Predicate<String> var2) {
      ArrayList var3 = new ArrayList();
      Iterator var4 = cQb.entrySet().iterator();

      while (true) {
         Entry var5;
         String var6;
         while (true) {
            if (!var4.hasNext()) {
               return var3;
            }

            var5 = (Entry)var4.next();
            var6 = (String)var5.getKey();
            if (var6.startsWith(var0)) {
               if (var1) {
                  break;
               }

               String var7 = var6.replace(var0, "").trim();

               while (var7.startsWith("/")) {
                  var7 = var7.substring(1);
               }

               while (var7.endsWith("/")) {
                  var7 = var7.substring(0, var7.length() - 1);
               }

               String[] var8 = var7.split("/");
               if (var8[0].endsWith(".properties")) {
                  break;
               }
            }
         }

         if (var2 == null || var2.apply(var6)) {
            var3.add(var5.getValue());
         }
      }
   }

   public static List<Pair<Path, Path>> mW(String var0) {
      ArrayList var1 = new ArrayList();

      for (WK var3 : db.minecraft.UZ().acC()) {
         File var4 = var3.getResourcePackFile();
         if (var4 != null) {
            if (var4.isDirectory()) {
               File var23 = new File(var4, "assets" + File.separator + "minecraft" + File.separator + "optifine" + File.separator + var0);
               if (var23.exists() && var23.isDirectory()) {
                  a(var23, var23, var1);
               }
            } else if (var4.getName().toLowerCase(Locale.ROOT).endsWith(".zip")) {
               try (ZipFile var5 = new ZipFile(var4)) {
                  Enumeration var7 = var5.entries();

                  while (var7.hasMoreElements()) {
                     ZipEntry var8 = (ZipEntry)var7.nextElement();
                     String var9 = var8.getName();
                     var9 = var9.replace(File.separator, "/");
                     if (var9.startsWith("assets/minecraft/optifine/" + var0)) {
                        Path var10 = Paths.get("assets/minecraft/optifine/" + var0);
                        Path var11 = Paths.get(var9);
                        var1.add(Pair.of(var10, var11));
                     }
                  }
               } catch (Exception var22) {
                  LOGGER.throwing(var22);
               }
            }
         }
      }

      return var1;
   }

   private static void a(File var0, File var1, List<Pair<Path, Path>> var2) {
      if (!var1.isDirectory()) {
         Path var8 = var0.toPath();
         Path var9 = var1.toPath();
         var2.add(Pair.of(var8, var9));
      } else {
         File[] var3 = var1.listFiles();
         if (var3 != null) {
            for (File var7 : var3) {
               a(var0, var7, var2);
            }
         }
      }
   }

   public static void reload() {
      if (aKC.bEy()) {
         HashMap var0 = new HashMap();
         List var1 = db.minecraft.UZ().acC();

         for (aMb.a var3 : hH(!var1.isEmpty())) {
            var0.put(mX(var3.bGp() + var3.getFileName()) + ".properties", var3);
         }

         for (WK var9 : var1) {
            File var4 = var9.getResourcePackFile();
            if (var4.isDirectory()) {
               File var10 = new File(var4, "assets" + File.separator + "minecraft" + File.separator + "optifine");
               if (var10.exists() && var10.isDirectory()) {
                  for (aMb.a var7 : b(var10, var10)) {
                     var0.put(mX(var7.bGp() + var7.getFileName()) + ".properties", var7);
                  }
               }
            } else if (var4.getName().toLowerCase(Locale.ROOT).endsWith(".zip")) {
               for (aMb.a var6 : D(var4)) {
                  var0.put(mX(var6.bGp() + var6.getFileName()) + ".properties", var6);
               }
            }
         }

         cQb.clear();
         cQc.clear();
         cQb.putAll(var0);
      }
   }

   private static List<aMb.a> hH(boolean var0) {
      ArrayList var1 = new ArrayList();
      var1.add("bettergrass.properties");
      var1.add("natural.properties");
      if (!var0) {
         for (int var2 = 0; var2 < aKW.cMB.size(); var2++) {
            String var3 = aKW.cMB.get(var2);
            String var4 = "ctm/default/";
            if (var2 != 17 && db.minecraft.UZ().acJ()) {
               var4 = var4 + "programmer_art/";
            }

            var1.add(var4 + var3 + "/" + var3.substring(3) + ".properties");
            if (var2 <= 16) {
               var1.add(var4 + var3 + "/" + var3.substring(3).replace("glass_", "glass_pane_") + ".properties");
            }
         }
      }

      ArrayList var21 = new ArrayList();

      for (String var23 : var1) {
         WJ var5 = db.jd.n("minecraft", "optifine/" + var23);
         WI var6 = db.minecraft.UN().o(var5);
         if (var6 != null) {
            try (InputStreamReader var7 = new InputStreamReader(var6.getInputStream(), StandardCharsets.UTF_8)) {
               aMb.a var9 = a(var23.toLowerCase(Locale.ROOT), var7);
               var21.add(var9);
            } catch (IOException var20) {
               LOGGER.catching(var20);
            }
         }
      }

      return var21;
   }

   private static List<aMb.a> b(File var0, File var1) {
      ArrayList var2 = new ArrayList();
      if (!var1.isDirectory()) {
         String var19 = var1.getName();
         var19 = var19.replace(File.separator, "/");
         if (var19.endsWith(".properties")) {
            try (InputStreamReader var21 = new InputStreamReader(Files.newInputStream(var1.toPath()), StandardCharsets.UTF_8)) {
               Path var23 = var1.toPath();
               Path var24 = var0.toPath();
               var2.add(a(var24.relativize(var23).toString().toLowerCase(Locale.ROOT).replace(File.separator, "/"), var21));
            } catch (Exception var18) {
               LOGGER.throwing(var18);
            }
         }

         return var2;
      } else {
         File[] var3 = var1.listFiles();
         if (var3 != null) {
            for (File var7 : var3) {
               var2.addAll(b(var0, var7));
            }
         }

         return var2;
      }
   }

   private static List<aMb.a> D(File var0) {
      ArrayList var1 = new ArrayList();

      try (ZipFile var2 = new ZipFile(var0)) {
         Enumeration var4 = var2.entries();

         while (var4.hasMoreElements()) {
            ZipEntry var5 = (ZipEntry)var4.nextElement();
            String var6 = var5.getName();
            var6 = var6.replace(File.separator, "/");
            if (var6.startsWith("assets/minecraft/optifine/") && var6.endsWith(".properties")) {
               try (InputStreamReader var7 = new InputStreamReader(var2.getInputStream(var5), StandardCharsets.UTF_8)) {
                  Path var9 = Paths.get(var6);
                  Path var10 = Paths.get("assets/minecraft/optifine/");
                  var1.add(a(var10.relativize(var9).toString().replace(File.separator, "/").toLowerCase(Locale.ROOT), var7));
               } catch (Exception var38) {
                  LOGGER.throwing(var38);
               }
            }
         }
      } catch (Exception var41) {
         LOGGER.throwing(var41);
      }

      return var1;
   }

   private static aMb.a a(String var0, Reader var1) {
      var0 = var0.replace(File.separator, "/");
      Properties var2 = new Properties();
      var2.load(var1);
      HashMap var3 = new HashMap();

      for (Entry var5 : var2.entrySet()) {
         var3.put(String.valueOf(var5.getKey()).trim(), String.valueOf(var5.getValue()).trim());
      }

      return new aMb.a(var0, var3, null);
   }

   public static String mX(String var0) {
      if (var0 == null) {
         return null;
      } else {
         var0 = var0.toLowerCase(Locale.ROOT).trim();
         if (var0.startsWith("~")) {
            var0 = var0.substring(1);
         }

         if (var0.startsWith(".")) {
            var0 = var0.substring(1);
         }

         if (var0.startsWith("/")) {
            var0 = var0.substring(1);
         }

         if (var0.startsWith("assets/")) {
            var0 = var0.substring("assets/".length());
         }

         if (var0.startsWith("minecraft/")) {
            var0 = var0.substring("minecraft/".length());
         }

         if (var0.startsWith("optifine/")) {
            var0 = var0.substring("optifine/".length());
         }

         while (var0.endsWith("/")) {
            var0 = var0.substring(0, var0.length() - 1);
         }

         return var0.trim();
      }
   }

   public static String aj(String var0, String var1) {
      while (var0.endsWith("/")) {
         var0 = var0.substring(0, var0.length() - 1);
      }

      var0 = var0 + "/";
      if (var1.startsWith("~/")) {
         var1 = var1.substring(2);
         var0 = "minecraft/optifine/";
      } else if (var1.contains(":")) {
         String[] var2 = var1.split(":");
         if (var2.length == 2) {
            var0 = var2[0] + "/";
            var1 = var2[1];
         }
      } else if (var1.startsWith("./")) {
         var1 = var1.substring(2);
      } else if (var1.startsWith("../")) {
         while (var1.startsWith("../")) {
            var0 = mY(var0);
            var1 = var1.substring(3);
         }
      }

      return var0 + var1;
   }

   public static WJ ak(String var0, String var1) {
      String var2 = aj(var0, var1);
      String var3 = var2.substring(0, var2.indexOf("/"));
      var2 = var2.substring(var3.length());
      if (var2.startsWith("/")) {
         var2 = var2.substring(1);
      }

      return db.jd.n(var3, var2);
   }

   public static String mY(String var0) {
      if (var0.contains(".")) {
         var0 = var0.substring(0, var0.lastIndexOf(47) + 1);
      }

      while (var0.endsWith("/")) {
         var0 = var0.substring(0, var0.length() - 1);
      }

      return var0.substring(0, var0.lastIndexOf(47) + 1);
   }

   public static class a {
      private final String fileName;
      private final String cQd;
      private final Map<String, String> properties;

      private a(String var1, Map<String, String> var2) {
         this.fileName = var1.substring(var1.lastIndexOf("/") + 1, var1.length() - ".properties".length()).trim();
         this.cQd = var1.substring(0, var1.length() - this.fileName.length() - ".properties".length()).trim();
         this.properties = Collections.unmodifiableMap(var2);
      }

      public static aMb.a mZ(String var0) {
         return new aMb.a(var0, new HashMap<>());
      }

      public static aMb.a b(String var0, Map<String, String> var1) {
         return new aMb.a(var0, var1);
      }

      public static aMb.a d(String var0, List<String> var1) {
         StringBuilder var2 = new StringBuilder();

         for (String var4 : var1) {
            var2.append(var4).append("\n");
         }

         aMb.a var5;
         try (InputStreamReader var16 = new InputStreamReader(
               new ByteArrayInputStream(var2.toString().getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8
            )) {
            var5 = aMb.a(var0, var16);
         }

         return var5;
      }

      public String getFileName() {
         return this.fileName;
      }

      public String bGp() {
         return this.cQd;
      }

      public Map<String, String> getProperties() {
         return this.properties;
      }

      @Override
      public String toString() {
         return this.cQd + this.fileName;
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            aMb.a var2 = (aMb.a)var1;
            return this.toString().equals(var2.toString());
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return Objects.hash(this.fileName, this.cQd);
      }
   }
}
