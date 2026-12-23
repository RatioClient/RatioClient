package net.badlion.clientcommon.cef;
import mc.*;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.HashMap;
import java.util.Map;
import net.badlion.a.aBP;
import net.badlion.a.dB;
import net.badlion.a.db;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.cef.browser.CefBrowser;
import org.cef.browser.CefFrame;
import org.cef.browser.CefMessageRouter.CefMessageRouterConfig;
import org.cef.callback.CefQueryCallback;
import org.cef.handler.CefMessageRouterHandlerAdapter;

public class a extends CefMessageRouterHandlerAdapter {
   private static final Logger LOGGER = LogManager.getLogger(net.badlion.clientcommon.cef.a.class);
   private static final net.badlion.clientcommon.cef.a mR = new net.badlion.clientcommon.cef.a();
   private final Map<Integer, Map<String, Pair<Object, net.badlion.clientcommon.cef.a.aR>>> mS = new HashMap<>();
   private final JsonParser mT = new JsonParser();

   private a() {
   }

   public static CefMessageRouterConfig gy() {
      return new CefMessageRouterConfig("blcQuery", "blcCancel");
   }

   @aBP
   public boolean onQuery(CefBrowser var1, CefFrame var2, long var3, String var5, boolean var6, CefQueryCallback var7) {
      String var8 = null;

      try {
         JsonObject var9 = this.mT.parse(var5).getAsJsonObject();
         String var10 = var9.get("functionName").getAsString();
         JsonElement var11 = var9.get("args");
         JsonObject var12 = var11.isJsonNull() ? null : var11.getAsJsonObject();
         LOGGER.info("calling {}", var10);
         var8 = var10;
         Map var13 = this.mS.get(var1.getIdentifier());
         Pair var14 = (Pair)var13.get(var10);
         net.badlion.clientcommon.cef.a.aR var15 = (net.badlion.clientcommon.cef.a.aR)var14.getB();
         Method var16 = var15.method;
         int var17 = var16.getParameterCount();
         Object[] var18 = new Object[var17];

         for (int var19 = 0; var19 < var17; var19++) {
            Class var20 = var15.parameterTypes[var19];
            Param var21 = var15.mU[var19];
            String var22 = var21.value();
            JsonElement var23 = var12.get(var22);
            if (var23 == null) {
               if (!var21.nullable()) {
                  var7.failure(-1, "Missing Parameter " + var22);
                  return true;
               }
            } else {
               var18[var19] = db.iR.fromJson(var23, var20);
            }
         }

         if (db.minecraft.isMainThread()) {
            var7.success(db.iR.toJson(var16.invoke(var14.getA(), var18)));
         } else {
            db.jp.b(() -> {
               try {
                  var7.success(db.iR.toJson(var16.invoke(var14.getA(), var18)));
               } catch (Throwable var6x) {
                  var7.failure(-1, "Method Errored");
                  LOGGER.error("Method invocation failed {}", var10, var6x);
               }
            }, 0L);
         }

         return true;
      } catch (Throwable var24) {
         LOGGER.error("Failed to handle {}", var8, var24);
         return false;
      }
   }

   public void a(CefBrowser var1, Object var2) {
      Method[] var3 = var2.getClass().getDeclaredMethods();
      Map var4 = this.mS.computeIfAbsent(var1.getIdentifier(), var0 -> new HashMap<>());

      for (Method var8 : var3) {
         if (var8.isAnnotationPresent(JSCallback.class)) {
            JSCallback var9 = var8.getAnnotation(JSCallback.class);
            var8.setAccessible(true);
            var4.put(var9.value().getName(), Pair.of(var2, new net.badlion.clientcommon.cef.a.aR(var8)));
         }
      }
   }

   public void a(CefBrowser var1, dB var2) {
      String var3 = var2.gN().getEventName();
      LOGGER.info("Sending event {}", var3);
      JsonObject var4 = new JsonObject();
      var4.addProperty("eventName", var3);
      var4.add("event", db.iR.toJsonTree(var2));
      CefFrame var5 = var1.getMainFrame();
      var5.executeJavaScript("blcDispatchEvent(" + var4 + ")", var5.getURL(), 0);
   }

   public static net.badlion.clientcommon.cef.a gz() {
      return mR;
   }

   public static class aR {
      public final Method method;
      public final Param[] mU;
      public final Class<?>[] parameterTypes;

      public aR(Method var1) {
         this.method = var1;
         this.mU = new Param[var1.getParameterCount()];
         this.parameterTypes = new Class[var1.getParameterCount()];
         Parameter[] var2 = var1.getParameters();
         int var3 = 0;

         for (int var4 = var2.length; var3 < var4; var3++) {
            Parameter var5 = var2[var3];
            Param var6 = var5.getAnnotation(Param.class);
            if (var6 == null) {
               throw new RuntimeException("Method " + var1.getName() + " does not have all its parameters annotated with Param");
            }

            this.mU[var3] = var6;
            this.parameterTypes[var3] = var5.getType();
         }
      }
   }
}
