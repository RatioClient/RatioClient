package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;


import java.util.Map;
import java.util.Map.Entry;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.UZ;
import net.badlion.a.WY;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fd;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.mutable.MutableInt;

public class e extends ait {
   private transient int bFX = -1;
   private transient MutableInt[] bFY = new MutableInt[]{new MutableInt(-1)};

   public e() {
      super("BaitList", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.MIDDLE_LEFT, 0.0234F, 0.5F, 55.0F, 101.0F, 1920, 1080));
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.GUI_OPEN_CONTAINER);
      this.registerEvent(net.badlion.clientcommon.event.a.GUI_CLICK_MOUSE);
   }

   @Override
   public void onEvent(Event var1) {
      super.onEvent(var1);
      if (var1 instanceof fd || var1 instanceof net.badlion.a.fa) {
         UP var9 = db.minecraft.UP();
         if (var9 == null || !(var9.Zb() instanceof UZ)) {
            return;
         }

         UZ var10 = (UZ)var9.Zb();
         if (var10.ZQ() != null && WY.getTextWithoutFormattingCodes(var10.ZQ()).equals("Fishing Bag")) {
            ais.bhw.bjQ = false;
         }
      } else if (this.isEnabled() && var1 instanceof fC) {
         boolean var2 = db.getInstance().fD().isOpen();
         if (!ais.bhw.aEm() && !var2) {
            return;
         }

         Map<net.badlion.clientcommon.mods.misc.skyblockaddons.manager.e.a, Integer> var3 = ais.bhw.aEr();
         if (var2) {
            var3 = net.badlion.clientcommon.mods.misc.skyblockaddons.manager.e.bjM;
         }

         byte var4 = 16;
         this.aDY();
         this.bFX = -1;
         db.iW.adX();
         db.iW.adZ();
         ais var5 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         byte var6 = 0;

         for (Entry<net.badlion.clientcommon.mods.misc.skyblockaddons.manager.e.a, Integer> var8 : var3.entrySet()) {
            if ((Integer)var8.getValue() != 0) {
               net.badlion.clientcommon.util.aF.glPushMatrix();
               net.badlion.clientcommon.util.aF.glScaled(2.0, 2.0, 1.0);
               db.jl.a(((net.badlion.clientcommon.mods.misc.skyblockaddons.manager.e.a)var8.getKey()).getResourceLocation());
               db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
               db.iY.b(0, var6, 0.0F, 0.0F, var4, var4, var4, var4);
               net.badlion.clientcommon.util.aF.glPopMatrix();
               this.a(
                  18,
                  var6,
                  (int)(32.0 * this.getScaleY()),
                  var5.fancyFont.isTrue(),
                  new net.badlion.clientcommon.util.cq[]{
                     new net.badlion.clientcommon.util.cq(this.gn(++this.bFX), String.valueOf(var8.getValue()), 1.0F, var5.baitListColor)
                  }
               );
               var6 += var4;
            }
         }

         this.aDZ();
      }
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.enableBaitList.isTrue() && asw.isOnSkyblock();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.enableBaitList.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Bait List");
   }

   private MutableInt gn(int var1) {
      while (var1 >= this.bFY.length) {
         this.bFY = (MutableInt[])ArrayUtils.add(this.bFY, new MutableInt(-1));
      }

      return this.bFY[var1];
   }
}
