package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.UP;
import net.badlion.a.UY;
import net.badlion.a.Vg;
import net.badlion.a.Vj;
import net.badlion.a.WJ;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Ys;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.fC;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public class cM extends Ys {
   private final transient WJ cex = net.badlion.a.db.jd.dY("blc/textures/gui/armourprotection.png");
   @aBP
   private aCN labelColor = new aCN(-1);
   @aBX(
      bpW = "4.4.1"
   )
   @aBP
   private aCN toughnessColor = new aCN(-1);
   @aBP
   private MutableBoolean fancyFont = new MutableBoolean(false);
   @aBP
   private cM.a selected = cM.a.BOTTOM_LEFT;
   @aBX(
      bpW = "4.4.1"
   )
   @aBP
   private final MutableBoolean showToughness = new MutableBoolean(false);
   private final transient MutableInt renderStringId = new MutableInt(-1);

   public cM() {
      super(LC.cW("Protection"), LC.cW("Display amount of protection your armor provides"), false);
      this.iconDimension = new net.badlion.clientcommon.util.aU(74, 82);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931060-Protection-Mod");
   }

   @Override
   public void reset() {
      this.selected = cM.a.BOTTOM_LEFT;
      this.labelColor = new aCN(-1);
      this.toughnessColor = new aCN(-1);
      this.fancyFont.setValue(false);
      this.showToughness.setFalse();
      super.reset();
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
      this.offsetX = -2;
      super.init();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL)
         .a(
            new Ze<>(LC.b("Location"), this.selected, cM.a.values(), var1x -> this.selected = var1x, cM.a::getDisplay),
            net.badlion.a.db.eX() ? null : new Zh(LC.b("Badlion Font"), this.fancyFont),
            new Zh(LC.b("Show Armor Toughness"), this.showToughness)
         );
      var3.a(YJ.COLOR).a(new Zj(LC.b("Text"), this.labelColor), new Zj(LC.b("Toughness"), this.toughnessColor));
      return var3.r(this);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC) {
         this.labelColor.awq();
         this.toughnessColor.awq();
      }

      super.onEvent(var1);
   }

   public void render(int var1, int var2) {
      if (this.isEnabled()) {
         if (this.gameInstance.US() != null && this.gameInstance.US().afJ().isInventoryType()) {
            int var3 = this.selected == cM.a.BOTTOM_RIGHT ? var1 - 75 : 15;
            int var4 = var2 - 60;
            net.badlion.a.db.iW.adZ();
            net.badlion.a.db.jl.a(this.cex);
            net.badlion.a.db.iY.c(var3, var4, 0.0F, 0.0F, 19, 21, 19.5F, 21.5F);
            String var5 = this.bgp() + "%";
            float var6 = this.Zy();
            String var7 = "+" + var6;
            boolean var8 = net.badlion.a.db.eX()
               ? net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getLiteFancyFont().isTrue()
               : this.fancyFont.isTrue();
            if (!var8) {
               this.gameInstance.UO().a(var5, var3 + 23, var4 + 5, this.labelColor, false, false);
               if (this.showToughness.isTrue() && var6 > 0.0F) {
                  this.gameInstance.UO().a(var7, var3 + 23, var4 + 15, this.toughnessColor, false, false);
               }
            } else {
               float var9 = 2.0F * new net.badlion.clientcommon.util.cb().getScaleFactor();
               net.badlion.clientcommon.util.aF.glPushMatrix();
               net.badlion.clientcommon.util.aF.glScalef(1.0F / var9, 1.0F / var9, 1.0F);
               int var10 = this.labelColor.Ay().getRed();
               int var11 = this.labelColor.Ay().getGreen();
               int var12 = this.labelColor.Ay().getBlue();
               int var13 = this.labelColor.Ay().getAlpha();
               net.badlion.a.db.customFontManager
                  .a(null, MT.OPEN_SANS_SEMIBOLD, (var3 + 23) * var9, (var4 + 5) * var9, 11.0F * var9, var5, var10, var11, var12, var13);
               if (this.showToughness.isTrue() && var6 > 0.0F) {
                  var10 = this.toughnessColor.Ay().getRed();
                  var11 = this.toughnessColor.Ay().getGreen();
                  var12 = this.toughnessColor.Ay().getBlue();
                  var13 = this.toughnessColor.Ay().getAlpha();
                  net.badlion.a.db.customFontManager
                     .a(null, MT.OPEN_SANS_SEMIBOLD, (var3 + 23) * var9, (var4 + 15) * var9, 9.0F * var9, var7, var10, var11, var12, var13);
               }

               net.badlion.clientcommon.util.aF.glPopMatrix();
            }

            net.badlion.a.db.iW.aea();
            net.badlion.a.db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         }
      }
   }

   private float Zy() {
      UP var1 = this.gameInstance.UP();
      return var1 == null ? 0.0F : var1.Zy();
   }

   private double bgp() {
      UP var1 = this.gameInstance.UP();
      if (var1 == null) {
         return 0.0;
      } else {
         int var2 = var1.YI() * 4;
         int var3 = 0;
         Vj var4 = this.gameInstance.Ve().acm();
         if (var1.a(var4)) {
            var3 = Math.min(5, var1.b(var4).ajZ() + 1) * 5;
         }

         double var5 = (100.0 - var2) * (var3 / 25.0);
         int var7 = 0;

         for (int var8 = 0; var8 < 4; var8++) {
            Vg var9 = var1.YF().cS(var8);
            if (!var9.isEmpty()) {
               var7 += var9.b(UY.PROTECTION);
            }
         }

         double var10 = (100.0 - var2 - var5) * (var7 / 25.0);
         return Math.round((var2 + var10 + var5) * 100.0) / 100.0;
      }
   }

   private static enum a {
      BOTTOM_LEFT(LC.cW("Bottom Left")),
      BOTTOM_RIGHT(LC.cW("Bottom Right"));

      private final String display;

      private a(String var3) {
         this.display = var3;
      }

      public String getDisplay() {
         return LC.translate(this.display);
      }
   }
}
