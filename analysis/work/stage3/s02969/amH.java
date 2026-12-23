package net.badlion.a;
import mc.*;

import com.google.common.collect.Lists;
import java.io.BufferedReader;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class amH extends ait {
   private static final Logger LOGGER = LogManager.getLogger(amH.class);
   private static final String byt = "blc/skyblock/skymartItems.json";
   private transient Map<String, amH.b> byu;
   private transient boolean byv = false;
   private transient boolean byw = false;
   private final transient List<MutableInt> XI = new ArrayList<>();

   public amH() {
      super("Skymart Copper Values", "", false);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(l.TOP_LEFT, 0.0F, 0.0F, 350.0F, 650.0F, 1920, 1080));

      for (int var1 = 0; var1 < 21; var1++) {
         this.XI.add(new MutableInt(-1));
      }
   }

   private void aNL() {
      InputStream var1 = net.badlion.clientcommon.util.x.getResourceAsStream("blc/skyblock/skymartItems.json");
      if (var1 != null) {
         try (BufferedReader var3 = net.badlion.clientcommon.util.x.j(var1)) {
            Map var2 = ((amH.a)db.iR.fromJson(var3, amH.a.class)).aHD();
            if (var2 != null) {
               this.byu = var2;
            }
         } catch (Exception var16) {
            LOGGER.error("An error occurred while trying to parse the skyblock skymart items file!", var16);
         }
      }
   }

   private Map<String, amH.b> v(Map<String, amH.b> var1) {
      return var1.entrySet()
         .stream()
         .sorted(Collections.reverseOrder(Comparator.comparingDouble(var0 -> ((amH.b)var0.getValue()).aNO())))
         .collect(Collectors.toMap(Entry::getKey, Entry::getValue, (var0, var1x) -> var0, LinkedHashMap::new));
   }

   private void aNM() {
      for (Entry var2 : this.byu.entrySet()) {
         if (((amH.b)var2.getValue()).copperPrice != 0) {
            net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C.a var3 = ais.bhx.aGk().get(var2.getKey());
            if (var3 != null) {
               ((amH.b)var2.getValue()).coinPrice = var3.average;
               if (var3.average > 0.0) {
                  ((amH.b)var2.getValue()).L(var3.average / ((amH.b)var2.getValue()).copperPrice);
               }
            }

            aoH var4 = ais.bhx.aFK().get(var2.getKey());
            if (var4 != null) {
               ((amH.b)var2.getValue()).i(var4);
            }
         }
      }

      this.byu = this.v(this.byu);
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.GUI_OPEN_CONTAINER);
      this.registerEvent(net.badlion.clientcommon.event.a.GUI_CONTAINER_POST_RENDER);
      this.registerEvent(net.badlion.clientcommon.event.a.GUI_CLOSE_CONTAINER);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fd) {
         this.byw = this.aNN();
         if (this.byw) {
            this.aNM();
         }
      }

      if (var1 instanceof net.badlion.a.fb && this.byw) {
         this.byw = false;
      }

      if (var1 instanceof fT && !this.byv && ais.bhx.aGi()) {
         this.aNL();
         this.byv = true;
      }

      if ((var1 instanceof fe || var1 instanceof fC) && this.byv) {
         boolean var2 = db.getInstance().fD().isOpen();
         if (var1 instanceof fC && var2) {
            this.fA(true);
         } else if (var1 instanceof fe && this.byw) {
            this.fA(false);
         }
      }
   }

   private boolean aNN() {
      return asA.bbb().map(var0 -> var0.startsWith("SkyMart")).orElse(false);
   }

   private void fA(boolean var1) {
      ArrayList var2 = Lists.newArrayList(this.byu.values());
      net.badlion.clientcommon.util.bk.b var3 = var1 ? net.badlion.clientcommon.util.bk.b.GUI_INGAME : net.badlion.clientcommon.util.bk.b.CONTAINER;
      boolean var4 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().fancyFont.isTrue();
      int var5 = var1 ? 0 : 100;
      this.aDY();
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      this.a(var3, this.XI.get(0), 0.0F, 5.0F, WY.YELLOW + "Coins per Copper" + WY.WHITE + ":", var4, true, aCN.afV);
      int var6 = 1;

      for (Entry var8 : this.byu.entrySet()) {
         if (var6 >= 20) {
            break;
         }

         aoH var9 = ((amH.b)var8.getValue()).aNP();
         if (var9 != null) {
            net.badlion.clientcommon.util.aF.glPushMatrix();
            net.badlion.clientcommon.util.aF.glScaled(2.0, 2.0, 1.0);
            db.iW.s(0.0F, 0.0F, var5);
            this.a(var9.BB(), 0, (int)(4 * var6 / 0.25));
            db.iW.s(0.0F, 0.0F, -var5);
            net.badlion.clientcommon.util.aF.glPopMatrix();
            amH.b var10 = (amH.b)var2.get(var6);
            if (var10.aNO() > 0.0) {
               Object var11 = ((amH.b)var8.getValue()).isEnchant ? WY.BLUE + ((amH.b)var8.getValue()).name : var9.BB().getDisplayName();
               String var12 = var11 + WY.RESET + ": " + WY.BOLD + WY.GOLD + net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C.format(var10.aNO());
               this.a(var3, this.XI.get(var6), 20.0F, (int)(4 * var6 / 0.25) + 4, var12, var4, true, aCN.afV);
            }
         }

         var6++;
      }

      this.aDZ();
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.enableSkymartCopperValues.isTrue() && asw.isOnSkyblock();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.enableSkymartCopperValues.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Skymart Copper Values");
   }

   @aBN
   public class a {
      private final HashMap<String, amH.b> items = new HashMap<>();

      private Map<String, amH.b> aHD() {
         return this.items;
      }
   }

   @aBN
   private class b {
      private final String name;
      private int copperPrice;
      private int gemPrice;
      private double coinPrice;
      private aoH skyblockItem;
      private boolean isEnchant = false;
      private double bzAhAveragePrice = 0.0;

      public b(String var2, int var3) {
         this.name = var2;
         this.copperPrice = var3;
      }

      public b(String var2, double var3) {
         this.name = var2;
         this.coinPrice = var3;
      }

      public double aNO() {
         return this.bzAhAveragePrice;
      }

      public void L(double var1) {
         this.bzAhAveragePrice = var1;
      }

      public void i(aoH var1) {
         this.skyblockItem = var1;
      }

      public aoH aNP() {
         return this.skyblockItem;
      }

      public String getName() {
         return this.name;
      }

      public int aNQ() {
         return this.copperPrice;
      }

      public double aNR() {
         return this.coinPrice;
      }
   }
}
