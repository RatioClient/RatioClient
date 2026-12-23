package net.badlion.clientcommon.cef;
import mc.*;

import com.google.gson.JsonObject;
import java.awt.EventQueue;
import java.awt.Toolkit;
import java.io.File;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayDeque;
import java.util.Base64;
import java.util.Collections;
import java.util.Date;
import java.util.Deque;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import mc.me.friwi.jcefmaven.CefAppBuilder;
import net.badlion.a.MG;
import net.badlion.a.db;
import org.apache.commons.lang3.SystemUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.cef.CefApp;
import org.cef.CefClient;
import org.cef.browser.BLBrowser;
import org.cef.browser.CefMessageRouter;
import org.cef.network.CefCookie;
import org.cef.network.CefCookieManager;
import sun.awt.FwDispatcher;

public class b {
   private static volatile boolean mV = false;
   private static volatile boolean mW = false;
   private static final Logger LOGGER = LogManager.getLogger(net.badlion.clientcommon.cef.b.class);
   private static net.badlion.clientcommon.cef.b mX;
   private static boolean initialized = false;
   private CefClient mY;
   private CefApp mZ;
   private Method na;
   private final Deque<BLBrowser> nb = new ArrayDeque<>();
   private static int nc = 0;

   public b() {
      try {
         CefAppBuilder var1 = new CefAppBuilder();
         File var2 = new File(db.minecraft.UE(), "BLClient-JCEF-Bundle");
         var1.setInstallDir(var2);
         var1.setProgressHandler(new c(this));
         var1.getCefSettings().windowless_rendering_enabled = true;
         var1.addJcefArgs(new String[]{"--disable-in-process-stack-traces"});
         var1.addJcefArgs(new String[]{"--no-sandbox"});
         var1.getCefSettings().cache_path = Paths.get("").resolveSibling("web-cache").toAbsolutePath().toString();
         this.na = CefApp.class.getDeclaredMethod("N_DoMessageLoopWork");
         Method var3 = CefClient.class.getDeclaredMethod("getAllBrowser");
         var3.setAccessible(true);
         this.na.setAccessible(true);
         var1.setAppHandler(new d(this));
         if (SystemUtils.IS_OS_WINDOWS && var2.exists()) {
            File var4 = new File(var2, "install.lock");
            if (var4.exists()) {
               boolean var5 = false;
               File var6 = new File(var2, "jcef_helper.exe");
               if (!var6.exists()) {
                  var5 = true;
               }

               if (var5) {
                  Files.delete(var4.toPath());
               }
            }
         }

         LOGGER.info("Building cef app");
         this.mZ = var1.build();
         LOGGER.info("Finished building cef app");
         EventQueue var16 = Toolkit.getDefaultToolkit().getSystemEventQueue();
         Method var17 = EventQueue.class.getDeclaredMethod("setFwDispatcher", FwDispatcher.class);
         var17.setAccessible(true);
         var17.invoke(var16, new e(this));
         LOGGER.info("Building cef client");
         this.mY = this.mZ.createClient();
         LOGGER.info("Finished creating cef client");
         this.mY.addLifeSpanHandler(new f(this));
         this.mY.addDisplayHandler(new g(this));
         Set var18 = Collections.newSetFromMap(new WeakHashMap());
         this.mY.addLoadHandler(new h(this));
         this.mY.addFocusHandler(new i(this, var18));
         String var7 = System.getenv("BLC_JWT");
         if (var7 != null && !var7.isEmpty()) {
            String[] var8 = var7.split("\\.");
            if (var8.length == 3) {
               String var9 = var8[1];

               try {
                  String var10 = new String(Base64.getDecoder().decode(var9), StandardCharsets.UTF_8);
                  JsonObject var11 = (JsonObject)db.iR.fromJson(var10, JsonObject.class);
                  boolean var12 = var11.has("refresh_token");
                  CefCookie var13 = new CefCookie(var12 ? "ms_jwt" : "jwtn", var7, ".badlion.net", "/", false, false, new Date(), new Date(), false, new Date());
                  CefCookieManager.getGlobalManager().setCookie("https://store.badlion.net", var13);
                  LOGGER.info("Setup cookies");
               } catch (Exception var14) {
                  LOGGER.warn("Found invalid BLC JWT: {}", var14.getMessage());
               }
            } else {
               LOGGER.info("Failed to initialize cookies");
            }
         } else {
            LOGGER.info("BLC JWT Missing");
         }

         CefMessageRouter var19 = CefMessageRouter.create(a.gy(), a.gz());
         this.mY.addMessageRouter(var19);
      } catch (Throwable var15) {
         LOGGER.error("Failed to initialize cef manager", var15);
      }
   }

   public static void init() {
      if (!initialized) {
         initialized = true;
         Toolkit.getDefaultToolkit();
         mX = new net.badlion.clientcommon.cef.b();
      }
   }

   private static boolean gA() {
      return MG.dh("launch_web_views");
   }

   public static net.badlion.clientcommon.cef.b gB() {
      return mX;
   }

   public void gC() {
      if (this.mZ != null) {
         db.c(() -> {
            try {
               this.na.invoke(this.mZ);
            } catch (Throwable var2) {
               throw new RuntimeException(var2);
            }
         });
      }
   }

   public BLBrowser z(String var1) {
      if (!db.minecraft.isMainThread()) {
         throw new RuntimeException("Requesting browser instance from the wrong thread");
      } else if (this.nb.isEmpty()) {
         LOGGER.info("Browser pool empty creating new browser");
         BLBrowser var5 = new BLBrowser(this.mY, var1, db.minecraft.UH(), db.minecraft.UI());
         this.nb.add(var5);
         return this.nb.poll();
      } else {
         Iterator var2 = this.nb.iterator();

         while (var2.hasNext()) {
            BLBrowser var3 = (BLBrowser)var2.next();
            String var4 = var3.getURL();
            if (var4 != null && var4.equals(var1)) {
               var2.remove();
               return var3;
            }
         }

         return this.nb.poll();
      }
   }

   public void a(BLBrowser var1) {
      if (!var1.isClosed() && !var1.willClose()) {
         LOGGER.info("Saving browser instance for reuse");
         this.nb.add(var1);
      } else {
         LOGGER.info("Didn't save browser instance for reuse due to instance closing");
      }
   }

   public void destroy() {
      this.mY.dispose();
      this.mZ.dispose();
      long var1 = System.currentTimeMillis();

      for (int var3 = 0; nc != 0; var3++) {
         if (System.currentTimeMillis() - var1 > 1000L) {
            LOGGER.info("Failed to clean up before timeout. Pumped events {} times", var3);
            return;
         }

         this.gC();
      }

      LOGGER.info("Cleanup successful");
   }

   public static void gD() {
      mW = true;
      db.c(() -> {
         if (gA()) {
            init();
            mV = true;
         }
      });
   }

   public static boolean gE() {
      if (!mW) {
         LOGGER.info("Cef waiting for FF Response Start");
         long var0 = System.currentTimeMillis();
         boolean var2 = false;

         try {
            while (!mW && !(var2 = System.currentTimeMillis() - var0 > 5000L)) {
               Thread.sleep(100L);
            }
         } catch (Throwable var4) {
            LOGGER.error("Error waiting for FF response", var4);
         }

         if (var2) {
            LOGGER.info("FF took too long to respond. Disabling web capabilities");
         } else {
            LOGGER.info("Cef waited for FF response for {} ms", System.currentTimeMillis() - var0);
         }

         mW = true;
      }

      return mV;
   }

   public static boolean enabled() {
      return mV;
   }
}
