package net.optifine.player;
import mc.*;


import java.util.HashMap;
import java.util.Map;
import net.badlion.a.db;
import net.optifine.http.FileDownloadThread;
import net.optifine.player.PlayerConfiguration;
import net.optifine.http.HttpUtils;
import net.optifine.player.PlayerConfigurationReceiver;

public class PlayerConfigurations {
   private static Map mapConfigurations = null;
   private static boolean reloadPlayerItems = Boolean.getBoolean("player.models.reload");
   private static long timeReloadPlayerItemsMs = System.currentTimeMillis();

   public static void renderPlayerItems(bbj var0, bet var1, float var2, float var3) {
      PlayerConfiguration var4 = getPlayerConfiguration(var1);
      if (var4 != null) {
         var4.renderPlayerItems(var0, var1, var2, var3);
      }
   }

   public static synchronized PlayerConfiguration getPlayerConfiguration(bet var0) {
      if (reloadPlayerItems && System.currentTimeMillis() > timeReloadPlayerItemsMs + 5000L) {
         bew var1 = ave.A().h;
         if (var1 != null) {
            setPlayerConfiguration(var1.getNameClear(), (PlayerConfiguration)null);
            timeReloadPlayerItemsMs = System.currentTimeMillis();
         }
      }

      String var5 = var0.getNameClear();
      if (var5 == null) {
         return null;
      } else {
         PlayerConfiguration var2 = (PlayerConfiguration)getMapConfigurations().get(var5);
         if (var2 == null) {
            var2 = new PlayerConfiguration();
            getMapConfigurations().put(var5, var2);
            PlayerConfigurationReceiver var3 = new PlayerConfigurationReceiver(var5);
            String var4 = HttpUtils.getPlayerItemsUrl() + "/users/" + var5 + ".cfg";
            db.jp.Mc().execute(new FileDownloadThread(var4, var3));
         }

         return var2;
      }
   }

   public static synchronized void setPlayerConfiguration(String var0, PlayerConfiguration var1) {
      getMapConfigurations().put(var0, var1);
   }

   private static Map getMapConfigurations() {
      if (mapConfigurations == null) {
         mapConfigurations = new HashMap();
      }

      return mapConfigurations;
   }
}
