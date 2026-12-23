package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class afN {
   private static final Logger LOGGER = LogManager.getLogger(afN.class);
   private static final Map<String, gN> bca = new HashMap<>();

   private afN() {
   }

   private static void A(String var0, String var1) {
      bca.put(var0, gO.b(var0, var1).oN());
   }

   public static String b(afK var0) {
      gN var1 = bca.get(var0.aya());
      if (var1 != null) {
         return var1.nz();
      } else if (var0.yQ() != null) {
         var1 = gO.b(var0.aya(), var0.yQ()).oJ().oN();
         bca.put(var0.aya(), var1);
         return var1.nz();
      } else {
         LOGGER.error("Missing texture reference {}", var0.aya());
         return var0.aya();
      }
   }

   static {
      A("arcade", "blc/textures/gui/quickplay/arcade.png");
      A("bedwars", "blc/textures/gui/quickplay/bedwars.png");
      A("blitz", "blc/textures/gui/quickplay/blitz.png");
      A("build_battle", "blc/textures/gui/quickplay/build_battle.png");
      A("classic", "blc/textures/gui/quickplay/classic.png");
      A("cvc", "blc/textures/gui/quickplay/cvc.png");
      A("duels", "blc/textures/gui/quickplay/duels.png");
      A("housing", "blc/textures/gui/quickplay/housing.png");
      A("murder", "blc/textures/gui/quickplay/murder.png");
      A("main_lobby", "blc/textures/gui/quickplay/main_lobby.png");
      A("mw", "blc/textures/gui/quickplay/mw.png");
      A("prototype", "blc/textures/gui/quickplay/prototype.png");
      A("skyblock", "blc/textures/gui/quickplay/skyblock.png");
      A("skywars", "blc/textures/gui/quickplay/skywars.png");
      A("smash_heroes", "blc/textures/gui/quickplay/smash_heroes.png");
      A("the_pit", "blc/textures/gui/quickplay/the_pit.png");
      A("tnt", "blc/textures/gui/quickplay/tnt.png");
      A("uhc", "blc/textures/gui/quickplay/uhc.png");
      A("warlords", "blc/textures/gui/quickplay/warlords.png");
   }
}
