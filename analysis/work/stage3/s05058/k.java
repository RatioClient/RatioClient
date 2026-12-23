package net.badlion.clientcommon.cef;
import mc.*;

import java.io.InputStream;
import net.badlion.a.aBP;
import net.badlion.clientcommon.util.x;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.cef.browser.CefBrowser;
import org.cef.browser.CefFrame;
import org.cef.callback.CefSchemeHandlerFactory;
import org.cef.handler.CefResourceHandler;
import org.cef.network.CefRequest;

public class k implements CefSchemeHandlerFactory {
   private static final Logger LOGGER = LogManager.getLogger(k.class);

   @aBP
   public CefResourceHandler create(CefBrowser var1, CefFrame var2, String var3, CefRequest var4) {
      if (var4.getURL().startsWith("http://blcinternal/")) {
         String var5 = var4.getURL().substring("http://blcinternal/".length());
         LOGGER.info("Requesting {}", var5);
         l var6 = l.getMimeType(var5);
         if (var6 == null) {
            LOGGER.info("could not resolve mimetype {}", var5);
            return null;
         }

         try (InputStream var7 = x.getResourceAsStream("assets/webviews/" + var5)) {
            if (var7 == null) {
               LOGGER.error("Failed to find {}", "assets/webviews/" + var5);
               return null;
            }

            byte[] var9 = IOUtils.toByteArray(var7);
            return new j(var9, var6);
         } catch (Throwable var23) {
            LOGGER.error("Error loading a local resource", var23);
         }
      }

      return null;
   }
}
