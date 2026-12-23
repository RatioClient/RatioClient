package net.badlion.a;
import mc.*;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@aBX(
   bpW = "3.8"
)
public class abo extends net.badlion.clientcommon.mods.render.bF {
   private static final Logger LOGGER = LogManager.getLogger(abo.class);
   @aBP
   private final Map<afG, afD> pvpStatistics = new LinkedHashMap<>();
   @aBP
   private MutableBoolean migrated = new MutableBoolean(false);
   @aBP
   private gm resetKeybinding = new gm();
   @aBP
   private MutableBoolean showArrow = new MutableBoolean(true);
   @aBP
   private MutableBoolean showRod = new MutableBoolean(true);
   @aBP
   private MutableBoolean showPotion = new MutableBoolean(true);
   @aBP
   private MutableBoolean showWtap = new MutableBoolean(true);
   @aBP
   private MutableBoolean showHealth = new MutableBoolean(true);
   @aBP
   private MutableBoolean usePercentages = new MutableBoolean(true);
   @aBP
   private MutableBoolean showPercentageSymbol = new MutableBoolean(true);
   @aBP
   private MutableDouble decimalAmount = new MutableDouble();
   @aBP
   private aCN prefixColor = new aCN(-1);
   @aBP
   private aCN valueColor = new aCN(-1);
   @aBP
   private aCN percentageColor = new aCN(-1);
   @aBP
   private aCN separatorColor = new aCN(-1);
   @aBP
   private MutableBoolean showTitle = new MutableBoolean(true);
   @aBP
   private aCN titleColor = new aCN(-1);
   @aBP
   private MutableBoolean showPercentualColors = new MutableBoolean(false);
   @aBP
   private aCN eightyColor = new aCN(-10032640);
   @aBP
   private aCN sixtyColor = new aCN(-256);
   @aBP
   private aCN fortyColor = new aCN(-26368);
   @aBP
   private aCN twentyColor = new aCN(-65536);
   private transient float aUK = Float.NaN;
   private transient float aUL;
   private transient UP aUM;
   private transient abo.b aUN;
   private final transient auh aUF = new auh(this);
   private transient MutableInt aUO = new MutableInt(-1);
   private transient List<MutableInt> XI = new ArrayList<>();
   private transient int aUP = 0;

   public abo() {
      super(LC.cW("PvP Info"), LC.cW("Shows your PvP stats"), false, Yv.PVP);
      this.a(new gb[]{gb.GRAPHICS});
      this.cda = false;
   }

   @Override
   public void init() {
      this.h(new net.badlion.a.b(l.TOP_RIGHT, 0.9953125F, 0.56666666F, 300.0F, 142.0F, 1920, 1080));
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.SERVER_DISCONNECT);
      this.registerEvent(net.badlion.clientcommon.event.a.ATTACK_ENTITY);
      super.init();
      this.aqS();
      if (!this.migrated.isTrue()) {
         this.aqT();
      }

      this.eg(this.decimalAmount.intValue());
   }

   private void aqS() {
      aBS var1 = db.getInstance().fr();
      Arrays.stream(afG.values()).filter(var1x -> var1x.shouldShow(var1)).forEach(var1x -> {
         afD var2 = this.pvpStatistics.get(var1x);
         if (var2 == null) {
            try {
               var2 = var1x.createNew();
               this.pvpStatistics.put(var1x, var2);
            } catch (Exception var4) {
               LOGGER.warn("Failed to register pvp statistic of type {}", var1x, var4);
            }
         }
      });
   }

   private void aqT() {
      this.a(afG.ARROW, this.showArrow.booleanValue());
      this.a(afG.ROD, this.showRod.booleanValue());
      this.a(afG.WTAP, this.showWtap.booleanValue());
      this.a(afG.POTION, this.showPotion.booleanValue());
      this.a(afG.HEALTH_REGEN, this.showHealth.booleanValue());
      this.aqX();
      this.migrated.setTrue();
   }

   private void a(afG var1, boolean var2) {
      afD var3 = this.pvpStatistics.get(var1);
      if (var3 != null && var2 != var3.isEnabled()) {
         var3.setEnabled(var2);
      }
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL)
         .a(
            new alo(LC.b("Display"), "pvp_info_display", this::refreshSettingsPage)
               .b(
                  new alo(
                        new Zh(LC.b("Show As Percentages"), this.usePercentages, this.refreshSettingsPageCallback()),
                        "pvp_info_display_showpercent",
                        this::refreshSettingsPage
                     )
                     .b(
                        this.usePercentages.isTrue(),
                        new Zh(LC.b("Show % Symbol"), this.showPercentageSymbol),
                        new Zl(LC.b("Decimal Amount"), (var1x, var2x) -> {
                           this.decimalAmount.setValue(var2x);
                           this.eg((int)var2x);
                        }, this.decimalAmount.floatValue(), 0.0F, 3.0F, 1.0F)
                     )
                     .b(this.usePercentages.isTrue() && this.showPercentualColors.isFalse(), new Zj(LC.b("Percentage Color"), this.percentageColor)),
                  new alo(
                        new Zj(LC.b("Background"), this.graphicModeSettings.jg()).a(true, this.refreshSettingsPageCallback()).aoL(),
                        "pvp_info_display_bg",
                        this::refreshSettingsPage
                     )
                     .b(
                        this.graphicModeSettings.jg().isEnabled(),
                        new Zj(LC.b("Border Color"), this.graphicModeSettings.jh()).eA(true).aoL(),
                        new Zh(LC.b("Rounded Corners"), this.graphicModeSettings.jo())
                     ),
                  new alo(new Zh(LC.b("Show Title"), this.showTitle, var1x -> {
                     this.aqX();
                     this.refreshSettingsPageCallback();
                  }), "pvp_info_display_showtitle", this::refreshSettingsPage).b(this.showTitle.isTrue(), new Zj(LC.b("Title Color"), this.titleColor)),
                  new alo(
                        new Zh(LC.b("Accuracy Color Mode"), this.showPercentualColors, this.refreshSettingsPageCallback()),
                        "pvp_info_display_percentcolor",
                        this::refreshSettingsPage
                     )
                     .b(
                        this.showPercentualColors.isTrue(),
                        new Zj(LC.b("100% - 80% Accuracy"), this.valueColor),
                        new Zj(LC.b("80% - 60% Accuracy"), this.eightyColor),
                        new Zj(LC.b("60% - 40% Accuracy"), this.sixtyColor),
                        new Zj(LC.b("40% - 20% Accuracy"), this.fortyColor),
                        new Zj(LC.b("20% - 0% Accuracy"), this.twentyColor)
                     )
               )
               .b(this.showPercentualColors.isFalse(), new Zj(LC.b("Value Color"), this.valueColor))
               .b(new Zj(LC.b("Prefix Color"), this.prefixColor), new Zj(LC.b("Separator Color"), this.separatorColor)),
            new alo(LC.b("Enabled Stats"), (MutableBoolean)null, null)
               .L(new FC(this, var2 - (db.getInstance().fu().hl() == nd.CENTER ? 20 : 16), new ArrayList<>(this.pvpStatistics.values()), null, null)),
            new alo(LC.b("Keybinds"), (MutableBoolean)null, null).b(new Zp(LC.b("Reset Keybind"), this.resetKeybinding))
         );
      return var3.r(this);
   }

   @Override
   public void registerKeybinds(Yr var1) {
      super.registerKeybinds(var1);
      var1.a(new gn(LC.b("PvP Info"), LC.b("Reset Session"), this.resetKeybinding, var1x -> {
         this.aqV();
         return false;
      }));
   }

   @Override
   public void reset() {
      this.resetKeybinding.reset();
      this.decimalAmount.setValue(0.0);
      this.usePercentages.setValue(true);
      this.showPercentageSymbol.setValue(true);
      this.prefixColor.b(net.badlion.clientcommon.util.U.cEf);
      this.valueColor.b(net.badlion.clientcommon.util.U.cEf);
      this.percentageColor.b(net.badlion.clientcommon.util.U.cEf);
      this.separatorColor.b(net.badlion.clientcommon.util.U.cEf);
      this.showTitle.setTrue();
      this.titleColor.b(net.badlion.clientcommon.util.U.cEf);
      this.showPercentualColors.setFalse();
      this.eightyColor.setColor(-10032640);
      this.sixtyColor.setColor(-256);
      this.fortyColor.setColor(-26368);
      this.twentyColor.setColor(-65536);
      this.pvpStatistics.clear();
      this.aqS();
      this.eg(0);
      this.aUL = Float.NaN;
      this.aqX();
      super.reset();
   }

   @Override
   protected void eF(boolean var1) {
      if (this.isEnabled()) {
         dO var2 = this.graphicModeSettings;
         boolean var3 = var2.iG().getValue();
         boolean var4 = var3 || !db.jn.Mm();
         this.fd(var4);
         this.aUF.c(0.0F, 0.0F, this.ayg(), this.ayf(), var2.jg());
         boolean var5 = this.showTitle.isTrue();
         float var6 = 2.0F;
         float var7 = 148.0F;
         float var8 = 2.0F;
         float var9 = 2.0F;
         float var10 = 148.0F;
         float var11 = 2.0F;
         int var12 = var3 ? 12 : 11;
         this.aUP = 0;
         if (var5) {
            String var13 = LC.b("{0}PVP Info:", WY.BOLD);
            this.a(var9, var11, var13, var3, this.titleColor);
            var11 += var12 + (var3 ? 4 : 3);
         }

         int var23 = 0;

         for (afD var15 : this.pvpStatistics.values()) {
            if (var15.isEnabled()) {
               var9 += this.a(var9, var11, LC.translate(var15.getName()), var3, this.prefixColor);
               this.a(var9, var11, ": ", var3, this.separatorColor);
               boolean var16 = var15.axK() && this.usePercentages.isTrue() && this.showPercentageSymbol.isTrue();
               String var17 = var15.a(this.aUN, this.usePercentages.isTrue());
               if (var15.axL() == afG.HEALTH_REGEN && Float.isNaN(this.aUL)) {
                  var17 = this.aUN.cL(0.0F);
               }

               var10 -= db.minecraft.UO().cq(var17 + (var16 ? "%" : ""));
               var10 -= var16 && var3 ? 5.0F : 0.0F;
               var10 += this.a(var10, var11, var17, var3, this.a(var15));
               if (var16) {
                  this.a(var10, var11, "%", var3, this.a(var15));
               }

               var11 += var12;
               var9 = 2.0F;
               var10 = 148.0F;
               var23++;
            }
         }

         if (var23 == 0) {
            var9 += 5.0F;
            String var24 = LC.b("{0}No displayable statistics", WY.GRAY + " ");
            this.a(this.aUO, var9, var11, var24, var3, true, aCN.afV);
         }

         this.fe(var4);
      }
   }

   private float a(float var1, float var2, String var3, boolean var4, aCN var5) {
      MutableInt var6;
      if (this.aUP >= this.XI.size()) {
         var6 = new MutableInt(-1);
         this.XI.add(var6);
      } else {
         var6 = this.XI.get(this.aUP);
      }

      this.aUP++;
      return this.a(var6, var1, var2, var3, var4, var5);
   }

   private aCN a(afD var1) {
      if (var1.axK() && this.showPercentualColors.isTrue()) {
         float var2 = var1.axJ() / 100.0F;
         if (var2 > 0.8F) {
            return this.valueColor;
         }

         if (var2 <= 0.8F && var2 > 0.6F) {
            return this.eightyColor;
         }

         if (var2 <= 0.6F && var2 > 0.4F) {
            return this.sixtyColor;
         }

         if (var2 <= 0.4F && var2 > 0.2F) {
            return this.fortyColor;
         }

         if (var2 < 0.2F) {
            return this.twentyColor;
         }
      }

      return this.valueColor;
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled()) {
         if (var1 instanceof fT) {
            this.KO();
         } else if (var1 instanceof fI) {
            this.anD();
         } else if (var1 instanceof eK) {
            this.aqU();
         }

         super.onEvent(var1);
      }
   }

   private void KO() {
      UP var1 = db.minecraft.UP();
      if (var1 == null) {
         this.aUM = null;
      } else {
         this.e(var1);
         this.aUM = var1;
      }
   }

   private void e(UP var1) {
      float var2 = var1.Xs();
      if (var1 != this.aUM) {
         this.aUK = var2;
      } else {
         float var3 = this.aUK;
         if (!Float.isNaN(var3)) {
            float var4 = var2 - var3;
            if (var4 > 0.0F) {
               this.aUL += var4;
            }
         }

         this.aUK = var2;
      }
   }

   private void anD() {
      this.aUK = Float.NaN;
      this.aUL = 0.0F;
   }

   private void aqU() {
      UP var1 = db.minecraft.UP();
      if (var1.YK()) {
         this.a(afG.WTAP);
      } else {
         this.a(afG.WTAP, 1, 1.0F);
      }
   }

   public void a(UQ var1) {
      if (this.isEnabled()) {
         Vg var2 = var1.la();
         Ve var3 = var2.kC();
         if (var3 != null && var3.aab()) {
            double var4 = var1.f(db.minecraft.UP());
            if (var4 > 16.0) {
               return;
            }

            List var6 = var3.f(var2);

            for (int var7 = 0; var7 < var6.size(); var7++) {
               Xy var8 = (Xy)var6.get(var7);
               if (var8.ajY() == 6) {
                  int var9 = var8.ajZ();
                  double var10 = 1.0 - Math.sqrt(var4) * 0.25;
                  int var12 = c(var10, var9);
                  int var13 = c(1.0, var9);
                  this.a(afG.POTION, var12, var12);
                  this.a(afG.POTION, var13 - var12);
               }
            }
         }
      }
   }

   public void a(UR var1) {
      if (this.isEnabled()) {
         if (var1 instanceof UH) {
            this.a(afG.ARROW);
         } else if (var1 instanceof UN) {
            this.a(afG.ROD);
         }
      }
   }

   public void a(UR var1, UI var2) {
      if (this.isEnabled()) {
         if (db.minecraft.UP() == var1.Zz()) {
            if (var1 instanceof UH) {
               this.a(afG.ARROW, 1, 1.0F);
            } else if (var1 instanceof UN) {
               this.a(afG.ROD, 1, 1.0F);
            }
         }
      }
   }

   public void a(UN var1) {
      if (this.isEnabled()) {
         this.a(afG.ROD, 1, -1.0F);
      }
   }

   private void eg(int var1) {
      if (var1 == 0) {
         this.aUN = new abo.c(null);
      } else {
         char[] var2 = new char[var1 + 2];
         Arrays.fill(var2, '#');
         var2[1] = '.';
         this.aUN = new abo.a(new String(var2));
      }
   }

   private void aqV() {
      this.pvpStatistics.values().forEach(afD::reset);
      this.aUL = Float.NaN;
   }

   private void a(afG var1) {
      this.a(var1, 1, -1.0F);
   }

   private void a(afG var1, int var2) {
      this.a(var1, var2, -1.0F);
   }

   private void a(afG var1, int var2, float var3) {
      afD var4 = this.pvpStatistics.get(var1);
      if (var4 != null) {
         var4.l(var2, var3);
      }
   }

   @Override
   public void aqW() {
      this.aqX();
   }

   private void aqX() {
      int var1 = 112 + (this.showTitle.isTrue() ? 30 : 0);
      var1 += db.getInstance().getActiveModProfile().getBetterframesConfig().getLiteFancyFont().booleanValue() ? 20 : 0;
      double var2 = this.getScaleX();
      this.aDS().setSize(300.0F, var1);
      f var4 = this.mz();
      if (var4 != null) {
         if (var4 instanceof i) {
            gy.a((i)var4);
            var4 = this.mz();
         }

         var4.setSize((float)(300.0 * var2), (float)(var1 * var2));
      }
   }

   private static int c(double var0, int var2) {
      return (int)(var0 * (4 << var2) + 0.5);
   }

   private static final class a implements abo.b {
      private final DecimalFormat ajj;

      a(String var1) {
         this.ajj = new DecimalFormat(var1);
      }

      @Override
      public String cL(float var1) {
         return this.ajj.format(var1);
      }
   }

   public interface b {
      String cL(float var1);
   }

   private static final class c implements abo.b {
      private c() {
      }

      @Override
      public String cL(float var1) {
         return Integer.toString((int)var1);
      }
   }
}
