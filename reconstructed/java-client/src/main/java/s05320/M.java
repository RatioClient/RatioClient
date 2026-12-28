package net.badlion.clientcommon.mods.render;
import mc.*;


import java.util.Date;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Zh;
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
import org.apache.commons.lang3.time.FastDateFormat;

public class M extends bF {
   static void a(M var0, boolean var1, boolean var2) {
      var0.q(var1, var2);
   }

   private static final FastDateFormat caG = FastDateFormat.getInstance("hh");
   private static final FastDateFormat caH = FastDateFormat.getInstance("HH");
   private static final FastDateFormat caI = FastDateFormat.getInstance("mm");
   private static final FastDateFormat caJ = FastDateFormat.getInstance("a");
   @aBP
   private final MutableBoolean format24Hour = new MutableBoolean(false);
   private final transient auh aUF;
   private final transient gp bYX = new gp("Clock");
   private transient FastDateFormat caK;
   private final transient MutableInt renderStringId = new MutableInt(-1);
   @aBP
   private boolean useNewSize = false;

   public M() {
      super(LC.cW("Clock"), LC.cW("Display the time"), false);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931620-Clock-Mod");
      this.iconDimension = new net.badlion.clientcommon.util.aU(81, 79);
      this.names.add("Time");
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_RIGHT, 0.9953125F, 0.66944444F, 130.0F, 30.0F, 1920, 1080));
      this.bC(170, 1);
      this.a(new gb[]{gb.GRAPHICS, gb.TEXT});
      this.q(this.format24Hour.booleanValue(), false);
      this.aUF = new auh(this);
      this.ccW = true;
      this.ccY = true;
   }

   @Override
   public void reset() {
      this.format24Hour.setValue(false);
      this.customModText.bhU();
      this.defaultBox.setSize(130.0F, 30.0F);
      this.useNewSize = true;
      super.reset();
   }

   @Override
   public void init() {
      this.customModText.b(this);
      auf.registerCallback(this, auf.HOUR12, new N(this));
      auf.registerCallback(this, auf.HOUR24, new O(this));
      auf.registerCallback(this, auf.MINUTE, new P(this));
      auf.registerCallback(this, auf.AM_PM, new Q(this));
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
      this.q(this.format24Hour.booleanValue(), false);
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      this.a(var3, var2, new bF[0]);
      this.a(var3);
      super.a(var3, var2);
      var3.a(YJ.GENERAL).a(new Zh(LC.b("24 Hour"), this.format24Hour, new R(this)));
      return var3.r(this);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC) {
         this.customModText.bhQ();
      }

      super.onEvent(var1);
   }

   private void q(boolean var1, boolean var2) {
      if (var1) {
         if (this.customModText.bic() != null) {
            this.customModText.bic().clear();
         }

         this.customModText
            .bhM()
            .a(auf.HOUR24, this.graphicModeSettings.ji().bBe())
            .d(":", this.graphicModeSettings.ji().bBe())
            .a(auf.MINUTE, this.graphicModeSettings.ji().bBe());
         this.caK = FastDateFormat.getInstance("HH:mm");
      } else {
         if (this.customModText.bic() != null) {
            this.customModText.bic().clear();
         }

         this.customModText
            .bhM()
            .a(auf.HOUR12, this.graphicModeSettings.ji().bBe())
            .d(":", this.graphicModeSettings.ji().bBe())
            .a(auf.MINUTE, this.graphicModeSettings.ji().bBe())
            .d(" ", this.graphicModeSettings.ji().bBe())
            .a(auf.AM_PM, this.graphicModeSettings.ji().bBe());
         this.caK = FastDateFormat.getInstance("hh:mm a");
      }

      if (var2) {
         this.customModText.aE(null);
      }
   }

   @Override
   protected void eF(boolean var1) {
      if (this.isEnabled()) {
         String var2 = this.caK.format(new Date()).toUpperCase(Locale.ROOT);
         switch (this.ccT) {
            case TEXT:
               this.bYX.setValue(var2);
               this.a(var1, new gp[]{this.bYX});
               break;
            case GRAPHICS:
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
   static FastDateFormat bdM() {
      return caG;
   }

   static FastDateFormat bdO() {
      return caI;
   }

   static FastDateFormat bdN() {
      return caH;
   }

   static FastDateFormat bdP() {
      return caJ;
   }

}
