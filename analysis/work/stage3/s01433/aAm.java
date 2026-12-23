package net.badlion.a;
import mc.*;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.File;

class aAm implements Runnable {
   aAm(aAj var1, String var2, File var3) {
      this.cqe = var1;
      this.FN = var2;
      this.cqi = var3;
   }

   @Override
   public void run() {
      try {
         JsonObject var1 = new JsonObject();
         var1.addProperty("name", this.FN);
         var1.addProperty("path", this.cqi.getPath());
         var1.addProperty("type", "skin");
         String var2 = db.getInstance().getWrapper().uploadImage(var1.toString());
         JsonElement var3 = new JsonParser().parse(var2);
         switch (var3.getAsJsonObject().get("code").getAsInt()) {
            case -3000:
               aAj.vV().error("Error uploading skin image: " + var3.getAsJsonObject().get("code").getAsInt());
               db.getInstance()
                  .fJ()
                  .a(
                     new aHI()
                        .lM(LC.b("Error"))
                        .lN(LC.b("Error uploading skin image: {0}. You don't have insider", var3.getAsJsonObject().get("code").getAsInt()))
                        .a(aHH.a.ERROR)
                        .aC(3000L)
                        .byS()
                  );
               break;
            case -2002:
               aAj.vV().error("Error uploading skin image: " + var3.getAsJsonObject().get("code").getAsInt());
               db.getInstance()
                  .fJ()
                  .a(
                     new aHI()
                        .lM(LC.b("Error"))
                        .lN(LC.b("Error uploading skin image: {0}. Image too large (1024x1024 MAX)", var3.getAsJsonObject().get("code").getAsInt()))
                        .a(aHH.a.ERROR)
                        .aC(3000L)
                        .byS()
                  );
               break;
            case -2001:
               aAj.vV().error("Error uploading skin image: " + var3.getAsJsonObject().get("code").getAsInt());
               db.getInstance()
                  .fJ()
                  .a(
                     new aHI()
                        .lM(LC.b("Error"))
                        .lN(LC.b("Error uploading skin image: {0}. Invalid image", var3.getAsJsonObject().get("code").getAsInt()))
                        .a(aHH.a.ERROR)
                        .aC(3000L)
                        .byS()
                  );
               break;
            case -1204:
               aAj.vV().error("Error uploading skin image: " + var3.getAsJsonObject().get("code").getAsInt());
               db.getInstance()
                  .fJ()
                  .a(
                     new aHI()
                        .lM(LC.b("Error"))
                        .lN(
                           LC.b(
                              "Error uploading skin image: {0}. Uploading skins too fast. Limit of 3 per 3 hours.",
                              var3.getAsJsonObject().get("code").getAsInt()
                           )
                        )
                        .a(aHH.a.ERROR)
                        .aC(3000L)
                        .byS()
                  );
               break;
            case -1002:
               aAj.vV().error("Error uploading skin image: " + var3.getAsJsonObject().get("code").getAsInt());
               db.getInstance()
                  .fJ()
                  .a(
                     new aHI()
                        .lM(LC.b("Error"))
                        .lN(
                           LC.b(
                              "Error uploading skin image: {0}. Image cannot contain nudity, this will get you banned.",
                              var3.getAsJsonObject().get("code").getAsInt()
                           )
                        )
                        .a(aHH.a.ERROR)
                        .aC(3000L)
                        .byS()
                  );
               break;
            case -8:
               aAj.vV().error("Error uploading skin image: " + var3.getAsJsonObject().get("code").getAsInt() + ". Something is wrong with your connection.");
               db.getInstance()
                  .fJ()
                  .a(
                     new aHI()
                        .lM(LC.b("Error"))
                        .lN(LC.b("Error uploading skin image: {0}. Something is wrong with your connection", var3.getAsJsonObject().get("code").getAsInt()))
                        .a(aHH.a.ERROR)
                        .aC(3000L)
                        .byS()
                  );
               break;
            case 0:
               String var4 = var3.getAsJsonObject().get("link").getAsString();
               aAj.vV().debug("Uploaded skin link: " + var4);
               db.getInstance().fJ().a(new aHI().lM(LC.b("Skin upload completed")).lN(LC.b("Uploaded skin successfully")).a(aHH.a.SUCCESS).aC(3000L).byS());
               break;
            default:
               aAj.vV().error("Error uploading skin image: " + var3.getAsJsonObject().get("code").getAsInt());
               db.getInstance()
                  .fJ()
                  .a(
                     new aHI()
                        .lM(LC.b("Error"))
                        .lN(LC.b("Error uploading skin image: {0}.", var3.getAsJsonObject().get("code").getAsInt()))
                        .a(aHH.a.ERROR)
                        .aC(3000L)
                        .byS()
                  );
         }
      } catch (Exception var5) {
         aAj.vV().warn("Something went wrong while uploading a skin image! " + var5.getMessage(), var5);
      }

      wQ var6 = db.getInstance().fI().r(wQ.class);
      if (var6 != null) {
         var6.xW();
      }

      aAj.d(this.cqe).set(false);
   }
}
