package net.badlion.a;
import mc.*;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicReference;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aIv {
   private static final Logger LOGGER = LogManager.getLogger(aIv.class);
   public static Integer cBv = 1;
   private final AtomicReference<net.badlion.clientcommon.util.cx<List<String>>> cBw = new AtomicReference<>(null);
   private final AtomicReference<Pair<aID, net.badlion.clientcommon.util.cx<List<aIM>>>> cBx = new AtomicReference<>(null);
   public final BlockingQueue<aIM> cBy = new LinkedBlockingQueue<>();
   public final BlockingQueue<aIM.a> cBz = new LinkedBlockingQueue<>();
   public final BlockingQueue<aIM> cBA = new LinkedBlockingQueue<>();

   public aIv() {
      Thread var1 = new Thread(new aIw(this), "RP24-Native-Thread");
      var1.setDaemon(true);
      var1.start();
      var1 = new Thread(new aIx(this), "RP24-Thumbnail-Thread");
      var1.setDaemon(true);
      var1.start();
      var1 = new Thread(new aIz(this), "RP24-Screenshot-Thread");
      var1.setDaemon(true);
      var1.start();
      var1 = new Thread(new aIB(this), "RP24-Download-Thread");
      var1.setDaemon(true);
      var1.start();
   }

   public void R(net.badlion.clientcommon.util.cx<List<String>> var1) {
      this.cBw.set(var1);
   }

   public void a(aID var1, net.badlion.clientcommon.util.cx<List<aIM>> var2) {
      this.cBx.set(Pair.of(var1, var2));
   }

   private void aN(List<aIM> var1) {
      for (aIM var3 : var1) {
         JsonArray var4 = (JsonArray)db.iR.fromJson(var3.tags, JsonArray.class);
         StringBuilder var5 = new StringBuilder();
         boolean var6 = true;

         for (JsonElement var8 : var4) {
            if (!var6) {
               var5.append(" ");
            }

            var5.append("#").append(var8.getAsString().replace(" ", ""));
            var6 = false;
         }

         var3.tags = var5.toString();
      }
   }
}
