package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;

@aBN
public class dr {
   private dr.e vanilla = new dr.e();
   private dr.a graphics;
   private dr.b insider;
   private dr.c optifine;
   private dr.d other;

   public dr(boolean var1) {
      this.graphics = new dr.a(var1);
      this.insider = new dr.b();
      this.optifine = new dr.c();
      this.other = new dr.d();
   }

   @aBN
   private class a {
      private boolean fpsBoost;
      private boolean simpleTextShadow;
      private boolean fancyTextShadow;
      private boolean cloaks;
      private boolean cloakParticles;
      private boolean wings;
      private boolean shields;
      private boolean hats;
      private boolean emotes;
      private String cloakType;
      private boolean worldOptimization;
      private dF.b lazyChunkLoading;
      private boolean experimentalFPSBoost;
      private dF.f occlusionCulling;
      private Map<String, String> modRenderTimes;
      private boolean distantHorizonsActive;

      public a(boolean var2) {
         Yl var3 = db.getInstance().getWrapper().getActiveModProfile();
         dF var4 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
         this.fpsBoost = var4.getFpsBoost().booleanValue();
         this.simpleTextShadow = var3.getTextModeSettings().jp().booleanValue();
         this.fancyTextShadow = var3.getGraphicModeSettings().jp().booleanValue();
         this.cloaks = var4.getShowCloaks().booleanValue();
         this.cloakParticles = var4.getShowCloakParticles().booleanValue();
         this.wings = var4.getShowWings().booleanValue();
         this.shields = var4.getShowShield().booleanValue();
         this.hats = var4.getShowHats().booleanValue();
         this.emotes = var3.getEmoteSettings().getEnabled().booleanValue();
         this.cloakType = var4.getBadlionCloakType().name();
         this.worldOptimization = var4.getWorldOptimization().booleanValue();
         this.lazyChunkLoading = var4.getChunkLoadingSpeed();
         this.experimentalFPSBoost = var4.getAdvancedFpsBoost().getValue();
         this.occlusionCulling = var4.getOcclusionCulling();
         if (var2) {
            this.modRenderTimes = dt.go();
         }

         this.distantHorizonsActive = adU.aux();
      }
   }

   @aBN
   private class b {
      private boolean showNameTagIcon;
      private boolean showNameTagMessage;

      // $VF: Unable to simplify switch on enum
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public b() {
         for (aCU var3 : db.getInstance().eY().bsc().buK()) {
            switch (ds.ea[var3.brv().ordinal()]) {
               case 1:
                  this.showNameTagIcon = var3.isActive();
                  break;
               case 2:
                  this.showNameTagMessage = var3.isActive();
            }
         }
      }
   }

   @aBN
   private class c {
      private Map<String, String> optifineOptions = new HashMap<>();

      public c() {
         db var2 = db.getInstance();
         if (var2.fL()) {
            azX var3 = var2.fK();
            if (var3 instanceof azW) {
               this.optifineOptions.putAll(((azW)var3).boI());
            }
         }

         if (var2.fN()) {
            azX var4 = var2.fM();
            if (var4 instanceof azW) {
               this.optifineOptions.putAll(((azW)var4).boI());
            }
         }
      }
   }

   @aBN
   private class d {
      private boolean newChat;
      private boolean disableAchievements;
      private boolean spraySound;
      private boolean skippedTutorial;
      private String selectedTheme;
      private String titleMenuType;
      private String modMenuType;
      private boolean blcLite;
      private boolean vanillaEscapeMenu;

      public d() {
         dF var2 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
         dE var3 = db.getInstance().fu();
         this.newChat = var2.isNewChat().booleanValue();
         this.disableAchievements = var2.isDisableAcheievements().booleanValue();
         this.spraySound = var2.getSpraySound().booleanValue();
         this.skippedTutorial = var3.hq();
         this.selectedTheme = this.gk();
         this.titleMenuType = var3.hm().name();
         this.modMenuType = var3.hl().name();
         this.blcLite = db.eX();
         this.vanillaEscapeMenu = var2.getLiteShowVanillaEscapeMenu().booleanValue();
      }

      private String gk() {
         String var1 = db.getInstance().fI().zX().HX().getName();
         return !var1.equals("Dark") && !var1.equals("Light") ? "Other" : var1;
      }
   }

   @aBN
   private class e {
      private boolean fullscreen = db.minecraft.UC();
      private int viewDistance = db.minecraft.getGameSettings().agq();
      private boolean fancyGraphics = db.minecraft.getGameSettings().agt();
      private int limitFramerate = this.gl();
      private int clouds = db.minecraft.getGameSettings().ahr();
      boolean useVbos = db.minecraft.getGameSettings().ahu();

      public e() {
      }

      private int gl() {
         int var1 = db.minecraft.getGameSettings().agp();
         if (var1 <= 0) {
            return 0;
         } else if (var1 < 30) {
            return 1;
         } else if (var1 < 60) {
            return 2;
         } else if (var1 < 100) {
            return 3;
         } else if (var1 < 165) {
            return 4;
         } else {
            return var1 < 260 ? 5 : 6;
         }
      }
   }
}
