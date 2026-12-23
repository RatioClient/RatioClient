package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.WY;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.akx;
import net.badlion.a.aky;
import net.badlion.a.akz;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableInt;

public class p extends ait {
   private static final aCN baT = new aCN();
   private final transient List<MutableInt> bGF = new ArrayList<>();
   private transient List<Pair<String, String>> dH;
   private transient int bGG = 0;
   private transient int bGH = 0;
   private transient int bGI = 0;
   private transient ais skyblockAddons;

   public p() {
      super("DragonTrackerDisplay", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_RIGHT, 0.9781F, 0.0972F, 340.0F, 230.0F, 1920, 1080));
   }

   @Override
   public void init() {
      super.init();
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.setDynamicallyEnabled();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fT && this.isEnabled()) {
         this.aTj();
      } else if (var1 instanceof fC && this.isEnabled()) {
         boolean var2 = db.getInstance().fD().isOpen();
         if (this.skyblockAddons == null) {
            this.skyblockAddons = db.getInstance().getActiveModProfile().getSkyblockAddons();
         }

         if (this.skyblockAddons.showDragonTrackerNestOnly.isTrue() && asw.getCurrentLocation() != asw.DRAGONS_NEST && !var2) {
            return;
         }

         if (this.bGG == 0 || this.bGH == 0) {
            this.aTj();
         }

         this.bn(this.bGG, this.bGH);
         byte var3 = 3;
         double var4 = 0.0;

         for (Pair var7 : this.dH) {
            aCN var8 = ((String)var7.getA()).contains("§") ? baT : this.skyblockAddons.dragonTrackerColor;
            double var9 = this.a(this.go(this.bGI++), 0.0F, var3, (String)var7.getA(), this.skyblockAddons.fancyFont.booleanValue(), var8);
            var4 = Math.max(var9, var4);
            var8 = ((String)var7.getB()).contains("§") ? baT : this.skyblockAddons.dragonTrackerColor;
            this.a(this.go(this.bGI++), (int)var4 + 2, var3, (String)var7.getB(), this.skyblockAddons.fancyFont.booleanValue(), var8);
            var3 += 11;
         }

         this.aDZ();
         this.bGI = 0;
      }

      super.onEvent(var1);
   }

   private MutableInt go(int var1) {
      if (var1 >= this.bGF.size()) {
         MutableInt var2 = new MutableInt(-1);
         this.bGF.add(var2);
         return var2;
      } else {
         return this.bGF.get(var1);
      }
   }

   private void aTj() {
      if (this.skyblockAddons == null) {
         this.skyblockAddons = db.getInstance().getActiveModProfile().getSkyblockAddons();
      }

      List var1 = this.dH;
      ArrayList var2 = new ArrayList();
      boolean var3 = db.getInstance().fD().isOpen();
      List var4 = ais.bhH.aIA();
      if (var4.isEmpty() && var3) {
         var4 = akx.aID();
      }

      boolean var5 = this.skyblockAddons.dragonTrackerColorByRarity.isTrue();
      var2.add(Pair.of(LC.b("Recent Dragons"), ""));
      if (var4.size() > 0) {
         for (aky var7 : var4) {
            var2.add(Pair.of((var5 ? var7.getColor() : "") + var7.getDisplayName(), ""));
         }
      } else {
         var2.add(Pair.of(WY.RED + LC.b("No recent dragons"), ""));
      }

      var2.add(Pair.of("", ""));
      var2.add(Pair.of(LC.b("Dragons Since"), ""));

      for (akz var9 : akz.values()) {
         int var10 = ais.bhH.a(var9);
         String var11 = var10 == 0 ? LC.b("Never") : String.valueOf(var10);
         var2.add(Pair.of((var5 ? var9.getItemRarity().getColorCode() : "") + var9.getDisplayName() + ": ", var11));
      }

      if (var3) {
         this.bGG = this.ayg();
         this.bGH = this.ayf();
         this.dH = var2;
         if (var1 != null && var1.size() != var2.size()) {
            this.bGF.clear();
         }
      } else {
         double var20 = 0.0;
         double var22 = 0.0;
         byte var23 = 3;

         for (Pair var12 : var2) {
            double var13 = this.iJ((String)var12.getA()) + 3.0;
            var20 = Math.max(var13, var20);
            double var15 = this.iJ((String)var12.getB());
            double var17 = var20 + var15;
            var22 = Math.max(var17, var22);
            var23 += 11;
         }

         if (var1 != null && var1.size() != var2.size()) {
            this.bGF.clear();
         }

         this.dH = var2;
         this.bGG = (int)(var22 * 2.0) + 2;
         this.bGH = var23 * 2 + 2;
      }
   }

   public double iJ(String var1) {
      if (db.getInstance().getActiveModProfile().getSkyblockAddons().fancyFont.booleanValue()) {
         float var2 = this.getGraphicModeSettings().js().getValue() * 11.0F;
         return (int)db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, var2, var1);
      } else {
         return db.minecraft.UO().cq(var1);
      }
   }

   @Override
   public boolean isEnabled() {
      if (this.skyblockAddons == null) {
         this.skyblockAddons = db.getInstance().getActiveModProfile().getSkyblockAddons();
      }

      return this.skyblockAddons.isEnabled() && this.skyblockAddons.showDragonTracker.isTrue() && asw.isOnSkyblock();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showDragonTracker.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Dragon Tracker Display");
   }
}
