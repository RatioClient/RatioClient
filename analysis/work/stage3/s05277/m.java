package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;
import mc.*;

import net.badlion.a.LC;
import net.badlion.a.WJ;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asA;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class m extends ait {
   private static final WJ bRF = db.jd.n("skyblockaddons", "icons/fallenstar.png");
   private static final int[] bRG = new int[]{7, 14, 21, 28};
   private static final int bRH = 0;
   private static final int bRI = 6;
   private final transient MutableInt stringRenderId = new MutableInt(-1);
   private transient String text = "";

   public m() {
      super("FallenStarTimer", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.MIDDLE_CENTER, 0.9F, 0.2F, 130.0F, 30.0F, 1920, 1080));
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled()) {
         if (var1 instanceof fT) {
            int var2 = (int)(this.aYc() / 60000L);
            if (var2 == 0) {
               this.text = LC.b("Now");
            } else if (var2 == 1) {
               this.text = LC.b("1 min");
            } else {
               this.text = LC.b("{0} mins", var2);
            }
         }

         if (var1 instanceof fC) {
            ais var3 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            this.aDY();
            this.a(bRF, 0, 0, 28, 28, 1.0);
            this.b(
               20,
               0,
               var3.fancyFont.isTrue(),
               new net.badlion.clientcommon.util.cq[]{
                  new net.badlion.clientcommon.util.cq(this.stringRenderId, this.text, 1.0F, var3.showFallenStarTimerColor)
               }
            );
            this.aDZ();
            super.onEvent(var1);
         }
      }
   }

   private long aYc() {
      long var1 = asA.baT();
      int var3 = asA.baU() - asA.baW();
      long var4 = Long.MAX_VALUE;
      long var6 = System.currentTimeMillis();

      for (int var8 = 0; var8 <= 1; var8++) {
         for (int var9 = 0; var9 <= 1; var9++) {
            for (int var13 : bRG) {
               long var14 = asA.a(var1 + var8, var3 + var9 * 31 + var13, 0L, 0L);
               if (var14 < var4) {
                  long var16 = asA.a(var1 + var8, var3 + var13, 6L, 0L);
                  if (var6 < var16) {
                     if (var6 >= var14) {
                        return 0L;
                     }

                     var4 = var14;
                  }
               }
            }
         }
      }

      return var4 - var6;
   }

   @Override
   public String aDP() {
      return LC.b("Fallen Star Cult Meeting Timer");
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.showFallenStarTimer.isTrue() && (asw.isOnSkyblock() || var1.showFallenStarTimerInOtherGames.isTrue());
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      if (!asw.isOnSkyblock()) {
         var1.showFallenStarTimerInOtherGames.setValue(false);
      } else {
         var1.showFallenStarTimer.setValue(false);
      }

      super.setDisabled();
   }
}
