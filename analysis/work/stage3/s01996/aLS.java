package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class aLS {
   private static final Logger LOGGER = LogManager.getLogger(aLS.class);
   private static final Map<Wk, aLS.a> cPC = new EnumMap<>(Wk.class);
   static final boolean cPD;
   @NotNull
   private final Map<aLS.a, List<aLO>> cPE = new EnumMap<>(aLS.a.class);
   public UI cPF;
   public Xk cPG;

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public WJ C(WJ var1) {
      if (this.cPE.isEmpty()) {
         return var1;
      } else {
         Wr var2 = db.minecraft.US();
         Yc var3 = db.minecraft.kA();
         UP var4 = db.minecraft.UP();
         if (var2 != null && var2.afW() && var3 != null) {
            Wk var5 = var2.afJ();
            if (var1.ait().equals("minecraft") && var1.ais().startsWith("textures/gui/")) {
               XH var6 = new XH((int)var4.lO(), (int)var4.lP(), (int)var4.lQ());
               if (var5 == Wk.CREATIVE_INVENTORY) {
                  return this.a(aLS.a.CREATIVE, var2, var1, var6, var3);
               }

               if (var5 == Wk.INVENTORY) {
                  return this.a(aLS.a.INVENTORY, var2, var1, var6, var3);
               }

               Xk var7 = this.cPG;
               aLS.a var8 = cPC.get(var5);
               if (var8 == null) {
                  return var1;
               }

               if (var7 != null) {
                  switch (var5) {
                     case ANVIL:
                     case BEACON:
                     case BREWING_STAND:
                     case CHEST:
                     case CRAFTING:
                     case DISPENSER:
                     case ENCHANTMENT:
                     case FURNACE:
                     case HOPPER:
                     case SHULKER_BOX:
                        return this.a(var8, var2, var1, var7, var3);
                  }
               }

               UI var9 = this.cPF;
               if (var9 != null && (var5 == Wk.HORSE || var5 == Wk.VILLAGER)) {
                  return this.a(var8, var9, var3, var1);
               }
            }

            return var1;
         } else {
            return var1;
         }
      }
   }

   public void bFA() {
      this.cPE.clear();
      LOGGER.info("Updating custom guis");
      if (aKC.bEy() && db.getInstance().fK().q("ofCustomGuis", true)) {
         for (aMb.a var3 : aMb.a("gui", true, null)) {
            String var4 = var3.getProperties().get("container");
            if (var4 == null) {
               LOGGER.warn("Missing container type for {}", var3);
            } else {
               aLS.a var5;
               try {
                  var5 = aLS.a.valueOf(var4.toUpperCase(Locale.ROOT));
               } catch (IllegalArgumentException var9) {
                  LOGGER.warn("Unknown container type: {}", var4);
                  continue;
               }

               List var6 = this.cPE.get(var5);
               aLO var7 = aMb.a(var3, aLO.class);
               if (var6 != null) {
                  var6.add(var7);
               } else {
                  ArrayList var8 = new ArrayList();
                  var8.add(var7);
                  this.cPE.put(var5, var8);
               }
            }
         }

         LOGGER.info("Loaded {} custom guis", this.cPE.size());
      }
   }

   private WJ a(aLS.a var1, UI var2, Yc var3, WJ var4) {
      List var5 = this.cPE.get(var1);
      if (var5 == null) {
         return var4;
      } else {
         for (aLO var7 : var5) {
            if (var7.a(var1, var2, var3)) {
               return var7.C(var4);
            }
         }

         return var4;
      }
   }

   private WJ a(aLS.a var1, Wr var2, WJ var3, Xk var4, Yc var5) {
      List var6 = this.cPE.get(var1);
      if (var6 == null) {
         return var3;
      } else {
         for (aLO var8 : var6) {
            if (var8.a(var1, var4, var5, var2)) {
               return var8.C(var3);
            }
         }

         return var3;
      }
   }

   static {
      Calendar var0 = Calendar.getInstance();
      cPD = var0.get(2) + 1 == 12 && var0.get(5) >= 24 && var0.get(5) <= 26;

      for (aLS.a var4 : aLS.a.values()) {
         cPC.put(var4.guiType, var4);
      }
   }

   static enum a {
      ANVIL(Wk.ANVIL),
      BEACON(Wk.BEACON),
      BREWING_STAND(Wk.BREWING_STAND),
      CHEST(Wk.CHEST),
      CRAFTING(Wk.CRAFTING),
      DISPENSER(Wk.DISPENSER),
      ENCHANTMENT(Wk.ENCHANTMENT),
      FURNACE(Wk.FURNACE),
      HOPPER(Wk.HOPPER),
      HORSE(Wk.HORSE),
      VILLAGER(Wk.VILLAGER),
      SHULKER_BOX(Wk.SHULKER_BOX),
      CREATIVE(Wk.CREATIVE_INVENTORY),
      INVENTORY(Wk.INVENTORY);

      private final Wk guiType;

      private a(Wk var3) {
         this.guiType = var3;
      }
   }

   static enum b {
      HORSE,
      DONKEY,
      MULE,
      LLAMA,
      DISPENSER,
      DROPPER;
   }
}
