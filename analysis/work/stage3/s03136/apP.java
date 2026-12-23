package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class apP extends ait {
   private transient int bMr = 0;
   private final transient Map<String, apM> bME = new HashMap<>();
   private final transient List<MutableInt> XI = new ArrayList<>();

   public apP() {
      super("Bazaar Suggestions", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(l.MIDDLE_LEFT, 0.0F, 0.5F, 725.0F, 293.0F, 1920, 1080));

      for (int var1 = 0; var1 < 10; var1++) {
         this.XI.add(new MutableInt(-1));
      }
   }

   private void aVh() {
      this.bME.put("Enchanted Lion", new apM("Enchanted Lion", 400.0, 1200.0, 170L, 190L));
      this.bME.put("Superior Lion", new apM("Superior Lion", 400.0, 1200.0, 170L, 190L));
      this.bME.put("Small Lion", new apM("Small Lion", 1.0, 12.0, 170L, 190L));
      this.bME.put("Aspect of the Bad Lion", new apM("Aspect of the Bad Lion", 9999.0, 9999.0, 170L, 190L));
      this.bME.put("Enchanted Bad Lion", new apM("Enchanted Bad Lion", 400.0, 1200.0, 170L, 190L));
      this.bME.put("Superior Bad Lion", new apM("Superior Bad Lion", 400.0, 1200.0, 170L, 190L));
      this.bME.put("Small Bad Lion", new apM("Small Bad Lion", 1.0, 12.0, 170L, 190L));
      this.bME.put("Aspect of the Lion", new apM("Aspect of the Lion", 9999.0, 9999.0, 170L, 190L));
      this.bME.put("Small Insider Lion", new apM("Small Insider Lion", 1.0, 12.0, 170L, 190L));
      this.bME.put("Aspect of the Insider Lion", new apM("Aspect of the Insider Lion", 9999.0, 9999.0, 170L, 190L));
   }

   private void fS(boolean var1) {
      if (ais.bhE.aFH() != null) {
         if (!var1 && db.minecraft.US() != null && !db.minecraft.US().afJ().equals(Wk.CONTAINER) && !db.minecraft.US().afJ().equals(Wk.CHEST)) {
            return;
         }

         Map var2 = var1 ? this.bME : ais.bhE.aFH();
         net.badlion.clientcommon.util.bk.b var3 = var1 ? net.badlion.clientcommon.util.bk.b.GUI_INGAME : net.badlion.clientcommon.util.bk.b.CONTAINER;
         if (var2.isEmpty()) {
            return;
         }

         boolean var4 = db.getInstance().getActiveModProfile().getSkyblockAddons().fancyFont.isTrue();
         this.aDY();
         double var5 = var4 ? 1.2 : 1.25;
         net.badlion.clientcommon.util.aF.glScaled(var5, var5, 0.0);
         net.badlion.clientcommon.util.aF.glTranslatef(0.0F, 0.0F, -1000.0F);
         int var7 = 0;

         for (int var8 = this.bMr; var8 < Math.min(var2.size(), this.bMr + 10); var8++) {
            apM var9 = (apM)var2.get(var2.keySet().toArray()[var2.size() - 1 - var8]);
            String var10 = WY.LIGHT_PURPLE
               + ""
               + (var8 + 1)
               + ". "
               + WY.RESET
               + var9.aVp()
               + WY.RESET
               + " - "
               + WY.RED
               + "EP: "
               + WY.GOLD
               + String.format(Locale.ROOT, "%(,.2f", var9.aVt());
            this.a(this.XI.get(var7), 0.0F, (int)(3 * var8 / 0.25), var10, var4, false, aCN.afV);
            var7++;
         }

         this.aDZ();
      }
   }

   private boolean aVw() {
      if (net.badlion.clientcommon.mods.misc.skyblockaddons.manager.w.bmt) {
         Va var1 = db.minecraft.UP().Zb();
         if (var1 instanceof UZ && ((UZ)var1).ZQ() != null) {
            net.badlion.clientcommon.mods.misc.skyblockaddons.manager.w.bmt = false;
            return false;
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   private void aVx() {
      if (asw.isOnSkyblock() && this.isEnabled() && db.minecraft.US().afN()) {
         Va var1 = db.minecraft.UP().Zb();
         if (!(var1 instanceof UZ)) {
            return;
         }

         String var2 = ((UZ)var1).ZQ();
         if (var2 == null) {
            return;
         }

         if (var2.startsWith("Bazaar") || var2.contains("Bazaar Orders") || var2.contains("Confirm Buy Order") || var2.contains("Confirm Sell Order")) {
            net.badlion.clientcommon.mods.misc.skyblockaddons.manager.w.bmt = true;
         }
      }
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.GUI_OPEN_CONTAINER);
      this.registerEvent(net.badlion.clientcommon.event.a.GUI_CONTAINER_POST_RENDER);
      this.aVh();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fd) {
         ais var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         if (!var2.enableBazaarHelper.getValue()) {
            this.aVx();
         }
      } else if (var1 instanceof fC || var1 instanceof fe) {
         if (net.badlion.clientcommon.mods.misc.skyblockaddons.manager.w.bmt) {
            Wr var4 = db.minecraft.US();
            if (db.minecraft.UP().Zb() == null || var4 == null || var4.afJ() != Wk.CONTAINER && var4.afJ() != Wk.CHEST) {
               net.badlion.clientcommon.mods.misc.skyblockaddons.manager.w.bmt = false;
            }
         }

         ais var5 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         if (asw.isOnSkyblock() && this.isEnabled()) {
            boolean var3 = db.getInstance().fD().isOpen();
            if (var1 instanceof fC && var3) {
               this.fS(true);
            } else if (var1 instanceof fe && var5.enableBazaarHelper.getValue() && net.badlion.clientcommon.mods.misc.skyblockaddons.manager.w.bmt) {
               this.fS(false);
            } else if (var1 instanceof fe && this.aVw()) {
               this.fS(false);
            }
         }
      }

      super.onEvent(var1);
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.enableBazaarSuggestions.isTrue() && asw.isOnSkyblock();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.enableBazaarSuggestions.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Bazaar Suggestions");
   }
}
