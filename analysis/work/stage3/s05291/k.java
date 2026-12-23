package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.util.Locale;
import net.badlion.a.LC;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.WY;
import net.badlion.a.Wo;
import net.badlion.a.Xl;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class k extends ait {
   private static final Logger LOGGER = LogManager.getLogger(k.class);
   private final transient MutableInt renderStringId = new MutableInt(-1);
   private transient ais skyblockAddons;

   public k() {
      super("CookieBuffTimer", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_RIGHT, 0.6594F, 0.375F, 201.0F, 31.0F, 1920, 1080));
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC && this.isEnabled()) {
         boolean var2 = db.getInstance().fD().isOpen();
         String var3 = this.fO(var2);
         if (var3.isEmpty()) {
            if (!var2) {
               return;
            }

            var3 = "1:23";
         }

         this.aDY();
         net.badlion.clientcommon.util.aF.glPushMatrix();
         net.badlion.clientcommon.util.aF.glScaled(2.0, 2.0, 1.0);
         this.aTf();
         net.badlion.clientcommon.util.aF.glPopMatrix();
         this.b(
            17,
            0,
            this.skyblockAddons.fancyFont.isTrue(),
            new net.badlion.clientcommon.util.cq[]{
               new net.badlion.clientcommon.util.cq(this.renderStringId, var3, 1.0F, this.skyblockAddons.boosterCookieTimerColor)
            }
         );
         this.aDZ();
      }

      super.onEvent(var1);
   }

   private void aTf() {
      Vg var1 = db.minecraft.UW().b(Vl.COOKIE);
      this.a(var1, 0, -1);
   }

   public String fO(boolean var1) {
      Wo var2 = db.minecraft.UT().afv();
      Xl var3 = var2.afB();
      String var4 = var3 == null ? "" : WY.getTextWithFormattingCodesFromAmpersand(var3.ajo());
      if (var4.isEmpty()) {
         return var4;
      } else if (var1) {
         return "52:02";
      } else {
         String[] var5 = var4.split("Cookie Buff");
         if (var5.length > 1) {
            String var6 = var5[1].replace("\n", "");
            var6 = var6.substring(0, var6.indexOf("s")) + "s";
            if (var6.toLowerCase(Locale.ROOT).contains("not active! ")) {
               var6 = "";
            } else if (var6.contains("d ") && var6.contains("h ") && var6.contains("m ") && var6.endsWith("s")) {
               String[] var7 = var6.split(" ");
               if (var7.length >= 4) {
                  try {
                     int var8 = Integer.parseInt(var7[0].replace("d", ""));
                     int var9 = Integer.parseInt(var7[1].replace("h", ""));
                     int var10 = Integer.parseInt(var7[2].replace("m", ""));
                     int var11 = Integer.parseInt(var7[3].replace("s", ""));
                     int var12 = var8 * 24 + var9;
                     if (this.skyblockAddons.boosterCookieTimeLimit.isTrue() && var12 > this.skyblockAddons.hoursLeftToShowCookieTimer.getValue()) {
                        return "";
                     }

                     if (var8 > 1) {
                        var6 = LC.b("{0} days", var8);
                     } else if (var12 > 0) {
                        var6 = LC.b("{0} hours", var12);
                     } else {
                        String var13 = var10 < 10 ? "0" + var10 : "" + var10;
                        String var14 = var11 < 10 ? "0" + var11 : "" + var11;
                        var6 = var13 + ":" + var14;
                     }
                  } catch (NumberFormatException var15) {
                     LOGGER.warn("Failed to parse Cookie Buff timer: '" + var6 + "'");
                  }
               }
            }

            return var6;
         } else {
            return "";
         }
      }
   }

   @Override
   public boolean isEnabled() {
      if (this.skyblockAddons == null) {
         this.skyblockAddons = this.getActiveModProfile().getSkyblockAddons();
      }

      return this.skyblockAddons.isEnabled() && this.skyblockAddons.showBoosterCookieTimer.isTrue() && asw.isOnSkyblock();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showBoosterCookieTimer.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Booster Cookie Timer");
   }
}
