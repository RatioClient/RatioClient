package net.badlion.clientcommon.cef;
import mc.*;

import net.badlion.a.aBP;
import org.cef.callback.CefCallback;
import org.cef.handler.CefResourceHandler;
import org.cef.misc.IntRef;
import org.cef.misc.StringRef;
import org.cef.network.CefRequest;
import org.cef.network.CefResponse;

public class j implements CefResourceHandler {
   byte[] data;
   int nf = 0;
   l ng;

   public j(byte[] var1, l var2) {
      this.data = var1;
      this.ng = var2;
   }

   @aBP
   public boolean processRequest(CefRequest var1, CefCallback var2) {
      var2.Continue();
      return true;
   }

   @aBP
   public void getResponseHeaders(CefResponse var1, IntRef var2, StringRef var3) {
      var1.setMimeType(this.ng.getMimeType());
      var1.setStatus(200);
      var2.set(this.data.length);
   }

   @aBP
   public boolean readResponse(byte[] var1, int var2, IntRef var3, CefCallback var4) {
      int var5 = Math.min(this.data.length - this.nf, var2);
      if (var5 == 0) {
         var3.set(0);
         return false;
      } else {
         var3.set(var5);
         System.arraycopy(this.data, this.nf, var1, 0, var5);
         this.nf += var5;
         return true;
      }
   }

   @aBP
   public void cancel() {
   }
}
