package net.badlion.clientcommon.mods.render;
import mc.*;

import java.text.DecimalFormat;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.Xv;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Yr;
import net.badlion.a.Zp;
import net.badlion.a.Zr;
import net.badlion.a.aBP;
import net.badlion.a.auf;
import net.badlion.a.auh;
import net.badlion.a.fC;
import net.badlion.a.fq;
import net.badlion.a.gb;
import net.badlion.a.gm;
import net.badlion.a.gn;
import net.badlion.a.gp;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public class db extends bF {
   private final transient DecimalFormat ccF = new DecimalFormat("0.00");
   @aBP
   private String textModPrefix = "Time";
   @aBP
   private final Xv.a activateKey = Xv.a.KEY_L;
   @aBP
   private boolean migratedKeys = false;
   @aBP
   private final gm activateKeybind = new gm(Xv.a.KEY_L, false, false, false);
   @aBP
   private final MutableBoolean activated = new MutableBoolean(false);
   private final transient MutableInt renderStringId = new MutableInt(-1);
   private final transient auh aUF;
   private transient gp bYX = new gp(LC.cW("Time"), true);
   private transient int cbo;
   private transient boolean ceN;
   @aBP
   private boolean useNewSize = false;

   public db() {
      super(LC.cW("Stopwatch"), LC.cW("Records passed time"), false);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013976379-StopWatch-Mod");
      this.iconDimension = new net.badlion.clientcommon.util.aU(71, 82);
      this.a(new gb[]{gb.GRAPHICS, gb.TEXT});
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_RIGHT, 0.578F, 0.655F, 130.0F, 30.0F, 1920, 1080));
      this.bC(200, 1);
      this.aUF = new auh(this);
      this.ccW = true;
      this.ccY = true;
      this.forceNoLiteIcon = true;
   }

   @Override
   public void reset() {
      this.bC(110, 1);
      this.textModPrefix = "Time";
      this.bYX = new gp(LC.translate(this.textModPrefix));
      this.customModText.bhU();
      this.defaultBox.setSize(130.0F, 30.0F);
      this.useNewSize = true;
      this.activateKeybind.reset();
      super.reset();
   }

   @Override
   public void init() {
      this.customModText.b(this);
      auf.registerCallback(this, auf.STOPWATCH, new dc(this));
      boolean var1 = net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getBoxForName(this.getBoxId()) == null;
      if (var1) {
         this.useNewSize = true;
      }

      if (this.useNewSize) {
         this.defaultBox.setSize(130.0F, this.defaultBox.getHeight());
      } else {
         this.defaultBox.setSize(150.0F, this.defaultBox.getHeight());
      }

      super.init();
      this.customModText.bhM().a(auf.STOPWATCH, this.graphicModeSettings.ji().bBe()).d("s", this.graphicModeSettings.ji().bBe());
   }

   @Override
   public void registerKeybinds(Yr var1) {
      if (!this.migratedKeys) {
         this.activateKeybind.b(this.activateKey);
         this.migratedKeys = true;
      }

      this.activateKeybind.c(Xv.a.KEY_L);
      super.registerKeybinds(var1);
      var1.a(new gn(LC.b("Stopwatch"), LC.b("Start / Stop Key"), this.activateKeybind, new dd(this)));
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      this.a(var3, var2, new bF[0]);
      this.a(var3);
      YQ var4 = var3.a(YJ.GENERAL);
      var4.a(new Zp(LC.b("Start / Stop"), this.activateKeybind));
      if (this.ccT == gb.TEXT && this.textModeSettings.jP().getValue()) {
         var4.a(new Zr(LC.b("Custom Prefix:"), this.textModPrefix, new de(this)));
      }

      super.a(var3, var2);
      return var3.r(this);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC) {
         this.customModText.bhQ();
      }

      if (this.isEnabled() && var1 instanceof fq) {
         if (this.activated.getValue()) {
            this.cbo++;
         }

         if (!this.ceN && this.activated.getValue()) {
            this.cbo = 0;
         }

         this.ceN = this.activated.getValue();
      }

      super.onEvent(var1);
   }

   public String bgs() {
      double var1 = this.cbo / 20.0;
      return this.ccF.format(var1);
   }

   @Override
   protected void eF(boolean var1) {
      if (this.isEnabled()) {
         switch (this.ccT) {
            case TEXT:
               String var6 = this.bgs();
               this.bYX.setValue(var6);
               this.a(this.ccN, new gp[]{this.bYX});
               break;
            case GRAPHICS:
               boolean var2 = this.graphicModeSettings.iG().getValue() || !net.badlion.a.db.jn.Mm() || var1;
               if (this.customModText.bia()) {
                  this.customModText.bhR();
                  this.c(this.customModText.bhT(), this.customModText.bhS(), var2);
                  this.customModText.a(this.aUF, var1);
               } else {
                  this.fd(var2);
                  double var3 = this.cbo / 20.0;
                  String var5 = LC.b("{0}s", this.ccF.format(var3));
                  this.aUF.c(0.0F, 0.0F, this.ayg(), this.ayf(), this.graphicModeSettings.jg());
                  this.a(this.renderStringId, net.badlion.clientcommon.util.ab.mp(var5));
               }

               this.fe(var2);
         }
      }
   }
}
