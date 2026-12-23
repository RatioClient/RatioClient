package net.badlion.client.tweaker;
import mc.*;

import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import net.badlion.a.aBP;
import net.minecraft.launchwrapper.ITweaker;
import net.minecraft.launchwrapper.Launch;
import net.minecraft.launchwrapper.LaunchClassLoader;

@aBP
public class BadlionTweaker implements ITweaker {
   private List<String> args;

   public BadlionTweaker() {
      try {
         Field var1 = LaunchClassLoader.class.getDeclaredField("classLoaderExceptions");
         var1.setAccessible(true);
         Set var2 = (Set)var1.get(Launch.classLoader);
         var2.remove("org.lwjgl.");
         var1.setAccessible(false);
      } catch (IllegalAccessException | NoSuchFieldException var3) {
         var3.printStackTrace();
      }
   }

   public void acceptOptions(List<String> var1, File var2, File var3, String var4) {
      this.debug("Badlion Tweak Loader: Options");
      if (var1.contains("--badlionToken")) {
         int var5 = var1.indexOf("--badlionToken");

         try {
            net.badlion.clientcommon.main.Launch.TOKEN = (String)var1.get(var5 + 1);
         } catch (Exception var17) {
         }
      }

      if (var1.contains("--badlionuuid")) {
         int var18 = var1.indexOf("--badlionuuid");

         try {
            net.badlion.clientcommon.main.Launch.BADLION_UUID = UUID.fromString((String)var1.get(var18 + 1));
         } catch (Exception var16) {
         }
      }

      if (var1.contains("--badlionusername")) {
         int var19 = var1.indexOf("--badlionusername");

         try {
            net.badlion.clientcommon.main.Launch.BADLION_USERNAME = (String)var1.get(var19 + 1);
         } catch (Exception var15) {
         }
      }

      if (var1.contains("--badlionPath")) {
         int var20 = var1.indexOf("--badlionPath");

         try {
            net.badlion.clientcommon.main.Launch.BADLION_PATH = (String)var1.get(var20 + 1);
         } catch (Exception var14) {
         }
      }

      if (var1.contains("--badlionPort")) {
         int var21 = var1.indexOf("--badlionPort");

         try {
            net.badlion.clientcommon.main.Launch.BADLION_PORT = Integer.parseInt((String)var1.get(var21 + 1));
         } catch (Exception var13) {
         }
      }

      try {
         Method var22 = ClassLoader.class.getDeclaredMethod("findLoadedClass", String.class);
         var22.setAccessible(true);
         ClassLoader var6 = ClassLoader.getSystemClassLoader();
         Object var7 = var22.invoke(var6, "optifine.OptiFineTweaker");
         System.out.println("Optifine loaded: " + (var7 != null));
         if (var7 != null) {
            Class var8;
            try {
               var8 = Class.forName("Config");
            } catch (Exception var11) {
               var8 = Class.forName("net.optifine.Config");
            }

            Field var9 = var8.getField("OF_RELEASE");
            String var10 = (String)var9.get(var8);
            System.out.println("OF VERSION: " + var10);
            net.badlion.clientcommon.main.Launch.OPTIFINE_VERSION = var10;
         }

         System.out.println("OF LOADED: " + net.badlion.clientcommon.main.Launch.OPTIFINE_LOADED);
         net.badlion.clientcommon.main.Launch.OPTIFINE_LOADED = var7 != null;
         net.badlion.clientcommon.main.Launch.OPTIFINE_LOADED = var7 != null;
      } catch (InvocationTargetException | IllegalAccessException | ClassNotFoundException | NoSuchFieldException | NoSuchMethodException var12) {
         var12.printStackTrace();
      }

      if (!net.badlion.clientcommon.main.Launch.OPTIFINE_LOADED) {
         this.args = new ArrayList<>(var1);
         this.args.add("--gameDir");
         this.args.add(var2.getAbsolutePath());
         this.args.add("--assetsDir");
         this.args.add(var3.getAbsolutePath());
         this.args.add("--version");
         this.args.add(var4);
      } else {
         this.args = new ArrayList<>();
      }
   }

   public void injectIntoClassLoader(LaunchClassLoader var1) {
      this.debug("Badlion Tweak Loader: Injecting into class loader");
      var1.registerTransformer("net.badlion.client.tweaker.BadlionTransformer");
   }

   public String getLaunchTarget() {
      this.debug("Badlion Tweak Loader: Launch target");
      return "net.minecraft.client.main.Main";
   }

   public String[] getLaunchArguments() {
      this.debug("Badlion Tweak Loader: Launch Args");
      return this.args.toArray(new String[0]);
   }

   private void debug(String var1) {
      System.out.println(var1);
   }
}
