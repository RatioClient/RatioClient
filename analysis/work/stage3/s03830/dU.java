package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@aBN
public class dU {
   private static final Logger LOGGER = LogManager.getLogger(dU.class);
   private final Map<dT, gm> petEmoteToKeybind = new HashMap<>();

   public void registerKeybinds(Yr var1) {
      for (Entry var3 : db.getInstance().eY().bsD().entrySet()) {
         aCW var4 = (aCW)var3.getKey();
         aNM var5 = (aNM)var3.getValue();
         if (var4.brv() == aNH.PET) {
            List var6 = var5.bHB().bId();
            if (var6 != null && !var6.isEmpty()) {
               for (aNS var8 : var6) {
                  this.petEmoteToKeybind.computeIfAbsent(new dT(var4.bru(), var8.getDisplayName()), var0 -> new gm());
               }
            }
         }
      }

      LOGGER.info("Pet Emote Settings registered {} keybinds", this.petEmoteToKeybind.size());
      var1.f(this.petEmoteToKeybind.entrySet().stream().map(var0 -> new gn(LC.b("Pet Emote"), var0.getKey().jx(), var0.getValue(), var1x -> {
         UP var2 = db.minecraft.UP();
         Yc var3x = db.minecraft.kA();
         if (var1x && var2 != null && var3x != null) {
            var2.Zr().lx(var0.getKey().jx());
         }

         return false;
      })).collect(Collectors.toList()));
   }

   public Map<dT, gm> jy() {
      return this.petEmoteToKeybind;
   }
}
