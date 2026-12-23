package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Yr;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zl;
import net.badlion.a.Zp;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.auf;
import net.badlion.a.auh;
import net.badlion.a.gb;
import net.badlion.a.gm;
import net.badlion.a.gn;
import net.badlion.a.gp;
import net.badlion.a.zu;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;

@aBX(
   bpW = "3.6"
)
public class cV extends bF {
   private final transient gp bYX = new gp(LC.cW("Speed"), true);
   private final transient gp ceD = new gp(LC.cW("AVG"), true);
   private final transient auh aUF = new auh(this);
   private final transient MutableInt renderStringId = new MutableInt(-1);
   private final transient MutableInt ceE = new MutableInt(-1);
   @aBP
   private final MutableDouble precision = new MutableDouble(2.0);
   @aBP
   private final MutableBoolean yAxis = new MutableBoolean(false);
   @aBP
   private final MutableDouble frequencyTimer = new MutableDouble(0.0);
   @aBP
   private final MutableBoolean average = new MutableBoolean(false);
   @aBP
   private final gm resetAverage = new gm();
   private transient String ceF = "0 m/s";
   private transient long ceG;
   private transient long mC;
   private transient String ceH = "0 m/s";
   private transient double ceI;
   private transient double ceJ;
   private final transient net.badlion.clientcommon.util.cx<MutableBoolean> Pk = new cW(this);

   public cV() {
      super(LC.cW("Speedometer"), LC.cW("Display your speed"), false, Yv.PVP);
      this.iconDimension = new net.badlion.clientcommon.util.aU(96, 96);
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_RIGHT, 0.83138174F, 0.11275964F, 130.0F, 30.0F, 1920, 1080));
      this.bC(180, 1);
      this.a(new gb[]{gb.GRAPHICS, gb.TEXT});
      this.ccY = true;
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      this.a(var3, var2, new bF[0]);
      this.a(var3);
      var3.a(YJ.GENERAL)
         .a(
            new Zh(LC.b("Y Axis"), LC.b("Include Y Axis in speed calculation"), this.yAxis),
            new Zh(LC.b("Display Average Speed"), LC.b("Displays average speed for the last 3 seconds"), this.average, this.Pk)
         );
      if (this.average.booleanValue()) {
         var3.a(YJ.GENERAL).a(new Zp(LC.b("Reset Average Speed"), this.resetAverage));
      }

      var3.a(YJ.GENERAL)
         .a(
            new Zl(LC.b("Precision"), this.precision, 0.0F, 3.0F, 1.0F),
            new Zl(
               LC.b("Text Update Frequency"),
               LC.b("Adjust the text update speed (10 is fastest, 0 is slowest)"),
               new cX(this),
               10.0F - this.frequencyTimer.floatValue(),
               0.0F,
               10.0F,
               1.0F
            )
         );
      super.a(var3, var2);
      return var3.r(this);
   }

   @Override
   public void registerKeybinds(Yr var1) {
      super.registerKeybinds(var1);
      var1.a(new gn(LC.b("Speedometer"), LC.b("Force Update Average Speed"), this.resetAverage, new cY(this)));
   }

   @Override
   public void init() {
      this.bC(180, this.average.booleanValue() ? 2 : 1);
      this.customModText.b(this);
      auf.registerCallback(this, auf.SPEED, new cZ(this));
      super.init();
   }

   @Override
   public void reset() {
      this.yAxis.setValue(false);
      this.precision.setValue(2.0);
      this.frequencyTimer.setValue(0.0);
      this.average.setValue(false);
      this.resetAverage.reset();
      this.customModText.bhU();
      this.bC(180, 1);
      super.reset();
   }

   @Override
   public void aSx() {
      this.Pk.update(null);
   }

   @Override
   protected void eF(boolean var1) {
      String var2 = this.bgr();
      var1 = net.badlion.a.db.getInstance().fD().isOpen();
      if (this.ccT == gb.TEXT) {
         this.bYX.setValue(var2);
         if (this.average.booleanValue()) {
            this.ceD.setValue(this.ceH);
            this.a(var1, new gp[]{this.bYX, this.ceD});
         } else {
            this.a(var1, new gp[]{this.bYX});
         }
      } else if (this.ccT == gb.GRAPHICS) {
         boolean var3 = this.graphicModeSettings.iG().getValue() || !net.badlion.a.db.jn.Mm();
         if (this.customModText.bia()) {
            this.customModText.bhR();
            this.c(this.customModText.bhT(), this.customModText.bhS(), var3);
            this.customModText.a(this.aUF, var1);
         } else {
            this.fd(var3);
            this.aUF.c(0.0F, 0.0F, this.ayg(), this.ayf(), this.graphicModeSettings.jg());
            if (this.average.booleanValue()) {
               this.a(
                  new net.badlion.clientcommon.util.cq[]{
                     new net.badlion.clientcommon.util.cq(this.renderStringId, net.badlion.clientcommon.util.ab.mp(var2)),
                     new net.badlion.clientcommon.util.cq(this.ceE, net.badlion.clientcommon.util.ab.mp(this.ceH))
                  }
               );
            } else {
               this.a(this.renderStringId, net.badlion.clientcommon.util.ab.mp(var2));
            }
         }

         this.fe(var3);
      }
   }

   private String bgr() {
      UP var1 = net.badlion.a.db.minecraft.UP();
      double var2 = var1.lO() - var1.Xu();
      double var4 = var1.lP() - var1.Xv();
      double var6 = var1.lQ() - var1.Xw();
      double var8;
      if (this.yAxis.booleanValue()) {
         var8 = Math.sqrt(var2 * var2 + var4 * var4 + var6 * var6);
      } else {
         var8 = Math.sqrt(var2 * var2 + var6 * var6);
      }

      String var10 = this.g(var8 * 20.0, this.precision.getValue().intValue());
      this.ceI += var8 * 20.0;
      this.ceJ++;
      if (System.currentTimeMillis() - this.mC > 3000L) {
         this.ceH = this.g(this.ceI / this.ceJ, this.precision.getValue().intValue());
         this.ceI = this.ceJ = 0.0;
         this.mC = System.currentTimeMillis();
      }

      int var11 = this.frequencyTimer.intValue();
      if (var11 != 0 && this.ceF != null && System.currentTimeMillis() - this.ceG < this.frequencyTimer.intValue() * 50L) {
         return this.ceF;
      } else {
         this.ceG = System.currentTimeMillis();
         this.ceF = var10;
         return this.ceF;
      }
   }

   private String g(double var1, int var3) {
      if (var3 == 0) {
         var1 = Math.ceil(var1);
      }

      String var4 = String.valueOf(var1);
      String[] var5 = var4.split("\\.");
      StringBuilder var6 = new StringBuilder();
      var6.append(var5[0]);
      if (var3 != 0 && var5[1].length() > var3) {
         String var7 = var5[1].substring(0, var3);
         if (var7.equals("0") || var7.equals("00")) {
            return var6.append(" m/s").toString();
         }

         var6.append(".").append(var7);
      }

      return var6.append(" m/s").toString();
   }
}
