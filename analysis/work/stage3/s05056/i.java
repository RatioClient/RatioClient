package net.badlion.clientcommon.cef;
import mc.*;

import java.util.Set;
import net.badlion.a.aBP;
import org.cef.browser.CefBrowser;
import org.cef.handler.CefFocusHandlerAdapter;

class i extends CefFocusHandlerAdapter {
   i(net.badlion.clientcommon.cef.b var1, Set var2) {
      this.nd = var1;
      this.ne = var2;
   }

   @aBP
   public void onGotFocus(CefBrowser var1) {
      if (!this.ne.contains(var1)) {
         this.ne.add(var1);
         var1.setFocus(true);
      }
   }

   @aBP
   public void onTakeFocus(CefBrowser var1, boolean var2) {
      this.ne.remove(var1);
   }
}
