package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.aub;
import net.badlion.a.auf;
import net.badlion.a.auh;
import net.badlion.a.eN;
import net.badlion.a.eS;
import net.badlion.a.fq;
import net.badlion.a.gb;
import net.badlion.a.gp;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public class cr extends bF {
   @aBP
   private cr.a button = cr.a.LMB;
   @aBP
   private final net.badlion.clientcommon.util.az reversed = new net.badlion.clientcommon.util.az(true);
   @aBP
   private final net.badlion.clientcommon.util.az showDecimal = new net.badlion.clientcommon.util.az(false);
   @aBP
   @aBX(
      bpW = "3.5"
   )
   private final net.badlion.clientcommon.util.az removeCpsText = new net.badlion.clientcommon.util.az(false);
   @aBP
   private String customPrefix = "CPS";
   @aBP
   private final net.badlion.clientcommon.util.aj combinedSeparatorColor = new net.badlion.clientcommon.util.aj(-1);
   @aBP
   private final MutableBoolean ignoreCancelledClicks = new MutableBoolean(true);
   private final transient auh aUF = new auh(this);
   private transient gp bYX = new gp("CPS");
   private final transient MutableInt cdM = new MutableInt(-1);
   private final transient MutableInt cdN = new MutableInt(-1);
   private final transient MutableInt cdO = new MutableInt(-1);
   private final transient MutableInt cdP = new MutableInt(-1);
   private final transient MutableInt cdQ = new MutableInt(-1);
   private transient aub cdR;
   private transient aub cdS;

   public cr() {
      super(LC.cW("CPS"), LC.cW("Display your clicks per second"), false, Yv.POPULAR, Yv.PVP);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991659-CPS-Mod");
      this.names.add("Clicks Per Second");
      this.a(new gb[]{gb.GRAPHICS, gb.TEXT});
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_RIGHT, 0.9953125F, 0.56666666F, 130.0F, 30.0F, 1920, 1080));
      this.bC(200, 1);
      this.ccW = true;
      this.ccY = true;
      this.forceAddMod = true;
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.CLICK_MOUSE);
      this.registerEvent(net.badlion.clientcommon.event.a.CANCELLED_CLICK_MOUSE);
      this.customModText.b(this);
      auf.registerCallback(this, cr.a.LMB.getTextVariable(), new cs(this));
      auf.registerCallback(this, auf.CPS_SEPARATOR, new ct(this));
      auf.registerCallback(this, cr.a.RMB.getTextVariable(), new cu(this));
      this.cdR = new aub(cr.a.LMB.ordinal(), this.showDecimal);
      this.cdS = new aub(cr.a.RMB.ordinal(), this.showDecimal);
      this.cdR.bhF();
      this.cdS.bhF();
      boolean var1 = net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getBoxForName(this.getBoxId()) == null;
      super.init();
      this.customModText
         .bhM()
         .a(cr.a.LMB.getTextVariable(), this.graphicModeSettings.ji().bBe())
         .a(auf.CPS_SEPARATOR, this.graphicModeSettings.ji().bBe())
         .a(cr.a.RMB.getTextVariable(), this.graphicModeSettings.ji().bBe())
         .d(" CPS", this.graphicModeSettings.ji().bBe());
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      this.a(var3, var2, new bF[0]);
      this.a(var3);
      YQ var4 = var3.a(YJ.GENERAL);
      YQ var5 = var3.a(YJ.COLOR);
      var4.a(new Ze<>(LC.b("CPS Type"), this.button, cr.a.values(), new cv(this)));
      this.ccX = true;
      YQ var6 = var3.a(YJ.ADVANCED);
      var6.a(new Zh(LC.b("Show Decimal"), this.showDecimal), new Zh(LC.b("Ignore Cancelled Clicks"), this.ignoreCancelledClicks));
      if (!net.badlion.a.db.eX()) {
         var6.a(new Zh(LC.b("Badlion Font"), this.ccT == gb.TEXT ? this.textModeSettings.iG() : this.graphicModeSettings.iG(), new cw(this)));
         var6.a(new Zh(LC.b("Vanilla Font"), this.ccT == gb.TEXT ? this.textModeSettings.jq() : this.graphicModeSettings.jq(), new cx(this)));
      }

      if (this.ccT == gb.GRAPHICS) {
         var6.a(new Zh(LC.b("Reverse Text"), this.reversed), new Zh(LC.b("Remove CPS Text"), this.removeCpsText));
      }

      super.a(var3, var2);
      var5.a(new Zj(LC.b("Separator"), this.combinedSeparatorColor));
      return var3.r(this);
   }

   @Override
   public void reset() {
      this.bC(140, 1);
      this.button = cr.a.LMB;
      this.reversed.setValue(true);
      this.showDecimal.setValue(false);
      this.customPrefix = "CPS";
      this.combinedSeparatorColor.setColor(-1);
      this.combinedSeparatorColor.d(aCN.a.STATIC);
      this.removeCpsText.setValue(false);
      this.customModText.bhU();
      this.defaultBox.setSize(130.0F, 30.0F);
      this.ignoreCancelledClicks.setValue(true);
      super.reset();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fq) {
         this.customModText.bhQ();
         if (this.combinedSeparatorColor != null) {
            this.combinedSeparatorColor.awq();
         }

         if (this.cdR != null) {
            this.cdR.Cz();
         }

         if (this.cdS != null) {
            this.cdS.Cz();
         }
      }

      if (var1 instanceof eS && (this.ignoreCancelledClicks.isFalse() || !(var1 instanceof eN))) {
         eS var2 = (eS)var1;
         if (this.cdR != null) {
            this.cdR.a(var2);
         }

         if (this.cdS != null) {
            this.cdS.a(var2);
         }
      }

      super.onEvent(var1);
   }

   public String a(cr.a var1) {
      if (var1 == cr.a.COMBINED) {
         double var6 = this.cdR.bhG();
         double var4 = this.cdS.bhG();
         return this.showDecimal.booleanValue() ? var6 + " " + '❘' + " " + var4 : (int)var6 + " " + '❘' + " " + (int)var4;
      } else {
         double var2;
         if (net.badlion.a.db.getInstance().fD().isOpen()) {
            var2 = 99.0;
         } else {
            var2 = var1 == cr.a.LMB ? this.cdR.bhG() : this.cdS.bhG();
         }

         return this.showDecimal.booleanValue() ? String.valueOf(var2) : String.valueOf((int)var2);
      }
   }

   @Override
   protected void eF(boolean var1) {
      if (this.isEnabled()) {
         String var2 = this.a(this.button);
         switch (this.ccT) {
            case TEXT:
               this.bYX.setValue(this.getTextModeSettings().iG().getValue() ? var2.replace('❘', 'I') : var2);
               this.a(this.ccN, new gp[]{this.bYX});
               break;
            case GRAPHICS:
               String var3 = this.reversed.booleanValue()
                  ? var2 + (this.removeCpsText.isFalse() ? " CPS" : "")
                  : (this.removeCpsText.isTrue() ? "" : (this.button == cr.a.COMBINED ? "CPS " : "CPS: ")) + var2;
               boolean var4 = this.graphicModeSettings.iG().getValue();
               boolean var5 = var4 || !net.badlion.a.db.jn.Mm() || var1;
               if (this.customModText.bia()) {
                  this.customModText.bhR();
                  this.c(this.customModText.bhT(), this.customModText.bhS(), var5);
                  this.customModText.a(this.aUF, var1);
               } else {
                  this.fd(var5);
                  this.aUF.c(0.0F, 0.0F, this.ayg(), this.ayf(), this.graphicModeSettings.jg());
                  if (this.button == cr.a.COMBINED) {
                     boolean var6 = this.bfE();
                     boolean var7 = this.ccY;
                     this.ccY = false;
                     float var8 = this.graphicModeSettings.js().getValue() * 2.0F * (float)this.getScaleY();
                     float var9;
                     float var10;
                     if (!var4) {
                        var9 = net.badlion.a.db.minecraft.UO().abU() * var8;
                        var10 = net.badlion.a.db.minecraft.UO().cq(var3) * var8;
                     } else {
                        var9 = var8 * 11.0F;
                        var10 = net.badlion.a.db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, var9, var3.replace("❘", "I"));
                     }

                     double var11 = this.cdR.bhG();
                     double var13 = this.cdS.bhG();
                     String var15 = (this.reversed.booleanValue() ? "" : (this.removeCpsText.isTrue() ? "" : "CPS "))
                        + (this.showDecimal.booleanValue() ? var11 + "" : (int)var11 + "")
                        + " ";
                     String var16;
                     if (!var4) {
                        var16 = "❘";
                     } else {
                        var16 = "I";
                     }

                     String var17 = " "
                        + (this.showDecimal.booleanValue() ? var13 + "" : (int)var13 + "")
                        + (this.reversed.booleanValue() ? (this.removeCpsText.isFalse() ? " CPS" : "") : "");
                     float var18 = this.getWidth() / 2.0F;
                     float var19 = this.getHeight() / 2.0F;
                     float var20 = var10 / 2.0F;
                     float var21 = var9 / 2.0F;
                     net.badlion.clientcommon.util.aF.glPushMatrix();
                     net.badlion.clientcommon.util.aF.glTranslatef(
                        (var18 - var20) / (float)this.getScaleX(), (var19 - var21) / (float)this.getScaleY(), 0.0F, var5
                     );
                     if (!var4) {
                        net.badlion.clientcommon.util.aF.glTranslatef(0.0F, var8 / 2.0F / (float)this.getScaleY(), 0.0F, var5);
                     }

                     float var22 = 0.0F;
                     if (var6) {
                        this.a(this.cdP, var22 - 4.0F, 0.0F, "[", this.graphicModeSettings.jj());
                     }

                     var22 += this.a(this.cdM, var22, 0.0F, var15, this.graphicModeSettings.ji());
                     var22 += this.a(this.cdN, var22, 0.0F, var16, this.combinedSeparatorColor);
                     float var23 = this.a(this.cdO, var22, 0.0F, var17, this.graphicModeSettings.ji());
                     if (var6) {
                        this.a(this.cdQ, var22 + var23, 0.0F, "]", this.graphicModeSettings.jj());
                     }

                     net.badlion.clientcommon.util.aF.glPopMatrix();
                     this.ccY = var7;
                  } else {
                     this.a(this.cdM, net.badlion.clientcommon.util.ab.mp(var3));
                  }
               }

               this.fe(var5);
         }
      }
   }

   public cr.a bfZ() {
      return this.button;
   }

   public net.badlion.clientcommon.util.az bga() {
      return this.reversed;
   }

   public net.badlion.clientcommon.util.az bgb() {
      return this.showDecimal;
   }

   public String bgc() {
      return this.customPrefix;
   }

   public void kD(String var1) {
      this.customPrefix = var1;
   }

   public void a(gp var1) {
      this.bYX = var1;
   }

   public aCN bgd() {
      return this.combinedSeparatorColor;
   }

   public static enum a {
      LMB(LC.cW("LMB"), auf.LMB_CPS),
      RMB(LC.cW("RMB"), auf.RMB_CPS),
      COMBINED(LC.cW("LMB/RMB"), auf.COMBINED_CPS);

      private final String display;
      private final auf textVariable;

      private a(String var3, auf var4) {
         this.display = var3;
         this.textVariable = var4;
      }

      public String getDisplay() {
         return LC.translate(this.display);
      }

      public auf getTextVariable() {
         return this.textVariable;
      }

      @Override
      public String toString() {
         return this.display;
      }
   }
}
