package net.badlion.a;
import mc.*;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

class aIB implements Runnable {
   aIB(aIv var1) {
      this.cBB = var1;
   }

   @Override
   public void run() {
      while (true) {
         aIM var1;
         try {
            var1 = this.cBB.cBA.take();
         } catch (InterruptedException var54) {
            return;
         }

         if (!var1.downloading) {
            var1.downloading = true;
            aID var2 = new aID();
            var2.requestType = aIC.GET_RESOURCE_PACK_DOWNLOAD_URL;
            var2.packId = var1.rp_id;
            String var3 = db.getInstance().getWrapper().contactOnlineResourcePacks(db.iR.toJson(var2));
            aIG var4 = (aIG)db.iR.fromJson(var3, aIG.class);
            if (!var4.success) {
               aIv.eR().error("Failed to get download url for pack " + var1.rp_id + " : " + var4.reason);
               var1.downloaded = false;
            } else {
               String var5 = var4.downloadUrl;
               HttpURLConnection var6 = null;

               try {
                  var6 = (HttpURLConnection)new URL(var5).openConnection();
                  var6.addRequestProperty("User-Agent", "Badlion Client");
                  File var7 = new File(db.minecraft.UZ().acF(), var1.ingame_name + ".tmp");

                  try (
                     FileOutputStream var8 = new FileOutputStream(var7);
                     InputStream var10 = var6.getInputStream();
                  ) {
                     byte[] var12 = new byte[1024];

                     int var13;
                     for (int var14 = 0; (var13 = var10.read(var12)) > 0; var1.downloadProgress = (int)(var14 * 100L / var1.size)) {
                        var8.write(var12, 0, var13);
                        var14 += var13;
                     }
                  }

                  if (!var7.renameTo(new File(db.minecraft.UZ().acF(), var1.ingame_name + ".zip"))) {
                     aIv.eR().warn("Failed to rename tmp file for pack : " + var1.rp_id);
                  }

                  var1.downloaded = true;
               } catch (Exception var59) {
                  aIv.eR().error("Failed to download resource pack ( " + var5 + " ) " + var1.rp_id + " : " + var59.getMessage(), var59);
                  var1.downloaded = false;
               } finally {
                  if (var6 != null) {
                     var6.disconnect();
                  }
               }
            }
         }
      }
   }
}
