package net.badlion.clientcommon.cef;
import mc.*;

import net.badlion.a.aBP;
import org.cef.browser.CefBrowser;
import org.cef.browser.CefFrame;
import org.cef.handler.CefLoadHandlerAdapter;
import org.cef.network.CefRequest.TransitionType;

class h extends CefLoadHandlerAdapter {
   h(net.badlion.clientcommon.cef.b var1) {
      this.nd = var1;
   }

   @aBP
   public void onLoadStart(CefBrowser var1, CefFrame var2, TransitionType var3) {
      var1.setFocus(true);
   }
}
