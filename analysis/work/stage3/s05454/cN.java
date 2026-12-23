package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.Arrays;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zi;
import net.badlion.a.Zr;
import net.badlion.a.aBP;
import net.badlion.a.auf;
import net.badlion.a.auh;
import net.badlion.a.fC;
import net.badlion.a.gb;
import net.badlion.a.gp;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public class cN extends bF {
   @aBP
   private final net.badlion.clientcommon.util.az reversed = new net.badlion.clientcommon.util.az(true);
   @aBP
   private String textModPrefix = "TPS";
   @aBP
   private MutableBoolean colorOnLag = new MutableBoolean(true);
   @aBP
   private WY noLagMCColor = WY.GREEN;
   @aBP
   private WY mediumLagMCColor = WY.YELLOW;
   @aBP
   private WY highLagMCColor = WY.RED;
   private final transient auh aUF;
   private transient gp bYX = new gp("TPS");
   private final transient MutableInt renderStringId = new MutableInt(-1);
   private transient long cey = 0L;
   private final transient Double[] cez = new Double[10];
   private transient int ceA = 0;
   private transient String ceB = "Loading";

   public cN() {
      super(LC.cW("TPS"), LC.cW("Display the server's TPS"), false, Yv.HYPIXEL);
      this.iconDimension = new net.badlion.clientcommon.util.aU(114, 70);
      this.names.add("Lag");
      this.a(new gb[]{gb.GRAPHICS, gb.TEXT});
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_RIGHT, 0.9953125F, 0.46944445F, 130.0F, 30.0F, 1920, 1080));
      this.bC(150, 1);
      this.aUF = new auh(this);
      this.ccW = true;
      this.ccY = true;
      this.forceAddMod = true;
      Arrays.fill(this.cez, Double.valueOf(20.0));
   }

   @Override
   public void reset() {
      this.gs(true);
      this.textModPrefix = "TPS";
      this.bYX = new gp(this.textModPrefix);
      this.customModText.bhU();
      this.defaultBox.setSize(130.0F, 30.0F);
      this.colorOnLag.setTrue();
      this.noLagMCColor = WY.GREEN;
      this.mediumLagMCColor = WY.YELLOW;
      this.highLagMCColor = WY.RED;
      super.reset();
   }

   @Override
   public void init() {
      this.customModText.b(this);
      auf.registerCallback(this, auf.TPS, new cO(this));
      super.init();
      this.gs(this.reversed.booleanValue());
   }

   private void gs(boolean var1) {
      this.reversed.setValue(var1);
      if (this.customModText.bic() != null) {
         this.customModText.bic().clear();
      }

      if (var1) {
         this.customModText.bhM().a(auf.TPS, this.graphicModeSettings.ji().bBe()).d(" " + LC.b("TPS"), this.graphicModeSettings.ji().bBe());
      } else {
         this.customModText.bhM().d(LC.b("TPS") + " ", this.graphicModeSettings.ji().bBe()).a(auf.TPS, this.graphicModeSettings.ji().bBe());
      }
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      this.a(var3, var2, new bF[0]);
      this.a(var3);
      YQ var4 = var3.a(YJ.GENERAL);
      if (this.ccT == gb.TEXT && this.textModeSettings.jP().isTrue()) {
         var4.a(new Zr(LC.cW("Custom Prefix"), this.textModPrefix, new cP(this)));
      }

      super.a(var3, var2);
      if (this.ccT == gb.GRAPHICS) {
         var4.a(new Zh(LC.b("Reversed Order"), this.reversed, new cQ(this)));
      }

      YQ var5 = var3.a(YJ.ADVANCED);
      var5.a(new Zh(LC.b("Change color based on lag"), this.colorOnLag, this.refreshSettingsPageCallback()));
      if (this.colorOnLag.isTrue()) {
         var5.a(new Zi(LC.b("No lag color"), this.noLagMCColor, new cR(this)));
         var5.a(new Zi(LC.b("Medium lag color"), this.mediumLagMCColor, new cS(this)));
         var5.a(new Zi(LC.b("High lag color"), this.highLagMCColor, new cT(this)));
      }

      return var3.r(this);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC) {
         this.customModText.bhQ();
      }

      super.onEvent(var1);
   }

   @Override
   protected void eF(boolean var1) {
      if (this.isEnabled()) {
         switch (this.ccT) {
            case TEXT:
               this.bYX.setValue(this.ceB);
               this.a(this.ccN, new gp[]{this.bYX});
               break;
            case GRAPHICS:
               String var2 = this.reversed.isTrue() ? this.ceB + WY.RESET + " TPS" : "TPS: " + this.ceB;
               boolean var3 = this.graphicModeSettings.iG().getValue() || !net.badlion.a.db.jn.Mm() || var1;
               if (this.customModText.bia()) {
                  this.customModText.bhR();
                  this.c(this.customModText.bhT(), this.customModText.bhS(), var3);
                  this.customModText.a(this.aUF, var1);
               } else {
                  this.fd(var3);
                  this.aUF.c(0.0F, 0.0F, this.ayg(), this.ayf(), this.graphicModeSettings.jg());
                  this.a(this.renderStringId, net.badlion.clientcommon.util.ab.mp(var2));
               }

               this.fe(var3);
         }
      }
   }

   public void bgq() {
      long var1 = System.currentTimeMillis();
      long var3 = var1 - this.cey;
      double var5 = 20.0 / (var3 / 1000.0);
      if (var5 > 30.0) {
         this.cey = var1;
      } else {
         this.cez[this.ceA++] = var5;
         if (this.ceA >= this.cez.length) {
            this.ceA = 0;
         }

         this.cey = var1;
         double var7 = 0.0;
         Double[] var9 = this.cez;
         int var10 = var9.length;

         for (int var11 = 0; var11 < var10; var11++) {
            double var12 = var9[var11];
            var7 += var12 / this.cez.length;
         }

         if (var7 > 20.0) {
            var7 = 20.0;
         }

         String var14 = "";
         if (this.colorOnLag.isTrue()) {
            if (var7 > 19.0) {
               var14 = this.noLagMCColor.toString();
            } else if (var7 > 15.0) {
               var14 = this.mediumLagMCColor.toString();
            } else {
               var14 = this.highLagMCColor.toString();
            }
         }

         this.ceB = var14 + String.format("%.1f", var7);
      }
   }
}
