package net.badlion.a;
import mc.*;

import net.badlion.a.WE.a;
import net.optifine.SmartAnimations;
import net.optifine.shaders.Shaders;

public class aRw implements WE {
   avh a = ave.A().t;
   private final boolean b = this.a.ofAaLevel > 0;

   public boolean aib() {
      return this.a.ofAnimatedTextures;
   }

   public boolean aic() {
      return this.a.ofFastRender;
   }

   public boolean aid() {
      return this.a.ofRenderRegions;
   }

   public boolean aie() {
      return this.b;
   }

   public boolean aif() {
      return Config.isShaders();
   }

   public void aig() {
      Shaders.setShaderPack("OFF");
   }

   public boolean aih() {
      return Config.isAnisotropicFiltering();
   }

   public boolean aii() {
      return SmartAnimations.isActive();
   }

   public boolean aik() {
      return this.a.ofSmoothFps;
   }

   public int ail() {
      return this.a.ofFogType;
   }

   public a aij() {
      return net.badlion.a.WE.a.VALUES[this.a.aL];
   }
}
