package net.badlion.clientcommon.main;
import mc.*;

import com.google.common.net.HostAndPort;
import java.io.File;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import net.badlion.a.LD;
import net.badlion.a.YB;
import net.badlion.a.Yn;
import net.badlion.a.ZA;
import net.badlion.a.ZF;
import net.badlion.a.ZG;
import net.badlion.a.ZN;
import net.badlion.a.ZQ;
import net.badlion.a.Zv;
import net.badlion.a.aBP;
import net.badlion.a.aBS;
import net.badlion.a.db;
import net.badlion.a.gv;
import net.badlion.clientcommon.hooks.EncryptionHooks;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import sun.misc.Unsafe;

@aBP
public class Launch {
   private static final Logger LOGGER = LogManager.getLogger(Launch.class);
   public static String OPTIFINE_VERSION = "";
   public static String TOKEN = "null";
   public static UUID BADLION_UUID = null;
   public static String BADLION_USERNAME = null;
   public static String BADLION_PATH = null;
   public static int BADLION_PORT = 0;
   public static boolean OPTIFINE_LOADED = false;
   public static String quickLaunchWorld = null;
   public static String quickLaunchServerIp = null;
   public static String FULL_ADDRESS = null;
   public static int quickLaunchServerPort = 0;
   public static boolean showQuicklaunchLoadingScreen = false;
   private static Class<?> MODULE_CLASS;
   private static Class<?> MODULE_LAYER_CLASS;
   private static Class<?> MODULE_DESCRIPTOR;

   @aBP
   public static void main(String[] var0) {
      Class.forName(EncryptionHooks.class.getName());
      ArrayList var1 = new ArrayList<>(Arrays.asList(var0));
      if (var1.contains("--generate-profile")) {
         try {
            int var9 = var1.indexOf("--generate-profile");
            String var10 = (String)var1.get(var9 + 1);
            db.minecraft = new ZG();
            db.jd = new ZA();
            db.jI = new ZF();
            Zv var4 = new Zv(aBS.v1_8);
            var4.kE = new gv();
            var4.a(new LD());
            ((ZG)db.minecraft).aSE = new File("");
            ZN var5 = new ZN(new Yn());
            ((ZQ)var4.getWrapper()).aSI = var5;
            var5.createMods();
            YB var6 = new YB();
            var6.setName("V12");
            var6.k(12);
            var6.l(12);
            var6.a(db.getInstance().fr());
            var6.eW("4.4.4");
            var6.fc("Normal");
            var4.getModProfileManager().a(new File(var10), db.iQ.toJson(var6), db.iQ.toJson(var5));
            System.exit(0);
         } catch (Exception var7) {
            LOGGER.catching(var7);
            System.exit(1);
         }
      } else {
         try {
            Class var2 = Class.forName("net.minecraft.client.main.Main");
            Method var3 = var2.getMethod("main", String[].class);
            var3.invoke(null, var0);
         } catch (Exception var8) {
            var8.printStackTrace();
         }
      }
   }

   public static String[] init(String[] var0) {
      ArrayList var1 = new ArrayList<>(Arrays.asList(var0));
      optimizeJOML();
      configureLWJGL();
      LOGGER.debug("Badlion Launch Loader: Options");
      if (var1.contains("--badlionToken")) {
         int var2 = var1.indexOf("--badlionToken");

         try {
            TOKEN = (String)var1.get(var2 + 1);
            removeBadlionArgs(var1, var2);
         } catch (Exception var12) {
         }
      }

      if (var1.contains("--badlionuuid")) {
         int var14 = var1.indexOf("--badlionuuid");

         try {
            BADLION_UUID = UUID.fromString((String)var1.get(var14 + 1));
            removeBadlionArgs(var1, var14);
         } catch (Exception var11) {
            LOGGER.error("Launch failed to parse UUID", var11);
         }
      } else {
         LOGGER.error("Launch failed to set UUID");
      }

      if (var1.contains("--badlionusername")) {
         int var15 = var1.indexOf("--badlionusername");

         try {
            BADLION_USERNAME = (String)var1.get(var15 + 1);
            removeBadlionArgs(var1, var15);
         } catch (Exception var10) {
         }
      }

      if (var1.contains("--badlionPath")) {
         int var16 = var1.indexOf("--badlionPath");

         try {
            BADLION_PATH = (String)var1.get(var16 + 1);
            removeBadlionArgs(var1, var16);
         } catch (Exception var9) {
         }
      }

      if (var1.contains("--badlionPort")) {
         int var17 = var1.indexOf("--badlionPort");

         try {
            BADLION_PORT = Integer.parseInt((String)var1.get(var17 + 1));
            removeBadlionArgs(var1, var17);
         } catch (Exception var8) {
         }
      }

      int var18 = var1.indexOf("--badlionQuickLaunch");
      if (var18 != -1) {
         try {
            String var3 = (String)var1.get(var18 + 1);
            if (var3.startsWith("singleplayer:")) {
               String var4 = var3.substring(13);
               if (!var4.isEmpty() && !".".equals(var4) && !"..".equals(var4) && !var4.contains("/") && !var4.contains("\\")) {
                  quickLaunchWorld = var4;
                  showQuicklaunchLoadingScreen = true;
               } else {
                  LOGGER.warn("Invalid quicklaunch world: '" + var4 + "'");
               }
            } else if (var3.startsWith("multiplayer:")) {
               FULL_ADDRESS = var3.substring(12);
               HostAndPort var19 = HostAndPort.fromString(FULL_ADDRESS);

               try {
                  quickLaunchServerIp = var19.getHostText();
               } catch (NoSuchMethodError var7) {
                  Method var6 = HostAndPort.class.getDeclaredMethod("getHost");
                  quickLaunchServerIp = (String)var6.invoke(var19);
               }

               quickLaunchServerPort = var19.hasPort() ? var19.getPort() : 25565;
               showQuicklaunchLoadingScreen = true;
            }
         } catch (Exception var13) {
         }
      }

      checkOptifineLoaded();
      return var1.toArray(new String[0]);
   }

   private static void optimizeJOML() {
      System.setProperty("joml.sinLookup", "true");
      System.setProperty("joml.sinLookup.bits", "11");
   }

   private static void configureLWJGL() {
      System.setProperty("org.lwjgl.glfw.checkThread0", "false");
      System.setProperty("org.lwjgl.util.NoChecks", "true");
      System.setProperty("org.lwjgl.util.DebugAllocator", "false");
   }

   private static void removeBadlionArgs(List<String> var0, int var1) {
      if (var1 != -1) {
         var0.remove(var1);
         var0.remove(var1);
      }
   }

   private static void checkOptifineLoaded() {
      try {
         ClassLoader var0 = Launch.class.getClassLoader();

         try {
            Class.forName("Config", false, var0);
         } catch (ClassNotFoundException var2) {
            Class.forName("net.optifine.Config", false, var0);
         }

         OPTIFINE_LOADED = true;
         LOGGER.info("OF LOADED: {}", true);
      } catch (Throwable var3) {
         LOGGER.info("Optifine not loaded");
         if (!(var3 instanceof ClassNotFoundException) && !(var3 instanceof ClassFormatError)) {
            var3.printStackTrace();
         }
      }
   }

   public static void recordOptifineVersion() {
      if (OPTIFINE_LOADED) {
         try {
            ClassLoader var0 = Launch.class.getClassLoader();

            Class var1;
            try {
               var1 = Class.forName("Config", false, var0);
            } catch (ClassNotFoundException var4) {
               var1 = Class.forName("net.optifine.Config", false, var0);
            }

            Field var2 = var1.getField("OF_RELEASE");
            String var3 = (String)var2.get(var1);
            LOGGER.info("OF VERSION: {}", var3);
            OPTIFINE_VERSION = var3;
         } catch (Throwable var5) {
            if (!(var5 instanceof ClassNotFoundException) && !(var5 instanceof ClassFormatError)) {
               var5.printStackTrace();
            }
         }
      }
   }

   private static void mutateModules() {
      try {
         Field var0 = Unsafe.class.getDeclaredField("theUnsafe");
         var0.setAccessible(true);
         Unsafe var1 = (Unsafe)var0.get(null);
         Field var2 = Lookup.class.getDeclaredField("IMPL_LOOKUP");
         Lookup var3 = (Lookup)var1.getObject(var1.staticFieldBase(var2), var1.staticFieldOffset(var2));
         MethodHandle var4 = var3.findVirtual(MODULE_CLASS, "implAddOpensToAllUnnamed", MethodType.methodType(void.class, String.class));
         MethodHandle var5 = var3.findVirtual(MODULE_CLASS, "implAddExportsToAllUnnamed", MethodType.methodType(void.class, String.class));
         MethodHandle var6 = var3.findStatic(MODULE_LAYER_CLASS, "boot", MethodType.methodType(MODULE_LAYER_CLASS));
         MethodHandle var7 = var3.findVirtual(MODULE_LAYER_CLASS, "findModule", MethodType.methodType(Optional.class, String.class));
         MethodHandle var8 = var3.findVirtual(MODULE_CLASS, "getDescriptor", MethodType.methodType(MODULE_DESCRIPTOR));
         MethodHandle var9 = var3.findVirtual(MODULE_DESCRIPTOR, "packages", MethodType.methodType(Set.class));
         Object var10 = (Object)var6.invoke();
         HashMap var11 = new HashMap();
         var11.put("java.desktop", Arrays.asList("sun.awt", "sun.lwawt", "sun.lwawt.macosx", "java.awt", "java.awt.event"));
         HashMap var12 = new HashMap();
         var12.put("java.base", Collections.singletonList("java.lang"));
         var12.put("java.desktop", Arrays.asList("sun.awt", "sun.java2d"));

         for (Entry var14 : var11.entrySet()) {
            String var15 = (String)var14.getKey();
            Optional var16 = (Optional)var7.invoke((Object)var10, (String)var15);
            if (var16.isPresent()) {
               Object var17 = var16.get();

               for (String var19 : (List)var14.getValue()) {
                  Object var20 = (Object)var8.invoke((Object)var17);
                  Set var21 = (Set)var9.invoke((Object)var20);
                  if (!var21.contains(var19)) {
                     LOGGER.info("Opens Didnt find package with name {}", var19);
                  } else {
                     var4.invoke((Object)var17, (String)var19);
                     LOGGER.info("Opens Added {}", var19);
                  }
               }
            }
         }

         for (Entry var24 : var12.entrySet()) {
            String var25 = (String)var24.getKey();
            Optional var26 = (Optional)var7.invoke((Object)var10, (String)var25);
            if (var26.isPresent()) {
               Object var27 = var26.get();

               for (String var29 : (List)var24.getValue()) {
                  Object var30 = (Object)var8.invoke((Object)var27);
                  Set var31 = (Set)var9.invoke((Object)var30);
                  if (!var31.contains(var29)) {
                     LOGGER.info("Exports - Didnt find package with name {}", var29);
                  } else {
                     var5.invoke((Object)var27, (String)var29);
                     LOGGER.info("Exports - Added {}", var29);
                  }
               }
            }
         }
      } catch (Throwable var22) {
         throw new RuntimeException(var22);
      }
   }

   static {
      LOGGER.info("Bypassing module restrictions");

      try {
         MODULE_CLASS = Class.forName("java.lang.Module");
         MODULE_LAYER_CLASS = Class.forName("java.lang.ModuleLayer");
         MODULE_DESCRIPTOR = Class.forName("java.lang.module.ModuleDescriptor");
         mutateModules();
      } catch (Throwable var1) {
         LOGGER.info("Java does not have modules probably legacy jre", var1);
      }
   }
}
