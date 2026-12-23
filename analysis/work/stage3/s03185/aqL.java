package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aqL extends ait {
   private static final String bQl = "https://assets.badlion.net/mods/dungeon-timers.json";
   private static final Logger LOGGER = LogManager.getLogger(aqL.class);
   public static final Map<akI, akH> bQm = new HashMap<>();
   private final transient MutableInt[] bHL = new MutableInt[15];
   private transient Map<akI, aqL.a> bQn = new HashMap<>();
   private transient ais bGf;
   private transient int bGG = 0;
   private transient int bGH = 0;
   private transient List<String> dH;
   private transient int bGI = 0;
   private transient Yc aVc;

   public aqL() {
      super("DungeonTimers", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(l.TOP_LEFT, 0.0F, 0.7F, 245.0F, 161.0F, 1920, 1080));

      for (int var1 = 0; var1 < this.bHL.length; var1++) {
         this.bHL[var1] = new MutableInt(-1);
      }
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      net.badlion.clientcommon.util.t.c("https://assets.badlion.net/mods/dungeon-timers.json", var1 -> {
         if (!var1.isSuccess()) {
            LOGGER.warn("Failed to fetch dungeon timers: " + var1.bAr());
         } else {
            this.bQn = (Map<akI, aqL.a>)db.iR.fromJson(var1.getContent(), new aqM(this).getType());
         }
      });
   }

   @Override
   public boolean isEnabled() {
      if (this.bGf == null) {
         this.bGf = this.getActiveModProfile().getSkyblockAddons();
      }

      return this.bGf.isEnabled() && this.bGf.enableDungeonTimers.isTrue()
         ? asw.isInDungeon() || this.bGf.dungeonTimersShowStats.isTrue() && asw.isOnSkyblock()
         : false;
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.dungeonTimersShowStats.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Dungeon Timers - Show Timer Stats");
   }

   public void b(akB var1) {
      if (var1 != null) {
         for (akI var4 : akI.getTimers(var1)) {
            akH var5 = aoE.aRT().aRO().c(var4);
            bQm.put(var4, var5);
         }

         if (this.bGf.enableDungeonTimers.isTrue() && this.bQn.isEmpty()) {
            UP var6 = db.minecraft.UP();
            if (var6 != null) {
               db.jp
                  .b(
                     () -> {
                        Xl var1x = net.badlion.clientcommon.util.ab.a(
                           net.badlion.clientcommon.util.ab.b("[BLC] ", WY.GOLD, 2),
                           net.badlion.clientcommon.util.ab.a(
                              LC.b(
                                 "It appears that some important data failed to load, without it certain dungeon timers won't work. Try to restart your client to fix this problem."
                              ),
                              WY.RED
                           )
                        );
                        var6.f(var1x);
                        var6.b("note.bass", 1.0F, 0.5F);
                     },
                     35L
                  );
            }
         }
      }
   }

   public void aXy() {
      this.f(akI.BLOOD_OPEN);
      akB var1 = ais.bhD.aJe();
      if (var1 != null) {
         switch (var1) {
            case FLOOR_III:
               this.f(akI.F3_BOSS_ENTERED);
               break;
            case FLOOR_IV:
               this.f(akI.F4_THORN_ENTERED);
               break;
            case FLOOR_V:
               this.f(akI.F5_LIVID_ENTERED);
               break;
            case FLOOR_VI:
               this.f(akI.F6_ENTRY);
               break;
            case FLOOR_VII:
               this.f(akI.F7_ENTRY);
         }
      }
   }

   public void aXz() {
      Yc var1 = db.minecraft.kA();
      if (this.aVc == null) {
         this.aVc = var1;
      } else if (!this.aVc.equals(var1)) {
         this.aVc = var1;
         ais.bhq.save();

         for (Entry var3 : bQm.entrySet()) {
            ((akH)var3.getValue()).d((akI)var3.getKey());
         }

         if (!asw.isInDungeon()) {
            bQm.clear();
         }
      }
   }

   public void aXA() {
      this.e(akI.BLOOD_OPEN);
      this.f(akI.BLOOD_CLEAR);
   }

   public void aXB() {
      this.e(akI.BLOOD_CLEAR);
   }

   public void aXC() {
      akB var1 = ais.bhD.aJe();
      if (var1 != null) {
         switch (var1) {
            case FLOOR_III:
               this.e(akI.F3_BOSS_ENTERED);
               break;
            case FLOOR_IV:
               this.e(akI.F4_THORN_ENTERED);
               break;
            case FLOOR_V:
               this.e(akI.F5_LIVID_ENTERED);
               break;
            case FLOOR_VI:
               this.e(akI.F6_ENTRY);
               break;
            case FLOOR_VII:
               this.e(akI.F7_ENTRY);
         }
      }
   }

   private void e(akI var1) {
      akH var2 = bQm.get(var1);
      if (var2 != null) {
         var2.a(var1, System.currentTimeMillis());
      }
   }

   private void f(akI var1) {
      akH var2 = bQm.get(var1);
      if (var2 != null) {
         var2.L(System.currentTimeMillis());
      }
   }

   @Override
   public boolean apI() {
      return false;
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled()) {
         if (var1 instanceof fC) {
            if (this.bGG == 0 || this.bGH == 0) {
               this.aTj();
            }

            this.bn(this.bGG, this.bGH);
            byte var2 = 3;

            for (String var4 : this.dH) {
               this.a(this.bHL[this.bGI++], 0.0F, var2, var4, this.bGf.fancyFont.booleanValue(), net.badlion.clientcommon.util.cB.bIq);
               var2 += 11;
            }

            this.aDZ();
            this.bGI = 0;
         } else if (var1 instanceof fT) {
            this.aTj();
         }

         super.onEvent(var1);
      }
   }

   public void jc(String var1) {
      if (var1.startsWith("[") && (var1.contains("BOSS") || var1.contains("CROWD"))) {
         for (Entry var3 : bQm.entrySet()) {
            akI var4 = (akI)var3.getKey();
            if (var4 != akI.BLOOD_CLEAR && var4 != akI.BLOOD_OPEN) {
               aqL.a var5 = this.bQn.get(var4);
               if (var5 != null) {
                  akH var6 = (akH)var3.getValue();
                  if (!var6.isStarted() && var5.jz(var1)) {
                     var6.L(System.currentTimeMillis());
                  } else if (!var6.isFinished() && var6.isStarted() && var5.jA(var1)) {
                     var6.a(var4, System.currentTimeMillis());
                  } else if (!var6.aJS() && var5.jy(var1)) {
                     var6.fp(true);
                  }
               }
            }
         }
      }
   }

   public List<Entry<akI, akH>> aXD() {
      ArrayList var1 = new ArrayList<>(bQm.entrySet());
      Collections.sort(var1, (var0, var1x) -> {
         akH var2 = (akH)var0.getValue();
         akH var3 = (akH)var1x.getValue();
         if (var2.isActive() && !var3.isActive()) {
            return -1;
         } else {
            return !var2.isActive() && var3.isActive() ? 1 : Long.compare(((akH)var0.getValue()).aJP(), ((akH)var1x.getValue()).aJP());
         }
      });
      return var1;
   }

   public void aTj() {
      ArrayList var1 = new ArrayList();
      if (db.getInstance().fD().isOpen()) {
         var1.add(WY.GREEN + WY.BOLD.toString() + "Example Floor");

         for (int var10 = 0; var10 < 6; var10++) {
            this.a(var1, true, null, null);
         }

         this.dH = var1;
         this.bGG = this.ayg();
         this.bGH = this.ayf();
      } else {
         akB var2 = ais.bhD.aJe();
         if (asw.isInDungeon() && var2 != null) {
            var1.add(WY.GREEN + WY.BOLD.toString() + var2.getNameTranslated());

            for (Entry var4 : this.aXD()) {
               this.a(var1, false, (akI)var4.getKey(), (akH)var4.getValue());
            }
         } else if (this.bGf.dungeonTimersShowStats.isTrue() && this.bGf.selectedTimer != null) {
            akH var3 = aoE.aRT().aRO().c(this.bGf.selectedTimer);
            var1.add(WY.GREEN + WY.BOLD.toString() + this.bGf.selectedTimer.getName());
            var1.add(WY.GRAY + "Best Time: " + (var3.aJN() > 0L ? WY.GREEN + formatTime(var3.aJN()) : WY.WHITE + "N/A"));
            var1.add(WY.GRAY + "Worst Time: " + (var3.aJO() > 0L ? WY.RED + formatTime(var3.aJO()) : WY.WHITE + "N/A"));
            var1.add(WY.GRAY + "Average: " + (var3.aJN() > 0L && var3.aJO() > 0L ? WY.WHITE + formatTime((var3.aJO() + var3.aJN()) / 2L) : WY.WHITE + "N/A"));
         }

         double var12 = 0.0;
         byte var5 = 3;

         for (String var7 : var1) {
            double var8 = this.iJ(var7);
            var12 = Math.max(var8, var12);
            var5 += 11;
         }

         this.dH = var1;
         this.bGG = (int)(var12 * 2.0) + 2;
         this.bGH = var5 * 2 + 2;
      }
   }

   public void a(List<String> var1, boolean var2, akI var3, akH var4) {
      if (var2) {
         var1.add(WY.GRAY + "Example Timer: " + WY.GREEN + formatTime(0L));
      } else {
         WY var5;
         if (var4.aJN() > 0L) {
            if (var4.aJP() >= var4.aJN() && !var4.aJU()) {
               if (!var4.aJU() && var4.aJP() == var4.aJN()) {
                  var5 = WY.YELLOW;
               } else {
                  var5 = WY.RED;
               }
            } else {
               var5 = WY.GREEN;
            }
         } else {
            var5 = WY.GREEN;
         }

         Object var6 = formatTime(var4.aJP());
         if (var4.aJS()) {
            var6 = var6 + WY.RED + WY.BOLD.toString() + " (✕)";
         }

         var1.add(WY.GRAY + var3.getName() + ": " + var5 + var6);
      }
   }

   public static String formatTime(long var0) {
      long var2 = var0 / 1000L % 60L;
      long var4 = var0 / 60000L % 60L;
      StringBuilder var6 = new StringBuilder();
      var0 %= 1000L;
      var6.append(var0 / 100L);
      var0 %= 100L;
      var6.append(var0 / 10L).append(var0 % 10L);
      return String.format(Locale.ROOT, "%02d:%02d.%s", var4, var2, var6);
   }

   public double iJ(String var1) {
      if (db.getInstance().getActiveModProfile().getSkyblockAddons().fancyFont.booleanValue()) {
         float var2 = this.getGraphicModeSettings().js().getValue() * 11.0F;
         return (int)db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, var2, var1);
      } else {
         return db.minecraft.UO().cq(var1);
      }
   }

   @aBN
   public static class a {
      private final List<String> failed;
      private final List<String> started;
      private final List<String> ended;

      public a(List<String> var1, List<String> var2, List<String> var3) {
         this.failed = var1;
         this.started = var2;
         this.ended = var3;
      }

      public boolean jy(String var1) {
         for (String var3 : this.failed) {
            if (var1.equalsIgnoreCase(var3) || var1.toLowerCase(Locale.ROOT).contains(var3.toLowerCase(Locale.ROOT))) {
               return true;
            }
         }

         return false;
      }

      public boolean jz(String var1) {
         for (String var3 : this.started) {
            if (var1.equalsIgnoreCase(var3) || var1.toLowerCase(Locale.ROOT).contains(var3.toLowerCase(Locale.ROOT))) {
               return true;
            }
         }

         return false;
      }

      public boolean jA(String var1) {
         for (String var3 : this.ended) {
            if (var1.equalsIgnoreCase(var3) || var1.toLowerCase(Locale.ROOT).contains(var3.toLowerCase(Locale.ROOT))) {
               return true;
            }
         }

         return false;
      }
   }
}
