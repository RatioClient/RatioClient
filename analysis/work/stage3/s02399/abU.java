package net.badlion.a;
import mc.*;

import java.util.Map;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

public class abU extends Ys {
   private static final aCN DEFAULT_COLOR = new aCN(-1);
   @aBP
   private final MutableDouble weatherEnum = new MutableDouble(0.0);
   @aBP
   private final MutableDouble strength = new MutableDouble(1.0);
   @aBP
   private final MutableDouble lightningFreq = new MutableDouble(1.0);
   @aBP
   private final MutableDouble radiusXZ = new MutableDouble(128.0);
   @aBP
   private final MutableDouble shiftY = new MutableDouble(0.0);
   @aBP
   private final MutableBoolean thunderStorm = new MutableBoolean(false);
   @aBP
   private final MutableBoolean thunderSound = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.8"
   )
   private final aCN weatherColor = new aCN();
   private transient abU.a aVJ = abU.a.CLEAR;

   public abU() {
      super(LC.cW("Weather Changer"), LC.cW("Change the weather"), false, Yv.VISUAL);
      this.iconDimension = new net.badlion.clientcommon.util.aU(128, 128);
      this.forceNoLiteIcon = true;
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
      this.registerEvent(net.badlion.clientcommon.event.a.MOTION_UPDATE);
      super.init();
   }

   @Override
   public void reset() {
      this.aVJ = abU.a.CLEAR;
      this.weatherEnum.setValue(abU.a.CLEAR.getVal());
      this.weatherColor.setColor(-1);
      this.strength.setValue(1.0);
      this.lightningFreq.setValue(1.0);
      this.radiusXZ.setValue(128.0);
      this.shiftY.setValue(0.0);
      this.thunderStorm.setValue(false);
      this.thunderSound.setValue(true);
      super.reset();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL)
         .a(
            new Zh(LC.b("Thunderstorm"), this.thunderStorm),
            new Zh(LC.b("Play Thunder Sound"), this.thunderSound),
            new Ze<>(LC.b("Weather"), this.aVJ, abU.a.values(), new abV(this)),
            new Zl(LC.b("Precipitation Strength"), this.strength, 0.0F, 1.0F, 0.1F),
            new Zl(LC.b("Lightning Frequency"), this.lightningFreq, 1.0F, 10.0F, 1.0F),
            new Zl(LC.b("Lighting X/Z Radius"), this.radiusXZ, 0.0F, 512.0F, 1.0F),
            new Zl(LC.b("Lightning Y Offset"), this.shiftY, -64.0F, 64.0F, 2.0F)
         );
      var3.a(YJ.COLOR).a(new Zj(LC.b("Snow/Rain Color"), this.weatherColor).aoK());
      return var3.r(this);
   }

   @Override
   public boolean isEnabled() {
      return super.isEnabled() || this.asu() && !this.isForceDisabled();
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled() && var1 instanceof fq) {
         for (abU.a var5 : abU.a.values()) {
            if (this.weatherEnum.getValue() == var5.val) {
               this.aVJ = var5;
            }
         }
      }

      if (var1 instanceof fC) {
         this.weatherColor.awq();
      }

      super.onEvent(var1);
   }

   public aCN ask() {
      return this.isEnabled() && !this.asu() ? this.weatherColor : DEFAULT_COLOR;
   }

   public boolean asl() {
      return this.asn() || this.aso();
   }

   public boolean asm() {
      return this.isEnabled() && (this.aVJ == abU.a.CLEAR || this.asu());
   }

   public boolean asn() {
      return this.isEnabled() && this.aVJ == abU.a.FORCE_RAIN && !this.asu();
   }

   public boolean aso() {
      return this.isEnabled() && this.aVJ == abU.a.FORCE_SNOW && !this.asu();
   }

   public float asp() {
      return this.aVJ != abU.a.CLEAR && !this.asu() ? this.strength.floatValue() : 0.0F;
   }

   public boolean asq() {
      return this.isEnabled() && this.thunderStorm.booleanValue() && !this.asu();
   }

   public boolean asr() {
      return this.thunderSound.booleanValue() && !this.asu();
   }

   public float ass() {
      return this.thunderStorm.booleanValue() && !this.asu() ? this.ast() / 100.0F : 0.0F;
   }

   public float ast() {
      return this.lightningFreq.floatValue() * this.lightningFreq.floatValue();
   }

   private boolean asu() {
      return !aKC.bEy() ? false : !db.getInstance().fK().q("ofWeather", true);
   }

   public double[] asv() {
      double[] var1 = new double[]{(Math.random() - 0.5) * 2.0 * this.radiusXZ.getValue(), 0.0, (Math.random() - 0.5) * 2.0 * this.radiusXZ.getValue()};
      var1[1] = (Math.random() - 0.5) * 2.0 * this.shiftY.getValue();
      return var1;
   }

   public static enum a {
      CLEAR(0.0, LC.cW("Clear")),
      NATURAL_PRECIPITATION(1.0, LC.cW("Natural Precipitation")),
      FORCE_RAIN(2.0, LC.cW("Force Rain")),
      FORCE_SNOW(3.0, LC.cW("Force Snow"));

      private final double val;
      private final String niceName;

      private a(double var3, String var5) {
         this.val = var3;
         this.niceName = var5;
      }

      @Override
      public String toString() {
         return LC.translate(this.niceName);
      }

      public double getVal() {
         return this.val;
      }
   }
}
