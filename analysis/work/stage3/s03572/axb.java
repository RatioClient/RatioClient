package net.badlion.a;
import mc.*;

import java.util.Map;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

@aBX(
   bpW = "3.6"
)
public class axb extends Ys {
   @aBP
   private final MutableBoolean shadowMapping = new MutableBoolean(false);
   @aBP
   private final MutableBoolean entityShadows = new MutableBoolean(false);
   @aBP
   private final MutableDouble shadowMapResolution = new MutableDouble(2.0);
   @aBP
   private final MutableDouble shadowMapRenderDistance = new MutableDouble(10.0);
   @aBP
   private final MutableBoolean wavingPlants = new MutableBoolean(true);
   @aBP
   private final MutableDouble plantSpeed = new MutableDouble(1.0);
   @Deprecated
   @aBP
   private final MutableDouble waveStrength = new MutableDouble(1.0);
   @aBP
   private final MutableBoolean fancyWater = new MutableBoolean(true);

   public axb() {
      super(LC.cW("Shaders"), LC.cW("BLC Shaders"), false, Yv.VISUAL);
      this.setSection(ayT.cou);
   }

   @Override
   public void init() {
      super.init();
      if (db.jA != null) {
         int var1 = (int)(1024.0 * this.shadowMapResolution.getValue());
         db.jA.cq(var1);
         db.jA.m(this.shadowMapRenderDistance.getValue() * 16.0);
      }

      bkV();
   }

   @Override
   public void reset() {
      this.shadowMapping.setValue(false);
      this.shadowMapResolution.setValue(2.0);
      this.shadowMapRenderDistance.setValue(10.0);
      this.wavingPlants.setValue(true);
      this.plantSpeed.setValue(1.0);
      this.fancyWater.setValue(true);
      if (db.jw != null) {
         db.jw.reload();
         OX.RW();
      }

      super.reset();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL)
         .a(
            new Zh(LC.b("Shadows"), this.shadowMapping),
            new Zh(LC.b("Entity Shadows"), this.entityShadows),
            new Zl(LC.b("Shadow Resolution"), this.shadowMapResolution, 0.5F, 8.0F, 0.1F).K(new axc(this)),
            new Zl(LC.b("Shadow Render Distance"), this.shadowMapRenderDistance, 1.0F, 16.0F, 0.1F).K(new net.badlion.a.axd(this)),
            new Zh(LC.b("Waving Plants"), LC.b("Graphics Setting must be on Fancy or Fabulous for leaves"), this.wavingPlants),
            new Zl(LC.b("Plant Wave Speed"), this.plantSpeed, 1.0F, 10.0F, 0.01F),
            new Zh(LC.b("Water Shading"), this.fancyWater)
         );
      return var3.r(this);
   }

   @Override
   public void setEnabled(boolean var1) {
      if (var1 && db.getInstance().fu().hE()) {
         db.getInstance()
            .fI()
            .a(
               new qk(
                  LC.b("BLC Shaders"),
                  LC.b("BLC Shaders is currently a beta feature and is actively being worked on. New features will be added regularly."),
                  LC.b("Ok"),
                  null,
                  null
               ),
               true
            );
         db.getInstance().fu().z(false);
      }

      if (var1) {
         bkV();
      }

      super.setEnabled(var1);
   }

   @Override
   public boolean isEnabled() {
      return super.isEnabled() && OS.aEB != null;
   }

   public boolean bkQ() {
      return this.shadowMapping.getValue();
   }

   public double bkR() {
      return this.shadowMapRenderDistance.getValue();
   }

   public boolean ahO() {
      return this.entityShadows.booleanValue();
   }

   public boolean bkS() {
      return this.wavingPlants.booleanValue();
   }

   public boolean bkT() {
      return this.fancyWater.booleanValue();
   }

   public float bkU() {
      return this.plantSpeed.floatValue();
   }

   private static void bkV() {
      net.badlion.clientcommon.util.az var0 = db.getInstance().getActiveModProfile().getBetterframesConfig().getExperimentalWorldOptimizations();
      if (var0.isTrue()) {
         var0.setFalse();
         db.jr.onSettingsChanged();
         db.minecraft.Vg();
      }
   }
}
