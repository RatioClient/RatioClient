package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class arG extends ait {
   private final transient MutableInt[] bFY = new MutableInt[8];
   private final transient auh aUF;
   private final transient Map<aoU, arG.a> bTV = new HashMap<>();
   private transient aoU bTW = null;

   public arG() {
      super("SlayerTimer", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(l.TOP_LEFT, 0.0F, 0.0F, 450.0F, 170.0F, 1920, 1080));
      this.aUF = new auh(this);

      for (int var1 = 0; var1 < this.bFY.length; var1++) {
         this.bFY[var1] = new MutableInt(-1);
      }
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
   }

   @Override
   public void reset() {
      this.aZr();
      super.reset();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1.getEventType() == net.badlion.clientcommon.event.a.RENDER_GAME) {
         boolean var2 = db.getInstance().fD().isOpen();
         this.eF(var2);
      }
   }

   @Override
   protected void eF(boolean var1) {
      ais var2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      if (this.isEnabled() || var1) {
         if (var1 || !var2.enableSlayerTimerHUD.isFalse()) {
            net.badlion.clientcommon.mods.misc.skyblockaddons.manager.I var3 = ais.bhF;
            this.aDY();
            boolean var4 = var2.fancyFont.isTrue();
            boolean var5 = this.graphicModeSettings.jp().booleanValue();
            WY var6 = var2.slayerTimerTitleColor;
            WY var7 = var2.slayerTimerPrefixColor;
            WY var8 = var2.slayerTimerStatColor;
            int var9 = var4 ? 1 : 2;
            int var11 = var4 ? 11 : 10;
            int var12 = this.ayg();
            int var13 = this.ayf();
            this.aUF.c(0.0F, 0.0F, var12, var13, this.graphicModeSettings.jg());
            boolean var14 = var1 && var2.enableSlayerTimerHUD.isFalse();
            String var15 = LC.b("{0}Slayer Boss Timer {1}", var6 + "" + WY.BOLD, var14 ? WY.RED + "(DISABLED)" : "");
            this.a(this.bFY[0], var9, var9, var15, var4, var5, aCN.afV);
            int var10 = var9 + var11;
            if (ais.bhF.aGV() != -1L) {
               if (var3.aGY() != -1L) {
                  String var16 = LC.b("{0}Slayer Boss: {1}", var7, var8 + net.badlion.clientcommon.util.ct.aO(var3.aGY()));
                  this.a(this.bFY[1], var9, var10, var16, var4, var5, aCN.afV);
               } else {
                  this.a(this.bFY[1], var9, var10, LC.b("{0}Slayer Quest Started", WY.GREEN), var4, var5, aCN.afV);
               }
            } else {
               this.a(this.bFY[1], var9, var10, LC.b("{0}No Active Slayer Quest", WY.RED), var4, var5, aCN.afV);
            }

            var10 += var11 + (var4 ? 4 : 3);
            this.a(this.bFY[2], var9, var10, LC.b("{0}Average Stats:", var6 + "" + WY.BOLD), var4, var5, aCN.afV);
            var10 += var11;
            Optional var28 = this.b(this.bTW);
            if (this.bTW != null && var28.isPresent() && ((arG.a)var28.get()).bUc > 0) {
               arG.a var17 = (arG.a)var28.get();
               this.a(this.bFY[3], var9, var10, LC.b("{0}Most Recent: {1}", var7, var8 + this.bTW.getDisplayName()), var4, var5, aCN.afV);
               var10 += var11;
               this.a(
                  this.bFY[4],
                  var9,
                  var10,
                  LC.b("{0}Spawning Time: {1}s", var7, var8 + net.badlion.clientcommon.util.cm.O(var17.bTZ / 1000.0)),
                  var4,
                  var5,
                  aCN.afV
               );
               var10 += var11;
               this.a(
                  this.bFY[5],
                  var9,
                  var10,
                  LC.b("{0}Killing Time: {1}s", var7, var8 + net.badlion.clientcommon.util.cm.O(var17.bUb / 1000.0)),
                  var4,
                  var5,
                  aCN.afV
               );
               var10 += var11;
               double var18 = var17.bTX / 1000.0;
               int var20 = (int)(3600.0 / var18);
               this.a(this.bFY[6], var9, var10, LC.b("{0}Kills / Hour: {1}", var7, var8 + "" + var20), var4, var5, aCN.afV);
               var10 += var11;
               int var21 = (int)(var20 * var17.bUe);
               this.a(this.bFY[7], var9, var10, LC.b("{0}Experience / Hour: {1}", var7, var8 + "" + var21), var4, var5, aCN.afV);
            } else {
               this.a(this.bFY[3], var9, var10, LC.b("{0}No Previous Boss Recorded", WY.RED), var4, var5, aCN.afV);
            }

            this.aDZ();
         }
      }
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.enableSlayerTimer.isTrue() && asw.isOnSkyblock();
   }

   @Override
   public Ys getParentMod() {
      return db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
   }

   @Override
   public void setDisabled() {
      db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().enableSlayerTimerHUD.setFalse();
   }

   @Override
   public String aDP() {
      return LC.b("Slayer Boss Timer");
   }

   public void a(aoU var1, double var2) {
      this.bTW = var1;
      ais var4 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      net.badlion.clientcommon.mods.misc.skyblockaddons.manager.I var5 = ais.bhF;
      long var6 = System.currentTimeMillis() - var5.aGV();
      long var8 = var6 - var5.aGY();
      this.b(var1).ifPresent(var7 -> var7.a(var6, var8, var5.aGY(), var2));
      if (this.isEnabled() && var4.sendSlayerTimerMessages.isTrue()) {
         db.minecraft
            .q(
               () -> {
                  UP var9 = db.minecraft.UP();
                  var9.f(
                     net.badlion.clientcommon.util.ab.mp(
                        "  "
                           + LC.b(
                              "{0}{1} Experience Gained: {2}",
                              var4.slayerTimerPrefixColor,
                              var1.getDisplayName(),
                              var4.slayerTimerStatColor + net.badlion.clientcommon.util.cm.format(var2)
                           )
                     )
                  );
                  var9.f(
                     net.badlion.clientcommon.util.ab.mp(
                        "  "
                           + LC.b(
                              "{0}Boss Spawning Time: {1}s",
                              var4.slayerTimerPrefixColor,
                              var4.slayerTimerStatColor + net.badlion.clientcommon.util.cm.O(var8 / 1000.0)
                           )
                     )
                  );
                  var9.f(
                     net.badlion.clientcommon.util.ab.mp(
                        "  "
                           + LC.b(
                              "{0}Boss Killing Time: {1}s",
                              var4.slayerTimerPrefixColor,
                              var4.slayerTimerStatColor + net.badlion.clientcommon.util.cm.O(var5.aGY() / 1000.0)
                           )
                     )
                  );
                  var9.f(
                     net.badlion.clientcommon.util.ab.mp(
                        "  "
                           + LC.b(
                              "{0}Total Task Time: {1}s",
                              var4.slayerTimerPrefixColor,
                              var4.slayerTimerStatColor + net.badlion.clientcommon.util.cm.O(var6 / 1000.0)
                           )
                     )
                  );
               }
            );
      }
   }

   public void aZr() {
      this.bTV.clear();
   }

   private Optional<arG.a> b(aoU var1) {
      return var1 == null ? Optional.empty() : Optional.of(this.bTV.computeIfAbsent(var1, var0 -> new arG.a(null)));
   }

   private static class a {
      private long mF = 0L;
      private long bTX = 0L;
      private long bTY = 0L;
      private long bTZ = 0L;
      private long bUa = 0L;
      private long bUb = 0L;
      private int bUc = 0;
      private double bUd = 0.0;
      private double bUe = 0.0;

      private a() {
      }

      public void a(long var1, long var3, long var5, double var7) {
         this.bUc++;
         this.bUd += var7;
         this.bUe = this.bUd / this.bUc;
         this.mF += var1;
         this.bTX = this.mF / this.bUc;
         this.bTY += var3;
         this.bTZ = this.bTY / this.bUc;
         this.bUa += var5;
         this.bUb = this.bUa / this.bUc;
      }
   }
}
