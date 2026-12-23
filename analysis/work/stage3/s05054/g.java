package net.badlion.clientcommon.cef;
import mc.*;

import net.badlion.a.aBP;
import org.cef.browser.BLBrowser;
import org.cef.browser.CefBrowser;
import org.cef.browser.CefFrame;
import org.cef.handler.CefDisplayHandlerAdapter;

class g extends CefDisplayHandlerAdapter {
   g(net.badlion.clientcommon.cef.b var1) {
      this.nd = var1;
   }

   @aBP
   public void onAddressChange(CefBrowser var1, CefFrame var2, String var3) {
      if (var1 instanceof BLBrowser) {
         ((BLBrowser)var1).addressChanged(var3);
      }
   }
}
