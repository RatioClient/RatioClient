package net.badlion.a;
import mc.*;

import java.util.Set;

@aBN
public class azZ {
   public String compressedTraceData;
   public azZ.c extraData;

   public azZ(String var1, azZ.c var2) {
      this.compressedTraceData = var1;
      this.extraData = var2;
   }

   @aBN
   public static class a {
      public boolean fpsBoost;
      public boolean worldOptimizations;
      public boolean entityBatching;
      public dF.f occlusionCulling;
      public dF.b chunkLoadingSpeed;
      public boolean signTextOptimizations;
      public boolean tileEntityVBOs;
      public boolean smoothLighting;
      public boolean optimizedEntityMovemenet;
      public boolean minimalPortalTexture;

      public static azZ.a boO() {
         azZ.a var0 = new azZ.a();
         dF var1 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
         var0.fpsBoost = var1.getFpsBoost().getValue();
         var0.worldOptimizations = var1.getWorldOptimization().getValue();
         var0.entityBatching = var1.getAdvancedFpsBoost().getValue();
         var0.occlusionCulling = var1.getOcclusionCulling();
         var0.chunkLoadingSpeed = var1.getChunkLoadingSpeed();
         var0.signTextOptimizations = var1.getSignTextOptimization().getValue();
         var0.tileEntityVBOs = var1.getTileEntityBatching().getValue();
         var0.smoothLighting = var1.getSmoothLightning().getValue();
         var0.optimizedEntityMovemenet = var1.getOptimizedEntityMovement().getValue();
         var0.minimalPortalTexture = var1.getDisablePortalTextures().getValue();
         return var0;
      }
   }

   @aBN
   public static class b {
      public boolean isRenderRegions;
      public boolean isSmoothFps;
      public boolean isFastRender;
      public boolean antialiasing;
      public WE.a particleType;

      public static azZ.b boP() {
         azZ.b var0 = new azZ.b();
         var0.isFastRender = WF.aic();
         var0.antialiasing = WF.aie();
         var0.particleType = WF.ain();
         var0.isRenderRegions = WF.aid();
         var0.isSmoothFps = WF.aik();
         return var0;
      }
   }

   @aBN
   public static class c {
      public String glRenderer;
      public String glVersion;
      public String glVendor;
      public int glFlags;
      public String operatingSystem;
      public String cpu;
      public String cpuVendor;
      public String badlionVersion;
      public String minecraftVersion;
      public String serverAddress;
      public String hypixelGameType;
      public Set<String> activeMods;
      public boolean optifine;
      public boolean shadersActive;
      public String shaderPackName;
      public int fpsLimit;
      public boolean menuOpened;
      public int renderDistance;
      public azZ.b optifinePerformanceSettings;
      public azZ.a badlionPerformanceSettings;
      public int averageEntityCount;
      public int averageParticleCount;
   }
}
