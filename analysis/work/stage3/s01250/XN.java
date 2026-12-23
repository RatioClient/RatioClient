package net.badlion.a;
import mc.*;

import com.google.gson.JsonElement;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

class XN implements Runnable {
   XN(XK var1, File var2, String var3) {
      this.aPL = var1;
      this.acT = var2;
      this.aPM = var3;
   }

   @Override
   public void run() {
      JsonElement var1 = XK.a(this.aPL, this.acT);
      XK.aki().set(false);
      switch (var1.getAsJsonObject().get("code").getAsInt()) {
         case -8:
            db.getInstance()
               .fJ()
               .a(
                  new aHI()
                     .lM(LC.b("Error"))
                     .lN(LC.b("Error uploading screenshot: {0}. Something is wrong with your connection.", var1.getAsJsonObject().get("code").getAsInt()))
                     .a(aHH.a.ERROR)
                     .aC(3000L)
                     .byS()
               );
            break;
         case 0:
            try {
               String var2 = var1.getAsJsonObject().get("link").getAsString();
               this.aPL
                  .s(
                     LC.b("Click to tweet screenshot: {0}", this.aPM),
                     "https://twitter.com/intent/tweet?url="
                        + URLEncoder.encode(var2, "UTF-8")
                        + "&via=BadlionClient&text=Check%20this%20out&hashtags=BadlionClient%2CBadlion"
                  );
            } catch (UnsupportedEncodingException var3) {
               var3.printStackTrace();
            }
            break;
         default:
            db.getInstance()
               .fJ()
               .a(
                  new aHI()
                     .lM(LC.b("Error"))
                     .lN(LC.b("Error uploading screenshot: {0}.", var1.getAsJsonObject().get("code").getAsInt()))
                     .a(aHH.a.ERROR)
                     .aC(3000L)
                     .byS()
               );
      }
   }
}
