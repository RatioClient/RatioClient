package org.cef.browser;
import mc.*;

import java.awt.Component;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.cef.CefBrowserSettings;
import org.cef.CefClient;
import org.cef.handler.CefRenderHandler;
import org.cef.handler.CefScreenInfo;

public class BLBrowser extends CefBrowser_N {
   private static final Logger LOGGER = LogManager.getLogger(BLBrowser.class);
   private final BLBrowserRenderer customBrowserRenderer;
   private String currentURL;
   private boolean deleted = false;
   private boolean awaitingPaintDomainChange;
   private boolean settingFocus = false;
   private final List<Runnable> closeListeners = new ArrayList<>();
   private final List<Consumer<String>> addressChangeListeners = new ArrayList<>();
   private boolean willClose = false;

   public static CefBrowserSettings getDefaultBrowserSettings() {
      CefBrowserSettings var0 = new CefBrowserSettings();
      var0.windowless_frame_rate = 120;
      return var0;
   }

   public BLBrowser(CefClient var1, String var2, int var3, int var4) {
      super(var1, var2, null, null, null, getDefaultBrowserSettings());
      this.currentURL = var2;
      this.customBrowserRenderer = new BLBrowserRenderer(var3, var4);
      this.createImmediately();
      this.setCloseAllowed();
   }

   public void setWidthHeight(int var1, int var2) {
      this.customBrowserRenderer.setWidthHeight(var1, var2);
      Rectangle var3 = this.customBrowserRenderer.getViewRect(this);
      this.wasResized(var3.width, var3.height);
   }

   public void loadURL(String var1) {
      this.currentURL = var1;
      super.loadURL(var1);
   }

   public CefRenderHandler getRenderHandler() {
      return this.customBrowserRenderer;
   }

   public BLBrowserRenderer getCustomBrowserRenderer() {
      return this.customBrowserRenderer;
   }

   protected CefBrowser_N createDevToolsBrowser(CefClient var1, String var2, CefRequestContext var3, CefBrowser_N var4, Point var5) {
      return null;
   }

   public void createImmediately() {
      this.createBrowser(this.getClient(), 0L, this.currentURL, true, true, null, null);
   }

   public Component getUIComponent() {
      return null;
   }

   public CompletableFuture<BufferedImage> createScreenshot(boolean var1) {
      return null;
   }

   public void fireMouseEvent(MouseEvent var1) {
      this.sendMouseEvent(var1);
   }

   public void fireKeyboardEvent(KeyEvent var1) {
      this.sendKeyEvent(var1);
   }

   public void fireMouseWheelEvent(MouseWheelEvent var1) {
      this.sendMouseWheelEvent(var1);
   }

   public boolean getScreenInfo(CefBrowser var1, CefScreenInfo var2) {
      return this.customBrowserRenderer.getScreenInfo(var1, var2);
   }

   public boolean getAwaitingPaintDomainChange() {
      return this.awaitingPaintDomainChange;
   }

   public void setAwaitingPaintDomainChange(boolean var1) {
      LOGGER.info("Setting awaitingPaintDomainChange {}", var1);
      this.awaitingPaintDomainChange = var1;
   }

   public String getCurrentURL() {
      return this.currentURL;
   }

   public void setFocus(boolean var1) {
      if (this.settingFocus) {
         LOGGER.info("Set focus caught recursion");
      } else {
         try {
            this.settingFocus = true;
            super.setFocus(var1);
         } finally {
            this.settingFocus = false;
         }
      }
   }

   public boolean isClosed() {
      return super.isClosed();
   }

   public synchronized boolean doClose() {
      this.willClose = true;

      for (Runnable var2 : this.closeListeners) {
         var2.run();
      }

      return super.doClose();
   }

   public boolean willClose() {
      return this.willClose;
   }

   public void addBrowserCloseListener(Runnable var1) {
      this.closeListeners.add(var1);
   }

   public void addAddressChangeListener(Consumer<String> var1) {
      this.addressChangeListeners.add(var1);
   }

   public void addressChanged(String var1) {
      for (Consumer var3 : this.addressChangeListeners) {
         var3.accept(var1);
      }
   }

   public void close(boolean var1) {
      if (!this.deleted) {
         LOGGER.info("Cleaning up browser resources");
         this.deleted = true;
         this.customBrowserRenderer.free();
      }

      super.close(var1);
   }
}
