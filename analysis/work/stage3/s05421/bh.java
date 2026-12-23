package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.Arrays;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Ze;
import net.badlion.a.aBP;
import net.badlion.a.auf;
import net.badlion.a.auh;
import net.badlion.a.fC;
import net.badlion.a.gb;
import net.badlion.a.gp;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class bh extends bF {
   @aBP
   private bh.a displayType = bh.a.PERCENT;
   private final transient auh aUF;
   private final transient gp bYX = new gp(LC.cW("Memory"), true);
   private final transient MutableInt renderStringId = new MutableInt(-1);
   @aBP
   private boolean useNewSize = false;

   public bh() {
      super(LC.cW("Memory"), LC.cW("Shows the current memory usage"), false);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931180-Memory-Mod");
      this.iconDimension = new net.badlion.clientcommon.util.aU(100, 50);
      this.names.addAll(Arrays.asList("PC", "Specs"));
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_RIGHT, 0.9953125F, 0.86944443F, 130.0F, 30.0F, 1920, 1080));
      this.a(new gb[]{gb.GRAPHICS, gb.TEXT});
      this.bC(140, 1);
      this.aUF = new auh(this);
      this.ccW = true;
      this.ccY = true;
      this.cdb = true;
   }

   @Override
   public void init() {
      this.customModText.b(this);
      auf.registerCallback(this, auf.MEMORY_PERCENTAGE, new bi(this));
      auf.registerCallback(this, auf.MEMORY_USED, new bj(this));
      auf.registerCallback(this, auf.MEMORY_TOTAL, new bk(this));
      boolean var1 = net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getBoxForName(this.getBoxId()) == null;
      if (var1) {
         this.useNewSize = true;
      }

      if (this.useNewSize) {
         this.defaultBox.setSize(130.0F, this.defaultBox.getHeight());
      } else {
         this.defaultBox.setSize(230.0F, this.defaultBox.getHeight());
      }

      super.init();
      this.a(bh.a.PERCENT, false);
   }

   @Override
   public void reset() {
      this.a(bh.a.PERCENT, true);
      this.customModText.bhU();
      this.defaultBox.setSize(130.0F, 30.0F);
      this.useNewSize = true;
      super.reset();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC) {
         this.customModText.bhQ();
      }

      super.onEvent(var1);
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      this.a(var3, var2, new bF[0]);
      this.a(var3);
      var3.a(YJ.GENERAL).a(new Ze<>(LC.b("Display Type"), this.displayType, bh.a.values(), new bl(this)));
      super.a(var3, var2);
      return var3.r(this);
   }

   public void a(bh.a var1, boolean var2) {
      this.displayType = var1;
      if (this.customModText.bic() != null) {
         this.customModText.bic().clear();
      }

      if (var1 == bh.a.PERCENT) {
         this.customModText
            .bhM()
            .d("Mem: ", this.graphicModeSettings.ji().bBe())
            .a(auf.MEMORY_PERCENTAGE, this.graphicModeSettings.ji().bBe())
            .d("%", this.graphicModeSettings.ji().bBe());
      } else {
         this.customModText
            .bhM()
            .a(auf.MEMORY_USED, this.graphicModeSettings.ji().bBe())
            .d(" / ", this.graphicModeSettings.ji().bBe())
            .a(auf.MEMORY_TOTAL, this.graphicModeSettings.ji().bBe())
            .d(" MB", this.graphicModeSettings.ji().bBe());
      }

      if (var2) {
         this.customModText.aE(null);
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   protected void eF(boolean var1) {
      if (this.isEnabled()) {
         long var3 = Runtime.getRuntime().maxMemory();
         long var5 = Runtime.getRuntime().totalMemory();
         long var7 = Runtime.getRuntime().freeMemory();
         long var9 = var5 - var7;
         String var2;
         switch (this.displayType) {
            case PERCENT:
               var2 = var9 * 100L / var3 + "%";
               if (this.ccT == gb.GRAPHICS) {
                  var2 = "Mem: " + var2;
               }
               break;
            case TOTAL:
            default:
               var2 = var9 / 1000000L + " / " + var5 / 1000000L + " MB";
         }

         switch (this.ccT) {
            case TEXT:
               this.bYX.setValue(var2);
               this.a(var1, new gp[]{this.bYX});
               break;
            case GRAPHICS:
               boolean var11 = this.graphicModeSettings.iG().getValue() || !net.badlion.a.db.jn.Mm() || var1;
               if (this.customModText.bia()) {
                  this.customModText.bhR();
                  this.c(this.customModText.bhT(), this.customModText.bhS(), var11);
                  this.customModText.a(this.aUF, var1);
                  this.fe(var11);
               } else {
                  boolean var12 = net.badlion.a.db.getInstance().fD().isOpen();
                  int var13 = this.ayg();
                  int var14 = this.ayf();
                  if (!var12) {
                     float var15 = this.graphicModeSettings.js().getValue();
                     if (var15 > 1.0F) {
                        float var16 = (float)Math.pow(var15 * 2.0F, 2.0);
                        var13 = (int)(var13 + 10.0F * var16);
                     }

                     if (this.displayType == bh.a.TOTAL) {
                        var13 += 50;
                     }

                     if (this.getGraphicModeSettings().iG().booleanValue()) {
                        var13 += 30;
                     }
                  } else {
                     var2 = "Memory";
                  }

                  this.bn(var13, var14);
                  this.aUF.c(0.0F, 0.0F, var13, var14, this.graphicModeSettings.jg());
                  this.a(
                     0,
                     0,
                     (int)(var13 * this.getScaleX()),
                     (int)(var14 * this.getScaleY()),
                     this.getGraphicModeSettings().iG().isTrue(),
                     this.getGraphicModeSettings().jp().isTrue(),
                     new net.badlion.clientcommon.util.cq[]{
                        new net.badlion.clientcommon.util.cq(this.renderStringId, net.badlion.clientcommon.util.ab.mp(var2))
                     }
                  );
                  this.aDZ();
               }
         }
      }
   }

   private static enum a {
      PERCENT(LC.cW("Percent")),
      TOTAL(LC.cW("Total"));

      private final String niceName;

      private a(String var3) {
         this.niceName = var3;
      }

      @Override
      public String toString() {
         return LC.translate(this.niceName);
      }
   }
}
