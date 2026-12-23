package net.badlion.a;
import mc.*;

import java.awt.Component;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.lang.reflect.Field;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.function.Consumer;
import org.apache.commons.lang3.SystemUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.cef.browser.BLBrowser;
import org.cef.browser.BLBrowserRenderer;

public class IL<T extends IL<T>> extends zu<T> {
   private static final Logger LOGGER = LogManager.getLogger(IL.class);
   private static final Field alw;
   private final BLBrowser alx;
   private final Component aly = new IM(this);
   private int alz = -1;
   private int alA = -1;
   private boolean deleted = false;
   private int alB = -1;
   private char alC;
   private final boolean[] alD = new boolean[3];

   public IL(String var1) {
      if (!net.badlion.clientcommon.cef.b.enabled()) {
         throw new RuntimeException("A developer forgot to check for Web capabilities");
      } else {
         this.c(Kc.RENDER);
         this.c(Kc.MOUSE_MOVE);
         this.c(Kc.MOUSE_ACTION);
         this.c(Kc.MOUSE_SCROLL);
         this.c(Kc.KEY_PRESS);
         this.c(Kc.KEY_RELEASE);
         this.c(Kc.CURSOR_TYPE);
         this.alx = net.badlion.clientcommon.cef.b.gB().z(var1);
         String var2 = this.alx.getCurrentURL();
         if (var2 == null || !var2.equals(var1)) {
            LOGGER.info("URL changed {}", var1);
            this.alx.loadURL(var1);
            if (var2 == null) {
               this.alx.setAwaitingPaintDomainChange(true);
               return;
            }

            try {
               String var3 = new URI(var2).getHost();
               String var4 = new URI(var1).getHost();
               if (var3 != null && !var3.equals(var4)) {
                  this.alx.setAwaitingPaintDomainChange(true);
               } else {
                  LOGGER.info("Loading same domain don't wait for paint domain change");
               }
            } catch (URISyntaxException var5) {
               throw new RuntimeException(var5);
            }
         }
      }
   }

   @Override
   public void init() {
      super.init();
      yQ.bc(true);
      db.minecraft.dw(true);
   }

   @Override
   public boolean a(int var1, int var2, int var3, Kd.a var4) {
      if (this.alx == null) {
         return false;
      } else {
         var1 = (int)(var1 - this.x);
         var2 = (int)(var2 - this.y);
         if (!this.ak(var1, var2)) {
            return false;
         } else {
            var1 = Math.round(var1 / Kb.DISPLAY_MULTIPLIER);
            var2 = Math.round(var2 / Kb.DISPLAY_MULTIPLIER);
            if (var4 == Kd.a.PRESS) {
               if (var3 >= 0 && var3 <= 2) {
                  this.alD[var3] = true;
               }

               this.alx.fireMouseEvent(new MouseEvent(this.aly, 501, System.currentTimeMillis(), this.GF(), var1, var2, 1, false, this.bv(var3)));
               return true;
            } else if (var4 == Kd.a.RELEASE) {
               if (var3 >= 0 && var3 <= 2) {
                  this.alD[var3] = false;
               }

               this.alx.fireMouseEvent(new MouseEvent(this.aly, 502, System.currentTimeMillis(), this.GF(), var1, var2, 1, false, this.bv(var3)));
               return true;
            } else {
               return false;
            }
         }
      }
   }

   @Override
   public gG.a B(int var1, int var2) {
      return this.alx.getCustomBrowserRenderer().getCursorType();
   }

   @Override
   public boolean aj(int var1) {
      if (this.alx == null) {
         return false;
      } else {
         int var2 = this.Bm();
         int var3 = this.Bn();
         int var4 = var2 - (int)this.x;
         int var5 = var3 - (int)this.y;
         if (!this.ak(var4, var5)) {
            return false;
         } else {
            var4 = Math.round(var4 / Kb.DISPLAY_MULTIPLIER);
            var5 = Math.round(var5 / Kb.DISPLAY_MULTIPLIER);
            this.alx.fireMouseWheelEvent(new MouseWheelEvent(this.aly, 507, System.currentTimeMillis(), 0, var4, var5, 0, false, 0, 1, var1));
            return true;
         }
      }
   }

   private boolean ak(int var1, int var2) {
      return var1 >= 0 && var2 >= 0 && var1 < this.width && var2 < this.height;
   }

   @Override
   public void G(int var1, int var2) {
      if (this.alx != null) {
         var1 = (int)(var1 - this.x);
         var2 = (int)(var2 - this.y);
         if (this.ak(var1, var2)) {
            var1 = Math.round(var1 / Kb.DISPLAY_MULTIPLIER);
            var2 = Math.round(var2 / Kb.DISPLAY_MULTIPLIER);
            this.alx.fireMouseEvent(new MouseEvent(this.aly, 503, System.currentTimeMillis(), this.GF(), var1, var2, 0, false, 0));
         }
      }
   }

   @Override
   public boolean a(char var1, int var2, boolean var3) {
      if (this.alx == null) {
         return false;
      } else if (var2 < 0) {
         return false;
      } else {
         if (db.getInstance().fr().is1_16AndUp()) {
            if (!var3) {
               if (this.alB != -1) {
                  this.b('\u0000', var2, true);
               }

               this.alB = var2;
            } else {
               this.b(var1, this.alB, true);
               this.alC = var1;
               this.alB = -1;
            }
         } else {
            this.b(var1, var2, true);
         }

         return true;
      }
   }

   @Override
   public boolean e(char var1, int var2) {
      return this.alx == null ? false : this.b(var1, var2, false);
   }

   public boolean b(char var1, int var2, boolean var3) {
      if (var2 < 0) {
         return false;
      } else {
         Xv.a var4 = db.jG.dL(var2);
         if (var4 == Xv.a.KEY_UNKNOWN) {
            return false;
         } else {
            IN.a var5 = new IN.a(var4, var1, var2);
            if (var1 != 0) {
               IN.a(var5);
            }

            var4 = var5.alF;
            var2 = var5.alH;
            var1 = var5.alG;
            int var6 = IN.i(var4);
            int var7 = this.GE();
            if (var3) {
               KeyEvent var8 = new KeyEvent(this.aly, 401, System.currentTimeMillis(), var7, var6, var1);
               a(var8, var2);
               this.alx.fireKeyboardEvent(var8);
               if (var1 != 0) {
                  var8 = new KeyEvent(this.aly, 400, System.currentTimeMillis(), var7, 0, var1);
                  a(var8, var2);
                  this.alx.fireKeyboardEvent(var8);
               }
            } else {
               if (var1 == 0) {
                  var1 = this.alC;
               }

               KeyEvent var13 = new KeyEvent(this.aly, 402, System.currentTimeMillis(), var7, var6, var1);
               a(var13, var2);
               this.alx.fireKeyboardEvent(var13);
            }

            return true;
         }
      }
   }

   public int GE() {
      short var1 = 0;
      if (db.jG.k(Xv.a.KEY_LSHIFT) || db.jG.k(Xv.a.KEY_RSHIFT)) {
         var1 = 64;
      }

      if (db.jG.k(Xv.a.KEY_LCONTROL) || db.jG.k(Xv.a.KEY_RCONTROL)) {
         var1 |= 128;
      }

      if (db.jG.k(Xv.a.KEY_LALT) || db.jG.k(Xv.a.KEY_RALT)) {
         var1 |= 512;
      }

      return var1;
   }

   private int bv(int var1) {
      if (var1 == 0) {
         return 1;
      } else if (var1 == 1) {
         return 3;
      } else {
         return var1 == 2 ? 2 : 0;
      }
   }

   private int GF() {
      short var1 = 0;
      if (this.alD[0]) {
         var1 = 1024;
      }

      if (this.alD[1]) {
         var1 |= 4096;
      }

      if (this.alD[2]) {
         var1 |= 2048;
      }

      return var1;
   }

   @Override
   public void a(IR var1) {
      if (!this.deleted && this.width != 0.0F && this.height != 0.0F) {
         if (this.alz == -1 || this.alA == -1 || this.alz != (int)this.width || this.alA != (int)this.height) {
            this.alz = (int)this.width;
            this.alA = (int)this.height;
            this.alx.setWidthHeight(this.alz, this.alA);
         }

         BLBrowserRenderer var2 = this.alx.getCustomBrowserRenderer();
         IP var3 = var2.getBaseTexture();
         IP var4 = var2.getPopupTexture();
         if (var3.Da() != -1) {
            if (this.alB != -1) {
               this.b('\u0000', this.alB, true);
               this.alB = -1;
               this.alC = 0;
            }

            if (!this.alx.getAwaitingPaintDomainChange()) {
               float var5 = Math.round(this.x);
               float var6 = Math.round(this.y);
               db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
               db.iW.cw(var3.Da());
               db.iY.drawScaledCustomSizeModalRect(var5, var6, 0.0F, 0.0F, 1.0, 1.0, this.width, this.height, 1.0F, 1.0F);
               if (var4 != null && var4.Da() != -1) {
                  db.iW.cw(var4.Da());
                  float var7 = var5 + var2.getPopupX();
                  float var8 = var6 + var2.getPopupY();
                  int var9 = var4.getWidth();
                  int var10 = var4.getHeight();
                  db.iY.drawScaledCustomSizeModalRect(var7, var8, 0.0F, 0.0F, 1.0, 1.0, var9, var10, 1.0F, 1.0F);
               }

               db.iW.cw(0);
            }
         }
      }
   }

   @Override
   public void nQ() {
      if (this.alx != null) {
         this.deleted = true;
         net.badlion.clientcommon.cef.b.gB().a(this.alx);
         db.minecraft.dw(false);
         yQ.bc(false);
      }
   }

   public IL<T> g(Runnable var1) {
      this.alx.addBrowserCloseListener(var1);
      return this;
   }

   public IL<T> a(Consumer<String> var1) {
      this.alx.addAddressChangeListener(var1);
      return this;
   }

   public void a(dB var1) {
      net.badlion.clientcommon.cef.a.gz().a(this.alx, var1);
   }

   public static void a(KeyEvent var0, int var1) {
      try {
         if (!SystemUtils.IS_OS_WINDOWS) {
            return;
         }

         alw.setInt(var0, db.jG.dN(var1));
      } catch (Throwable var3) {
         LOGGER.error("Failed to set scan code", var3);
      }
   }

   static {
      try {
         alw = KeyEvent.class.getDeclaredField("scancode");
         alw.setAccessible(true);
      } catch (NoSuchFieldException var1) {
         throw new RuntimeException(var1);
      }
   }
}
