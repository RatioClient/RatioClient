package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class apX extends ait {
   private final transient List<MutableInt> bGF = new ArrayList<>();
   private transient String bNd = null;
   private transient Long bNe = null;
   private transient ais bGf;
   private transient int bGG = 0;
   private transient int bGH = 0;
   private transient List<String> dH;
   private transient List<String> bNf = new ArrayList<>();

   public apX() {
      super("KuudraTimers", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(l.TOP_LEFT, 0.0F, 0.7F, 230.0F, 115.0F, 1920, 1080));
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_SWITCH);
   }

   @Override
   public boolean isEnabled() {
      if (this.bGf == null) {
         this.bGf = this.getActiveModProfile().getSkyblockAddons();
      }

      return asw.isOnSkyblock() && this.bGf.isEnabled() && this.bGf.enableKuudraTimers.isTrue();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.enableKuudraTimers.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Kuudra Splits");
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
            int var3 = 0;

            for (String var5 : this.dH) {
               int var6 = var3++;

               while (var6 >= this.bGF.size()) {
                  this.bGF.add(new MutableInt(-1));
               }

               this.a(this.bGF.get(var6), 0.0F, var2, var5, this.bGf.fancyFont.booleanValue(), net.badlion.clientcommon.util.cB.bIq);
               var2 += 11;
            }

            this.aDZ();
         } else if (var1 instanceof fT) {
            this.aTj();
         } else if (var1 instanceof fo) {
            fo var7 = (fo)var1;
            if (var7.kw().lb()) {
               this.aVG();
               this.bNf.clear();
            }
         }

         super.onEvent(var1);
      }
   }

   public void jc(String var1) {
      if (var1.equals("[NPC] Elle: Okay adventurers, I will go and fish up Kuudra!")) {
         this.jd("Supplies");
      }

      if (var1.equals("[NPC] Elle: OMG! Great work collecting my supplies!")) {
         this.jd("Build Ballista");
      }

      if (var1.equals("[NPC] Elle: Phew! The Ballista is finally ready! It should be strong enough to tank Kuudra's blows now!")) {
         this.jd("Fuel Ballista");
      }

      if (var1.endsWith("recovered a Fuel Cell and charged the Ballista! (100%)")) {
         this.jd("Killed");
      }

      if (var1.equals("[NPC] Elle: What just happened!? Is this Kuudra's real lair?")) {
         this.jd("P5");
      }

      if (var1.equals("[NPC] Elle: POW! SURELY THAT'S IT! I don't think he has any more in him!")) {
         this.aVG();
      }

      if (var1.contains("        KUUDRA DOWN!")) {
         this.aVG();
      }

      if (var1.contains("        DEFEAT")) {
         this.aVG();
      }
   }

   public void aTj() {
      ArrayList var1 = new ArrayList();
      var1.add(WY.GREEN + WY.BOLD.toString() + "Kuudra Splits:");
      if (db.getInstance().fD().isOpen()) {
         var1.add(WY.GRAY + "Supplies: " + WY.GREEN + "12:34:567");
         var1.add(WY.GRAY + "Build Ballista: " + WY.GREEN + "12:34:567");
         var1.add(WY.GRAY + "Fuel Ballista: " + WY.YELLOW + "12:34:567");
         var1.add(WY.GRAY + "Killed: " + WY.YELLOW + "12:34:567");
         this.dH = var1;
         this.bGG = this.ayg();
         this.bGH = this.ayf();
      } else {
         var1.addAll(this.bNf);
         if (this.bNd != null) {
            var1.add(this.fO(true));
         }

         if (var1.size() == 1) {
            var1.clear();
         }

         double var2 = 0.0;
         byte var4 = 3;

         for (String var6 : var1) {
            double var7 = this.iJ(var6);
            var2 = Math.max(var7, var2);
            var4 += 11;
         }

         this.dH = var1;
         this.bGG = (int)(var2 * 2.0) + 2;
         this.bGH = var4 * 2 + 2;
      }
   }

   private void jd(String var1) {
      this.aVG();
      this.bNd = var1;
      this.bNe = System.currentTimeMillis();
   }

   private void aVG() {
      if (this.bNd != null) {
         this.bNf.add(this.fO(false));
         this.bNd = null;
      }
   }

   private String fO(boolean var1) {
      return this.bNd == null ? null : WY.GRAY + this.bNd + ": " + (var1 ? WY.YELLOW : WY.GREEN) + formatTime(System.currentTimeMillis() - this.bNe);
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

   public String aVH() {
      return this.bNd;
   }
}
