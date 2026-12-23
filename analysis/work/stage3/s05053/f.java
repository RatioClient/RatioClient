package net.badlion.clientcommon.cef;
import mc.*;

import net.badlion.a.aBP;
import org.cef.browser.CefBrowser;
import org.cef.browser.CefFrame;
import org.cef.handler.CefLifeSpanHandlerAdapter;

class f extends CefLifeSpanHandlerAdapter {
   f(net.badlion.clientcommon.cef.b var1) {
      this.nd = var1;
   }

   @aBP
   public boolean onBeforePopup(CefBrowser var1, CefFrame var2, String var3, String var4) {
      return super.onBeforePopup(var1, var2, var3, var4);
   }

   @aBP
   public void onAfterCreated(CefBrowser var1) {
      net.badlion.clientcommon.cef.b.gH();
      a.gz().a(var1, new n(var1));
      super.onAfterCreated(var1);
   }

   @aBP
   public void onAfterParentChanged(CefBrowser var1) {
      super.onAfterParentChanged(var1);
   }

   @aBP
   public boolean doClose(CefBrowser var1) {
      return var1 == null ? false : var1.doClose();
   }

   @aBP
   public void onBeforeClose(CefBrowser var1) {
      net.badlion.clientcommon.cef.b.gI();
      var1.close(true);
   }
}
