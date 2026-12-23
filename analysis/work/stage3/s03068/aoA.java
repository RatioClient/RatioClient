package net.badlion.a;
import mc.*;

import java.io.BufferedReader;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.FishingData;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aoA extends aiP {
   private static final Logger LOGGER = LogManager.getLogger(aoA.class);
   private static final String bEp = "blc/skyblock/seaCreatures2.json";
   private final Set<String> bEq = new HashSet<>();
   private final Set<String> bEr = new HashSet<>();
   private final List<aoz> bEs = new ArrayList<>();

   public void aRB() {
      InputStream var1 = net.badlion.clientcommon.util.x.getResourceAsStream("blc/skyblock/seaCreatures2.json");
      if (var1 != null) {
         try (BufferedReader var2 = net.badlion.clientcommon.util.x.j(var1)) {
            Map var4 = (Map)db.iR.fromJson(var2, new aoB(this).getType());

            for (Entry var6 : var4.entrySet()) {
               FishingData.Event var7 = (FishingData.Event)var6.getKey();

               for (Entry var9 : ((Map)var6.getValue()).entrySet()) {
                  ((aoz)var9.getValue()).setId((String)var9.getKey());
                  this.bEs.add((aoz)var9.getValue());
                  var7.getSeaCreatures().add((aoz)var9.getValue());
               }
            }

            for (aoz var22 : this.bEs) {
               this.bEq.add(var22.aRA());
               if (var22.getRarity() == asF.LEGENDARY) {
                  this.bEr.add(var22.aRA());
               }
            }
         } catch (Exception var20) {
            LOGGER.error("An error occurred while trying to load the sea creatures file!", var20);
         }
      } else {
         LOGGER.error("Unable to load the sea creatures file!");
      }
   }

   public aoz ip(String var1) {
      return this.bEs.stream().filter(var1x -> var1x.aRA().equalsIgnoreCase(var1)).findFirst().orElse(null);
   }

   @aiG
   private void f(eO var1) {
      String var2 = var1.kE().ajo();
      if (this.bEq.contains(var2)) {
         ais.bhq.aFe().seaCreaturesKilled++;
         ais.bhq.save();
         if (aiP.getSkyblockAddons().legendarySeaCreatureWarning.isTrue() && this.bEr.contains(var2)) {
            db.minecraft.UP().b("random.orb", 1.0F, 0.5F);
            ais.bha.a(net.badlion.clientcommon.mods.misc.skyblockaddons.manager.u.a.LEGENDARY_SEA_CREATURE_WARNING, System.currentTimeMillis());
         }

         net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.c.a var3 = ais.bhK.aOh();
         if (var3 != null) {
            var3.fI(var3.aOn() + 1);
         }

         aoz var4 = this.ip(var2);
         if (var4 != null) {
            ais.bhK.c(var4);
         }
      }
   }
}
