package org.cef.browser;
import mc.*;

import java.awt.Point;
import java.awt.Rectangle;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.function.Consumer;
import net.badlion.a.IP;
import net.badlion.a.IQ;
import net.badlion.a.Kb;
import net.badlion.a.db;
import net.badlion.a.gG;
import net.badlion.clientcommon.util.G;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.cef.callback.CefDragData;
import org.cef.handler.CefRenderHandler;
import org.cef.handler.CefScreenInfo;
import org.lwjgl.BufferUtils;

public class BLBrowserRenderer implements CefRenderHandler {
   private static final Logger LOGGER = LogManager.getLogger(BLBrowserRenderer.class);
   private final Rectangle viewRect;
   private final IP baseTexture;
   private IP popupTexture;
   private int bufferWidth;
   private int bufferHeight;
   private ByteBuffer buffer;
   private String lastPaintDomain;
   private int popupX;
   private int popupY;
   private gG.a cursorType = gG.a.NORMAL;

   public BLBrowserRenderer(int var1, int var2) {
      var1 = Math.round(var1 / Kb.DISPLAY_MULTIPLIER);
      var2 = Math.round(var2 / Kb.DISPLAY_MULTIPLIER);
      this.viewRect = new Rectangle(0, 0, var1, var2);
      this.baseTexture = new IP();
   }

   public void setWidthHeight(int var1, int var2) {
      var1 = Math.round(var1 / Kb.DISPLAY_MULTIPLIER);
      var2 = Math.round(var2 / Kb.DISPLAY_MULTIPLIER);
      this.viewRect.setBounds(0, 0, var1, var2);
   }

   public Rectangle getViewRect(CefBrowser var1) {
      return this.viewRect;
   }

   public boolean getScreenInfo(CefBrowser var1, CefScreenInfo var2) {
      var2.Set(Kb.DISPLAY_MULTIPLIER, 8, 24, false, this.viewRect, this.viewRect);
      return true;
   }

   public Point getScreenPoint(CefBrowser var1, Point var2) {
      return null;
   }

   public void onPopupShow(CefBrowser var1, boolean var2) {
      if (!var2 && this.popupTexture != null) {
         LOGGER.info("Freeing popup texture");
         this.popupTexture.free();
         this.popupTexture = null;
      }
   }

   public void onPopupSize(CefBrowser var1, Rectangle var2) {
      this.popupX = var2.x;
      this.popupY = var2.y;
   }

   public void onPaint(CefBrowser var1, boolean var2, Rectangle[] var3, ByteBuffer var4, int var5, int var6) {
      if (var1 instanceof BLBrowser) {
         try {
            String var7 = new URI(var1.getURL()).getHost();
            if (var7 == null) {
               var7 = "";
            }

            if (!var7.equals(this.lastPaintDomain)) {
               LOGGER.info("Paint domain changed old {} new {}", this.lastPaintDomain, var7);
               BLBrowser var8 = (BLBrowser)var1;
               if (var8.getAwaitingPaintDomainChange()) {
                  var8.setAwaitingPaintDomainChange(false);
               }

               this.lastPaintDomain = var7;
            }
         } catch (URISyntaxException var15) {
            return;
         }

         if (db.minecraft.isMainThread()) {
            if (var2 && this.popupTexture == null) {
               LOGGER.info("Creating popup texture");
               this.popupTexture = new IP();
            }

            G.a(var3, var4, var5, var6, var2 ? this.popupTexture : this.baseTexture);
         } else {
            if (this.bufferWidth != var5 || this.bufferHeight != var6) {
               this.bufferWidth = var5;
               this.bufferHeight = var6;
               this.buffer = BufferUtils.createByteBuffer(var5 * var6 * 4);
            }

            for (Rectangle var10 : var3) {
               if (var10.width == var5) {
                  int var19 = (var10.y * var5 + var10.x) * 4;
                  int var20 = var10.width * var10.height * 4;
                  ((Buffer)var4).limit(var19 + var20);
                  ((Buffer)var4).position(var19);
                  ((Buffer)this.buffer).position(var19);
                  this.buffer.put(var4);
               } else {
                  int var11 = var10.width * 4;
                  int var12 = 0;

                  for (int var13 = var10.height; var12 < var13; var12++) {
                     int var14 = ((var12 + var10.y) * var5 + var10.x) * 4;
                     ((Buffer)var4).limit(var14 + var11);
                     ((Buffer)var4).position(var14);
                     ((Buffer)this.buffer).position(var14);
                     this.buffer.put(var4);
                  }
               }
            }

            ((Buffer)this.buffer).clear();
            ((Buffer)var4).clear();
            ByteBuffer var17 = this.buffer.slice();
            db.minecraft.q(() -> {
               if (var2 && this.popupTexture == null) {
                  LOGGER.info("Creating popup texture");
                  this.popupTexture = new IP();
               }

               G.a(var3, var17, var5, var6, var2 ? this.popupTexture : this.baseTexture);
            });
         }
      }
   }

   public void addOnPaintListener(Consumer<CefPaintEvent> var1) {
   }

   public void setOnPaintListener(Consumer<CefPaintEvent> var1) {
   }

   public void removeOnPaintListener(Consumer<CefPaintEvent> var1) {
   }

   public boolean onCursorChange(CefBrowser var1, int var2) {
      gG.a var3 = IQ.bw(var2);
      LOGGER.info("Change cursor {} {}", var3.name(), var2);
      this.cursorType = var3;
      return true;
   }

   public gG.a getCursorType() {
      return this.cursorType;
   }

   public boolean startDragging(CefBrowser var1, CefDragData var2, int var3, int var4, int var5) {
      return false;
   }

   public void updateDragCursor(CefBrowser var1, int var2) {
   }

   public IP getBaseTexture() {
      return this.baseTexture;
   }

   public IP getPopupTexture() {
      return this.popupTexture;
   }

   public int getPopupX() {
      return this.popupX;
   }

   public int getPopupY() {
      return this.popupY;
   }

   public void free() {
      this.baseTexture.free();
      if (this.popupTexture != null) {
         this.popupTexture.free();
      }
   }
}
