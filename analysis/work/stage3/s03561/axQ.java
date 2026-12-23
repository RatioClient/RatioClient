package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

public class axQ {
   @aBP
   private aCN nameColor = new aCN(-1);
   @aBP
   private aCN color = new aCN(-16777216);
   @aBP
   private MutableBoolean beamMarker = new MutableBoolean(true);
   @aBP
   private MutableBoolean textMarker = new MutableBoolean(true);
   @aBP
   private MutableBoolean fancyFont = new MutableBoolean(true);
   @aBP
   private MutableBoolean backgroundEnabled = new MutableBoolean(true);
   @aBP
   private aCN backgroundColor = new aCN(1744830464);
   @aBP
   private axJ.b beamMode = axJ.b.SINGLE;
   @aBP
   private MutableBoolean toBedrock = new MutableBoolean(false);
   @aBP
   private MutableBoolean boxBlock = new MutableBoolean(true);
   @aBP
   private net.badlion.a.ayu orderedRenderMode = net.badlion.a.ayu.CROSSHAR;
   @aBP
   private MutableBoolean minimapMod = new MutableBoolean(false);
   @aBP
   public MutableBoolean directionMod = new MutableBoolean(false);
   @aBP
   private aBR mapMarker = aBR.DOT;
   @aBP
   private aCN mapMarkerColor = new aCN(-16777216);
   @aBP
   private aBR directionMarker = aBR.DOT;
   @aBP
   private aCN directionMarkerColor = new aCN(-16777216);

   public axQ() {
   }

   public void a(net.badlion.a.ayo var1, boolean var2) {
      net.badlion.a.ays.comment("waypoint color");
      var1.J(this.color);
      net.badlion.a.ays.comment("text marker enabled");
      var1.gL(this.textMarker.isTrue());
      if (this.textMarker.isTrue()) {
         net.badlion.a.ays.comment("fancy font enabled");
         var1.gL(this.fancyFont.isTrue());
         net.badlion.a.ays.comment("name color");
         var1.J(this.nameColor);
         net.badlion.a.ays.comment("background enabled");
         var1.gL(this.backgroundEnabled.isTrue());
         if (this.backgroundEnabled.isTrue()) {
            net.badlion.a.ays.comment("background color");
            var1.J(this.backgroundColor);
         }
      }

      net.badlion.a.ays.comment("beam enabled");
      var1.gL(this.beamMarker.isTrue());
      if (this.beamMarker.isTrue()) {
         net.badlion.a.ays.comment("beam mode ordinal");
         var1.ar(this.beamMode.ordinal());
         net.badlion.a.ays.comment("beam to bedrock");
         var1.gL(this.toBedrock.isTrue());
      }

      net.badlion.a.ays.comment("box block");
      var1.gL(this.boxBlock.isTrue());
      if (var2) {
         net.badlion.a.ays.comment("ordered render mode ordinal");
         var1.ar(this.orderedRenderMode.ordinal());
      }

      net.badlion.a.ays.comment("enabled minimap mod");
      var1.gL(this.minimapMod.isTrue());
      if (this.minimapMod.isTrue()) {
         net.badlion.a.ays.comment("minimap mapmarker enum ordinal");
         var1.ar(this.mapMarker.ordinal());
         net.badlion.a.ays.comment("minimap marker color");
         var1.J(this.mapMarkerColor);
      }

      net.badlion.a.ays.comment("enabled direction mod");
      var1.gL(this.directionMod.isTrue());
      if (this.directionMod.isTrue()) {
         net.badlion.a.ays.comment("direction mapmarker enum ordinal");
         var1.ar(this.directionMarker.ordinal());
         net.badlion.a.ays.comment("direction marker color");
         var1.J(this.directionMarkerColor);
      }
   }

   public static axQ a(axU var0, boolean var1, int var2) {
      axQ var3 = new axQ();
      var3.color = var0.bmF();
      var3.textMarker.setValue(var0.bmB());
      if (var3.textMarker.isTrue()) {
         var3.fancyFont.setValue(var0.bmB());
         var3.nameColor = var0.bmF();
         var3.backgroundEnabled.setValue(var0.bmB());
         if (var3.backgroundEnabled.isTrue()) {
            var3.backgroundColor = var0.bmF();
         }
      }

      var3.beamMarker.setValue(var0.bmB());
      if (var3.beamMarker.isTrue()) {
         var3.beamMode = axJ.b.values()[(int)var0.bmE()];
         var3.toBedrock.setValue(var0.bmB());
      }

      var3.boxBlock.setValue(var0.bmB());
      if (var1) {
         var3.orderedRenderMode = net.badlion.a.ayu.values()[(int)var0.bmE()];
      }

      var3.minimapMod.setValue(var0.bmB());
      if (var3.minimapMod.isTrue()) {
         var3.mapMarker = aBR.values()[(int)var0.bmE()];
         var3.mapMarkerColor = var0.bmF();
      }

      var3.directionMod.setValue(var0.bmB());
      if (var3.directionMod.isTrue()) {
         var3.directionMarker = aBR.values()[(int)var0.bmE()];
         var3.directionMarkerColor = var0.bmF();
      }

      return var3;
   }

   public axQ(axJ.d var1) {
      this.nameColor = var1.blL().brk();
      this.color = var1.blS().brk();
      this.beamMarker = new MutableBoolean(var1.blQ().booleanValue());
      this.textMarker = new MutableBoolean(var1.blM().booleanValue());
      this.fancyFont = new MutableBoolean(var1.blP().booleanValue());
      this.backgroundEnabled = new MutableBoolean(var1.Ic().isEnabled());
      this.backgroundColor = var1.Ic().brk();
      this.beamMode = var1.blT();
      this.toBedrock = new MutableBoolean(var1.blR().booleanValue());
      this.minimapMod = new MutableBoolean(var1.blV().booleanValue());
      this.directionMod = new MutableBoolean(var1.directionMod.booleanValue());
      this.mapMarker = var1.mapMarker;
      this.mapMarkerColor = var1.blJ().brk();
      this.directionMarker = var1.aww();
      this.directionMarkerColor = var1.blK().brk();
      this.boxBlock.setValue(false);
   }

   public axQ blZ() {
      axQ var1 = new axQ();
      var1.nameColor = this.nameColor.brk();
      var1.color = this.color.brk();
      var1.beamMarker = new MutableBoolean(this.beamMarker.booleanValue());
      var1.textMarker = new MutableBoolean(this.textMarker.booleanValue());
      var1.fancyFont = new MutableBoolean(this.fancyFont.booleanValue());
      var1.backgroundEnabled = new MutableBoolean(this.backgroundEnabled.booleanValue());
      var1.backgroundColor = this.backgroundColor.brk();
      var1.beamMode = this.beamMode;
      var1.toBedrock = new MutableBoolean(this.toBedrock.booleanValue());
      var1.boxBlock = new MutableBoolean(this.boxBlock.booleanValue());
      var1.orderedRenderMode = this.orderedRenderMode;
      var1.minimapMod = new MutableBoolean(this.minimapMod.booleanValue());
      var1.directionMod = new MutableBoolean(this.directionMod.booleanValue());
      var1.mapMarker = this.mapMarker;
      var1.mapMarkerColor = this.mapMarkerColor.brk();
      var1.directionMarker = this.directionMarker;
      var1.directionMarkerColor = this.directionMarkerColor.brk();
      return var1;
   }

   public aCN Ic() {
      return this.backgroundColor;
   }

   public MutableBoolean bma() {
      return this.backgroundEnabled;
   }

   public aCN getTextColor() {
      return this.nameColor;
   }

   public MutableBoolean bmb() {
      return this.beamMarker;
   }

   public MutableBoolean bmc() {
      return this.toBedrock;
   }

   public MutableBoolean bmd() {
      return this.boxBlock;
   }

   public aCN getColor() {
      return this.color;
   }

   public axJ.b blT() {
      return this.beamMode;
   }

   public void b(axJ.b var1) {
      this.beamMode = var1;
   }

   public MutableBoolean iG() {
      return this.fancyFont;
   }

   public MutableBoolean bme() {
      return this.directionMod;
   }

   public aCN bmf() {
      return this.directionMarkerColor;
   }

   public aBR bmg() {
      return this.directionMarker;
   }

   public void c(aBR var1) {
      this.directionMarker = var1;
   }

   public MutableBoolean bmh() {
      return this.minimapMod;
   }

   public aCN bmi() {
      return this.mapMarkerColor;
   }

   public aBR bmj() {
      return this.mapMarker;
   }

   public void d(aBR var1) {
      this.mapMarker = var1;
   }

   public MutableBoolean bmk() {
      return this.textMarker;
   }

   public net.badlion.a.ayu bml() {
      return this.orderedRenderMode;
   }

   public void a(net.badlion.a.ayu var1) {
      this.orderedRenderMode = var1;
   }

   public void tickColors() {
      if (this.nameColor != null) {
         this.nameColor.awq();
      }

      if (this.backgroundColor != null && this.backgroundColor.isEnabled()) {
         this.backgroundColor.awq();
      }

      if (this.color != null) {
         this.color.awq();
      }

      if (this.mapMarkerColor != null) {
         this.mapMarkerColor.awq();
      }

      if (this.directionMarkerColor != null) {
         this.directionMarkerColor.awq();
      }
   }
}
