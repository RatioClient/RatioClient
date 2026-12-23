package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.UP;
import net.badlion.a.UY;
import net.badlion.a.Vg;
import net.badlion.a.Vj;
import net.badlion.a.Xy;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Zh;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.auf;
import net.badlion.a.auh;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.gb;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public class cH extends bF {
   @aBP
   @aBX(
      bpW = "4.4"
   )
   private MutableBoolean alwaysShow = new MutableBoolean(false);
   protected final transient Map<UY, String> cel = new HashMap<>();
   private final transient auh aUF = new auh(this);
   private final transient MutableInt renderStringId = new MutableInt(-1);
   private transient int cem = -1;
   private transient int cen = 0;

   public cH() {
      super(LC.cW("Item Info"), LC.cW("Display enchants briefly when picking up an item"), false);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931220-Item-Info-Mod");
      this.iconDimension = new net.badlion.clientcommon.util.aU(78, 78);
      this.setShowInModslist(true);
      this.a(new gb[]{gb.GRAPHICS});
      this.h(new net.badlion.a.b(net.badlion.a.l.BOTTOM_RIGHT, 1.0F, 0.42777777F, 300.0F, 28.0F, 1920, 1080));
      this.ccW = true;
   }

   @Override
   public void init() {
      this.cel.put(UY.PROTECTION, "P");
      this.cel.put(UY.FIRE_PROTECTION, "FP");
      this.cel.put(UY.FEATHER_FALLING, "FF");
      this.cel.put(UY.BLAST_PROTECTION, "BP");
      this.cel.put(UY.PROJECTILE_PROTECTION, "PP");
      this.cel.put(UY.RESPIRATION, "R");
      this.cel.put(UY.AQUA_AFFINITY, "AA");
      this.cel.put(UY.THORNS, "T");
      this.cel.put(UY.DEPTH_STRIDER, "DS");
      this.cel.put(UY.FROST_WALKER, "FW");
      this.cel.put(UY.BINDING_CURSE, "CoB");
      this.cel.put(UY.SOUL_SPEED, "SS");
      this.cel.put(UY.SWIFT_SNEAK, "SwS");
      this.cel.put(UY.SHARPNESS, "SH");
      this.cel.put(UY.SMITE, "SM");
      this.cel.put(UY.BANE_OF_ARTHROPODS, "BoA");
      this.cel.put(UY.KNOCKBACK, "KB");
      this.cel.put(UY.FIRE_ASPECT, "FA");
      this.cel.put(UY.LOOTING, "L");
      this.cel.put(UY.SWEEPING, "SW");
      this.cel.put(UY.SWEEPING_EDGE, "SW");
      this.cel.put(UY.EFFICIENCY, "EFF");
      this.cel.put(UY.SILK_TOUCH, "ST");
      this.cel.put(UY.UNBREAKING, "UNB");
      this.cel.put(UY.FORTUNE, "F");
      this.cel.put(UY.POWER, "POW");
      this.cel.put(UY.PUNCH, "PUN");
      this.cel.put(UY.FLAME, "FLA");
      this.cel.put(UY.INFINITY, "INF");
      this.cel.put(UY.LUCK_OF_THE_SEA, "LoS");
      this.cel.put(UY.LURE, "LU");
      this.cel.put(UY.LOYALTY, "LOY");
      this.cel.put(UY.IMPALING, "IMP");
      this.cel.put(UY.RIPTIDE, "RT");
      this.cel.put(UY.CHANNELING, "CH");
      this.cel.put(UY.MULTISHOT, "MS");
      this.cel.put(UY.QUICK_CHARGE, "QC");
      this.cel.put(UY.PIERCING, "PC");
      this.cel.put(UY.MENDING, "MEN");
      this.cel.put(UY.VANISHING_CURSE, "CoV");
      this.cel.put(UY.BREACH, "Br");
      this.cel.put(UY.WIND_BURST, "WB");
      this.cel.put(UY.DENSITY, "DEN");
      this.customModText.b(this);
      auf.registerCallback(this, auf.ENCHANT_LIST, new cI(this));
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      super.init();
      this.customModText.bhM().a(auf.ENCHANT_LIST, this.graphicModeSettings.ji().bBe());
   }

   @Override
   public void reset() {
      this.getGraphicModeSettings().ji().bBf();
      this.getGraphicModeSettings().jg().bBf();
      this.customModText.bhU();
      this.defaultBox.setSize(300.0F, 28.0F);
      this.alwaysShow.setFalse();
      super.reset();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      this.a(var3, var2, new bF[0]);
      this.a(var3);
      super.a(var3, var2, true);
      var3.a(YJ.GENERAL).a(new Zh(LC.b("Always show HUD"), this.alwaysShow).ff("alwaysShow"));
      return var3.r(this);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fT) {
         if (this.alwaysShow.isFalse() && this.cen > 0) {
            this.cen--;
         }

         UP var2 = net.badlion.a.db.minecraft.UP();
         if (var2 == null) {
            return;
         }

         if (this.alwaysShow.isTrue()) {
            this.cen = 0;
         } else {
            int var3 = var2.YF().abn();
            if (this.cem != var3) {
               this.cen = 40;
               this.cem = var3;
            }
         }
      }

      if (var1 instanceof fC) {
         this.getGraphicModeSettings().ji().awq();
         this.getGraphicModeSettings().jg().awq();
         if (!this.getText().isEmpty()) {
            this.customModText.bhQ();
         }
      }

      super.onEvent(var1);
   }

   private String getText() {
      if (this.customModText.bia() && !this.customModText.bie()) {
         return "KB 1 BoA 2 FA 1";
      } else if (net.badlion.a.db.getInstance().fD().isOpen()) {
         return "KB 1 BoA 2 FA 1";
      } else if (net.badlion.a.db.minecraft.UP() == null || net.badlion.a.db.minecraft.UP().YD().isEmpty()) {
         return "";
      } else {
         return net.badlion.a.db.minecraft.UP().YD().kC().aab() ? this.bgg() : this.bgh();
      }
   }

   private String bgg() {
      StringBuilder var1 = new StringBuilder();
      List var2 = net.badlion.a.db.minecraft.UP().YD().kC().f(net.badlion.a.db.minecraft.UP().YD());
      if (var2 != null) {
         for (Xy var4 : var2) {
            if (var4 != null) {
               Vj var5 = net.badlion.a.db.minecraft.Ve().cV(var4.ajY());
               String var6 = net.badlion.a.db.minecraft.d(var5.getName());
               var6 = var6 + " " + (var4.ajZ() + 1);
               var1.append(var6).append(" ");
               if (var4.ke() / 20 > 0) {
                  var1.append("(")
                     .append(var4.ke() / 20 / 60)
                     .append(":")
                     .append(String.format(Locale.ROOT, "%02d", var4.ke() / 20 % 60))
                     .append(")")
                     .append(" ");
               }
            }
         }
      }

      return var1.toString().trim();
   }

   public String bgh() {
      StringBuilder var1 = new StringBuilder();
      UP var2 = net.badlion.a.db.minecraft.UP();
      Vg var3 = var2.YD();
      int var4 = net.badlion.a.db.getInstance().fr().ordinal();
      int var5 = 0;

      for (UY var9 : UY.values()) {
         if (var9.version.ordinal() <= var4) {
            int var10 = var3.b(var9);
            if (var10 != 0) {
               String var11 = this.cel.get(var9);
               if (var11 != null) {
                  if (var5++ != 0) {
                     var1.append(" ");
                  }

                  var1.append(var11).append(" ").append(var10);
               }
            }
         }
      }

      return var1.toString();
   }

   @Override
   protected void eF(boolean var1) {
      if (this.isEnabled()) {
         if (this.alwaysShow.isTrue() || this.cen > 0) {
            String var2 = this.getText();
            if (!var2.isEmpty()) {
               boolean var3 = this.graphicModeSettings.iG().getValue() || !net.badlion.a.db.jn.Mm() || var1;
               if (var3) {
                  float var4 = this.alwaysShow.isTrue() ? 255.0F : this.cen / 255.0F;
                  net.badlion.a.db.iW.color(1.0F, 1.0F, 1.0F, var4);
               }

               if (this.customModText.bia()) {
                  this.customModText.bhR();
                  this.c(this.customModText.bhT(), this.customModText.bhS(), var3);
                  this.customModText.a(this.aUF, var1);
                  this.fe(var3);
               } else {
                  int var6;
                  if (!this.getGraphicModeSettings().iG().booleanValue()) {
                     var6 = net.badlion.a.db.minecraft.UO().cq(var2);
                  } else {
                     float var5 = 2.0F * (float)this.getScaleY();
                     var6 = (int)(net.badlion.a.db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 11.0F * var5, var2) / var5);
                  }

                  var6 += 10;
                  int var8 = Math.max(this.ayg(), var6 * 2);
                  this.c((int)(var8 * (this.getScaleY() / this.getScaleX())), this.ayf(), var3);
                  this.aUF.c(0.0F, 0.0F, var8, this.ayf(), this.graphicModeSettings.jg());
                  this.a(
                     0,
                     0,
                     (int)(var8 * this.getScaleX()),
                     this.getHeight(),
                     new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.renderStringId, var2)}
                  );
                  this.fe(var3);
               }
            }
         }
      }
   }
}
