package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.badlion.client.Wrapper;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.logging.log4j.LogManager;
import org.lwjgl.input.Keyboard;

public class cV {
   private static Map<avb, MutableBoolean> iG = new HashMap<>();

   public static void a(avh var0) {
      iG.put(var0.Y, new MutableBoolean(false));
      iG.put(var0.aa, new MutableBoolean(false));
      iG.put(var0.Z, new MutableBoolean(false));
      iG.put(var0.ab, new MutableBoolean(false));
      iG.put(var0.ac, new MutableBoolean(false));
      iG.put(var0.ad, new MutableBoolean(false));
      iG.put(var0.ae, new MutableBoolean(false));
   }

   public static void eT() {
      if (Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getPersistMovement().isTrue()) {
         for (Entry var1 : iG.entrySet()) {
            int var2 = ((avb)var1.getKey()).i();
            if (var2 >= 256 || var2 < 0) {
               LogManager.getLogger().info("[PersistMovement] Invalid key code " + var2);
            } else if (Keyboard.isKeyDown(var2)) {
               ((avb)var1.getKey()).setPressed(true);
               ((MutableBoolean)var1.getValue()).setFalse();
            }
         }
      }
   }
}
