package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zr;
import net.badlion.a.aBP;
import net.badlion.a.auf;
import net.badlion.a.auh;
import net.badlion.a.fC;
import net.badlion.a.gb;
import net.badlion.a.gp;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class cC extends bF {
   @aBP
   private final net.badlion.clientcommon.util.az reversed = new net.badlion.clientcommon.util.az(true);
   @aBP
   private String textModPrefix = "FPS";
   private final transient auh aUF;
   private transient gp bYX = new gp("FPS");
   private final transient MutableInt renderStringId = new MutableInt(-1);

   public cC() {
      super(LC.cW("FPS"), LC.cW("Display your FPS"), false, Yv.POPULAR, Yv.PVP);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931760-FPS-Mod");
      this.iconDimension = new net.badlion.clientcommon.util.aU(114, 70);
      this.names.add("Frames");
      this.a(new gb[]{gb.GRAPHICS, gb.TEXT});
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_RIGHT, 0.9953125F, 0.46944445F, 130.0F, 30.0F, 1920, 1080));
      this.bC(150, 1);
      this.aUF = new auh(this);
      this.ccW = true;
      this.ccY = true;
      this.forceAddMod = true;
   }

   @Override
   public void reset() {
      this.gs(true);
      this.textModPrefix = "FPS";
      this.bYX = new gp(this.textModPrefix);
      this.customModText.bhU();
      this.defaultBox.setSize(130.0F, 30.0F);
      super.reset();
   }

   @Override
   public void init() {
      this.customModText.b(this);
      auf.registerCallback(this, auf.FPS, new cD(this));
      super.init();
      this.gs(this.reversed.booleanValue());
   }

   private void gs(boolean var1) {
      this.reversed.setValue(var1);
      if (this.customModText.bic() != null) {
         this.customModText.bic().clear();
      }

      if (var1) {
         this.customModText.bhM().a(auf.FPS, this.graphicModeSettings.ji().bBe()).d(" " + LC.b("FPS"), this.graphicModeSettings.ji().bBe());
      } else {
         this.customModText.bhM().d(LC.b("FPS") + " ", this.graphicModeSettings.ji().bBe()).a(auf.FPS, this.graphicModeSettings.ji().bBe());
      }
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      this.a(var3, var2, new bF[0]);
      this.a(var3);
      YQ var4 = var3.a(YJ.GENERAL);
      if (this.ccT == gb.TEXT && this.textModeSettings.jP().isTrue()) {
         var4.a(new Zr(LC.cW("Custom Prefix"), this.textModPrefix, new cE(this)));
      }

      super.a(var3, var2);
      if (this.ccT == gb.GRAPHICS) {
         var4.a(new Zh(LC.b("Reversed Order"), this.reversed, new cF(this)));
      }

      return var3.r(this);
   }

   public int bgf() {
      return net.badlion.a.db.getInstance().fD().isOpen() ? 999 : net.badlion.a.db.minecraft.UL();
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
         int var2 = this.bgf();
         switch (this.ccT) {
            case TEXT:
               this.bYX.setValue(String.valueOf(var2));
               this.a(this.ccN, new gp[]{this.bYX});
               break;
            case GRAPHICS:
               String var3 = this.reversed.isTrue() ? var2 + " FPS" : "FPS: " + var2;
               boolean var4 = this.graphicModeSettings.iG().getValue() || !net.badlion.a.db.jn.Mm() || var1;
               if (this.customModText.bia()) {
                  this.customModText.bhR();
                  this.c(this.customModText.bhT(), this.customModText.bhS(), var4);
                  this.customModText.a(this.aUF, var1);
               } else {
                  this.fd(var4);
                  this.aUF.c(0.0F, 0.0F, this.ayg(), this.ayf(), this.graphicModeSettings.jg());
                  this.a(this.renderStringId, net.badlion.clientcommon.util.ab.mp(var3));
               }

               this.fe(var4);
         }
      }
   }
}
